package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class js6 {
    public static final js6[] l = new js6[4];
    public final int a;
    public final File b;
    public int c;
    public kdc d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public js6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static js6 d(int i) {
        js6 js6Var;
        js6[] js6VarArr = l;
        js6 js6Var2 = js6VarArr[i];
        if (js6Var2 == null) {
            synchronized (js6.class) {
                js6Var = js6VarArr[i];
                if (js6Var == null) {
                    js6Var = new js6(i);
                    js6VarArr[i] = js6Var;
                }
            }
            return js6Var;
        }
        return js6Var2;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new oe5(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (countDownLatch.await(60L, TimeUnit.SECONDS)) {
                if (atomicReference2.get() == null) {
                    return (TLObject) atomicReference.get();
                }
                ej6.n(((TLRPC.TL_error) atomicReference2.get()).text);
                return null;
            }
            throw new IOException("TIMEOUT");
        } catch (InterruptedException unused) {
            ej6.n("interrupted");
            return null;
        }
    }

    public final void b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.version = i;
        TLObject a = a(tLMethod);
        if (a instanceof kdc) {
            synchronized (this) {
                if (this.c != i) {
                    return;
                }
                kdc kdcVar = (kdc) a;
                this.d = kdcVar;
                TLRPC.Document[] documentArr = {kdcVar.index, kdcVar.style, kdcVar.glyphs};
                for (int i2 = 0; i2 < 3; i2++) {
                    TLRPC.Document document = documentArr[i2];
                    ds6 ds6Var = (ds6) this.f.get(Long.valueOf(document.id));
                    if (ds6Var != null) {
                        ds6Var.k(document);
                    }
                }
                k();
                return;
            }
        }
        ej6.n("BAD_MAP_INDEX");
    }

    public final synchronized ds6 c(TLRPC.Document document, cs6 cs6Var) {
        ds6 ds6Var;
        ds6Var = (ds6) this.f.get(Long.valueOf(document.id));
        if (ds6Var == null) {
            ds6Var = new ds6(this.a, this.b, document, cs6Var);
            this.f.put(Long.valueOf(document.id), ds6Var);
        } else {
            ds6Var.k(document);
        }
        return ds6Var;
    }

    public final ds6 e(long j) {
        TLRPC.Document document;
        synchronized (this) {
            document = (TLRPC.Document) this.e.get(Long.valueOf(j));
        }
        if (document == null) {
            document = i(j);
        }
        return c(document, new k12(this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        TLObject tLObject;
        HashMap hashMap = this.e;
        File file = new File(this.b, mob.k(new StringBuilder("release_"), this.c, ".dat"));
        if (file.exists()) {
            try {
                serializedData = new SerializedData(file);
                try {
                    if (serializedData.readInt32(true) == 1296126001) {
                        int readInt32 = serializedData.readInt32(true);
                        if (1567563288 != readInt32) {
                            int i = kdc.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        this.d = (kdc) TLObject.TLdeserialize("mapIndex", tLObject, (InputSerializedData) serializedData, readInt32, true);
                        int readInt322 = serializedData.readInt32(true);
                        for (int i2 = 0; i2 < readInt322; i2++) {
                            long readInt64 = serializedData.readInt64(true);
                            TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                            if (TLdeserialize != null) {
                                hashMap.put(Long.valueOf(readInt64), TLdeserialize);
                            }
                        }
                    }
                    serializedData.cleanup();
                } catch (Throwable th) {
                    th = th;
                    try {
                        ug4.g(th, true);
                        this.d = null;
                        hashMap.clear();
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                serializedData = null;
            }
        }
    }

    public final int h() {
        int f = mk7.w1(this.a).r4.A.f();
        if (f != 0) {
            synchronized (this) {
                if (this.c != f) {
                    this.c = f;
                    this.d = null;
                    this.e.clear();
                    for (ds6 ds6Var : this.f.values()) {
                        ds6Var.b();
                    }
                    this.f.clear();
                    g();
                }
                if (this.d != null) {
                    return this.c;
                }
                b();
                return this.c;
            }
        }
        ej6.n("MAP_UNAVAILABLE");
        return 0;
    }

    public final TLRPC.Document i(long j) {
        TLRPC.Document document;
        synchronized (this) {
            TLRPC.Document document2 = (TLRPC.Document) this.e.get(Long.valueOf(j));
            if (document2 != null) {
                return document2;
            }
            CountDownLatch countDownLatch = (CountDownLatch) this.h.get(Long.valueOf(j));
            if (countDownLatch == null) {
                countDownLatch = new CountDownLatch(1);
                this.h.put(Long.valueOf(j), countDownLatch);
                this.g.add(Long.valueOf(j));
                if (!this.j) {
                    this.j = true;
                    wr6.b().postRunnable(new is6(this, (byte) 0), 15L);
                }
            }
            try {
                countDownLatch.await(90L, TimeUnit.SECONDS);
                synchronized (this) {
                    document = (TLRPC.Document) this.e.get(Long.valueOf(j));
                    if (document == null) {
                        String str = (String) this.i.remove(Long.valueOf(j));
                        if (str == null) {
                            str = "MAP_PACK_TIMEOUT";
                        }
                        throw new IOException(str);
                    }
                }
                return document;
            } catch (InterruptedException unused) {
                ej6.n("interrupted");
                return null;
            }
        }
    }

    public final synchronized kdc j() {
        kdc kdcVar;
        kdcVar = this.d;
        if (kdcVar == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return kdcVar;
    }

    public final void k() {
        if (this.d == null) {
            return;
        }
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(1296126001);
        this.d.serializeToStream(serializedData);
        HashMap hashMap = this.e;
        serializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            serializedData.writeInt64(((Long) entry.getKey()).longValue());
            ((TLRPC.Document) entry.getValue()).serializeToStream(serializedData);
        }
        byte[] byteArray = serializedData.toByteArray();
        serializedData.cleanup();
        wr6.a().postRunnable(new dn6(new File(this.b, mob.k(new StringBuilder("release_"), this.c, ".dat")), byteArray, (byte) 14));
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js6.l():void");
    }
}
