package defpackage;

import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.RemoteAction;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.provider.Settings;
import android.util.Rational;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class amb {
    public final ld3 a;
    public LaunchActivity b;
    public dmb c;
    public h56 d;
    public aj8 e;
    public aj8 f;
    public bj8 g;
    public View h;
    public boolean i;
    public boolean j;
    public d07 k;
    public String n;
    public boolean o;
    public boolean q;
    public String r;
    public boolean u;
    public final RectF l = new RectF();
    public final int[] m = new int[2];
    public final Rect p = new Rect();
    public final StringBuilder s = new StringBuilder();
    public final ArrayList t = new ArrayList();
    public final zj v = new zj(this, (byte) 13);

    public amb(ld3 ld3Var) {
        this.a = ld3Var;
    }

    public final void a(aj8 aj8Var) {
        PictureInPictureParams b = b(aj8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        gl.r3(this.b, b);
    }

    public final PictureInPictureParams b(aj8 aj8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = fk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int R = aj8Var.a.R();
        xi8 xi8Var = aj8Var.a;
        int n0 = xi8Var.n0();
        if (R > 0 && n0 > 0) {
            float f = R / n0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(R, n0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = aj8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(aj8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        xi8Var.t0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            wi8 wi8Var = (wi8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) wi8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, wi8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, wi8Var.b);
            String str = wi8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(wi8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            zj zjVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(zjVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(zjVar, intentFilter);
            }
        }
        c.setActions(arrayList);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            RemoteAction remoteAction2 = (RemoteAction) arrayList.get(i3);
            sb.append('|');
            sb.append(remoteAction2.getTitle());
            sb.append(remoteAction2.isEnabled());
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            if (i4 >= 31 && aj8Var.c != 2) {
                z = true;
            }
            c.setAutoEnterEnabled(z);
            sb.append('|');
            sb.append(z);
        }
        this.r = sb.toString();
        return c.build();
    }

    public final void c() {
        LaunchActivity launchActivity;
        h();
        if (this.u && (launchActivity = this.b) != null) {
            this.u = false;
            try {
                launchActivity.unregisterReceiver(this.v);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        dmb dmbVar = this.c;
        if (dmbVar != null) {
            gl.C2(dmbVar);
            this.c = null;
        }
        h56 h56Var = this.d;
        if (h56Var != null) {
            h56Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.amb.d():void");
    }

    public final boolean e(aj8 aj8Var, Rect rect) {
        if (this.b != null) {
            if (aj8Var.g()) {
                xn4 xn4Var = aj8Var.e;
                RectF rectF = this.l;
                xn4Var.g(rectF);
                rectF.round(rect);
            } else {
                aj8Var.a.E(rect);
            }
            if (!rect.isEmpty()) {
                View decorView = this.b.getWindow().getDecorView();
                int[] iArr = this.m;
                decorView.getLocationOnScreen(iArr);
                rect.offset(-iArr[0], -iArr[1]);
                float width = rect.width() / rect.height();
                if (rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight()) && Math.abs(((rect.width() / rect.height()) / width) - 1.0f) < 0.02f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(Object obj) {
        aj8 aj8Var;
        if (Build.VERSION.SDK_INT >= 35 && yo8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (aj8Var = this.e) != null) {
            i(aj8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            aj8 aj8Var = this.e;
            if (aj8Var != null) {
                PictureInPictureParams b = b(aj8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        d07 d07Var = this.k;
        if (d07Var != null) {
            try {
                synchronized (d07.c) {
                    d07.d.remove(d07Var.a.i);
                }
                d07Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(aj8 aj8Var) {
        View view;
        boolean z;
        xn4 xn4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = aj8Var.c;
            xi8 xi8Var = aj8Var.a;
            sb.append((int) b);
            ld3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(aj8Var, rect)) {
                rect.setEmpty();
            }
            this.f = aj8Var;
            bj8 bj8Var = null;
            this.e = null;
            this.o = true;
            aj8Var.d = aj8Var.c;
            if (aj8Var.e == null) {
                view = xi8Var.F(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            h56 h56Var = this.d;
            if (h56Var != null && !z) {
                h56Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                xi8Var.g0(view);
            } else if (aj8Var.c == 1 && (xn4Var = aj8Var.e) != null) {
                bj8 bj8Var2 = xn4Var.l;
                xn4Var.l = null;
                xn4Var.d();
                xn4Var.m();
                if (bj8Var2 != null) {
                    gl.C2(bj8Var2);
                }
                this.c.a(bj8Var2, rect);
                bj8Var = bj8Var2;
            } else {
                bj8Var = new bj8(this.b);
                this.c.a(bj8Var, rect);
                xi8Var.N(bj8Var);
            }
            this.c.bringToFront();
            this.g = bj8Var;
            this.h = view;
            aj8Var.c = (byte) 2;
            k(aj8Var);
        }
    }

    public final void j() {
        aj8 aj8Var;
        boolean z;
        boolean z2;
        xn4 xn4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            aj8 aj8Var2 = this.f;
            if (aj8Var2 != null) {
                if (!this.o) {
                    a(aj8Var2);
                }
                k(this.f);
                return;
            }
            if (o1f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        aj8Var = (aj8) arrayList.get(size);
                        if (aj8Var.a.O() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xi8 xi8Var = aj8Var.a;
                        if (z3 && aj8Var.c == 0 && xi8Var.L() == null && xi8Var.M() && xi8Var.T()) {
                            break;
                        }
                        size--;
                    } else {
                        aj8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            aj8 aj8Var3 = (aj8) arrayList.get(size2);
                            if (aj8Var3.a.O() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            xi8 xi8Var2 = aj8Var3.a;
                            if (z2 && aj8Var3.c == 1 && xi8Var2.T() && ((xn4Var = aj8Var3.e) == null ? !(!aj8Var3.g || aj8Var3.h) : !(xn4Var.g || xn4Var.m != null)) && (aj8Var == null || xi8Var2.p() > aj8Var.a.p())) {
                                aj8Var = aj8Var3;
                            }
                        }
                        if (aj8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                aj8 aj8Var4 = (aj8) arrayList.get(size3);
                                if (aj8Var4.a.O() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                xi8 xi8Var3 = aj8Var4.a;
                                if (z && aj8Var4.c == 0 && xi8Var3.b0() && xi8Var3.T() && (aj8Var == null || xi8Var3.p() > aj8Var.a.p())) {
                                    aj8Var = aj8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                aj8Var = null;
            }
            this.e = aj8Var;
            if (aj8Var != null) {
                this.j = true;
                a(aj8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                gl.Y2(this.b);
            }
            h();
        }
    }

    public final void k(aj8 aj8Var) {
        rk8 rk8Var;
        if (aj8Var != null) {
            rk8Var = aj8Var.a.Y();
        } else {
            rk8Var = null;
        }
        if (rk8Var == null) {
            h();
            return;
        }
        d07 d07Var = this.k;
        if (d07Var != null) {
            c17 c17Var = d07Var.a;
            c17Var.t();
            if (c17Var.t.a == rk8Var) {
                return;
            }
        }
        h();
        try {
            xz6 xz6Var = new xz6(this.b, rk8Var);
            xz6Var.c = "utils-pip-media-session";
            this.k = xz6Var.a();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
