package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class f40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public f40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = w00.f;
                return;
            default:
                this.d = h40.a;
                this.a = true;
                this.g = k40.H;
                this.b = context;
                return;
        }
    }

    public static void n(c64 c64Var) {
        ?? obj = new Object();
        obj.b = new px2(obj, (byte) 0);
        obj.d = c64Var;
        int i = uic.t0;
        obj.g = new ge2(obj, (byte) 17);
        obj.f = nx2.r(i);
        obj.e = yt7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((yt7) obj.e).a((px2) obj.b, yt7.N);
            ((Handler) obj.c).postDelayed((ge2) obj.g, 1000L);
        }
    }

    public final f40 a(tfa tfaVar) {
        f40 f40Var;
        f40[] f40VarArr = (f40[]) this.e;
        tfaVar.getClass();
        b16 b16Var = (b16) this.c;
        xbd b = zbf.b(b16Var, tfaVar);
        char c = b.a;
        r41 r41Var = (r41) this.b;
        r41Var.m(c);
        r41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = tfaVar.a();
            }
            r41Var.k();
            r41Var.n(str);
            r41Var.m(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((xbd) this.d) == b) {
            return this;
        }
        if (f40VarArr != null && (f40Var = f40VarArr[b.ordinal()]) != null) {
            return f40Var;
        }
        return new f40(r41Var, b16Var, b, f40VarArr);
    }

    public final nc3 b() {
        boolean z;
        w00 w00Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        u4f.p(!this.a);
        this.a = true;
        if (((f27) this.d) == null) {
            this.d = new f27(new s30[0]);
        }
        p50 p50Var = (p50) this.f;
        jc3 jc3Var = (jc3) this.g;
        if (p50Var == null) {
            if (jc3Var == null) {
                this.g = new jc3(context);
            }
            if (((ol7) this.e) == null) {
                this.e = ol7.b;
            }
            z6d z6dVar = new z6d(context);
            if (context != null) {
                w00Var = null;
            } else {
                w00Var = (w00) this.c;
            }
            Context context2 = (Context) z6dVar.b;
            if (context2 == null) {
                z6dVar.e = w00Var;
            }
            jc3 jc3Var2 = (jc3) this.g;
            z6dVar.c = jc3Var2;
            z6dVar.d = (ol7) this.e;
            if (jc3Var2 == null) {
                z6dVar.c = new jc3(context2);
            }
            this.f = new p50(z6dVar);
        } else {
            if (jc3Var == null) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
            if (((ol7) this.e) != null) {
                z2 = false;
            }
            u4f.p(z2);
        }
        return new nc3(this);
    }

    public final void c(tfa tfaVar, int i) {
        r41 r41Var = (r41) this.b;
        tfaVar.getClass();
        int ordinal = ((xbd) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!r41Var.b) {
                        r41Var.m(',');
                    }
                    r41Var.k();
                    rnd.a((b16) this.c, tfaVar);
                    k(tfaVar.g(i));
                    r41Var.m(':');
                    r41Var.o();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    r41Var.m(',');
                    r41Var.o();
                    this.a = false;
                    return;
                }
                return;
            } else if (!r41Var.b) {
                if (i % 2 == 0) {
                    r41Var.m(',');
                    r41Var.k();
                } else {
                    r41Var.m(':');
                    r41Var.o();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                r41Var.k();
                return;
            }
        }
        if (!r41Var.b) {
            r41Var.m(',');
        }
        r41Var.k();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((dl1) ((r41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((dl1) ((r41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(tfa tfaVar, int i, long j) {
        tfaVar.getClass();
        c(tfaVar, i);
        e(j);
    }

    public final void g() {
        ((dl1) ((r41) this.b).c).c("null");
    }

    public final void h(tfa tfaVar, int i, s16 s16Var, Object obj) {
        tfaVar.getClass();
        s16Var.getClass();
        tfaVar.getClass();
        s16Var.getClass();
        c(tfaVar, i);
        if (s16Var.d().c()) {
            j(s16Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(s16Var, obj);
        }
    }

    public final void i(tfa tfaVar, int i, s16 s16Var, Object obj) {
        tfaVar.getClass();
        s16Var.getClass();
        c(tfaVar, i);
        j(s16Var, obj);
    }

    public final void j(defpackage.s16 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f40.j(s16, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((r41) this.b).n(str);
    }

    public final void l(tfa tfaVar) {
        tfaVar.getClass();
        r41 r41Var = (r41) this.b;
        r41Var.b = false;
        r41Var.m(((xbd) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((nx2) this.f).h || z) {
                yt7 yt7Var = (yt7) this.e;
                if (yt7Var != null) {
                    yt7Var.n((px2) this.b, yt7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((ge2) this.g);
                }
                this.a = true;
                c64 c64Var = (c64) this.d;
                Intent intent = (Intent) c64Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) c64Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(tfa tfaVar) {
        return false;
    }

    public f40(r41 r41Var, b16 b16Var, xbd xbdVar, f40[] f40VarArr) {
        this.b = r41Var;
        this.c = b16Var;
        this.d = xbdVar;
        this.e = f40VarArr;
        int ordinal = xbdVar.ordinal();
        if (f40VarArr != null) {
            f40 f40Var = f40VarArr[ordinal];
            if (f40Var == null && f40Var == this) {
                return;
            }
            f40VarArr[ordinal] = this;
        }
    }
}
