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
public final class vkb {
    public final rc3 a;
    public LaunchActivity b;
    public ykb c;
    public j46 d;
    public wh8 e;
    public wh8 f;
    public xh8 g;
    public View h;
    public boolean i;
    public boolean j;
    public ez6 k;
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
    public final ak v = new ak(this, (byte) 13);

    public vkb(rc3 rc3Var) {
        this.a = rc3Var;
    }

    public final void a(wh8 wh8Var) {
        PictureInPictureParams b = b(wh8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        hl.r3(this.b, b);
    }

    public final PictureInPictureParams b(wh8 wh8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = gk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int T = wh8Var.a.T();
        th8 th8Var = wh8Var.a;
        int o0 = th8Var.o0();
        if (T > 0 && o0 > 0) {
            float f = T / o0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(T, o0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = wh8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(wh8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        th8Var.r0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            sh8 sh8Var = (sh8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) sh8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, sh8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, sh8Var.b);
            String str = sh8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(sh8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            ak akVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(akVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(akVar, intentFilter);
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
            if (i4 >= 31 && wh8Var.c != 2) {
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
                ed4.g(e, true);
            }
        }
        ykb ykbVar = this.c;
        if (ykbVar != null) {
            hl.C2(ykbVar);
            this.c = null;
        }
        j46 j46Var = this.d;
        if (j46Var != null) {
            j46Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vkb.d():void");
    }

    public final boolean e(wh8 wh8Var, Rect rect) {
        if (this.b != null) {
            if (wh8Var.g()) {
                zm4 zm4Var = wh8Var.e;
                RectF rectF = this.l;
                zm4Var.g(rectF);
                rectF.round(rect);
            } else {
                wh8Var.a.I(rect);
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
        wh8 wh8Var;
        if (Build.VERSION.SDK_INT >= 35 && tn8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (wh8Var = this.e) != null) {
            i(wh8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            wh8 wh8Var = this.e;
            if (wh8Var != null) {
                PictureInPictureParams b = b(wh8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        ez6 ez6Var = this.k;
        if (ez6Var != null) {
            try {
                synchronized (ez6.c) {
                    ez6.d.remove(ez6Var.a.i);
                }
                ez6Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(wh8 wh8Var) {
        View view;
        boolean z;
        zm4 zm4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = wh8Var.c;
            th8 th8Var = wh8Var.a;
            sb.append((int) b);
            rc3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(wh8Var, rect)) {
                rect.setEmpty();
            }
            this.f = wh8Var;
            xh8 xh8Var = null;
            this.e = null;
            this.o = true;
            wh8Var.d = wh8Var.c;
            if (wh8Var.e == null) {
                view = th8Var.J(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            j46 j46Var = this.d;
            if (j46Var != null && !z) {
                j46Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                th8Var.m0(view);
            } else if (wh8Var.c == 1 && (zm4Var = wh8Var.e) != null) {
                xh8 xh8Var2 = zm4Var.l;
                zm4Var.l = null;
                zm4Var.d();
                zm4Var.m();
                if (xh8Var2 != null) {
                    hl.C2(xh8Var2);
                }
                this.c.a(xh8Var2, rect);
                xh8Var = xh8Var2;
            } else {
                xh8Var = new xh8(this.b);
                this.c.a(xh8Var, rect);
                th8Var.Q(xh8Var);
            }
            this.c.bringToFront();
            this.g = xh8Var;
            this.h = view;
            wh8Var.c = (byte) 2;
            k(wh8Var);
        }
    }

    public final void j() {
        wh8 wh8Var;
        boolean z;
        boolean z2;
        zm4 zm4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            wh8 wh8Var2 = this.f;
            if (wh8Var2 != null) {
                if (!this.o) {
                    a(wh8Var2);
                }
                k(this.f);
                return;
            }
            if (i0f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        wh8Var = (wh8) arrayList.get(size);
                        if (wh8Var.a.R() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        th8 th8Var = wh8Var.a;
                        if (z3 && wh8Var.c == 0 && th8Var.O() == null && th8Var.P() && th8Var.W()) {
                            break;
                        }
                        size--;
                    } else {
                        wh8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            wh8 wh8Var3 = (wh8) arrayList.get(size2);
                            if (wh8Var3.a.R() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            th8 th8Var2 = wh8Var3.a;
                            if (z2 && wh8Var3.c == 1 && th8Var2.W() && ((zm4Var = wh8Var3.e) == null ? !(!wh8Var3.g || wh8Var3.h) : !(zm4Var.g || zm4Var.m != null)) && (wh8Var == null || th8Var2.q() > wh8Var.a.q())) {
                                wh8Var = wh8Var3;
                            }
                        }
                        if (wh8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                wh8 wh8Var4 = (wh8) arrayList.get(size3);
                                if (wh8Var4.a.R() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                th8 th8Var3 = wh8Var4.a;
                                if (z && wh8Var4.c == 0 && th8Var3.b0() && th8Var3.W() && (wh8Var == null || th8Var3.q() > wh8Var.a.q())) {
                                    wh8Var = wh8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                wh8Var = null;
            }
            this.e = wh8Var;
            if (wh8Var != null) {
                this.j = true;
                a(wh8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                hl.Y2(this.b);
            }
            h();
        }
    }

    public final void k(wh8 wh8Var) {
        nj8 nj8Var;
        if (wh8Var != null) {
            nj8Var = wh8Var.a.Z();
        } else {
            nj8Var = null;
        }
        if (nj8Var == null) {
            h();
            return;
        }
        ez6 ez6Var = this.k;
        if (ez6Var != null) {
            d07 d07Var = ez6Var.a;
            d07Var.t();
            if (d07Var.t.a == nj8Var) {
                return;
            }
        }
        h();
        try {
            yy6 yy6Var = new yy6(this.b, nj8Var);
            yy6Var.c = "utils-pip-media-session";
            this.k = yy6Var.a();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
