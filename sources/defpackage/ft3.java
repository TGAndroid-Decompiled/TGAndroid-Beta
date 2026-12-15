package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class ft3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public nk2 f;
    public jkb h;
    public et3 n;
    public iib r;
    public ct3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        jkb jkbVar = this.h;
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
                        cg4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            et3 et3Var = this.n;
            if (et3Var != null) {
                et3Var.a();
                this.n = null;
            }
            ct3 ct3Var = this.s;
            if (ct3Var != null) {
                ct3Var.a(true);
                this.s = null;
            }
            if (jkbVar != null) {
                this.e = true;
                jkbVar.a(new zs3(this, (byte) 0));
            }
            d();
            if (jkbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        iib iibVar;
        if (this.e && (iibVar = this.r) != null) {
            this.e = false;
            if (iibVar.D()) {
                this.d = true;
                et3 et3Var = new et3(getContext());
                this.n = et3Var;
                et3Var.setOnCancelListener(new zs3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = bm.t0(false);
                this.s = new ct3(this.a, this.r, t0, new at3(this, t0, (byte) 0), new bt3(this, (byte) 0), new zs3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = bm.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, ki6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new at3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        et3 et3Var = this.n;
        if (et3Var != null) {
            et3Var.a();
            this.n = null;
        }
        et3 et3Var2 = new et3(getContext());
        this.n = et3Var2;
        et3Var2.b(2131624012, 3500, str);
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

    public void setEntry(iib iibVar) {
        this.w = null;
        this.r = iibVar;
        ct3 ct3Var = this.s;
        if (ct3Var != null) {
            ct3Var.a(true);
            this.s = null;
        }
        et3 et3Var = this.n;
        if (et3Var != null) {
            et3Var.a();
            this.n = null;
        }
        if (iibVar == null) {
            this.c = false;
            d();
        }
    }
}
