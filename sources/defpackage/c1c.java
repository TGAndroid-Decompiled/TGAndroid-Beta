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
public final class c1c {
    public final rh3 a;
    public LaunchActivity b;
    public f1c c;
    public bf6 d;
    public hv8 e;
    public hv8 f;
    public iv8 g;
    public View h;
    public boolean i;
    public boolean j;
    public ba7 k;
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
    public final tl v = new tl(this, (byte) 13);

    public c1c(rh3 rh3Var) {
        this.a = rh3Var;
    }

    public final void a(hv8 hv8Var) {
        PictureInPictureParams b = b(hv8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        an.v3(this.b, b);
    }

    public final PictureInPictureParams b(hv8 hv8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = zl.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int R = hv8Var.a.R();
        ev8 ev8Var = hv8Var.a;
        int q0 = ev8Var.q0();
        if (R > 0 && q0 > 0) {
            float f = R / q0;
            if (f < 0.45f) {
                rational = new Rational(45, 100);
            } else if (f > 2.35f) {
                rational = new Rational(235, 100);
            } else {
                rational = new Rational(R, q0);
            }
            c.setAspectRatio(rational);
            sb.append(rational);
        }
        byte b = hv8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(hv8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        ev8Var.w0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            dv8 dv8Var = (dv8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) dv8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, dv8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, dv8Var.b);
            String str = dv8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(dv8Var.d);
            arrayList.add(remoteAction);
        }
        arrayList2.clear();
        if (!arrayList.isEmpty() && !this.u) {
            this.u = true;
            IntentFilter intentFilter = new IntentFilter("org.telegram.utils.pip.ACTION");
            int i2 = Build.VERSION.SDK_INT;
            LaunchActivity launchActivity = this.b;
            tl tlVar = this.v;
            if (i2 >= 33) {
                launchActivity.registerReceiver(tlVar, intentFilter, 4);
            } else {
                launchActivity.registerReceiver(tlVar, intentFilter);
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
            if (i4 >= 31 && hv8Var.c != 2) {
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
                mk4.g(e, true);
            }
        }
        f1c f1cVar = this.c;
        if (f1cVar != null) {
            an.F2(f1cVar);
            this.c = null;
        }
        bf6 bf6Var = this.d;
        if (bf6Var != null) {
            bf6Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1c.d():void");
    }

    public final boolean e(hv8 hv8Var, Rect rect) {
        if (this.b != null) {
            if (hv8Var.g()) {
                mu4 mu4Var = hv8Var.e;
                RectF rectF = this.l;
                mu4Var.g(rectF);
                rectF.round(rect);
            } else {
                hv8Var.a.E(rect);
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
        hv8 hv8Var;
        if (Build.VERSION.SDK_INT >= 35 && g19.B(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (hv8Var = this.e) != null) {
            i(hv8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            hv8 hv8Var = this.e;
            if (hv8Var != null) {
                PictureInPictureParams b = b(hv8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        ba7 ba7Var = this.k;
        if (ba7Var != null) {
            try {
                synchronized (ba7.c) {
                    ba7.d.remove(ba7Var.a.i);
                }
                ba7Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(hv8 hv8Var) {
        View view;
        boolean z;
        mu4 mu4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = hv8Var.c;
            ev8 ev8Var = hv8Var.a;
            sb.append((int) b);
            rh3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(hv8Var, rect)) {
                rect.setEmpty();
            }
            this.f = hv8Var;
            iv8 iv8Var = null;
            this.e = null;
            this.o = true;
            hv8Var.d = hv8Var.c;
            if (hv8Var.e == null) {
                view = ev8Var.F(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            bf6 bf6Var = this.d;
            if (bf6Var != null && !z) {
                bf6Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                ev8Var.i0(view);
            } else if (hv8Var.c == 1 && (mu4Var = hv8Var.e) != null) {
                iv8 iv8Var2 = mu4Var.m;
                mu4Var.m = null;
                mu4Var.d();
                mu4Var.m();
                if (iv8Var2 != null) {
                    an.F2(iv8Var2);
                }
                this.c.a(iv8Var2, rect);
                iv8Var = iv8Var2;
            } else {
                iv8Var = new iv8(this.b);
                this.c.a(iv8Var, rect);
                ev8Var.M(iv8Var);
            }
            this.c.bringToFront();
            this.g = iv8Var;
            this.h = view;
            hv8Var.c = (byte) 2;
            k(hv8Var);
        }
    }

    public final void j() {
        hv8 hv8Var;
        boolean z;
        boolean z2;
        mu4 mu4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            hv8 hv8Var2 = this.f;
            if (hv8Var2 != null) {
                if (!this.o) {
                    a(hv8Var2);
                }
                k(this.f);
                return;
            }
            if (b4h.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        hv8Var = (hv8) arrayList.get(size);
                        if (hv8Var.a.N() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ev8 ev8Var = hv8Var.a;
                        if (z3 && hv8Var.c == 0 && ev8Var.J() == null && ev8Var.L() && ev8Var.U()) {
                            break;
                        }
                        size--;
                    } else {
                        hv8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            hv8 hv8Var3 = (hv8) arrayList.get(size2);
                            if (hv8Var3.a.N() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ev8 ev8Var2 = hv8Var3.a;
                            if (z2 && hv8Var3.c == 1 && ev8Var2.U() && ((mu4Var = hv8Var3.e) == null ? !(!hv8Var3.g || hv8Var3.h) : !(mu4Var.h || mu4Var.n != null)) && (hv8Var == null || ev8Var2.p() > hv8Var.a.p())) {
                                hv8Var = hv8Var3;
                            }
                        }
                        if (hv8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                hv8 hv8Var4 = (hv8) arrayList.get(size3);
                                if (hv8Var4.a.N() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ev8 ev8Var3 = hv8Var4.a;
                                if (z && hv8Var4.c == 0 && ev8Var3.a0() && ev8Var3.U() && (hv8Var == null || ev8Var3.p() > hv8Var.a.p())) {
                                    hv8Var = hv8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                hv8Var = null;
            }
            this.e = hv8Var;
            if (hv8Var != null) {
                this.j = true;
                a(hv8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                an.c3(this.b);
            }
            h();
        }
    }

    public final void k(hv8 hv8Var) {
        zw8 zw8Var;
        if (hv8Var != null) {
            zw8Var = hv8Var.a.X();
        } else {
            zw8Var = null;
        }
        if (zw8Var == null) {
            h();
            return;
        }
        ba7 ba7Var = this.k;
        if (ba7Var != null) {
            ab7 ab7Var = ba7Var.a;
            ab7Var.t();
            if (ab7Var.t.a == zw8Var) {
                return;
            }
        }
        h();
        try {
            v97 v97Var = new v97(this.b, zw8Var);
            v97Var.c = "utils-pip-media-session";
            this.k = v97Var.a();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
