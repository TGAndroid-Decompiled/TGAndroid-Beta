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
public final class drb {
    public final bf3 a;
    public LaunchActivity b;
    public grb c;
    public u86 d;
    public hn8 e;
    public hn8 f;
    public in8 g;
    public View h;
    public boolean i;
    public boolean j;
    public d37 k;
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

    public drb(bf3 bf3Var) {
        this.a = bf3Var;
    }

    public final void a(hn8 hn8Var) {
        PictureInPictureParams b = b(hn8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        bm.t3(this.b, b);
    }

    public final PictureInPictureParams b(hn8 hn8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = al.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int U0 = hn8Var.a.U0();
        en8 en8Var = hn8Var.a;
        int R1 = en8Var.R1();
        if (U0 > 0 && R1 > 0) {
            float f = U0 / R1;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(U0, R1);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = hn8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(hn8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        en8Var.m2(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            dn8 dn8Var = (dn8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) dn8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, dn8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, dn8Var.b);
            String str = dn8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(dn8Var.d);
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
            if (i4 >= 31 && hn8Var.c != 2) {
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
                cg4.g(e, true);
            }
        }
        grb grbVar = this.c;
        if (grbVar != null) {
            bm.E2(grbVar);
            this.c = null;
        }
        u86 u86Var = this.d;
        if (u86Var != null) {
            u86Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.drb.d():void");
    }

    public final boolean e(hn8 hn8Var, Rect rect) {
        if (this.b != null) {
            if (hn8Var.g()) {
                up4 up4Var = hn8Var.e;
                RectF rectF = this.l;
                up4Var.g(rectF);
                rectF.round(rect);
            } else {
                hn8Var.a.p0(rect);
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
        hn8 hn8Var;
        if (Build.VERSION.SDK_INT >= 35 && dt8.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (hn8Var = this.e) != null) {
            i(hn8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            hn8 hn8Var = this.e;
            if (hn8Var != null) {
                PictureInPictureParams b = b(hn8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        d37 d37Var = this.k;
        if (d37Var != null) {
            try {
                synchronized (d37.c) {
                    d37.d.remove(d37Var.a.i);
                }
                d37Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(hn8 hn8Var) {
        View view;
        boolean z;
        up4 up4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = hn8Var.c;
            en8 en8Var = hn8Var.a;
            sb.append((int) b);
            bf3.h(sb.toString());
            Rect rect = new Rect();
            if (!e(hn8Var, rect)) {
                rect.setEmpty();
            }
            this.f = hn8Var;
            in8 in8Var = null;
            this.e = null;
            this.o = true;
            hn8Var.d = hn8Var.c;
            if (hn8Var.e == null) {
                view = en8Var.r0(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            u86 u86Var = this.d;
            if (u86Var != null && !z) {
                u86Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                en8Var.K1(view);
            } else if (hn8Var.c == 1 && (up4Var = hn8Var.e) != null) {
                in8 in8Var2 = up4Var.l;
                up4Var.l = null;
                up4Var.d();
                up4Var.m();
                if (in8Var2 != null) {
                    bm.E2(in8Var2);
                }
                this.c.a(in8Var2, rect);
                in8Var = in8Var2;
            } else {
                in8Var = new in8(this.b);
                this.c.a(in8Var, rect);
                en8Var.K0(in8Var);
            }
            this.c.bringToFront();
            this.g = in8Var;
            this.h = view;
            hn8Var.c = (byte) 2;
            k(hn8Var);
        }
    }

    public final void j() {
        hn8 hn8Var;
        boolean z;
        boolean z2;
        up4 up4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            hn8 hn8Var2 = this.f;
            if (hn8Var2 != null) {
                if (!this.o) {
                    a(hn8Var2);
                }
                k(this.f);
                return;
            }
            if (f7f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        hn8Var = (hn8) arrayList.get(size);
                        if (hn8Var.a.L0() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        en8 en8Var = hn8Var.a;
                        if (z3 && hn8Var.c == 0 && en8Var.E0() == null && en8Var.J0() && en8Var.d1()) {
                            break;
                        }
                        size--;
                    } else {
                        hn8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            hn8 hn8Var3 = (hn8) arrayList.get(size2);
                            if (hn8Var3.a.L0() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            en8 en8Var2 = hn8Var3.a;
                            if (z2 && hn8Var3.c == 1 && en8Var2.d1() && ((up4Var = hn8Var3.e) == null ? !(!hn8Var3.g || hn8Var3.h) : !(up4Var.g || up4Var.m != null)) && (hn8Var == null || en8Var2.v() > hn8Var.a.v())) {
                                hn8Var = hn8Var3;
                            }
                        }
                        if (hn8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                hn8 hn8Var4 = (hn8) arrayList.get(size3);
                                if (hn8Var4.a.L0() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                en8 en8Var3 = hn8Var4.a;
                                if (z && hn8Var4.c == 0 && en8Var3.r1() && en8Var3.d1() && (hn8Var == null || en8Var3.v() > hn8Var.a.v())) {
                                    hn8Var = hn8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                hn8Var = null;
            }
            this.e = hn8Var;
            if (hn8Var != null) {
                this.j = true;
                a(hn8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                bm.a3(this.b);
            }
            h();
        }
    }

    public final void k(hn8 hn8Var) {
        yo8 yo8Var;
        if (hn8Var != null) {
            yo8Var = hn8Var.a.m1();
        } else {
            yo8Var = null;
        }
        if (yo8Var == null) {
            h();
            return;
        }
        d37 d37Var = this.k;
        if (d37Var != null) {
            e47 e47Var = d37Var.a;
            e47Var.t();
            if (e47Var.t.a == yo8Var) {
                return;
            }
        }
        h();
        try {
            x27 x27Var = new x27(this.b, yo8Var);
            x27Var.c = "utils-pip-media-session";
            this.k = x27Var.a();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
