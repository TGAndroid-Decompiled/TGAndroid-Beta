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
public final class hzb {
    public final vg3 a;
    public LaunchActivity b;
    public kzb c;
    public ae6 d;
    public zt8 e;
    public zt8 f;
    public au8 g;
    public View h;
    public boolean i;
    public boolean j;
    public x87 k;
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
    public final vk v = new vk(this, (byte) 13);

    public hzb(vg3 vg3Var) {
        this.a = vg3Var;
    }

    public final void a(zt8 zt8Var) {
        PictureInPictureParams b = b(zt8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        cm.t3(this.b, b);
    }

    public final PictureInPictureParams b(zt8 zt8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = bl.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int V = zt8Var.a.V();
        wt8 wt8Var = zt8Var.a;
        int i0 = wt8Var.i0();
        if (V > 0 && i0 > 0) {
            float f = V / i0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(V, i0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = zt8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(zt8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        wt8Var.q0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            vt8 vt8Var = (vt8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) vt8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, vt8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, vt8Var.b);
            String str = vt8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(vt8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            vk vkVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(vkVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(vkVar, intentFilter);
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
            if (i4 >= 31 && zt8Var.c != 2) {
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
                pj4.g(e, true);
            }
        }
        kzb kzbVar = this.c;
        if (kzbVar != null) {
            cm.E2(kzbVar);
            this.c = null;
        }
        ae6 ae6Var = this.d;
        if (ae6Var != null) {
            ae6Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzb.d():void");
    }

    public final boolean e(zt8 zt8Var, Rect rect) {
        if (this.b != null) {
            if (zt8Var.g()) {
                nt4 nt4Var = zt8Var.e;
                RectF rectF = this.l;
                nt4Var.g(rectF);
                rectF.round(rect);
            } else {
                zt8Var.a.C(rect);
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
        zt8 zt8Var;
        if (Build.VERSION.SDK_INT >= 35 && wz8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (zt8Var = this.e) != null) {
            i(zt8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            zt8 zt8Var = this.e;
            if (zt8Var != null) {
                PictureInPictureParams b = b(zt8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        x87 x87Var = this.k;
        if (x87Var != null) {
            try {
                synchronized (x87.c) {
                    x87.d.remove(x87Var.a.i);
                }
                x87Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(zt8 zt8Var) {
        View view;
        boolean z;
        nt4 nt4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = zt8Var.c;
            wt8 wt8Var = zt8Var.a;
            sb.append((int) b);
            vg3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(zt8Var, rect)) {
                rect.setEmpty();
            }
            this.f = zt8Var;
            au8 au8Var = null;
            this.e = null;
            this.o = true;
            zt8Var.d = zt8Var.c;
            if (zt8Var.e == null) {
                view = wt8Var.E(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ae6 ae6Var = this.d;
            if (ae6Var != null && !z) {
                ae6Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                wt8Var.f0(view);
            } else if (zt8Var.c == 1 && (nt4Var = zt8Var.e) != null) {
                au8 au8Var2 = nt4Var.m;
                nt4Var.m = null;
                nt4Var.d();
                nt4Var.m();
                if (au8Var2 != null) {
                    cm.E2(au8Var2);
                }
                this.c.a(au8Var2, rect);
                au8Var = au8Var2;
            } else {
                au8Var = new au8(this.b);
                this.c.a(au8Var, rect);
                wt8Var.P(au8Var);
            }
            this.c.bringToFront();
            this.g = au8Var;
            this.h = view;
            zt8Var.c = (byte) 2;
            k(zt8Var);
        }
    }

    public final void j() {
        zt8 zt8Var;
        boolean z;
        boolean z2;
        nt4 nt4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            zt8 zt8Var2 = this.f;
            if (zt8Var2 != null) {
                if (!this.o) {
                    a(zt8Var2);
                }
                k(this.f);
                return;
            }
            if (whf.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        zt8Var = (zt8) arrayList.get(size);
                        if (zt8Var.a.Q() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wt8 wt8Var = zt8Var.a;
                        if (z3 && zt8Var.c == 0 && wt8Var.L() == null && wt8Var.M() && wt8Var.X()) {
                            break;
                        }
                        size--;
                    } else {
                        zt8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            zt8 zt8Var3 = (zt8) arrayList.get(size2);
                            if (zt8Var3.a.Q() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            wt8 wt8Var2 = zt8Var3.a;
                            if (z2 && zt8Var3.c == 1 && wt8Var2.X() && ((nt4Var = zt8Var3.e) == null ? !(!zt8Var3.g || zt8Var3.h) : !(nt4Var.h || nt4Var.n != null)) && (zt8Var == null || wt8Var2.p() > zt8Var.a.p())) {
                                zt8Var = zt8Var3;
                            }
                        }
                        if (zt8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                zt8 zt8Var4 = (zt8) arrayList.get(size3);
                                if (zt8Var4.a.Q() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                wt8 wt8Var3 = zt8Var4.a;
                                if (z && zt8Var4.c == 0 && wt8Var3.a0() && wt8Var3.X() && (zt8Var == null || wt8Var3.p() > zt8Var.a.p())) {
                                    zt8Var = zt8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                zt8Var = null;
            }
            this.e = zt8Var;
            if (zt8Var != null) {
                this.j = true;
                a(zt8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                cm.a3(this.b);
            }
            h();
        }
    }

    public final void k(zt8 zt8Var) {
        rv8 rv8Var;
        if (zt8Var != null) {
            rv8Var = zt8Var.a.Z();
        } else {
            rv8Var = null;
        }
        if (rv8Var == null) {
            h();
            return;
        }
        x87 x87Var = this.k;
        if (x87Var != null) {
            w97 w97Var = x87Var.a;
            w97Var.t();
            if (w97Var.t.a == rv8Var) {
                return;
            }
        }
        h();
        try {
            r87 r87Var = new r87(this.b, rv8Var);
            r87Var.c = "utils-pip-media-session";
            this.k = r87Var.a();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
