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
public final class akb {
    public final gd3 a;
    public LaunchActivity b;
    public dkb c;
    public s56 d;
    public vj8 e;
    public vj8 f;
    public wj8 g;
    public View h;
    public boolean i;
    public boolean j;
    public n07 k;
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
    public final il v = new il(this, (byte) 13);

    public akb(gd3 gd3Var) {
        this.a = gd3Var;
    }

    public final void a(vj8 vj8Var) {
        PictureInPictureParams b = b(vj8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        pm.v3(this.b, b);
    }

    public final PictureInPictureParams b(vj8 vj8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = ol.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int X = vj8Var.a.X();
        sj8 sj8Var = vj8Var.a;
        int m0 = sj8Var.m0();
        if (X > 0 && m0 > 0) {
            float f = X / m0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(X, m0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = vj8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(vj8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        sj8Var.r0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            rj8 rj8Var = (rj8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) rj8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, rj8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, rj8Var.b);
            String str = rj8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(rj8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            il ilVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(ilVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(ilVar, intentFilter);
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
            if (i4 >= 31 && vj8Var.c != 2) {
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
                qe4.g(e, true);
            }
        }
        dkb dkbVar = this.c;
        if (dkbVar != null) {
            pm.F2(dkbVar);
            this.c = null;
        }
        s56 s56Var = this.d;
        if (s56Var != null) {
            s56Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.akb.d():void");
    }

    public final boolean e(vj8 vj8Var, Rect rect) {
        if (this.b != null) {
            if (vj8Var.g()) {
                do4 do4Var = vj8Var.e;
                RectF rectF = this.l;
                do4Var.g(rectF);
                rectF.round(rect);
            } else {
                vj8Var.a.H(rect);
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
        vj8 vj8Var;
        if (Build.VERSION.SDK_INT >= 35 && qp8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (vj8Var = this.e) != null) {
            i(vj8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            vj8 vj8Var = this.e;
            if (vj8Var != null) {
                PictureInPictureParams b = b(vj8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        n07 n07Var = this.k;
        if (n07Var != null) {
            try {
                synchronized (n07.c) {
                    n07.d.remove(n07Var.a.i);
                }
                n07Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(vj8 vj8Var) {
        View view;
        boolean z;
        do4 do4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = vj8Var.c;
            sj8 sj8Var = vj8Var.a;
            sb.append((int) b);
            gd3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(vj8Var, rect)) {
                rect.setEmpty();
            }
            this.f = vj8Var;
            wj8 wj8Var = null;
            this.e = null;
            this.o = true;
            vj8Var.d = vj8Var.c;
            if (vj8Var.e == null) {
                view = sj8Var.J(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            s56 s56Var = this.d;
            if (s56Var != null && !z) {
                s56Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                sj8Var.i0(view);
            } else if (vj8Var.c == 1 && (do4Var = vj8Var.e) != null) {
                wj8 wj8Var2 = do4Var.m;
                do4Var.m = null;
                do4Var.d();
                do4Var.m();
                if (wj8Var2 != null) {
                    pm.F2(wj8Var2);
                }
                this.c.a(wj8Var2, rect);
                wj8Var = wj8Var2;
            } else {
                wj8Var = new wj8(this.b);
                this.c.a(wj8Var, rect);
                sj8Var.R(wj8Var);
            }
            this.c.bringToFront();
            this.g = wj8Var;
            this.h = view;
            vj8Var.c = (byte) 2;
            k(vj8Var);
        }
    }

    public final void j() {
        vj8 vj8Var;
        boolean z;
        boolean z2;
        do4 do4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            vj8 vj8Var2 = this.f;
            if (vj8Var2 != null) {
                if (!this.o) {
                    a(vj8Var2);
                }
                k(this.f);
                return;
            }
            if (r6i.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        vj8Var = (vj8) arrayList.get(size);
                        if (vj8Var.a.S() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        sj8 sj8Var = vj8Var.a;
                        if (z3 && vj8Var.c == 0 && sj8Var.O() == null && sj8Var.P() && sj8Var.Z()) {
                            break;
                        }
                        size--;
                    } else {
                        vj8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            vj8 vj8Var3 = (vj8) arrayList.get(size2);
                            if (vj8Var3.a.S() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sj8 sj8Var2 = vj8Var3.a;
                            if (z2 && vj8Var3.c == 1 && sj8Var2.Z() && ((do4Var = vj8Var3.e) == null ? !(!vj8Var3.g || vj8Var3.h) : !(do4Var.h || do4Var.n != null)) && (vj8Var == null || sj8Var2.m() > vj8Var.a.m())) {
                                vj8Var = vj8Var3;
                            }
                        }
                        if (vj8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                vj8 vj8Var4 = (vj8) arrayList.get(size3);
                                if (vj8Var4.a.S() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sj8 sj8Var3 = vj8Var4.a;
                                if (z && vj8Var4.c == 0 && sj8Var3.e0() && sj8Var3.Z() && (vj8Var == null || sj8Var3.m() > vj8Var.a.m())) {
                                    vj8Var = vj8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                vj8Var = null;
            }
            this.e = vj8Var;
            if (vj8Var != null) {
                this.j = true;
                a(vj8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                pm.c3(this.b);
            }
            h();
        }
    }

    public final void k(vj8 vj8Var) {
        nl8 nl8Var;
        if (vj8Var != null) {
            nl8Var = vj8Var.a.d0();
        } else {
            nl8Var = null;
        }
        if (nl8Var == null) {
            h();
            return;
        }
        n07 n07Var = this.k;
        if (n07Var != null) {
            n17 n17Var = n07Var.a;
            n17Var.t();
            if (n17Var.t.a == nl8Var) {
                return;
            }
        }
        h();
        try {
            h07 h07Var = new h07(this.b, nl8Var);
            h07Var.c = "utils-pip-media-session";
            this.k = h07Var.a();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
