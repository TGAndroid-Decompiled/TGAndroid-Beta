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
public final class q57 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new r57();
    public Object g = new u57();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public q57() {
        zv4 zv4Var = x06.b;
        this.i = zp9.e;
        this.l = new w57();
        this.m = z57.d;
        this.a = -9223372036854775807L;
    }

    public static void b(q57 q57Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) q57Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) q57Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) q57Var.d).get(i)).intValue(), i);
        }
    }

    public final d67 a() {
        boolean z;
        y57 y57Var;
        u57 u57Var = (u57) this.g;
        if (u57Var.b != null && u57Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        Uri uri = (Uri) this.e;
        v57 v57Var = null;
        if (uri != null) {
            String str = (String) this.c;
            u57 u57Var2 = (u57) this.g;
            if (u57Var2.a != null) {
                v57Var = new v57(u57Var2);
            }
            y57Var = new y57(uri, str, v57Var, (p57) this.j, (List) this.h, (String) this.d, (x06) this.i, this.a);
        } else {
            y57Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        r57 r57Var = (r57) this.f;
        r57Var.getClass();
        ?? s57Var = new s57(r57Var);
        w57 w57Var = (w57) this.l;
        w57Var.getClass();
        x57 x57Var = new x57(w57Var);
        l67 l67Var = (l67) this.k;
        if (l67Var == null) {
            l67Var = l67.M;
        }
        return new d67(str3, s57Var, y57Var, x57Var, l67Var, (z57) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((g2g) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((rp9) this.i).removeCallbacks((x34) this.j);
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
        rjf.e("Must be called from the main thread.");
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
            lq9 lq9Var = (lq9) this.c;
            lq9Var.getClass();
            rjf.e("Must be called from the main thread.");
            if (!lq9Var.w()) {
                basePendingResult2 = lq9.t();
            } else {
                mxd mxdVar = new mxd(lq9Var);
                lq9.x(mxdVar);
                basePendingResult2 = mxdVar;
            }
            this.l = basePendingResult2;
            basePendingResult2.i(new pwf(this, (byte) 0));
        }
    }

    public final long e() {
        int i;
        ed7 e = ((lq9) this.c).e();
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
