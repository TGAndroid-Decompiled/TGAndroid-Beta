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
public final class ojb {
    public final oc3 a;
    public LaunchActivity b;
    public rjb c;
    public g36 d;
    public og8 e;
    public og8 f;
    public pg8 g;
    public View h;
    public boolean i;
    public boolean j;
    public dy6 k;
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

    public ojb(oc3 oc3Var) {
        this.a = oc3Var;
    }

    public final void a(og8 og8Var) {
        PictureInPictureParams b = b(og8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        gl.r3(this.b, b);
    }

    public final PictureInPictureParams b(og8 og8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = fk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int U = og8Var.a.U();
        lg8 lg8Var = og8Var.a;
        int q0 = lg8Var.q0();
        if (U > 0 && q0 > 0) {
            float f = U / q0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(U, q0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = og8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(og8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        lg8Var.u0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            kg8 kg8Var = (kg8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) kg8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, kg8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, kg8Var.b);
            String str = kg8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(kg8Var.d);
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
            if (i4 >= 31 && og8Var.c != 2) {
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
                yc4.g(e, true);
            }
        }
        rjb rjbVar = this.c;
        if (rjbVar != null) {
            gl.C2(rjbVar);
            this.c = null;
        }
        g36 g36Var = this.d;
        if (g36Var != null) {
            g36Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ojb.d():void");
    }

    public final boolean e(og8 og8Var, Rect rect) {
        if (this.b != null) {
            if (og8Var.g()) {
                um4 um4Var = og8Var.e;
                RectF rectF = this.l;
                um4Var.g(rectF);
                rectF.round(rect);
            } else {
                og8Var.a.J(rect);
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
        og8 og8Var;
        if (Build.VERSION.SDK_INT >= 35 && km8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (og8Var = this.e) != null) {
            i(og8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            og8 og8Var = this.e;
            if (og8Var != null) {
                PictureInPictureParams b = b(og8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        dy6 dy6Var = this.k;
        if (dy6Var != null) {
            try {
                synchronized (dy6.c) {
                    dy6.d.remove(dy6Var.a.i);
                }
                dy6Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(og8 og8Var) {
        View view;
        boolean z;
        um4 um4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = og8Var.c;
            lg8 lg8Var = og8Var.a;
            sb.append((int) b);
            oc3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(og8Var, rect)) {
                rect.setEmpty();
            }
            this.f = og8Var;
            pg8 pg8Var = null;
            this.e = null;
            this.o = true;
            og8Var.d = og8Var.c;
            if (og8Var.e == null) {
                view = lg8Var.K(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            g36 g36Var = this.d;
            if (g36Var != null && !z) {
                g36Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                lg8Var.o0(view);
            } else if (og8Var.c == 1 && (um4Var = og8Var.e) != null) {
                pg8 pg8Var2 = um4Var.l;
                um4Var.l = null;
                um4Var.d();
                um4Var.m();
                if (pg8Var2 != null) {
                    gl.C2(pg8Var2);
                }
                this.c.a(pg8Var2, rect);
                pg8Var = pg8Var2;
            } else {
                pg8Var = new pg8(this.b);
                this.c.a(pg8Var, rect);
                lg8Var.R(pg8Var);
            }
            this.c.bringToFront();
            this.g = pg8Var;
            this.h = view;
            og8Var.c = (byte) 2;
            k(og8Var);
        }
    }

    public final void j() {
        og8 og8Var;
        boolean z;
        boolean z2;
        um4 um4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            og8 og8Var2 = this.f;
            if (og8Var2 != null) {
                if (!this.o) {
                    a(og8Var2);
                }
                k(this.f);
                return;
            }
            if (oye.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        og8Var = (og8) arrayList.get(size);
                        if (og8Var.a.S() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lg8 lg8Var = og8Var.a;
                        if (z3 && og8Var.c == 0 && lg8Var.P() == null && lg8Var.Q() && lg8Var.X()) {
                            break;
                        }
                        size--;
                    } else {
                        og8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            og8 og8Var3 = (og8) arrayList.get(size2);
                            if (og8Var3.a.S() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            lg8 lg8Var2 = og8Var3.a;
                            if (z2 && og8Var3.c == 1 && lg8Var2.X() && ((um4Var = og8Var3.e) == null ? !(!og8Var3.g || og8Var3.h) : !(um4Var.g || um4Var.m != null)) && (og8Var == null || lg8Var2.q() > og8Var.a.q())) {
                                og8Var = og8Var3;
                            }
                        }
                        if (og8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                og8 og8Var4 = (og8) arrayList.get(size3);
                                if (og8Var4.a.S() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                lg8 lg8Var3 = og8Var4.a;
                                if (z && og8Var4.c == 0 && lg8Var3.d0() && lg8Var3.X() && (og8Var == null || lg8Var3.q() > og8Var.a.q())) {
                                    og8Var = og8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                og8Var = null;
            }
            this.e = og8Var;
            if (og8Var != null) {
                this.j = true;
                a(og8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                gl.Y2(this.b);
            }
            h();
        }
    }

    public final void k(og8 og8Var) {
        fi8 fi8Var;
        if (og8Var != null) {
            fi8Var = og8Var.a.a0();
        } else {
            fi8Var = null;
        }
        if (fi8Var == null) {
            h();
            return;
        }
        dy6 dy6Var = this.k;
        if (dy6Var != null) {
            cz6 cz6Var = dy6Var.a;
            cz6Var.t();
            if (cz6Var.t.a == fi8Var) {
                return;
            }
        }
        h();
        try {
            xx6 xx6Var = new xx6(this.b, fi8Var);
            xx6Var.c = "utils-pip-media-session";
            this.k = xx6Var.a();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
