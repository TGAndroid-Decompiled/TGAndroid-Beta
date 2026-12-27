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
public final class ay6 {
    public static final ay6[] l = new ay6[4];
    public final int a;
    public final File b;
    public int c;
    public w5c d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public ay6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static ay6 d(int i) {
        ay6 ay6Var;
        ay6[] ay6VarArr = l;
        ay6 ay6Var2 = ay6VarArr[i];
        if (ay6Var2 == null) {
            synchronized (ay6.class) {
                ay6Var = ay6VarArr[i];
                if (ay6Var == null) {
                    ay6Var = new ay6(i);
                    ay6VarArr[i] = ay6Var;
                }
            }
            return ay6Var;
        }
        return ay6Var2;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new qi5(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (countDownLatch.await(60L, TimeUnit.SECONDS)) {
                if (atomicReference2.get() == null) {
                    return (TLObject) atomicReference.get();
                }
                po6.o(((TLRPC.TL_error) atomicReference2.get()).text);
                return null;
            }
            throw new IOException("TIMEOUT");
        } catch (InterruptedException unused) {
            po6.o("interrupted");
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
        if (a instanceof w5c) {
            synchronized (this) {
                if (this.c != i) {
                    return;
                }
                w5c w5cVar = (w5c) a;
                this.d = w5cVar;
                TLRPC.Document[] documentArr = {w5cVar.index, w5cVar.style, w5cVar.glyphs};
                for (int i2 = 0; i2 < 3; i2++) {
                    TLRPC.Document document = documentArr[i2];
                    ux6 ux6Var = (ux6) this.f.get(Long.valueOf(document.id));
                    if (ux6Var != null) {
                        ux6Var.k(document);
                    }
                }
                k();
                return;
            }
        }
        po6.o("BAD_MAP_INDEX");
    }

    public final synchronized ux6 c(TLRPC.Document document, tx6 tx6Var) {
        ux6 ux6Var;
        ux6Var = (ux6) this.f.get(Long.valueOf(document.id));
        if (ux6Var == null) {
            ux6Var = new ux6(this.a, this.b, document, tx6Var);
            this.f.put(Long.valueOf(document.id), ux6Var);
        } else {
            ux6Var.k(document);
        }
        return ux6Var;
    }

    public final ux6 e(long j) {
        TLRPC.Document document;
        synchronized (this) {
            document = (TLRPC.Document) this.e.get(Long.valueOf(j));
        }
        if (document == null) {
            document = i(j);
        }
        return c(document, new e32(this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        TLObject tLObject;
        HashMap hashMap = this.e;
        File file = new File(this.b, ayb.j(new StringBuilder("release_"), this.c, ".dat"));
        if (file.exists()) {
            try {
                serializedData = new SerializedData(file);
                try {
                    if (serializedData.readInt32(true) == 1296126001) {
                        int readInt32 = serializedData.readInt32(true);
                        if (1567563288 != readInt32) {
                            int i = w5c.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        this.d = (w5c) TLObject.TLdeserialize("mapIndex", tLObject, (InputSerializedData) serializedData, readInt32, true);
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
                        mk4.g(th, true);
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
        int f = kq7.w1(this.a).r4.A.f();
        if (f != 0) {
            synchronized (this) {
                if (this.c != f) {
                    this.c = f;
                    this.d = null;
                    this.e.clear();
                    for (ux6 ux6Var : this.f.values()) {
                        ux6Var.b();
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
        po6.o("MAP_UNAVAILABLE");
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
                    nx6.b().postRunnable(new zx6(this, (byte) 0), 15L);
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
                po6.o("interrupted");
                return null;
            }
        }
    }

    public final synchronized w5c j() {
        w5c w5cVar;
        w5cVar = this.d;
        if (w5cVar == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return w5cVar;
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
        nx6.a().postRunnable(new dt6(new File(this.b, ayb.j(new StringBuilder("release_"), this.c, ".dat")), byteArray, (byte) 12));
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay6.l():void");
    }
}
