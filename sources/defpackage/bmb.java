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
public final class bmb {
    public final ld3 a;
    public LaunchActivity b;
    public emb c;
    public g56 d;
    public cj8 e;
    public cj8 f;
    public dj8 g;
    public View h;
    public boolean i;
    public boolean j;
    public c07 k;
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

    public bmb(ld3 ld3Var) {
        this.a = ld3Var;
    }

    public final void a(cj8 cj8Var) {
        PictureInPictureParams b = b(cj8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        gl.r3(this.b, b);
    }

    public final PictureInPictureParams b(cj8 cj8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = fk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int R = cj8Var.a.R();
        yi8 yi8Var = cj8Var.a;
        int n0 = yi8Var.n0();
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
        byte b = cj8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(cj8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        yi8Var.t0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            xi8 xi8Var = (xi8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) xi8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, xi8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, xi8Var.b);
            String str = xi8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(xi8Var.d);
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
            if (i4 >= 31 && cj8Var.c != 2) {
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
                zd4.g(e, true);
            }
        }
        emb embVar = this.c;
        if (embVar != null) {
            gl.C2(embVar);
            this.c = null;
        }
        g56 g56Var = this.d;
        if (g56Var != null) {
            g56Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bmb.d():void");
    }

    public final boolean e(cj8 cj8Var, Rect rect) {
        if (this.b != null) {
            if (cj8Var.g()) {
                wn4 wn4Var = cj8Var.e;
                RectF rectF = this.l;
                wn4Var.g(rectF);
                rectF.round(rect);
            } else {
                cj8Var.a.E(rect);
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
        cj8 cj8Var;
        if (Build.VERSION.SDK_INT >= 35 && zo8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (cj8Var = this.e) != null) {
            i(cj8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            cj8 cj8Var = this.e;
            if (cj8Var != null) {
                PictureInPictureParams b = b(cj8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        c07 c07Var = this.k;
        if (c07Var != null) {
            try {
                synchronized (c07.c) {
                    c07.d.remove(c07Var.a.i);
                }
                c07Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(cj8 cj8Var) {
        View view;
        boolean z;
        wn4 wn4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = cj8Var.c;
            yi8 yi8Var = cj8Var.a;
            sb.append((int) b);
            ld3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(cj8Var, rect)) {
                rect.setEmpty();
            }
            this.f = cj8Var;
            dj8 dj8Var = null;
            this.e = null;
            this.o = true;
            cj8Var.d = cj8Var.c;
            if (cj8Var.e == null) {
                view = yi8Var.F(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            g56 g56Var = this.d;
            if (g56Var != null && !z) {
                g56Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                yi8Var.g0(view);
            } else if (cj8Var.c == 1 && (wn4Var = cj8Var.e) != null) {
                dj8 dj8Var2 = wn4Var.l;
                wn4Var.l = null;
                wn4Var.d();
                wn4Var.m();
                if (dj8Var2 != null) {
                    gl.C2(dj8Var2);
                }
                this.c.a(dj8Var2, rect);
                dj8Var = dj8Var2;
            } else {
                dj8Var = new dj8(this.b);
                this.c.a(dj8Var, rect);
                yi8Var.N(dj8Var);
            }
            this.c.bringToFront();
            this.g = dj8Var;
            this.h = view;
            cj8Var.c = (byte) 2;
            k(cj8Var);
        }
    }

    public final void j() {
        cj8 cj8Var;
        boolean z;
        boolean z2;
        wn4 wn4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            cj8 cj8Var2 = this.f;
            if (cj8Var2 != null) {
                if (!this.o) {
                    a(cj8Var2);
                }
                k(this.f);
                return;
            }
            if (p1f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        cj8Var = (cj8) arrayList.get(size);
                        if (cj8Var.a.O() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yi8 yi8Var = cj8Var.a;
                        if (z3 && cj8Var.c == 0 && yi8Var.L() == null && yi8Var.M() && yi8Var.T()) {
                            break;
                        }
                        size--;
                    } else {
                        cj8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            cj8 cj8Var3 = (cj8) arrayList.get(size2);
                            if (cj8Var3.a.O() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            yi8 yi8Var2 = cj8Var3.a;
                            if (z2 && cj8Var3.c == 1 && yi8Var2.T() && ((wn4Var = cj8Var3.e) == null ? !(!cj8Var3.g || cj8Var3.h) : !(wn4Var.g || wn4Var.m != null)) && (cj8Var == null || yi8Var2.p() > cj8Var.a.p())) {
                                cj8Var = cj8Var3;
                            }
                        }
                        if (cj8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                cj8 cj8Var4 = (cj8) arrayList.get(size3);
                                if (cj8Var4.a.O() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                yi8 yi8Var3 = cj8Var4.a;
                                if (z && cj8Var4.c == 0 && yi8Var3.b0() && yi8Var3.T() && (cj8Var == null || yi8Var3.p() > cj8Var.a.p())) {
                                    cj8Var = cj8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                cj8Var = null;
            }
            this.e = cj8Var;
            if (cj8Var != null) {
                this.j = true;
                a(cj8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                gl.Y2(this.b);
            }
            h();
        }
    }

    public final void k(cj8 cj8Var) {
        tk8 tk8Var;
        if (cj8Var != null) {
            tk8Var = cj8Var.a.Y();
        } else {
            tk8Var = null;
        }
        if (tk8Var == null) {
            h();
            return;
        }
        c07 c07Var = this.k;
        if (c07Var != null) {
            b17 b17Var = c07Var.a;
            b17Var.t();
            if (b17Var.t.a == tk8Var) {
                return;
            }
        }
        h();
        try {
            wz6 wz6Var = new wz6(this.b, tk8Var);
            wz6Var.c = "utils-pip-media-session";
            this.k = wz6Var.a();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
