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
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_map;
import org.telegram.tlgen.TLMethod_messages_getMapIndex;
public final class hy6 {
    public static final hy6[] l = new hy6[4];
    public final int a;
    public final File b;
    public int c;
    public TL_map.mapIndex d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public hy6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static hy6 d(int i) {
        hy6 hy6Var;
        hy6[] hy6VarArr = l;
        hy6 hy6Var2 = hy6VarArr[i];
        if (hy6Var2 == null) {
            synchronized (hy6.class) {
                hy6Var = hy6VarArr[i];
                if (hy6Var == null) {
                    hy6Var = new hy6(i);
                    hy6VarArr[i] = hy6Var;
                }
            }
            return hy6Var;
        }
        return hy6Var2;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zi5(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (countDownLatch.await(60L, TimeUnit.SECONDS)) {
                if (atomicReference2.get() == null) {
                    return (TLObject) atomicReference.get();
                }
                wo6.o(((TLRPC.TL_error) atomicReference2.get()).text);
                return null;
            }
            throw new IOException("TIMEOUT");
        } catch (InterruptedException unused) {
            wo6.o("interrupted");
            return null;
        }
    }

    public final void b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        TLMethod_messages_getMapIndex tLMethod_messages_getMapIndex = new TLMethod_messages_getMapIndex();
        tLMethod_messages_getMapIndex.version = i;
        TLObject a = a(tLMethod_messages_getMapIndex);
        if (a instanceof TL_map.mapIndex) {
            synchronized (this) {
                if (this.c != i) {
                    return;
                }
                TL_map.mapIndex mapindex = (TL_map.mapIndex) a;
                this.d = mapindex;
                TLRPC.Document[] documentArr = {mapindex.index, mapindex.style, mapindex.glyphs};
                for (int i2 = 0; i2 < 3; i2++) {
                    TLRPC.Document document = documentArr[i2];
                    by6 by6Var = (by6) this.f.get(Long.valueOf(document.id));
                    if (by6Var != null) {
                        by6Var.k(document);
                    }
                }
                k();
                return;
            }
        }
        wo6.o("BAD_MAP_INDEX");
    }

    public final synchronized by6 c(TLRPC.Document document, ay6 ay6Var) {
        by6 by6Var;
        by6Var = (by6) this.f.get(Long.valueOf(document.id));
        if (by6Var == null) {
            by6Var = new by6(this.a, this.b, document, ay6Var);
            this.f.put(Long.valueOf(document.id), by6Var);
        } else {
            by6Var.k(document);
        }
        return by6Var;
    }

    public final by6 e(long j) {
        TLRPC.Document document;
        synchronized (this) {
            document = (TLRPC.Document) this.e.get(Long.valueOf(j));
        }
        if (document == null) {
            document = i(j);
        }
        return c(document, new l32(this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        HashMap hashMap = this.e;
        File file = new File(this.b, xyb.i(new StringBuilder("release_"), this.c, ".dat"));
        if (file.exists()) {
            try {
                serializedData = new SerializedData(file);
                try {
                    if (serializedData.readInt32(true) == 1296126001) {
                        this.d = TL_map.mapIndex.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        int readInt32 = serializedData.readInt32(true);
                        for (int i = 0; i < readInt32; i++) {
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
                        tk4.g(th, true);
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
        int f = pq7.v1(this.a).r4.z.f();
        if (f != 0) {
            synchronized (this) {
                if (this.c != f) {
                    this.c = f;
                    this.d = null;
                    this.e.clear();
                    for (by6 by6Var : this.f.values()) {
                        by6Var.b();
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
        wo6.o("MAP_UNAVAILABLE");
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
                    ux6.b().postRunnable(new gy6(this, (byte) 0), 15L);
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
                wo6.o("interrupted");
                return null;
            }
        }
    }

    public final synchronized TL_map.mapIndex j() {
        TL_map.mapIndex mapindex;
        mapindex = this.d;
        if (mapindex == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return mapindex;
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
        ux6.a().postRunnable(new kt6(new File(this.b, xyb.i(new StringBuilder("release_"), this.c, ".dat")), byteArray, (byte) 12));
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy6.l():void");
    }
}
