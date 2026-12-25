package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class ax3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public rm2 f;
    public ftb h;
    public zw3 n;
    public crb r;
    public xw3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        ftb ftbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || e41.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
                        rk4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            zw3 zw3Var = this.n;
            if (zw3Var != null) {
                zw3Var.a();
                this.n = null;
            }
            xw3 xw3Var = this.s;
            if (xw3Var != null) {
                xw3Var.a(true);
                this.s = null;
            }
            if (ftbVar != null) {
                this.e = true;
                ftbVar.a(new uw3(this, (byte) 0));
            }
            d();
            if (ftbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        crb crbVar;
        if (this.e && (crbVar = this.r) != null) {
            this.e = false;
            if (crbVar.D()) {
                this.d = true;
                zw3 zw3Var = new zw3(getContext());
                this.n = zw3Var;
                zw3Var.setOnCancelListener(new uw3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = cn.t0(false);
                this.s = new xw3(this.a, this.r, t0, new vw3(this, t0, (byte) 0), new ww3(this, (byte) 0), new uw3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = cn.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, uo6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new vw3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        zw3 zw3Var = this.n;
        if (zw3Var != null) {
            zw3Var.a();
            this.n = null;
        }
        zw3 zw3Var2 = new zw3(getContext());
        this.n = zw3Var2;
        zw3Var2.b(2131624012, 3500, str);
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

    public void setEntry(crb crbVar) {
        this.w = null;
        this.r = crbVar;
        xw3 xw3Var = this.s;
        if (xw3Var != null) {
            xw3Var.a(true);
            this.s = null;
        }
        zw3 zw3Var = this.n;
        if (zw3Var != null) {
            zw3Var.a();
            this.n = null;
        }
        if (crbVar == null) {
            this.c = false;
            d();
        }
    }
}
