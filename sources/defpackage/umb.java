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
public final class umb {
    public final ee3 a;
    public LaunchActivity b;
    public xmb c;
    public b66 d;
    public sj8 e;
    public sj8 f;
    public tj8 g;
    public View h;
    public boolean i;
    public boolean j;
    public w07 k;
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

    public umb(ee3 ee3Var) {
        this.a = ee3Var;
    }

    public final void a(sj8 sj8Var) {
        PictureInPictureParams b = b(sj8Var);
        String str = this.r;
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = this.r;
        ol.r3(this.b, b);
    }

    public final PictureInPictureParams b(sj8 sj8Var) {
        Rational rational;
        PictureInPictureParams.Builder c = nk.c();
        StringBuilder sb = this.s;
        boolean z = false;
        sb.setLength(0);
        int S = sj8Var.a.S();
        oj8 oj8Var = sj8Var.a;
        int o0 = oj8Var.o0();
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
        byte b = sj8Var.c;
        Rect rect = this.p;
        if (b != 2) {
            this.q = e(sj8Var, rect);
        }
        if (this.q) {
            c.setSourceRectHint(rect);
            sb.append('|');
            sb.append(rect.toShortString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        arrayList2.clear();
        oj8Var.t0(this.b.getMaxNumPictureInPictureActions(), arrayList2);
        for (int i = 0; i < arrayList2.size(); i++) {
            nj8 nj8Var = (nj8) arrayList2.get(i);
            Intent intent = new Intent("org.telegram.utils.pip.ACTION");
            intent.setPackage(this.b.getPackageName());
            intent.putExtra("action_id", (int) nj8Var.a);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b, nj8Var.a, intent, 201326592);
            Icon createWithResource = Icon.createWithResource(this.b, nj8Var.b);
            String str = nj8Var.c;
            RemoteAction remoteAction = new RemoteAction(createWithResource, str, str, broadcast);
            remoteAction.setEnabled(nj8Var.d);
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
            if (i4 >= 31 && sj8Var.c != 2) {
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
                ve4.g(e, true);
            }
        }
        xmb xmbVar = this.c;
        if (xmbVar != null) {
            ol.C2(xmbVar);
            this.c = null;
        }
        b66 b66Var = this.d;
        if (b66Var != null) {
            b66Var.a();
            this.d = null;
        }
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = false;
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.umb.d():void");
    }

    public final boolean e(sj8 sj8Var, Rect rect) {
        if (this.b != null) {
            if (sj8Var.g()) {
                qo4 qo4Var = sj8Var.e;
                RectF rectF = this.l;
                qo4Var.g(rectF);
                rectF.round(rect);
            } else {
                sj8Var.a.F(rect);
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
        sj8 sj8Var;
        if (Build.VERSION.SDK_INT >= 35 && op8.A(obj) && ((PictureInPictureUiState) obj).isTransitioningToPip() && this.f == null && (sj8Var = this.e) != null) {
            i(sj8Var);
        }
    }

    public final void g() {
        int i;
        if (this.b != null && (i = Build.VERSION.SDK_INT) >= 26 && i < 31 && this.f == null) {
            j();
            sj8 sj8Var = this.e;
            if (sj8Var != null) {
                PictureInPictureParams b = b(sj8Var);
                i(this.e);
                try {
                    if (!this.b.enterPictureInPictureMode(b)) {
                        d();
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    d();
                }
            }
        }
    }

    public final void h() {
        w07 w07Var = this.k;
        if (w07Var != null) {
            try {
                synchronized (w07.c) {
                    w07.d.remove(w07Var.a.i);
                }
                w07Var.a.p();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    public final void i(sj8 sj8Var) {
        View view;
        boolean z;
        qo4 qo4Var;
        if (this.c != null && this.b != null) {
            StringBuilder sb = new StringBuilder("system: start enter, from state ");
            byte b = sj8Var.c;
            oj8 oj8Var = sj8Var.a;
            sb.append((int) b);
            ee3.e(sb.toString());
            Rect rect = new Rect();
            if (!e(sj8Var, rect)) {
                rect.setEmpty();
            }
            this.f = sj8Var;
            tj8 tj8Var = null;
            this.e = null;
            this.o = true;
            sj8Var.d = sj8Var.c;
            if (sj8Var.e == null) {
                view = oj8Var.G(this.b);
            } else {
                view = null;
            }
            if (view != null && rect.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            b66 b66Var = this.d;
            if (b66Var != null && !z) {
                b66Var.b(true);
            }
            if (view != null) {
                if (z) {
                    view.setVisibility(4);
                }
                this.c.a(view, rect);
                oj8Var.l0(view);
            } else if (sj8Var.c == 1 && (qo4Var = sj8Var.e) != null) {
                tj8 tj8Var2 = qo4Var.l;
                qo4Var.l = null;
                qo4Var.d();
                qo4Var.m();
                if (tj8Var2 != null) {
                    ol.C2(tj8Var2);
                }
                this.c.a(tj8Var2, rect);
                tj8Var = tj8Var2;
            } else {
                tj8Var = new tj8(this.b);
                this.c.a(tj8Var, rect);
                oj8Var.O(tj8Var);
            }
            this.c.bringToFront();
            this.g = tj8Var;
            this.h = view;
            sj8Var.c = (byte) 2;
            k(sj8Var);
        }
    }

    public final void j() {
        sj8 sj8Var;
        boolean z;
        boolean z2;
        qo4 qo4Var;
        boolean z3;
        LaunchActivity launchActivity = this.b;
        if (launchActivity != null && Build.VERSION.SDK_INT >= 26) {
            sj8 sj8Var2 = this.f;
            if (sj8Var2 != null) {
                if (!this.o) {
                    a(sj8Var2);
                }
                k(this.f);
                return;
            }
            if (n2f.a(launchActivity) && !Settings.canDrawOverlays(this.b)) {
                ArrayList arrayList = (ArrayList) this.a.c;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        sj8Var = (sj8) arrayList.get(size);
                        if (sj8Var.a.P() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        oj8 oj8Var = sj8Var.a;
                        if (z3 && sj8Var.c == 0 && oj8Var.M() == null && oj8Var.N() && oj8Var.W()) {
                            break;
                        }
                        size--;
                    } else {
                        sj8Var = null;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            sj8 sj8Var3 = (sj8) arrayList.get(size2);
                            if (sj8Var3.a.P() != 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            oj8 oj8Var2 = sj8Var3.a;
                            if (z2 && sj8Var3.c == 1 && oj8Var2.W() && ((qo4Var = sj8Var3.e) == null ? !(!sj8Var3.g || sj8Var3.h) : !(qo4Var.g || qo4Var.m != null)) && (sj8Var == null || oj8Var2.p() > sj8Var.a.p())) {
                                sj8Var = sj8Var3;
                            }
                        }
                        if (sj8Var == null) {
                            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                                sj8 sj8Var4 = (sj8) arrayList.get(size3);
                                if (sj8Var4.a.P() != 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                oj8 oj8Var3 = sj8Var4.a;
                                if (z && sj8Var4.c == 0 && oj8Var3.c0() && oj8Var3.W() && (sj8Var == null || oj8Var3.p() > sj8Var.a.p())) {
                                    sj8Var = sj8Var4;
                                }
                            }
                        }
                    }
                }
            } else {
                sj8Var = null;
            }
            this.e = sj8Var;
            if (sj8Var != null) {
                this.j = true;
                a(sj8Var);
            } else if (this.j) {
                this.j = false;
                this.n = null;
                ol.Y2(this.b);
            }
            h();
        }
    }

    public final void k(sj8 sj8Var) {
        jl8 jl8Var;
        if (sj8Var != null) {
            jl8Var = sj8Var.a.a0();
        } else {
            jl8Var = null;
        }
        if (jl8Var == null) {
            h();
            return;
        }
        w07 w07Var = this.k;
        if (w07Var != null) {
            v17 v17Var = w07Var.a;
            v17Var.t();
            if (v17Var.t.a == jl8Var) {
                return;
            }
        }
        h();
        try {
            q07 q07Var = new q07(this.b, jl8Var);
            q07Var.c = "utils-pip-media-session";
            this.k = q07Var.a();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
