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
public final class hob {
    public final ee3 a;
    public LaunchActivity b;
    public kob c;
    public l66 d;
    public zk8 e;
    public zk8 f;
    public al8 g;
    public View h;
    public boolean i;
    public boolean j;
    public h17 k;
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
    public final ik v = new ik(this, (byte) 13);

    public hob(ee3 ee3Var) {
        this.a = ee3Var;
    }

    public final void a(zk8 zk8Var) {
        PictureInPictureParams b = b(zk8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        pl.s3(this.b, b);
    }

    public final PictureInPictureParams b(zk8 zk8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = ok.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int Q = zk8Var.a.Q();
        wk8 wk8Var = zk8Var.a;
        int n0 = wk8Var.n0();
        if (Q > 0 && n0 > 0) {
            float f = Q / n0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(Q, n0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = zk8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(zk8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        wk8Var.s0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            vk8 vk8Var = (vk8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) vk8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, vk8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, vk8Var.b);
            String str = vk8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(vk8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            ik ikVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(ikVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(ikVar, intentFilter);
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
            if (i4 >= 31 && zk8Var.c != 2) {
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
                ef4.g(e, true);
            }
        }
        kob kobVar = this.c;
        if (kobVar != null) {
            pl.D2(kobVar);
            this.c = null;
        }
        l66 l66Var = this.d;
        if (l66Var != null) {
            l66Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hob.d():void");
    }

    public final boolean e(zk8 zk8Var, Rect rect) {
        if (this.b != null) {
            if (zk8Var.g()) {
                zo4 zo4Var = zk8Var.e;
                RectF rectF = this.l;
                zo4Var.g(rectF);
                rectF.round(rect);
            } else {
                zk8Var.a.E(rect);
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
        zk8 zk8Var;
        if (Build.VERSION.SDK_INT >= 35 && xq8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (zk8Var = this.e) != null) {
            i(zk8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            zk8 zk8Var = this.e;
            if (zk8Var != null) {
                PictureInPictureParams b = b(zk8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        h17 h17Var = this.k;
        if (h17Var != null) {
            try {
                synchronized (h17.c) {
                    h17.d.remove(h17Var.a.i);
                }
                h17Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(zk8 zk8Var) {
        View view;
        boolean z;
        zo4 zo4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = zk8Var.c;
            wk8 wk8Var = zk8Var.a;
            sb.append((int) b);
            ee3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(zk8Var, rect)) {
                rect.setEmpty();
            }
            this.f = zk8Var;
            al8 al8Var = null;
            this.e = null;
            this.o = true;
            zk8Var.d = zk8Var.c;
            if (zk8Var.e == null) {
                view = wk8Var.F(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            l66 l66Var = this.d;
            if (l66Var != null && !z) {
                l66Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                wk8Var.j0(view);
            } else if (zk8Var.c == 1 && (zo4Var = zk8Var.e) != null) {
                al8 al8Var2 = zo4Var.l;
                zo4Var.l = null;
                zo4Var.d();
                zo4Var.m();
                if (al8Var2 != null) {
                    pl.D2(al8Var2);
                }
                this.c.a(al8Var2, rect);
                al8Var = al8Var2;
            } else {
                al8Var = new al8(this.b);
                this.c.a(al8Var, rect);
                wk8Var.M(al8Var);
            }
            this.c.bringToFront();
            this.g = al8Var;
            this.h = view;
            zk8Var.c = (byte) 2;
            k(zk8Var);
        }
    }

    public final void j() {
        zk8 zk8Var;
        boolean z;
        boolean z2;
        zo4 zo4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            zk8 zk8Var2 = this.f;
            if (zk8Var2 != null) {
                if (!this.o) {
                    a(zk8Var2);
                }
                k(this.f);
                return;
            }
            if (f4f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        zk8Var = (zk8) arrayList.get(size);
                        if (zk8Var.a.N() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wk8 wk8Var = zk8Var.a;
                        if (z3 && zk8Var.c == 0 && wk8Var.K() == null && wk8Var.L() && wk8Var.T()) {
                            break;
                        }
                        size--;
                    } else {
                        zk8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            zk8 zk8Var3 = (zk8) arrayList.get(size2);
                            if (zk8Var3.a.N() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            wk8 wk8Var2 = zk8Var3.a;
                            if (z2 && zk8Var3.c == 1 && wk8Var2.T() && ((zo4Var = zk8Var3.e) == null ? !(!zk8Var3.g || zk8Var3.h) : !(zo4Var.g || zo4Var.m != null)) && (zk8Var == null || wk8Var2.p() > zk8Var.a.p())) {
                                zk8Var = zk8Var3;
                            }
                        }
                        if (zk8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                zk8 zk8Var4 = (zk8) arrayList.get(size3);
                                if (zk8Var4.a.N() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                wk8 wk8Var3 = zk8Var4.a;
                                if (z && zk8Var4.c == 0 && wk8Var3.a0() && wk8Var3.T() && (zk8Var == null || wk8Var3.p() > zk8Var.a.p())) {
                                    zk8Var = zk8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                zk8Var = null;
            }
            this.e = zk8Var;
            if (zk8Var != null) {
                this.j = true;
                a(zk8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                pl.Z2(this.b);
            }
            h();
        }
    }

    public final void k(zk8 zk8Var) {
        qm8 qm8Var;
        if (zk8Var != null) {
            qm8Var = zk8Var.a.Y();
        } else {
            qm8Var = null;
        }
        if (qm8Var == null) {
            h();
            return;
        }
        h17 h17Var = this.k;
        if (h17Var != null) {
            g27 g27Var = h17Var.a;
            g27Var.t();
            if (g27Var.t.a == qm8Var) {
                return;
            }
        }
        h();
        try {
            b17 b17Var = new b17(this.b, qm8Var);
            b17Var.c = "utils-pip-media-session";
            this.k = b17Var.a();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
