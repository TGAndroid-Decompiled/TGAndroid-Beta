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
public final class c0c {
    public final xh3 a;
    public LaunchActivity b;
    public f0c c;
    public gf6 d;
    public lu8 e;
    public lu8 f;
    public mu8 g;
    public View h;
    public boolean i;
    public boolean j;
    public u97 k;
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
    public final vl v = new vl(this, (byte) 13);

    public c0c(xh3 xh3Var) {
        this.a = xh3Var;
    }

    public final void a(lu8 lu8Var) {
        PictureInPictureParams b = b(lu8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        cn.u3(this.b, b);
    }

    public final PictureInPictureParams b(lu8 lu8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = bm.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int Y = lu8Var.a.Y();
        iu8 iu8Var = lu8Var.a;
        int q0 = iu8Var.q0();
        if (Y > 0 && q0 > 0) {
            float f = Y / q0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(Y, q0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = lu8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(lu8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        iu8Var.u0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            hu8 hu8Var = (hu8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) hu8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, hu8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, hu8Var.b);
            String str = hu8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(hu8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            vl vlVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(vlVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(vlVar, intentFilter);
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
            if (i4 >= 31 && lu8Var.c != 2) {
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
                rk4.g(e, true);
            }
        }
        f0c f0cVar = this.c;
        if (f0cVar != null) {
            cn.F2(f0cVar);
            this.c = null;
        }
        gf6 gf6Var = this.d;
        if (gf6Var != null) {
            gf6Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c0c.d():void");
    }

    public final boolean e(lu8 lu8Var, Rect rect) {
        if (this.b != null) {
            if (lu8Var.g()) {
                qu4 qu4Var = lu8Var.e;
                RectF rectF = this.l;
                qu4Var.g(rectF);
                rectF.round(rect);
            } else {
                lu8Var.a.E(rect);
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
        lu8 lu8Var;
        if (Build.VERSION.SDK_INT >= 35 && k09.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (lu8Var = this.e) != null) {
            i(lu8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            lu8 lu8Var = this.e;
            if (lu8Var != null) {
                PictureInPictureParams b = b(lu8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        u97 u97Var = this.k;
        if (u97Var != null) {
            try {
                synchronized (u97.c) {
                    u97.d.remove(u97Var.a.i);
                }
                u97Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(lu8 lu8Var) {
        View view;
        boolean z;
        qu4 qu4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = lu8Var.c;
            iu8 iu8Var = lu8Var.a;
            sb.append((int) b);
            xh3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(lu8Var, rect)) {
                rect.setEmpty();
            }
            this.f = lu8Var;
            mu8 mu8Var = null;
            this.e = null;
            this.o = true;
            lu8Var.d = lu8Var.c;
            if (lu8Var.e == null) {
                view = iu8Var.H(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            gf6 gf6Var = this.d;
            if (gf6Var != null && !z) {
                gf6Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                iu8Var.j0(view);
            } else if (lu8Var.c == 1 && (qu4Var = lu8Var.e) != null) {
                mu8 mu8Var2 = qu4Var.m;
                qu4Var.m = null;
                qu4Var.d();
                qu4Var.m();
                if (mu8Var2 != null) {
                    cn.F2(mu8Var2);
                }
                this.c.a(mu8Var2, rect);
                mu8Var = mu8Var2;
            } else {
                mu8Var = new mu8(this.b);
                this.c.a(mu8Var, rect);
                iu8Var.S(mu8Var);
            }
            this.c.bringToFront();
            this.g = mu8Var;
            this.h = view;
            lu8Var.c = (byte) 2;
            k(lu8Var);
        }
    }

    public final void j() {
        lu8 lu8Var;
        boolean z;
        boolean z2;
        qu4 qu4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            lu8 lu8Var2 = this.f;
            if (lu8Var2 != null) {
                if (!this.o) {
                    a(lu8Var2);
                }
                k(this.f);
                return;
            }
            if (mjf.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        lu8Var = (lu8) arrayList.get(size);
                        if (lu8Var.a.T() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        iu8 iu8Var = lu8Var.a;
                        if (z3 && lu8Var.c == 0 && iu8Var.Q() == null && iu8Var.R() && iu8Var.a0()) {
                            break;
                        }
                        size--;
                    } else {
                        lu8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            lu8 lu8Var3 = (lu8) arrayList.get(size2);
                            if (lu8Var3.a.T() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            iu8 iu8Var2 = lu8Var3.a;
                            if (z2 && lu8Var3.c == 1 && iu8Var2.a0() && ((qu4Var = lu8Var3.e) == null ? !(!lu8Var3.g || lu8Var3.h) : !(qu4Var.h || qu4Var.n != null)) && (lu8Var == null || iu8Var2.p() > lu8Var.a.p())) {
                                lu8Var = lu8Var3;
                            }
                        }
                        if (lu8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                lu8 lu8Var4 = (lu8) arrayList.get(size3);
                                if (lu8Var4.a.T() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                iu8 iu8Var3 = lu8Var4.a;
                                if (z && lu8Var4.c == 0 && iu8Var3.d0() && iu8Var3.a0() && (lu8Var == null || iu8Var3.p() > lu8Var.a.p())) {
                                    lu8Var = lu8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                lu8Var = null;
            }
            this.e = lu8Var;
            if (lu8Var != null) {
                this.j = true;
                a(lu8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                cn.b3(this.b);
            }
            h();
        }
    }

    public final void k(lu8 lu8Var) {
        ew8 ew8Var;
        if (lu8Var != null) {
            ew8Var = lu8Var.a.c0();
        } else {
            ew8Var = null;
        }
        if (ew8Var == null) {
            h();
            return;
        }
        u97 u97Var = this.k;
        if (u97Var != null) {
            ta7 ta7Var = u97Var.a;
            ta7Var.t();
            if (ta7Var.t.a == ew8Var) {
                return;
            }
        }
        h();
        try {
            o97 o97Var = new o97(this.b, ew8Var);
            o97Var.c = "utils-pip-media-session";
            this.k = o97Var.a();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
