package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class os3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public bk2 f;
    public kib h;
    public ns3 n;
    public kgb r;
    public ls3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        kib kibVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || o21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = am.X(getContext());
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
                        lf4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            ns3 ns3Var = this.n;
            if (ns3Var != null) {
                ns3Var.a();
                this.n = null;
            }
            ls3 ls3Var = this.s;
            if (ls3Var != null) {
                ls3Var.a(true);
                this.s = null;
            }
            if (kibVar != null) {
                this.e = true;
                kibVar.a(new is3(this, (byte) 0));
            }
            d();
            if (kibVar == null) {
                b();
            }
        }
    }

    public final void b() {
        kgb kgbVar;
        if (this.e && (kgbVar = this.r) != null) {
            this.e = false;
            if (kgbVar.D()) {
                this.d = true;
                ns3 ns3Var = new ns3(getContext());
                this.n = ns3Var;
                ns3Var.setOnCancelListener(new is3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = am.t0(false);
                this.s = new ls3(this.a, this.r, t0, new js3(this, t0, (byte) 0), new ks3(this, (byte) 0), new is3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = am.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, jh6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new js3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        ns3 ns3Var = this.n;
        if (ns3Var != null) {
            ns3Var.a();
            this.n = null;
        }
        ns3 ns3Var2 = new ns3(getContext());
        this.n = ns3Var2;
        ns3Var2.b(2131624012, 3500, str);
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
                am.P3(this, this.f);
            } else {
                am.O3(this, 2131231746);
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

    public void setEntry(kgb kgbVar) {
        this.w = null;
        this.r = kgbVar;
        ls3 ls3Var = this.s;
        if (ls3Var != null) {
            ls3Var.a(true);
            this.s = null;
        }
        ns3 ns3Var = this.n;
        if (ns3Var != null) {
            ns3Var.a();
            this.n = null;
        }
        if (kgbVar == null) {
            this.c = false;
            d();
        }
    }
}
