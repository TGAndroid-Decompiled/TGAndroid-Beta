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
public final class t47 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new u47();
    public Object g = new x47();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public t47() {
        xu4 xu4Var = uz5.b;
        this.i = hp9.e;
        this.l = new z47();
        this.m = c57.d;
        this.a = -9223372036854775807L;
    }

    public static void b(t47 t47Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) t47Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) t47Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) t47Var.d).get(i)).intValue(), i);
        }
    }

    public final g57 a() {
        boolean z;
        b57 b57Var;
        x47 x47Var = (x47) this.g;
        if (x47Var.b != null && x47Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        nif.q(z);
        Uri uri = (Uri) this.e;
        y47 y47Var = null;
        if (uri != null) {
            String str = (String) this.c;
            x47 x47Var2 = (x47) this.g;
            if (x47Var2.a != null) {
                y47Var = new y47(x47Var2);
            }
            b57Var = new b57(uri, str, y47Var, (s47) this.j, (List) this.h, (String) this.d, (uz5) this.i, this.a);
        } else {
            b57Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        u47 u47Var = (u47) this.f;
        u47Var.getClass();
        ?? v47Var = new v47(u47Var);
        z47 z47Var = (z47) this.l;
        z47Var.getClass();
        a57 a57Var = new a57(z47Var);
        o57 o57Var = (o57) this.k;
        if (o57Var == null) {
            o57Var = o57.M;
        }
        return new g57(str3, v47Var, b57Var, a57Var, o57Var, (c57) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((d1g) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((yo9) this.i).removeCallbacks((r24) this.j);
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
        mif.e("Must be called from the main thread.");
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
            tp9 tp9Var = (tp9) this.c;
            tp9Var.getClass();
            mif.e("Must be called from the main thread.");
            if (!tp9Var.w()) {
                basePendingResult2 = tp9.t();
            } else {
                hwd hwdVar = new hwd(tp9Var);
                tp9.x(hwdVar);
                basePendingResult2 = hwdVar;
            }
            this.l = basePendingResult2;
            basePendingResult2.i(new lvf(this, (byte) 0));
        }
    }

    public final long e() {
        int i;
        gc7 e = ((tp9) this.c).e();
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
