package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class cx3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public tm2 f;
    public dub h;
    public bx3 n;
    public bsb r;
    public zw3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        dub dubVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g41.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = cn.X(getContext());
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
                        tk4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            bx3 bx3Var = this.n;
            if (bx3Var != null) {
                bx3Var.a();
                this.n = null;
            }
            zw3 zw3Var = this.s;
            if (zw3Var != null) {
                zw3Var.a(true);
                this.s = null;
            }
            if (dubVar != null) {
                this.e = true;
                dubVar.a(new ww3(this, (byte) 0));
            }
            d();
            if (dubVar == null) {
                b();
            }
        }
    }

    public final void b() {
        bsb bsbVar;
        if (this.e && (bsbVar = this.r) != null) {
            this.e = false;
            if (bsbVar.D()) {
                this.d = true;
                bx3 bx3Var = new bx3(getContext());
                this.n = bx3Var;
                bx3Var.setOnCancelListener(new ww3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = cn.t0(false);
                this.s = new zw3(this.a, this.r, t0, new xw3(this, t0, (byte) 0), new yw3(this, (byte) 0), new ww3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = cn.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, xo6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new xw3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        bx3 bx3Var = this.n;
        if (bx3Var != null) {
            bx3Var.a();
            this.n = null;
        }
        bx3 bx3Var2 = new bx3(getContext());
        this.n = bx3Var2;
        bx3Var2.b(2131624012, 3500, str);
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
                cn.Q3(this, this.f);
            } else {
                cn.P3(this, 2131231751);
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

    public void setEntry(bsb bsbVar) {
        this.w = null;
        this.r = bsbVar;
        zw3 zw3Var = this.s;
        if (zw3Var != null) {
            zw3Var.a(true);
            this.s = null;
        }
        bx3 bx3Var = this.n;
        if (bx3Var != null) {
            bx3Var.a();
            this.n = null;
        }
        if (bsbVar == null) {
            this.c = false;
            d();
        }
    }
}
