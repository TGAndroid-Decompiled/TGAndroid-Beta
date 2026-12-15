package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class et3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public nk2 f;
    public ekb h;
    public dt3 n;
    public dib r;
    public bt3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        ekb ekbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || o21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = bm.X(getContext());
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
                        bg4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            dt3 dt3Var = this.n;
            if (dt3Var != null) {
                dt3Var.a();
                this.n = null;
            }
            bt3 bt3Var = this.s;
            if (bt3Var != null) {
                bt3Var.a(true);
                this.s = null;
            }
            if (ekbVar != null) {
                this.e = true;
                ekbVar.a(new ys3(this, (byte) 0));
            }
            d();
            if (ekbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        dib dibVar;
        if (this.e && (dibVar = this.r) != null) {
            this.e = false;
            if (dibVar.D()) {
                this.d = true;
                dt3 dt3Var = new dt3(getContext());
                this.n = dt3Var;
                dt3Var.setOnCancelListener(new ys3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = bm.t0(false);
                this.s = new bt3(this.a, this.r, t0, new zs3(this, t0, (byte) 0), new at3(this, (byte) 0), new ys3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = bm.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, hi6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new zs3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        dt3 dt3Var = this.n;
        if (dt3Var != null) {
            dt3Var.a();
            this.n = null;
        }
        dt3 dt3Var2 = new dt3(getContext());
        this.n = dt3Var2;
        dt3Var2.b(2131624012, 3500, str);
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
                bm.P3(this, this.f);
            } else {
                bm.O3(this, 2131231746);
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

    public void setEntry(dib dibVar) {
        this.w = null;
        this.r = dibVar;
        bt3 bt3Var = this.s;
        if (bt3Var != null) {
            bt3Var.a(true);
            this.s = null;
        }
        dt3 dt3Var = this.n;
        if (dt3Var != null) {
            dt3Var.a();
            this.n = null;
        }
        if (dibVar == null) {
            this.c = false;
            d();
        }
    }
}
