package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class nr3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public fj2 f;
    public efb h;
    public mr3 n;
    public cdb r;
    public kr3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        efb efbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || r11.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = gl.X(getContext());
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
                        ae4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            mr3 mr3Var = this.n;
            if (mr3Var != null) {
                mr3Var.a();
                this.n = null;
            }
            kr3 kr3Var = this.s;
            if (kr3Var != null) {
                kr3Var.a(true);
                this.s = null;
            }
            if (efbVar != null) {
                this.e = true;
                efbVar.a(new hr3(this, (byte) 0));
            }
            d();
            if (efbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        cdb cdbVar;
        if (this.e && (cdbVar = this.r) != null) {
            this.e = false;
            if (cdbVar.D()) {
                this.d = true;
                mr3 mr3Var = new mr3(getContext());
                this.n = mr3Var;
                mr3Var.setOnCancelListener(new hr3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = gl.t0(false);
                this.s = new kr3(this.a, this.r, t0, new ir3(this, t0, (byte) 0), new jr3(this, (byte) 0), new hr3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = gl.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, ve6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.c(new ir3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        mr3 mr3Var = this.n;
        if (mr3Var != null) {
            mr3Var.a();
            this.n = null;
        }
        mr3 mr3Var2 = new mr3(getContext());
        this.n = mr3Var2;
        mr3Var2.b(2131624012, 3500, str);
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
                gl.N3(this, this.f);
            } else {
                gl.M3(this, 2131231745);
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

    public void setEntry(cdb cdbVar) {
        this.w = null;
        this.r = cdbVar;
        kr3 kr3Var = this.s;
        if (kr3Var != null) {
            kr3Var.a(true);
            this.s = null;
        }
        mr3 mr3Var = this.n;
        if (mr3Var != null) {
            mr3Var.a();
            this.n = null;
        }
        if (cdbVar == null) {
            this.c = false;
            d();
        }
    }
}
