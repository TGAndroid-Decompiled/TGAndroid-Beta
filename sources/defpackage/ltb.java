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
public final class ltb {
    public final xe3 a;
    public LaunchActivity b;
    public otb c;
    public i96 d;
    public zo8 e;
    public zo8 f;
    public ap8 g;
    public View h;
    public boolean i;
    public boolean j;
    public i47 k;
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
    public final uk v = new uk(this, (byte) 13);

    public ltb(xe3 xe3Var) {
        this.a = xe3Var;
    }

    public final void a(zo8 zo8Var) {
        PictureInPictureParams b = b(zo8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        bm.u3(this.b, b);
    }

    public final PictureInPictureParams b(zo8 zo8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int X = zo8Var.a.X();
        wo8 wo8Var = zo8Var.a;
        int n0 = wo8Var.n0();
        if (X > 0 && n0 > 0) {
            float f = X / n0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(X, n0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = zo8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(zo8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        wo8Var.q0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            vo8 vo8Var = (vo8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) vo8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, vo8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, vo8Var.b);
            String str = vo8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(vo8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            uk ukVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(ukVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(ukVar, intentFilter);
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
            if (i4 >= 31 && zo8Var.c != 2) {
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
                zf4.g(e, true);
            }
        }
        otb otbVar = this.c;
        if (otbVar != null) {
            bm.F2(otbVar);
            this.c = null;
        }
        i96 i96Var = this.d;
        if (i96Var != null) {
            i96Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ltb.d():void");
    }

    public final boolean e(zo8 zo8Var, Rect rect) {
        if (this.b != null) {
            if (zo8Var.g()) {
                tp4 tp4Var = zo8Var.e;
                RectF rectF = this.l;
                tp4Var.g(rectF);
                rectF.round(rect);
            } else {
                zo8Var.a.H(rect);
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
        zo8 zo8Var;
        if (Build.VERSION.SDK_INT >= 35 && vu8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (zo8Var = this.e) != null) {
            i(zo8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            zo8 zo8Var = this.e;
            if (zo8Var != null) {
                PictureInPictureParams b = b(zo8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        i47 i47Var = this.k;
        if (i47Var != null) {
            try {
                synchronized (i47.c) {
                    i47.d.remove(i47Var.a.i);
                }
                i47Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(zo8 zo8Var) {
        View view;
        boolean z;
        tp4 tp4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = zo8Var.c;
            wo8 wo8Var = zo8Var.a;
            sb.append((int) b);
            xe3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(zo8Var, rect)) {
                rect.setEmpty();
            }
            this.f = zo8Var;
            ap8 ap8Var = null;
            this.e = null;
            this.o = true;
            zo8Var.d = zo8Var.c;
            if (zo8Var.e == null) {
                view = wo8Var.J(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            i96 i96Var = this.d;
            if (i96Var != null && !z) {
                i96Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                wo8Var.h0(view);
            } else if (zo8Var.c == 1 && (tp4Var = zo8Var.e) != null) {
                ap8 ap8Var2 = tp4Var.l;
                tp4Var.l = null;
                tp4Var.d();
                tp4Var.m();
                if (ap8Var2 != null) {
                    bm.F2(ap8Var2);
                }
                this.c.a(ap8Var2, rect);
                ap8Var = ap8Var2;
            } else {
                ap8Var = new ap8(this.b);
                this.c.a(ap8Var, rect);
                wo8Var.R(ap8Var);
            }
            this.c.bringToFront();
            this.g = ap8Var;
            this.h = view;
            zo8Var.c = (byte) 2;
            k(zo8Var);
        }
    }

    public final void j() {
        zo8 zo8Var;
        boolean z;
        boolean z2;
        tp4 tp4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            zo8 zo8Var2 = this.f;
            if (zo8Var2 != null) {
                if (!this.o) {
                    a(zo8Var2);
                }
                k(this.f);
                return;
            }
            if (jaf.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        zo8Var = (zo8) arrayList.get(size);
                        if (zo8Var.a.S() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wo8 wo8Var = zo8Var.a;
                        if (z3 && zo8Var.c == 0 && wo8Var.O() == null && wo8Var.P() && wo8Var.a0()) {
                            break;
                        }
                        size--;
                    } else {
                        zo8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            zo8 zo8Var3 = (zo8) arrayList.get(size2);
                            if (zo8Var3.a.S() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            wo8 wo8Var2 = zo8Var3.a;
                            if (z2 && zo8Var3.c == 1 && wo8Var2.a0() && ((tp4Var = zo8Var3.e) == null ? !(!zo8Var3.g || zo8Var3.h) : !(tp4Var.g || tp4Var.m != null)) && (zo8Var == null || wo8Var2.n() > zo8Var.a.n())) {
                                zo8Var = zo8Var3;
                            }
                        }
                        if (zo8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                zo8 zo8Var4 = (zo8) arrayList.get(size3);
                                if (zo8Var4.a.S() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                wo8 wo8Var3 = zo8Var4.a;
                                if (z && zo8Var4.c == 0 && wo8Var3.f0() && wo8Var3.a0() && (zo8Var == null || wo8Var3.n() > zo8Var.a.n())) {
                                    zo8Var = zo8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                zo8Var = null;
            }
            this.e = zo8Var;
            if (zo8Var != null) {
                this.j = true;
                a(zo8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                bm.b3(this.b);
            }
            h();
        }
    }

    public final void k(zo8 zo8Var) {
        qq8 qq8Var;
        if (zo8Var != null) {
            qq8Var = zo8Var.a.d0();
        } else {
            qq8Var = null;
        }
        if (qq8Var == null) {
            h();
            return;
        }
        i47 i47Var = this.k;
        if (i47Var != null) {
            i57 i57Var = i47Var.a;
            i57Var.t();
            if (i57Var.t.a == qq8Var) {
                return;
            }
        }
        h();
        try {
            c47 c47Var = new c47(this.b, qq8Var);
            c47Var.c = "utils-pip-media-session";
            this.k = c47Var.a();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
