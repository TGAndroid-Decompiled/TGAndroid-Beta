package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class fs3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public mi2 f;
    public ycb h;
    public es3 n;
    public bbb r;
    public cs3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        ycb ycbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || n21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = pm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 113);
            }
        } else if (!this.c && this.r != null) {
            if (this.w != null) {
                if (i >= 30) {
                    getContext().getContentResolver().delete(this.w, null);
                    this.w = null;
                } else if (i < 29) {
                    try {
                        new File(this.w.toString()).delete();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            es3 es3Var = this.n;
            if (es3Var != null) {
                es3Var.a();
                this.n = null;
            }
            cs3 cs3Var = this.s;
            if (cs3Var != null) {
                cs3Var.a(true);
                this.s = null;
            }
            if (ycbVar != null) {
                this.e = true;
                ycbVar.a(new zr3(this, (byte) 0));
            }
            d();
            if (ycbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        bbb bbbVar;
        if (this.e && (bbbVar = this.r) != null) {
            this.e = false;
            if (bbbVar.D()) {
                this.d = true;
                es3 es3Var = new es3(getContext());
                this.n = es3Var;
                es3Var.setOnCancelListener(new zr3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = pm.t0(false);
                this.s = new cs3(this.a, this.r, t0, new as3(this, t0, (byte) 0), new bs3(this, (byte) 0), new zr3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = pm.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, rf6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new as3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        es3 es3Var = this.n;
        if (es3Var != null) {
            es3Var.a();
            this.n = null;
        }
        es3 es3Var2 = new es3(getContext());
        this.n = es3Var2;
        es3Var2.b(2131624012, 3500, str);
        this.b.addView(this.n);
    }

    public final void d() {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        boolean z4 = this.x;
        boolean z5 = this.c;
        boolean z6 = false;
        if (z5 && !this.d) {
            z = true;
        } else {
            z = false;
        }
        if (z4 != z) {
            if (z5 && !this.d) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.x = z3;
            if (z3) {
                pm.R3(this, this.f);
            } else {
                pm.Q3(this, 2131231751);
            }
        }
        boolean z7 = this.y;
        if (this.c && this.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z7 != z2) {
            clearAnimation();
            ViewPropertyAnimator animate = animate();
            if (this.c && this.d) {
                z6 = true;
            }
            this.y = z6;
            if (z6) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            animate.alpha(f).start();
        }
    }

    public void setEntry(bbb bbbVar) {
        this.w = null;
        this.r = bbbVar;
        cs3 cs3Var = this.s;
        if (cs3Var != null) {
            cs3Var.a(true);
            this.s = null;
        }
        es3 es3Var = this.n;
        if (es3Var != null) {
            es3Var.a();
            this.n = null;
        }
        if (bbbVar == null) {
            this.c = false;
            d();
        }
    }
}
