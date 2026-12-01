package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class nr8 implements AutoCloseable {
    public long e;
    public boolean f;
    public gl2 h;
    public Throwable n;
    public volatile Set r;
    public final Object a = new Object();
    public final LinkedHashMap c = new LinkedHashMap(16, 0.75f, true);
    public final HashMap d = new HashMap();
    public final ExecutorService b = Executors.newSingleThreadExecutor(new h30((byte) 4));

    public nr8(x22 x22Var, x22 x22Var2) {
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        char c = 65535;
        switch (lowerCase.hashCode()) {
            case 3104:
                if (lowerCase.equals("c#")) {
                    c = 0;
                    break;
                }
                break;
            case 3261:
                if (lowerCase.equals("fc")) {
                    c = 1;
                    break;
                }
                break;
            case 96515:
                if (lowerCase.equals("c++")) {
                    c = 2;
                    break;
                }
                break;
            case 101379:
                if (lowerCase.equals("fif")) {
                    c = 3;
                    break;
                }
                break;
            case 3561037:
                if (lowerCase.equals("tl-b")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "csharp";
            case 1:
                return "func";
            case 2:
                return "cpp";
            case 3:
                return "fift";
            case 4:
                return "tlb";
            default:
                return lowerCase;
        }
    }

    public final boolean a() {
        synchronized (this.a) {
            if (this.f) {
                return false;
            }
            if (this.h != null) {
                return true;
            }
            if (this.n == null) {
                try {
                    try {
                        gl2 a = x22.a();
                        try {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Collections.addAll(linkedHashSet, a.a.a());
                            if (linkedHashSet.contains("func")) {
                                linkedHashSet.add("fc");
                            }
                            if (linkedHashSet.contains("fift")) {
                                linkedHashSet.add("fif");
                            }
                            if (linkedHashSet.contains("tlb")) {
                                linkedHashSet.add("tl-b");
                            }
                            this.r = DesugarCollections.unmodifiableSet(linkedHashSet);
                            this.h = a;
                            return true;
                        } catch (Error | RuntimeException e) {
                            a.close();
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        this.n = e;
                        try {
                            ae4.g(e, true);
                        } catch (LinkageError | RuntimeException unused) {
                        }
                        return false;
                    }
                } catch (LinkageError e3) {
                    e = e3;
                    this.n = e;
                    ae4.g(e, true);
                    return false;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    this.n = e;
                    ae4.g(e, true);
                    return false;
                }
            }
            return false;
        }
    }

    public final void c(lr8 lr8Var, ap4 ap4Var) {
        jr8 jr8Var = new jr8(lr8Var, ap4Var);
        long j = jr8Var.b;
        if (j <= 8388608) {
            LinkedHashMap linkedHashMap = this.c;
            linkedHashMap.put(lr8Var, jr8Var);
            this.e += j;
            while (true) {
                if (linkedHashMap.size() <= 256 && this.e <= 8388608) {
                    return;
                }
                Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                this.e -= ((jr8) entry.getValue()).b;
                linkedHashMap.remove(entry.getKey());
            }
        }
    }

    @Override
    public final void close() {
        synchronized (this.a) {
            if (this.f) {
                return;
            }
            this.f = true;
            Iterator it = this.d.values().iterator();
            while (true) {
                int i = 0;
                if (it.hasNext()) {
                    ArrayList arrayList = (ArrayList) it.next();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((mr8) obj).a = null;
                    }
                } else {
                    this.d.clear();
                    this.c.clear();
                    this.e = 0L;
                    this.b.execute(new ir8(this, (byte) 0));
                    this.b.shutdown();
                    return;
                }
            }
        }
    }

    public final mr8 d(String str, String str2, kr8 kr8Var) {
        if (str != null) {
            lr8 lr8Var = new lr8(str, b(str2));
            ?? obj = new Object();
            obj.a = kr8Var;
            synchronized (this.a) {
                if (!this.f) {
                    ArrayList arrayList = (ArrayList) this.d.get(lr8Var);
                    if (arrayList != null) {
                        arrayList.add(obj);
                        return obj;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(obj);
                    this.d.put(lr8Var, arrayList2);
                    this.b.execute(new l68(this, lr8Var, (byte) 27));
                    return obj;
                }
                throw new IllegalStateException("Service is closed");
            }
        }
        throw null;
    }
}
