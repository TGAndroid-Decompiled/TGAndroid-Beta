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
public final class az6 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new bz6();
    public Object g = new ez6();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public az6() {
        xr4 xr4Var = dv5.b;
        this.i = oh9.e;
        this.l = new gz6();
        this.m = jz6.d;
        this.a = -9223372036854775807L;
    }

    public static void b(az6 az6Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) az6Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) az6Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) az6Var.d).get(i)).intValue(), i);
        }
    }

    public final nz6 a() {
        boolean z;
        iz6 iz6Var;
        ez6 ez6Var = (ez6) this.g;
        if (ez6Var.b != null && ez6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        evh.q(z);
        Uri uri = (Uri) this.e;
        fz6 fz6Var = null;
        if (uri != null) {
            String str = (String) this.c;
            ez6 ez6Var2 = (ez6) this.g;
            if (ez6Var2.a != null) {
                fz6Var = new fz6(ez6Var2);
            }
            iz6Var = new iz6(uri, str, fz6Var, (zy6) this.j, (List) this.h, (String) this.d, (dv5) this.i, this.a);
        } else {
            iz6Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        bz6 bz6Var = (bz6) this.f;
        bz6Var.getClass();
        ?? cz6Var = new cz6(bz6Var);
        gz6 gz6Var = (gz6) this.l;
        gz6Var.getClass();
        hz6 hz6Var = new hz6(gz6Var);
        vz6 vz6Var = (vz6) this.k;
        if (vz6Var == null) {
            vz6Var = vz6.M;
        }
        return new nz6(str3, cz6Var, iz6Var, hz6Var, vz6Var, (jz6) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((ddi) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((gh9) this.i).removeCallbacks((r04) this.j);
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
        dvh.e("Must be called from the main thread.");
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
            ai9 ai9Var = (ai9) this.c;
            ai9Var.getClass();
            dvh.e("Must be called from the main thread.");
            if (!ai9Var.w()) {
                basePendingResult2 = ai9.t();
            } else {
                j8g j8gVar = new j8g(ai9Var);
                ai9.x(j8gVar);
                basePendingResult2 = j8gVar;
            }
            this.l = basePendingResult2;
            basePendingResult2.i(new m7i(this, (byte) 0));
        }
    }

    public final long e() {
        int i;
        o67 e = ((ai9) this.c).e();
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
