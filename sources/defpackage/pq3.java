package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class pq3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public li2 f;
    public vcb h;
    public oq3 n;
    public rab r;
    public mq3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        vcb vcbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g11.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
                        yc4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            oq3 oq3Var = this.n;
            if (oq3Var != null) {
                oq3Var.a();
                this.n = null;
            }
            mq3 mq3Var = this.s;
            if (mq3Var != null) {
                mq3Var.a(true);
                this.s = null;
            }
            if (vcbVar != null) {
                this.e = true;
                vcbVar.a(new jq3(this, (byte) 0));
            }
            d();
            if (vcbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        rab rabVar;
        if (this.e && (rabVar = this.r) != null) {
            this.e = false;
            if (rabVar.D()) {
                this.d = true;
                oq3 oq3Var = new oq3(getContext());
                this.n = oq3Var;
                oq3Var.setOnCancelListener(new jq3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = gl.t0(false);
                this.s = new mq3(this.a, this.r, t0, new kq3(this, t0, (byte) 0), new lq3(this, (byte) 0), new jq3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = gl.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, sc6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.c(new kq3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        oq3 oq3Var = this.n;
        if (oq3Var != null) {
            oq3Var.a();
            this.n = null;
        }
        oq3 oq3Var2 = new oq3(getContext());
        this.n = oq3Var2;
        oq3Var2.b(2131624012, 3500, str);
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

    public void setEntry(rab rabVar) {
        this.w = null;
        this.r = rabVar;
        mq3 mq3Var = this.s;
        if (mq3Var != null) {
            mq3Var.a(true);
            this.s = null;
        }
        oq3 oq3Var = this.n;
        if (oq3Var != null) {
            oq3Var.a();
            this.n = null;
        }
        if (rabVar == null) {
            this.c = false;
            d();
        }
    }
}
