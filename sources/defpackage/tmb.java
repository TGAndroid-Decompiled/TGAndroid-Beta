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
public final class tmb {
    public final ee3 a;
    public LaunchActivity b;
    public wmb c;
    public a66 d;
    public rj8 e;
    public rj8 f;
    public sj8 g;
    public View h;
    public boolean i;
    public boolean j;
    public v07 k;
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
    public final hk v = new hk(this, (byte) 13);

    public tmb(ee3 ee3Var) {
        this.a = ee3Var;
    }

    public final void a(rj8 rj8Var) {
        PictureInPictureParams b = b(rj8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        ol.r3(this.b, b);
    }

    public final PictureInPictureParams b(rj8 rj8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = nk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int S = rj8Var.a.S();
        nj8 nj8Var = rj8Var.a;
        int o0 = nj8Var.o0();
        if (S > 0 && o0 > 0) {
            float f = S / o0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(S, o0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = rj8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(rj8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        nj8Var.t0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            mj8 mj8Var = (mj8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) mj8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, mj8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, mj8Var.b);
            String str = mj8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(mj8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            hk hkVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(hkVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(hkVar, intentFilter);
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
            if (i4 >= 31 && rj8Var.c != 2) {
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
                ue4.g(e, true);
            }
        }
        wmb wmbVar = this.c;
        if (wmbVar != null) {
            ol.C2(wmbVar);
            this.c = null;
        }
        a66 a66Var = this.d;
        if (a66Var != null) {
            a66Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tmb.d():void");
    }

    public final boolean e(rj8 rj8Var, Rect rect) {
        if (this.b != null) {
            if (rj8Var.g()) {
                po4 po4Var = rj8Var.e;
                RectF rectF = this.l;
                po4Var.g(rectF);
                rectF.round(rect);
            } else {
                rj8Var.a.F(rect);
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
        rj8 rj8Var;
        if (Build.VERSION.SDK_INT >= 35 && np8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (rj8Var = this.e) != null) {
            i(rj8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            rj8 rj8Var = this.e;
            if (rj8Var != null) {
                PictureInPictureParams b = b(rj8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        v07 v07Var = this.k;
        if (v07Var != null) {
            try {
                synchronized (v07.c) {
                    v07.d.remove(v07Var.a.i);
                }
                v07Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(rj8 rj8Var) {
        View view;
        boolean z;
        po4 po4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = rj8Var.c;
            nj8 nj8Var = rj8Var.a;
            sb.append((int) b);
            ee3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(rj8Var, rect)) {
                rect.setEmpty();
            }
            this.f = rj8Var;
            sj8 sj8Var = null;
            this.e = null;
            this.o = true;
            rj8Var.d = rj8Var.c;
            if (rj8Var.e == null) {
                view = nj8Var.G(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            a66 a66Var = this.d;
            if (a66Var != null && !z) {
                a66Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                nj8Var.l0(view);
            } else if (rj8Var.c == 1 && (po4Var = rj8Var.e) != null) {
                sj8 sj8Var2 = po4Var.l;
                po4Var.l = null;
                po4Var.d();
                po4Var.m();
                if (sj8Var2 != null) {
                    ol.C2(sj8Var2);
                }
                this.c.a(sj8Var2, rect);
                sj8Var = sj8Var2;
            } else {
                sj8Var = new sj8(this.b);
                this.c.a(sj8Var, rect);
                nj8Var.O(sj8Var);
            }
            this.c.bringToFront();
            this.g = sj8Var;
            this.h = view;
            rj8Var.c = (byte) 2;
            k(rj8Var);
        }
    }

    public final void j() {
        rj8 rj8Var;
        boolean z;
        boolean z2;
        po4 po4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            rj8 rj8Var2 = this.f;
            if (rj8Var2 != null) {
                if (!this.o) {
                    a(rj8Var2);
                }
                k(this.f);
                return;
            }
            if (m2f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        rj8Var = (rj8) arrayList.get(size);
                        if (rj8Var.a.P() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        nj8 nj8Var = rj8Var.a;
                        if (z3 && rj8Var.c == 0 && nj8Var.M() == null && nj8Var.N() && nj8Var.W()) {
                            break;
                        }
                        size--;
                    } else {
                        rj8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            rj8 rj8Var3 = (rj8) arrayList.get(size2);
                            if (rj8Var3.a.P() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            nj8 nj8Var2 = rj8Var3.a;
                            if (z2 && rj8Var3.c == 1 && nj8Var2.W() && ((po4Var = rj8Var3.e) == null ? !(!rj8Var3.g || rj8Var3.h) : !(po4Var.g || po4Var.m != null)) && (rj8Var == null || nj8Var2.p() > rj8Var.a.p())) {
                                rj8Var = rj8Var3;
                            }
                        }
                        if (rj8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                rj8 rj8Var4 = (rj8) arrayList.get(size3);
                                if (rj8Var4.a.P() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                nj8 nj8Var3 = rj8Var4.a;
                                if (z && rj8Var4.c == 0 && nj8Var3.c0() && nj8Var3.W() && (rj8Var == null || nj8Var3.p() > rj8Var.a.p())) {
                                    rj8Var = rj8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                rj8Var = null;
            }
            this.e = rj8Var;
            if (rj8Var != null) {
                this.j = true;
                a(rj8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                ol.Y2(this.b);
            }
            h();
        }
    }

    public final void k(rj8 rj8Var) {
        il8 il8Var;
        if (rj8Var != null) {
            il8Var = rj8Var.a.a0();
        } else {
            il8Var = null;
        }
        if (il8Var == null) {
            h();
            return;
        }
        v07 v07Var = this.k;
        if (v07Var != null) {
            u17 u17Var = v07Var.a;
            u17Var.t();
            if (u17Var.t.a == il8Var) {
                return;
            }
        }
        h();
        try {
            p07 p07Var = new p07(this.b, il8Var);
            p07Var.c = "utils-pip-media-session";
            this.k = p07Var.a();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
