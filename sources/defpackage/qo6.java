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
public final class qo6 {
    public static final qo6[] l = new qo6[4];
    public final int a;
    public final File b;
    public int c;
    public p9c d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public qo6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static qo6 d(int i) {
        qo6 qo6Var;
        qo6[] qo6VarArr = l;
        qo6 qo6Var2 = qo6VarArr[i];
        if (qo6Var2 == null) {
            synchronized (qo6.class) {
                qo6Var = qo6VarArr[i];
                if (qo6Var == null) {
                    qo6Var = new qo6(i);
                    qo6VarArr[i] = qo6Var;
                }
            }
            return qo6Var;
        }
        return qo6Var2;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ub5(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (countDownLatch.await(60L, TimeUnit.SECONDS)) {
                if (atomicReference2.get() == null) {
                    return (TLObject) atomicReference.get();
                }
                qf6.o(((jxb) atomicReference2.get()).text);
                return null;
            }
            throw new IOException("TIMEOUT");
        } catch (InterruptedException unused) {
            qf6.o("interrupted");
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
        if (a instanceof p9c) {
            synchronized (this) {
                if (this.c != i) {
                    return;
                }
                p9c p9cVar = (p9c) a;
                this.d = p9cVar;
                TLRPC.Document[] documentArr = {p9cVar.index, p9cVar.style, p9cVar.glyphs};
                for (int i2 = 0; i2 < 3; i2++) {
                    TLRPC.Document document = documentArr[i2];
                    ko6 ko6Var = (ko6) this.f.get(Long.valueOf(document.id));
                    if (ko6Var != null) {
                        ko6Var.k(document);
                    }
                }
                k();
                return;
            }
        }
        qf6.o("BAD_MAP_INDEX");
    }

    public final synchronized ko6 c(TLRPC.Document document, jo6 jo6Var) {
        ko6 ko6Var;
        ko6Var = (ko6) this.f.get(Long.valueOf(document.id));
        if (ko6Var == null) {
            ko6Var = new ko6(this.a, this.b, document, jo6Var);
            this.f.put(Long.valueOf(document.id), ko6Var);
        } else {
            ko6Var.k(document);
        }
        return ko6Var;
    }

    public final ko6 e(long j) {
        TLRPC.Document document;
        synchronized (this) {
            document = (TLRPC.Document) this.e.get(Long.valueOf(j));
        }
        if (document == null) {
            document = i(j);
        }
        return c(document, new g02(this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        TLObject tLObject;
        HashMap hashMap = this.e;
        File file = new File(this.b, loa.l(new StringBuilder("release_"), this.c, ".dat"));
        if (file.exists()) {
            try {
                serializedData = new SerializedData(file);
                try {
                    if (serializedData.readInt32(true) == 1296126001) {
                        int readInt32 = serializedData.readInt32(true);
                        if (1567563288 != readInt32) {
                            int i = p9c.a;
                            tLObject = null;
                        } else {
                            tLObject = new TLObject();
                        }
                        this.d = (p9c) TLObject.TLdeserialize("mapIndex", tLObject, (InputSerializedData) serializedData, readInt32, true);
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
                        qe4.g(th, true);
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
        int f = gg7.w1(this.a).r4.A.f();
        if (f != 0) {
            synchronized (this) {
                if (this.c != f) {
                    this.c = f;
                    this.d = null;
                    this.e.clear();
                    for (ko6 ko6Var : this.f.values()) {
                        ko6Var.b();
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
        qf6.o("MAP_UNAVAILABLE");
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
                    do6.b().postRunnable(new po6(this, (byte) 0), 15L);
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
                qf6.o("interrupted");
                return null;
            }
        }
    }

    public final synchronized p9c j() {
        p9c p9cVar;
        p9cVar = this.d;
        if (p9cVar == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return p9cVar;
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
        do6.a().postRunnable(new mj6(new File(this.b, loa.l(new StringBuilder("release_"), this.c, ".dat")), byteArray, (byte) 14));
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo6.l():void");
    }
}
