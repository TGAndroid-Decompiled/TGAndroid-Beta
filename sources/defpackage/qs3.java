package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
public final class qs3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public bk2 f;
    public rib h;
    public ps3 n;
    public pgb r;
    public ns3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        rib ribVar = this.h;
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
                        mf4.g(e, true);
                    }
                    this.w = null;
                }
            }
            this.c = true;
            ps3 ps3Var = this.n;
            if (ps3Var != null) {
                ps3Var.a();
                this.n = null;
            }
            ns3 ns3Var = this.s;
            if (ns3Var != null) {
                ns3Var.a(true);
                this.s = null;
            }
            if (ribVar != null) {
                this.e = true;
                ribVar.a(new ks3(this, (byte) 0));
            }
            d();
            if (ribVar == null) {
                b();
            }
        }
    }

    public final void b() {
        pgb pgbVar;
        if (this.e && (pgbVar = this.r) != null) {
            this.e = false;
            if (pgbVar.D()) {
                this.d = true;
                ps3 ps3Var = new ps3(getContext());
                this.n = ps3Var;
                ps3Var.setOnCancelListener(new ks3(this, (byte) 1));
                this.b.addView(this.n);
                File t0 = bm.t0(false);
                this.s = new ns3(this.a, this.r, t0, new ls3(this, t0, (byte) 0), new ms3(this, (byte) 0), new ks3(this, (byte) 2));
            } else {
                this.d = false;
                File r0 = bm.r0("png", false);
                if (r0 == null) {
                    this.n.b(2131624012, 3500, kh6.N0("UnknownError"));
                    this.c = false;
                    d();
                    return;
                }
                Utilities.i.b(new ls3(this, r0, (byte) 1));
            }
            d();
        }
    }

    public final void c(String str) {
        ps3 ps3Var = this.n;
        if (ps3Var != null) {
            ps3Var.a();
            this.n = null;
        }
        ps3 ps3Var2 = new ps3(getContext());
        this.n = ps3Var2;
        ps3Var2.b(2131624012, 3500, str);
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

    public void setEntry(pgb pgbVar) {
        this.w = null;
        this.r = pgbVar;
        ns3 ns3Var = this.s;
        if (ns3Var != null) {
            ns3Var.a(true);
            this.s = null;
        }
        ps3 ps3Var = this.n;
        if (ps3Var != null) {
            ps3Var.a();
            this.n = null;
        }
        if (pgbVar == null) {
            this.c = false;
            d();
        }
    }
}
