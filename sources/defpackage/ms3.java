package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class ms3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public xj2 f;
    public vhb h;
    public ls3 n;
    public ufb r;
    public js3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        vhb vhbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || j21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = ul.X(getContext());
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
                        if4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            ls3 ls3Var = this.n;
            if (ls3Var != null) {
                ls3Var.a();
                this.n = null;
            }
            js3 js3Var = this.s;
            if (js3Var != null) {
                js3Var.a(true);
                this.s = null;
            }
            if (vhbVar != null) {
                this.e = true;
                vhbVar.a(new gs3(this, (byte) 0));
            }
            d();
            if (vhbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        ufb ufbVar;
        if (this.e && (ufbVar = this.r) != null) {
            this.e = false;
            if (ufbVar.D()) {
                this.d = true;
                ls3 ls3Var = new ls3(getContext());
                this.n = ls3Var;
                ls3Var.setOnCancelListener(new gs3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = ul.t0(false);
                this.s = new js3(this.a, this.r, t0, new hs3(this, t0, (byte) 0), new is3(this, (byte) 0), new gs3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = ul.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, fg6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new hs3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        ls3 ls3Var = this.n;
        if (ls3Var != null) {
            ls3Var.a();
            this.n = null;
        }
        ls3 ls3Var2 = new ls3(getContext());
        this.n = ls3Var2;
        ls3Var2.b(2131624012, 3500, str);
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
                ul.O3(this, this.f);
            } else {
                ul.N3(this, 2131231745);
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

    public void setEntry(ufb ufbVar) {
        this.w = null;
        this.r = ufbVar;
        js3 js3Var = this.s;
        if (js3Var != null) {
            js3Var.a(true);
            this.s = null;
        }
        ls3 ls3Var = this.n;
        if (ls3Var != null) {
            ls3Var.a();
            this.n = null;
        }
        if (ufbVar == null) {
            this.c = false;
            d();
        }
    }
}
