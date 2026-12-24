package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mm {
    public HashMap a;
    public HashMap b;
    public HashSet c;
    public c1 d;
    public final int e;

    public mm(int i) {
        this.e = i;
    }

    public static boolean a() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            boolean z = l21.a;
            zf4.e("EmojiDocumentFetcher", new IllegalStateException("Wrong thread"));
            return false;
        }
        return true;
    }

    public final void b(long j, nm nmVar) {
        TLRPC.Document document;
        if (j != 0) {
            synchronized (this) {
                HashMap hashMap = this.a;
                if (hashMap != null && (document = (TLRPC.Document) hashMap.get(Long.valueOf(j))) != null) {
                    if (nmVar != null) {
                        nmVar.a(document);
                    }
                } else if (a()) {
                    HashMap hashMap2 = this.b;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        this.b = hashMap2;
                    }
                    ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(j));
                    if (arrayList != null) {
                        arrayList.add(nmVar);
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(nmVar);
                    this.b.put(Long.valueOf(j), arrayList2);
                    HashSet hashSet = this.c;
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        this.c = hashSet;
                    }
                    hashSet.add(Long.valueOf(j));
                    if (this.d != null) {
                        return;
                    }
                    c1 c1Var = new c1(this, (byte) 16);
                    this.d = c1Var;
                    bm.g3(c1Var);
                }
            }
        }
    }

    public final TLRPC.InputStickerSet c(long j) {
        synchronized (this) {
            HashMap hashMap = this.a;
            if (hashMap == null) {
                return null;
            }
            TLRPC.Document document = (TLRPC.Document) hashMap.get(Long.valueOf(j));
            if (document == null) {
                return null;
            }
            return fc7.m1(document);
        }
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2;
        if (a()) {
            qm.v();
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) instanceof TLRPC.Document) {
                    TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
                    e(document);
                    HashMap hashMap = this.b;
                    if (hashMap != null && (arrayList2 = (ArrayList) hashMap.remove(Long.valueOf(document.id))) != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            nm nmVar = (nm) arrayList2.get(i2);
                            if (nmVar != null) {
                                nmVar.a(document);
                            }
                        }
                        arrayList2.clear();
                    }
                }
            }
        }
    }

    public final void e(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        synchronized (this) {
            HashMap hashMap = this.a;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.a = hashMap;
            }
            hashMap.put(Long.valueOf(document.id), document);
        }
    }

    public final void f(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        synchronized (this) {
            if (this.a == null) {
                this.a = new HashMap();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.Document document = (TLRPC.Document) obj;
                this.a.put(Long.valueOf(document.id), document);
            }
        }
    }
}
