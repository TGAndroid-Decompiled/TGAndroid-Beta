package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class it3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public nk2 f;
    public hmb h;
    public ht3 n;
    public hkb r;
    public ft3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        hmb hmbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || l21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
                        zf4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            ht3 ht3Var = this.n;
            if (ht3Var != null) {
                ht3Var.a();
                this.n = null;
            }
            ft3 ft3Var = this.s;
            if (ft3Var != null) {
                ft3Var.a(true);
                this.s = null;
            }
            if (hmbVar != null) {
                this.e = true;
                hmbVar.a(new ct3(this, (byte) 0));
            }
            d();
            if (hmbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        hkb hkbVar;
        if (this.e && (hkbVar = this.r) != null) {
            this.e = false;
            if (hkbVar.D()) {
                this.d = true;
                ht3 ht3Var = new ht3(getContext());
                this.n = ht3Var;
                ht3Var.setOnCancelListener(new ct3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = bm.t0(false);
                this.s = new ft3(this.a, this.r, t0, new dt3(this, t0, (byte) 0), new et3(this, (byte) 0), new ct3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = bm.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, wi6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new dt3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        ht3 ht3Var = this.n;
        if (ht3Var != null) {
            ht3Var.a();
            this.n = null;
        }
        ht3 ht3Var2 = new ht3(getContext());
        this.n = ht3Var2;
        ht3Var2.b(2131624012, 3500, str);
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
                bm.Q3(this, this.f);
            } else {
                bm.P3(this, 2131231750);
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

    public void setEntry(hkb hkbVar) {
        this.w = null;
        this.r = hkbVar;
        ft3 ft3Var = this.s;
        if (ft3Var != null) {
            ft3Var.a(true);
            this.s = null;
        }
        ht3 ht3Var = this.n;
        if (ht3Var != null) {
            ht3Var.a();
            this.n = null;
        }
        if (hkbVar == null) {
            this.c = false;
            d();
        }
    }
}
