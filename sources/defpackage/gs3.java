package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class gs3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public sj2 f;
    public zfb h;
    public fs3 n;
    public wdb r;
    public ds3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        zfb zfbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || d21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = ol.X(getContext());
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
                        ve4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            fs3 fs3Var = this.n;
            if (fs3Var != null) {
                fs3Var.a();
                this.n = null;
            }
            ds3 ds3Var = this.s;
            if (ds3Var != null) {
                ds3Var.a(true);
                this.s = null;
            }
            if (zfbVar != null) {
                this.e = true;
                zfbVar.a(new as3(this, (byte) 0));
            }
            d();
            if (zfbVar == null) {
                b();
            }
        }
    }

    public final void b() {
        wdb wdbVar;
        if (this.e && (wdbVar = this.r) != null) {
            this.e = false;
            if (wdbVar.D()) {
                this.d = true;
                fs3 fs3Var = new fs3(getContext());
                this.n = fs3Var;
                fs3Var.setOnCancelListener(new as3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = ol.t0(false);
                this.s = new ds3(this.a, this.r, t0, new bs3(this, t0, (byte) 0), new cs3(this, (byte) 0), new as3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = ol.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, pf6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.c(new bs3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        fs3 fs3Var = this.n;
        if (fs3Var != null) {
            fs3Var.a();
            this.n = null;
        }
        fs3 fs3Var2 = new fs3(getContext());
        this.n = fs3Var2;
        fs3Var2.b(2131624012, 3500, str);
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
                ol.N3(this, this.f);
            } else {
                ol.M3(this, 2131231745);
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

    public void setEntry(wdb wdbVar) {
        this.w = null;
        this.r = wdbVar;
        ds3 ds3Var = this.s;
        if (ds3Var != null) {
            ds3Var.a(true);
            this.s = null;
        }
        fs3 fs3Var = this.n;
        if (fs3Var != null) {
            fs3Var.a();
            this.n = null;
        }
        if (wdbVar == null) {
            this.c = false;
            d();
        }
    }
}
