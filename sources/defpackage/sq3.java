package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class sq3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public mi2 f;
    public aeb h;
    public rq3 n;
    public zbb r;
    public pq3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        aeb aebVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g11.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = hl.X(getContext());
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
                        ed4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            rq3 rq3Var = this.n;
            if (rq3Var != null) {
                rq3Var.a();
                this.n = null;
            }
            pq3 pq3Var = this.s;
            if (pq3Var != null) {
                pq3Var.a(true);
                this.s = null;
            }
            if (aebVar != null) {
                this.e = true;
                aebVar.a(new mq3(this, (byte) 0));
            }
            d();
            if (aebVar == null) {
                b();
            }
        }
    }

    public final void b() {
        zbb zbbVar;
        if (this.e && (zbbVar = this.r) != null) {
            this.e = false;
            if (zbbVar.D()) {
                this.d = true;
                rq3 rq3Var = new rq3(getContext());
                this.n = rq3Var;
                rq3Var.setOnCancelListener(new mq3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = hl.t0(false);
                this.s = new pq3(this.a, this.r, t0, new nq3(this, t0, (byte) 0), new oq3(this, (byte) 0), new mq3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = hl.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, xd6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.c(new nq3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        rq3 rq3Var = this.n;
        if (rq3Var != null) {
            rq3Var.a();
            this.n = null;
        }
        rq3 rq3Var2 = new rq3(getContext());
        this.n = rq3Var2;
        rq3Var2.b(2131624012, 3500, str);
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
                hl.N3(this, this.f);
            } else {
                hl.M3(this, 2131231745);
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

    public void setEntry(zbb zbbVar) {
        this.w = null;
        this.r = zbbVar;
        pq3 pq3Var = this.s;
        if (pq3Var != null) {
            pq3Var.a(true);
            this.s = null;
        }
        rq3 rq3Var = this.n;
        if (rq3Var != null) {
            rq3Var.a();
            this.n = null;
        }
        if (zbbVar == null) {
            this.c = false;
            d();
        }
    }
}
