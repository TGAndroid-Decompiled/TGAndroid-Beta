package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class mr3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public kj2 f;
    public ddb h;
    public lr3 n;
    public zab r;
    public jr3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        ddb ddbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || f21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity W = hm.W(getContext());
            if (W != null) {
                W.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 113);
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
                        fd4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            lr3 lr3Var = this.n;
            if (lr3Var != null) {
                lr3Var.a();
                this.n = null;
            }
            jr3 jr3Var = this.s;
            if (jr3Var != null) {
                jr3Var.a(true);
                this.s = null;
            }
            if (ddbVar != null) {
                this.e = true;
                ddbVar.a(new gr3(this, (byte) 0));
            }
            d();
            if (ddbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        zab zabVar;
        if (this.e && (zabVar = this.r) != null) {
            this.e = false;
            if (zabVar.D()) {
                this.d = true;
                lr3 lr3Var = new lr3(getContext());
                this.n = lr3Var;
                lr3Var.setOnCancelListener(new gr3(this, (byte) 1));
                this.b.addView(this.n);
                File s0 = hm.s0(false);
                this.s = new jr3(this.a, this.r, s0, new hr3(this, s0, (byte) 0), new ir3(this, (byte) 0), new gr3(this, (byte) 2));
            } else {
                this.d = false;
                File q0 = hm.q0("png", false);
                if (q0 == null) {
                    this.n.b(2131624012, 3500, nd6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.c(new hr3(this, q0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        lr3 lr3Var2 = new lr3(getContext());
        this.n = lr3Var2;
        lr3Var2.b(2131624012, 3500, str);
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
                hm.M3(this, this.f);
            } else {
                hm.L3(this, 2131231743);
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

    public void setEntry(zab zabVar) {
        this.w = null;
        this.r = zabVar;
        jr3 jr3Var = this.s;
        if (jr3Var != null) {
            jr3Var.a(true);
            this.s = null;
        }
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        if (zabVar == null) {
            this.c = false;
            d();
        }
    }
}
