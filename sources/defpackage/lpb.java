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
public final class lpb {
    public final pe3 a;
    public LaunchActivity b;
    public opb c;
    public x76 d;
    public nm8 e;
    public nm8 f;
    public om8 g;
    public View h;
    public boolean i;
    public boolean j;
    public r27 k;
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

    public lpb(pe3 pe3Var) {
        this.a = pe3Var;
    }

    public final void a(nm8 nm8Var) {
        PictureInPictureParams b = b(nm8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        bm.t3(this.b, b);
    }

    public final PictureInPictureParams b(nm8 nm8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int Z = nm8Var.a.Z();
        km8 km8Var = nm8Var.a;
        int x0 = km8Var.x0();
        if (Z > 0 && x0 > 0) {
            float f = Z / x0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(Z, x0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = nm8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(nm8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        km8Var.B0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            jm8 jm8Var = (jm8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) jm8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, jm8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, jm8Var.b);
            String str = jm8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(jm8Var.d);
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
            if (i4 >= 31 && nm8Var.c != 2) {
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
                mf4.g(e, true);
            }
        }
        opb opbVar = this.c;
        if (opbVar != null) {
            bm.E2(opbVar);
            this.c = null;
        }
        x76 x76Var = this.d;
        if (x76Var != null) {
            x76Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpb.d():void");
    }

    public final boolean e(nm8 nm8Var, Rect rect) {
        if (this.b != null) {
            if (nm8Var.g()) {
                gp4 gp4Var = nm8Var.e;
                RectF rectF = this.l;
                gp4Var.g(rectF);
                rectF.round(rect);
            } else {
                nm8Var.a.N(rect);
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
        nm8 nm8Var;
        if (Build.VERSION.SDK_INT >= 35 && js8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (nm8Var = this.e) != null) {
            i(nm8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            nm8 nm8Var = this.e;
            if (nm8Var != null) {
                PictureInPictureParams b = b(nm8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        r27 r27Var = this.k;
        if (r27Var != null) {
            try {
                synchronized (r27.c) {
                    r27.d.remove(r27Var.a.i);
                }
                r27Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(nm8 nm8Var) {
        View view;
        boolean z;
        gp4 gp4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = nm8Var.c;
            km8 km8Var = nm8Var.a;
            sb.append((int) b);
            pe3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(nm8Var, rect)) {
                rect.setEmpty();
            }
            this.f = nm8Var;
            om8 om8Var = null;
            this.e = null;
            this.o = true;
            nm8Var.d = nm8Var.c;
            if (nm8Var.e == null) {
                view = km8Var.O(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            x76 x76Var = this.d;
            if (x76Var != null && !z) {
                x76Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                km8Var.t0(view);
            } else if (nm8Var.c == 1 && (gp4Var = nm8Var.e) != null) {
                om8 om8Var2 = gp4Var.l;
                gp4Var.l = null;
                gp4Var.d();
                gp4Var.m();
                if (om8Var2 != null) {
                    bm.E2(om8Var2);
                }
                this.c.a(om8Var2, rect);
                om8Var = om8Var2;
            } else {
                om8Var = new om8(this.b);
                this.c.a(om8Var, rect);
                km8Var.V(om8Var);
            }
            this.c.bringToFront();
            this.g = om8Var;
            this.h = view;
            nm8Var.c = (byte) 2;
            k(nm8Var);
        }
    }

    public final void j() {
        nm8 nm8Var;
        boolean z;
        boolean z2;
        gp4 gp4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            nm8 nm8Var2 = this.f;
            if (nm8Var2 != null) {
                if (!this.o) {
                    a(nm8Var2);
                }
                k(this.f);
                return;
            }
            if (g5f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        nm8Var = (nm8) arrayList.get(size);
                        if (nm8Var.a.W() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        km8 km8Var = nm8Var.a;
                        if (z3 && nm8Var.c == 0 && km8Var.T() == null && km8Var.U() && km8Var.d0()) {
                            break;
                        }
                        size--;
                    } else {
                        nm8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            nm8 nm8Var3 = (nm8) arrayList.get(size2);
                            if (nm8Var3.a.W() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            km8 km8Var2 = nm8Var3.a;
                            if (z2 && nm8Var3.c == 1 && km8Var2.d0() && ((gp4Var = nm8Var3.e) == null ? !(!nm8Var3.g || nm8Var3.h) : !(gp4Var.g || gp4Var.m != null)) && (nm8Var == null || km8Var2.q() > nm8Var.a.q())) {
                                nm8Var = nm8Var3;
                            }
                        }
                        if (nm8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                nm8 nm8Var4 = (nm8) arrayList.get(size3);
                                if (nm8Var4.a.W() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                km8 km8Var3 = nm8Var4.a;
                                if (z && nm8Var4.c == 0 && km8Var3.k0() && km8Var3.d0() && (nm8Var == null || km8Var3.q() > nm8Var.a.q())) {
                                    nm8Var = nm8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                nm8Var = null;
            }
            this.e = nm8Var;
            if (nm8Var != null) {
                this.j = true;
                a(nm8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                bm.a3(this.b);
            }
            h();
        }
    }

    public final void k(nm8 nm8Var) {
        eo8 eo8Var;
        if (nm8Var != null) {
            eo8Var = nm8Var.a.h0();
        } else {
            eo8Var = null;
        }
        if (eo8Var == null) {
            h();
            return;
        }
        r27 r27Var = this.k;
        if (r27Var != null) {
            q37 q37Var = r27Var.a;
            q37Var.t();
            if (q37Var.t.a == eo8Var) {
                return;
            }
        }
        h();
        try {
            l27 l27Var = new l27(this.b, eo8Var);
            l27Var.c = "utils-pip-media-session";
            this.k = l27Var.a();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
