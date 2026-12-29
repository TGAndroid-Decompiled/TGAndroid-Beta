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
public final class lrb {
    public final xe3 a;
    public LaunchActivity b;
    public orb c;
    public d96 d;
    public po8 e;
    public po8 f;
    public qo8 g;
    public View h;
    public boolean i;
    public boolean j;
    public l47 k;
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
    public final gl v = new gl(this, (byte) 13);

    public lrb(xe3 xe3Var) {
        this.a = xe3Var;
    }

    public final void a(po8 po8Var) {
        PictureInPictureParams b = b(po8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        nm.v3(this.b, b);
    }

    public final PictureInPictureParams b(po8 po8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = ml.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int L = po8Var.a.L();
        mo8 mo8Var = po8Var.a;
        int a0 = mo8Var.a0();
        if (L > 0 && a0 > 0) {
            float f = L / a0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(L, a0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = po8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(po8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        mo8Var.g0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            lo8 lo8Var = (lo8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) lo8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, lo8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, lo8Var.b);
            String str = lo8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(lo8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            gl glVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(glVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(glVar, intentFilter);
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
            if (i4 >= 31 && po8Var.c != 2) {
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
                ug4.g(e, true);
            }
        }
        orb orbVar = this.c;
        if (orbVar != null) {
            nm.F2(orbVar);
            this.c = null;
        }
        d96 d96Var = this.d;
        if (d96Var != null) {
            d96Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lrb.d():void");
    }

    public final boolean e(po8 po8Var, Rect rect) {
        if (this.b != null) {
            if (po8Var.g()) {
                pq4 pq4Var = po8Var.e;
                RectF rectF = this.l;
                pq4Var.g(rectF);
                rectF.round(rect);
            } else {
                po8Var.a.B(rect);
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
        po8 po8Var;
        if (Build.VERSION.SDK_INT >= 35 && nu8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (po8Var = this.e) != null) {
            i(po8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            po8 po8Var = this.e;
            if (po8Var != null) {
                PictureInPictureParams b = b(po8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        l47 l47Var = this.k;
        if (l47Var != null) {
            try {
                synchronized (l47.c) {
                    l47.d.remove(l47Var.a.i);
                }
                l47Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(po8 po8Var) {
        View view;
        boolean z;
        pq4 pq4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = po8Var.c;
            mo8 mo8Var = po8Var.a;
            sb.append((int) b);
            xe3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(po8Var, rect)) {
                rect.setEmpty();
            }
            this.f = po8Var;
            qo8 qo8Var = null;
            this.e = null;
            this.o = true;
            po8Var.d = po8Var.c;
            if (po8Var.e == null) {
                view = mo8Var.C(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            d96 d96Var = this.d;
            if (d96Var != null && !z) {
                d96Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                mo8Var.X(view);
            } else if (po8Var.c == 1 && (pq4Var = po8Var.e) != null) {
                qo8 qo8Var2 = pq4Var.m;
                pq4Var.m = null;
                pq4Var.d();
                pq4Var.m();
                if (qo8Var2 != null) {
                    nm.F2(qo8Var2);
                }
                this.c.a(qo8Var2, rect);
                qo8Var = qo8Var2;
            } else {
                qo8Var = new qo8(this.b);
                this.c.a(qo8Var, rect);
                mo8Var.I(qo8Var);
            }
            this.c.bringToFront();
            this.g = qo8Var;
            this.h = view;
            po8Var.c = (byte) 2;
            k(po8Var);
        }
    }

    public final void j() {
        po8 po8Var;
        boolean z;
        boolean z2;
        pq4 pq4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            po8 po8Var2 = this.f;
            if (po8Var2 != null) {
                if (!this.o) {
                    a(po8Var2);
                }
                k(this.f);
                return;
            }
            if (jyh.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        po8Var = (po8) arrayList.get(size);
                        if (po8Var.a.J() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        mo8 mo8Var = po8Var.a;
                        if (z3 && po8Var.c == 0 && mo8Var.G() == null && mo8Var.H() && mo8Var.P()) {
                            break;
                        }
                        size--;
                    } else {
                        po8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            po8 po8Var3 = (po8) arrayList.get(size2);
                            if (po8Var3.a.J() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            mo8 mo8Var2 = po8Var3.a;
                            if (z2 && po8Var3.c == 1 && mo8Var2.P() && ((pq4Var = po8Var3.e) == null ? !(!po8Var3.g || po8Var3.h) : !(pq4Var.h || pq4Var.n != null)) && (po8Var == null || mo8Var2.q() > po8Var.a.q())) {
                                po8Var = po8Var3;
                            }
                        }
                        if (po8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                po8 po8Var4 = (po8) arrayList.get(size3);
                                if (po8Var4.a.J() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                mo8 mo8Var3 = po8Var4.a;
                                if (z && po8Var4.c == 0 && mo8Var3.T() && mo8Var3.P() && (po8Var == null || mo8Var3.q() > po8Var.a.q())) {
                                    po8Var = po8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                po8Var = null;
            }
            this.e = po8Var;
            if (po8Var != null) {
                this.j = true;
                a(po8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                nm.c3(this.b);
            }
            h();
        }
    }

    public final void k(po8 po8Var) {
        hq8 hq8Var;
        if (po8Var != null) {
            hq8Var = po8Var.a.S();
        } else {
            hq8Var = null;
        }
        if (hq8Var == null) {
            h();
            return;
        }
        l47 l47Var = this.k;
        if (l47Var != null) {
            l57 l57Var = l47Var.a;
            l57Var.t();
            if (l57Var.t.a == hq8Var) {
                return;
            }
        }
        h();
        try {
            f47 f47Var = new f47(this.b, hq8Var);
            f47Var.c = "utils-pip-media-session";
            this.k = f47Var.a();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
