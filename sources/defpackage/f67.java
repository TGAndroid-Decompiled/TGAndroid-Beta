package defpackage;

import android.net.Uri;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
public final class f67 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new g67();
    public Object g = new j67();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public f67() {
        bw4 bw4Var = b16.b;
        this.i = zq9.e;
        this.l = new l67();
        this.m = o67.d;
        this.a = -9223372036854775807L;
    }

    public static void b(f67 f67Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) f67Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) f67Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) f67Var.d).get(i)).intValue(), i);
        }
    }

    public final s67 a() {
        boolean z;
        n67 n67Var;
        j67 j67Var = (j67) this.g;
        if (j67Var.b != null && j67Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        Uri uri = (Uri) this.e;
        k67 k67Var = null;
        if (uri != null) {
            String str = (String) this.c;
            j67 j67Var2 = (j67) this.g;
            if (j67Var2.a != null) {
                k67Var = new k67(j67Var2);
            }
            n67Var = new n67(uri, str, k67Var, (e67) this.j, (List) this.h, (String) this.d, (b16) this.i, this.a);
        } else {
            n67Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        g67 g67Var = (g67) this.f;
        g67Var.getClass();
        ?? h67Var = new h67(g67Var);
        l67 l67Var = (l67) this.l;
        l67Var.getClass();
        m67 m67Var = new m67(l67Var);
        a77 a77Var = (a77) this.k;
        if (a77Var == null) {
            a77Var = a77.M;
        }
        return new s67(str3, h67Var, n67Var, m67Var, a77Var, (o67) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((p3g) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((rq9) this.i).removeCallbacks((z34) this.j);
        ((ArrayDeque) this.h).clear();
        BasePendingResult basePendingResult = (BasePendingResult) this.l;
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult2 = (BasePendingResult) this.k;
        if (basePendingResult2 != null) {
            basePendingResult2.c();
            this.k = null;
        }
        g();
        f();
    }

    public final void d() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        zkf.e("Must be called from the main thread.");
        if (this.a != 0 && (basePendingResult = (BasePendingResult) this.l) == null) {
            if (basePendingResult != null) {
                basePendingResult.c();
                this.l = null;
            }
            BasePendingResult basePendingResult3 = (BasePendingResult) this.k;
            if (basePendingResult3 != null) {
                basePendingResult3.c();
                this.k = null;
            }
            lr9 lr9Var = (lr9) this.c;
            lr9Var.getClass();
            zkf.e("Must be called from the main thread.");
            if (!lr9Var.w()) {
                basePendingResult2 = lr9.t();
            } else {
                vyd vydVar = new vyd(lr9Var);
                lr9.x(vydVar);
                basePendingResult2 = vydVar;
            }
            this.l = basePendingResult2;
            basePendingResult2.i(new yxf(this, (byte) 0));
        }
    }

    public final long e() {
        int i;
        td7 e = ((lr9) this.c).e();
        if (e != null) {
            MediaInfo mediaInfo = e.a;
            if (mediaInfo == null) {
                i = -1;
            } else {
                i = mediaInfo.b;
            }
            int i2 = e.e;
            int i3 = e.f;
            int i4 = e.x;
            if (i2 == 1) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            return 0L;
                        }
                    } else if (i != 2) {
                        return 0L;
                    }
                }
                if (i4 == 0) {
                    return 0L;
                }
            }
            return e.b;
        }
        return 0L;
    }

    public final void f() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }

    public final void g() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }

    public final void h() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }

    public final void i() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }
}
