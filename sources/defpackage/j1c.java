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
public final class j1c {
    public final zh3 a;
    public LaunchActivity b;
    public m1c c;
    public jf6 d;
    public lv8 e;
    public lv8 f;
    public mv8 g;
    public View h;
    public boolean i;
    public boolean j;
    public ja7 k;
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
    public final vl v = new vl(this, (byte) 13);

    public j1c(zh3 zh3Var) {
        this.a = zh3Var;
    }

    public final void a(lv8 lv8Var) {
        PictureInPictureParams b = b(lv8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        cn.u3(this.b, b);
    }

    public final PictureInPictureParams b(lv8 lv8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = bm.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int Y = lv8Var.a.Y();
        iv8 iv8Var = lv8Var.a;
        int p0 = iv8Var.p0();
        if (Y > 0 && p0 > 0) {
            float f = Y / p0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(Y, p0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = lv8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(lv8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        iv8Var.u0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            hv8 hv8Var = (hv8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) hv8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, hv8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, hv8Var.b);
            String str = hv8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(hv8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            vl vlVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(vlVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(vlVar, intentFilter);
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
            if (i4 >= 31 && lv8Var.c != 2) {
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
                tk4.g(e, true);
            }
        }
        m1c m1cVar = this.c;
        if (m1cVar != null) {
            cn.F2(m1cVar);
            this.c = null;
        }
        jf6 jf6Var = this.d;
        if (jf6Var != null) {
            jf6Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j1c.d():void");
    }

    public final boolean e(lv8 lv8Var, Rect rect) {
        if (this.b != null) {
            if (lv8Var.g()) {
                su4 su4Var = lv8Var.e;
                RectF rectF = this.l;
                su4Var.g(rectF);
                rectF.round(rect);
            } else {
                lv8Var.a.E(rect);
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
        lv8 lv8Var;
        if (Build.VERSION.SDK_INT >= 35 && j19.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (lv8Var = this.e) != null) {
            i(lv8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            lv8 lv8Var = this.e;
            if (lv8Var != null) {
                PictureInPictureParams b = b(lv8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        ja7 ja7Var = this.k;
        if (ja7Var != null) {
            try {
                synchronized (ja7.c) {
                    ja7.d.remove(ja7Var.a.i);
                }
                ja7Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(lv8 lv8Var) {
        View view;
        boolean z;
        su4 su4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = lv8Var.c;
            iv8 iv8Var = lv8Var.a;
            sb.append((int) b);
            zh3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(lv8Var, rect)) {
                rect.setEmpty();
            }
            this.f = lv8Var;
            mv8 mv8Var = null;
            this.e = null;
            this.o = true;
            lv8Var.d = lv8Var.c;
            if (lv8Var.e == null) {
                view = iv8Var.H(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            jf6 jf6Var = this.d;
            if (jf6Var != null && !z) {
                jf6Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                iv8Var.j0(view);
            } else if (lv8Var.c == 1 && (su4Var = lv8Var.e) != null) {
                mv8 mv8Var2 = su4Var.m;
                su4Var.m = null;
                su4Var.d();
                su4Var.m();
                if (mv8Var2 != null) {
                    cn.F2(mv8Var2);
                }
                this.c.a(mv8Var2, rect);
                mv8Var = mv8Var2;
            } else {
                mv8Var = new mv8(this.b);
                this.c.a(mv8Var, rect);
                iv8Var.S(mv8Var);
            }
            this.c.bringToFront();
            this.g = mv8Var;
            this.h = view;
            lv8Var.c = (byte) 2;
            k(lv8Var);
        }
    }

    public final void j() {
        lv8 lv8Var;
        boolean z;
        boolean z2;
        su4 su4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            lv8 lv8Var2 = this.f;
            if (lv8Var2 != null) {
                if (!this.o) {
                    a(lv8Var2);
                }
                k(this.f);
                return;
            }
            if (jkf.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        lv8Var = (lv8) arrayList.get(size);
                        if (lv8Var.a.T() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        iv8 iv8Var = lv8Var.a;
                        if (z3 && lv8Var.c == 0 && iv8Var.Q() == null && iv8Var.R() && iv8Var.a0()) {
                            break;
                        }
                        size--;
                    } else {
                        lv8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            lv8 lv8Var3 = (lv8) arrayList.get(size2);
                            if (lv8Var3.a.T() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            iv8 iv8Var2 = lv8Var3.a;
                            if (z2 && lv8Var3.c == 1 && iv8Var2.a0() && ((su4Var = lv8Var3.e) == null ? !(!lv8Var3.g || lv8Var3.h) : !(su4Var.h || su4Var.n != null)) && (lv8Var == null || iv8Var2.p() > lv8Var.a.p())) {
                                lv8Var = lv8Var3;
                            }
                        }
                        if (lv8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                lv8 lv8Var4 = (lv8) arrayList.get(size3);
                                if (lv8Var4.a.T() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                iv8 iv8Var3 = lv8Var4.a;
                                if (z && lv8Var4.c == 0 && iv8Var3.d0() && iv8Var3.a0() && (lv8Var == null || iv8Var3.p() > lv8Var.a.p())) {
                                    lv8Var = lv8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                lv8Var = null;
            }
            this.e = lv8Var;
            if (lv8Var != null) {
                this.j = true;
                a(lv8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                cn.b3(this.b);
            }
            h();
        }
    }

    public final void k(lv8 lv8Var) {
        ex8 ex8Var;
        if (lv8Var != null) {
            ex8Var = lv8Var.a.c0();
        } else {
            ex8Var = null;
        }
        if (ex8Var == null) {
            h();
            return;
        }
        ja7 ja7Var = this.k;
        if (ja7Var != null) {
            ib7 ib7Var = ja7Var.a;
            ib7Var.t();
            if (ib7Var.t.a == ex8Var) {
                return;
            }
        }
        h();
        try {
            da7 da7Var = new da7(this.b, ex8Var);
            da7Var.c = "utils-pip-media-session";
            this.k = da7Var.a();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
