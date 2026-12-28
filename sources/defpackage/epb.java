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
public final class epb {
    public final we3 a;
    public LaunchActivity b;
    public hpb c;
    public z86 d;
    public xm8 e;
    public xm8 f;
    public ym8 g;
    public View h;
    public boolean i;
    public boolean j;
    public e37 k;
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

    public epb(we3 we3Var) {
        this.a = we3Var;
    }

    public final void a(xm8 xm8Var) {
        PictureInPictureParams b = b(xm8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        nm.v3(this.b, b);
    }

    public final PictureInPictureParams b(xm8 xm8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = ml.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int L = xm8Var.a.L();
        um8 um8Var = xm8Var.a;
        int Z = um8Var.Z();
        if (L > 0 && Z > 0) {
            float f = L / Z;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(L, Z);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = xm8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(xm8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        um8Var.d0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            tm8 tm8Var = (tm8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) tm8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, tm8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, tm8Var.b);
            String str = tm8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(tm8Var.d);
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
            if (i4 >= 31 && xm8Var.c != 2) {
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
                tg4.g(e, true);
            }
        }
        hpb hpbVar = this.c;
        if (hpbVar != null) {
            nm.F2(hpbVar);
            this.c = null;
        }
        z86 z86Var = this.d;
        if (z86Var != null) {
            z86Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.epb.d():void");
    }

    public final boolean e(xm8 xm8Var, Rect rect) {
        if (this.b != null) {
            if (xm8Var.g()) {
                oq4 oq4Var = xm8Var.e;
                RectF rectF = this.l;
                oq4Var.g(rectF);
                rectF.round(rect);
            } else {
                xm8Var.a.B(rect);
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
        xm8 xm8Var;
        if (Build.VERSION.SDK_INT >= 35 && vs8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (xm8Var = this.e) != null) {
            i(xm8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            xm8 xm8Var = this.e;
            if (xm8Var != null) {
                PictureInPictureParams b = b(xm8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        e37 e37Var = this.k;
        if (e37Var != null) {
            try {
                synchronized (e37.c) {
                    e37.d.remove(e37Var.a.i);
                }
                e37Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(xm8 xm8Var) {
        View view;
        boolean z;
        oq4 oq4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = xm8Var.c;
            um8 um8Var = xm8Var.a;
            sb.append((int) b);
            we3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(xm8Var, rect)) {
                rect.setEmpty();
            }
            this.f = xm8Var;
            ym8 ym8Var = null;
            this.e = null;
            this.o = true;
            xm8Var.d = xm8Var.c;
            if (xm8Var.e == null) {
                view = um8Var.C(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            z86 z86Var = this.d;
            if (z86Var != null && !z) {
                z86Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                um8Var.X(view);
            } else if (xm8Var.c == 1 && (oq4Var = xm8Var.e) != null) {
                ym8 ym8Var2 = oq4Var.m;
                oq4Var.m = null;
                oq4Var.d();
                oq4Var.m();
                if (ym8Var2 != null) {
                    nm.F2(ym8Var2);
                }
                this.c.a(ym8Var2, rect);
                ym8Var = ym8Var2;
            } else {
                ym8Var = new ym8(this.b);
                this.c.a(ym8Var, rect);
                um8Var.I(ym8Var);
            }
            this.c.bringToFront();
            this.g = ym8Var;
            this.h = view;
            xm8Var.c = (byte) 2;
            k(xm8Var);
        }
    }

    public final void j() {
        xm8 xm8Var;
        boolean z;
        boolean z2;
        oq4 oq4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            xm8 xm8Var2 = this.f;
            if (xm8Var2 != null) {
                if (!this.o) {
                    a(xm8Var2);
                }
                k(this.f);
                return;
            }
            if (ruh.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        xm8Var = (xm8) arrayList.get(size);
                        if (xm8Var.a.J() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        um8 um8Var = xm8Var.a;
                        if (z3 && xm8Var.c == 0 && um8Var.G() == null && um8Var.H() && um8Var.P()) {
                            break;
                        }
                        size--;
                    } else {
                        xm8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            xm8 xm8Var3 = (xm8) arrayList.get(size2);
                            if (xm8Var3.a.J() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            um8 um8Var2 = xm8Var3.a;
                            if (z2 && xm8Var3.c == 1 && um8Var2.P() && ((oq4Var = xm8Var3.e) == null ? !(!xm8Var3.g || xm8Var3.h) : !(oq4Var.h || oq4Var.n != null)) && (xm8Var == null || um8Var2.q() > xm8Var.a.q())) {
                                xm8Var = xm8Var3;
                            }
                        }
                        if (xm8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                xm8 xm8Var4 = (xm8) arrayList.get(size3);
                                if (xm8Var4.a.J() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                um8 um8Var3 = xm8Var4.a;
                                if (z && xm8Var4.c == 0 && um8Var3.T() && um8Var3.P() && (xm8Var == null || um8Var3.q() > xm8Var.a.q())) {
                                    xm8Var = xm8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                xm8Var = null;
            }
            this.e = xm8Var;
            if (xm8Var != null) {
                this.j = true;
                a(xm8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                nm.c3(this.b);
            }
            h();
        }
    }

    public final void k(xm8 xm8Var) {
        po8 po8Var;
        if (xm8Var != null) {
            po8Var = xm8Var.a.S();
        } else {
            po8Var = null;
        }
        if (po8Var == null) {
            h();
            return;
        }
        e37 e37Var = this.k;
        if (e37Var != null) {
            d47 d47Var = e37Var.a;
            d47Var.t();
            if (d47Var.t.a == po8Var) {
                return;
            }
        }
        h();
        try {
            y27 y27Var = new y27(this.b, po8Var);
            y27Var.c = "utils-pip-media-session";
            this.k = y27Var.a();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
