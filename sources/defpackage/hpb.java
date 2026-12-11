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
public final class hpb {
    public final ne3 a;
    public LaunchActivity b;
    public kpb c;
    public v76 d;
    public dm8 e;
    public dm8 f;
    public em8 g;
    public View h;
    public boolean i;
    public boolean j;
    public f27 k;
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
    public final tk v = new tk(this, (byte) 13);

    public hpb(ne3 ne3Var) {
        this.a = ne3Var;
    }

    public final void a(dm8 dm8Var) {
        PictureInPictureParams b = b(dm8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        am.t3(this.b, b);
    }

    public final PictureInPictureParams b(dm8 dm8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = zk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int X = dm8Var.a.X();
        am8 am8Var = dm8Var.a;
        int v0 = am8Var.v0();
        if (X > 0 && v0 > 0) {
            float f = X / v0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(X, v0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = dm8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(dm8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        am8Var.B0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            zl8 zl8Var = (zl8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) zl8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, zl8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, zl8Var.b);
            String str = zl8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(zl8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            tk tkVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(tkVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(tkVar, intentFilter);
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
            if (i4 >= 31 && dm8Var.c != 2) {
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
                lf4.g(e, true);
            }
        }
        kpb kpbVar = this.c;
        if (kpbVar != null) {
            am.E2(kpbVar);
            this.c = null;
        }
        v76 v76Var = this.d;
        if (v76Var != null) {
            v76Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hpb.d():void");
    }

    public final boolean e(dm8 dm8Var, Rect rect) {
        if (this.b != null) {
            if (dm8Var.g()) {
                ep4 ep4Var = dm8Var.e;
                RectF rectF = this.l;
                ep4Var.g(rectF);
                rectF.round(rect);
            } else {
                dm8Var.a.L(rect);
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
        dm8 dm8Var;
        if (Build.VERSION.SDK_INT >= 35 && zr8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (dm8Var = this.e) != null) {
            i(dm8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            dm8 dm8Var = this.e;
            if (dm8Var != null) {
                PictureInPictureParams b = b(dm8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        f27 f27Var = this.k;
        if (f27Var != null) {
            try {
                synchronized (f27.c) {
                    f27.d.remove(f27Var.a.i);
                }
                f27Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(dm8 dm8Var) {
        View view;
        boolean z;
        ep4 ep4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = dm8Var.c;
            am8 am8Var = dm8Var.a;
            sb.append((int) b);
            ne3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(dm8Var, rect)) {
                rect.setEmpty();
            }
            this.f = dm8Var;
            em8 em8Var = null;
            this.e = null;
            this.o = true;
            dm8Var.d = dm8Var.c;
            if (dm8Var.e == null) {
                view = am8Var.M(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            v76 v76Var = this.d;
            if (v76Var != null && !z) {
                v76Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                am8Var.s0(view);
            } else if (dm8Var.c == 1 && (ep4Var = dm8Var.e) != null) {
                em8 em8Var2 = ep4Var.l;
                ep4Var.l = null;
                ep4Var.d();
                ep4Var.m();
                if (em8Var2 != null) {
                    am.E2(em8Var2);
                }
                this.c.a(em8Var2, rect);
                em8Var = em8Var2;
            } else {
                em8Var = new em8(this.b);
                this.c.a(em8Var, rect);
                am8Var.T(em8Var);
            }
            this.c.bringToFront();
            this.g = em8Var;
            this.h = view;
            dm8Var.c = (byte) 2;
            k(dm8Var);
        }
    }

    public final void j() {
        dm8 dm8Var;
        boolean z;
        boolean z2;
        ep4 ep4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            dm8 dm8Var2 = this.f;
            if (dm8Var2 != null) {
                if (!this.o) {
                    a(dm8Var2);
                }
                k(this.f);
                return;
            }
            if (x4f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        dm8Var = (dm8) arrayList.get(size);
                        if (dm8Var.a.U() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        am8 am8Var = dm8Var.a;
                        if (z3 && dm8Var.c == 0 && am8Var.R() == null && am8Var.S() && am8Var.a0()) {
                            break;
                        }
                        size--;
                    } else {
                        dm8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            dm8 dm8Var3 = (dm8) arrayList.get(size2);
                            if (dm8Var3.a.U() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            am8 am8Var2 = dm8Var3.a;
                            if (z2 && dm8Var3.c == 1 && am8Var2.a0() && ((ep4Var = dm8Var3.e) == null ? !(!dm8Var3.g || dm8Var3.h) : !(ep4Var.g || ep4Var.m != null)) && (dm8Var == null || am8Var2.p() > dm8Var.a.p())) {
                                dm8Var = dm8Var3;
                            }
                        }
                        if (dm8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                dm8 dm8Var4 = (dm8) arrayList.get(size3);
                                if (dm8Var4.a.U() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                am8 am8Var3 = dm8Var4.a;
                                if (z && dm8Var4.c == 0 && am8Var3.j0() && am8Var3.a0() && (dm8Var == null || am8Var3.p() > dm8Var.a.p())) {
                                    dm8Var = dm8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                dm8Var = null;
            }
            this.e = dm8Var;
            if (dm8Var != null) {
                this.j = true;
                a(dm8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                am.a3(this.b);
            }
            h();
        }
    }

    public final void k(dm8 dm8Var) {
        un8 un8Var;
        if (dm8Var != null) {
            un8Var = dm8Var.a.e0();
        } else {
            un8Var = null;
        }
        if (un8Var == null) {
            h();
            return;
        }
        f27 f27Var = this.k;
        if (f27Var != null) {
            e37 e37Var = f27Var.a;
            e37Var.t();
            if (e37Var.t.a == un8Var) {
                return;
            }
        }
        h();
        try {
            z17 z17Var = new z17(this.b, un8Var);
            z17Var.c = "utils-pip-media-session";
            this.k = z17Var.a();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
