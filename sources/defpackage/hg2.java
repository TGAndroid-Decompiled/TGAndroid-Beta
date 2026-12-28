package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class hg2 extends dz0 implements uv7 {
    public static final int e2 = 0;
    public final View A1;
    public final vo B1;
    public final vo C1;
    public final TextView D1;
    public gg2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public vle J1;
    public float K1;
    public ValueAnimator L1;
    public zm5 M1;
    public boolean N1;
    public x24 O1;
    public e P1;
    public v22 Q1;
    public u6a R1;
    public vo S1;
    public boolean T1;
    public so2 U1;
    public boolean V1;
    public boolean W1;
    public ahd X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final ff0 l1;
    public final TextView m1;
    public final TextView n1;
    public s1d o1;
    public final fg2 p1;
    public final wv1 q1;
    public final x24 r1;
    public final boolean s1;
    public final yv1 t1;
    public final kf9 u1;
    public final tb6 v1;
    public final kp4 w1;
    public final pa9 x1;
    public final qj1 y1;
    public final cg2 z1;

    public hg2(yv1 yv1Var, wv1 wv1Var) {
        super(1, (wie) wv1Var, (Context) yv1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = yv1Var;
        this.q1 = wv1Var;
        this.r1 = wv1Var.f;
        this.o1 = wv1Var.g;
        this.s1 = aje.I.o();
        fg2 fg2Var = new fg2(this.a, yv1Var.a(), wv1Var, 0);
        this.p1 = fg2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = aje.c5;
            this.I0 = aje.u0(i, this.K0);
            nm.t3(this, aje.u0(i, this.K0), false, null);
            if (nm.B(this.I0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            nm.n3(this, z);
        } else {
            F(aje.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(ki6.M0(2131745207, null));
        rh4.w(textView, aje.d5, this.K0, 1, 20.0f);
        textView.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = nm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ff0 ff0Var = new ff0(false);
        this.l1 = ff0Var;
        imageView.setImageDrawable(ff0Var);
        imageView.setOnClickListener(new uf2(this, (byte) 1));
        frameLayout.addView(imageView, nqh.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = aje.xi;
        int u0 = aje.u0(i2, this.K0);
        int M2 = nm.M(28.0f);
        pa9 pa9Var = new pa9(2131624252, M2, M2, false, null);
        this.x1 = pa9Var;
        this.F1 = !aje.I.o();
        K0(aje.I.o(), false);
        pa9Var.F(true);
        pa9Var.h = true;
        this.c2 = u0;
        pa9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        qj1 qj1Var = new qj1((byte) 1, getContext(), this);
        this.y1 = qj1Var;
        qj1Var.setAnimation(pa9Var);
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        qj1Var.setOnClickListener(new uf2(this, (byte) 2));
        frameLayout.addView(qj1Var, nqh.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new ub6(getContext());
        kf9 kf9Var = new kf9(getContext(), null);
        this.u1 = kf9Var;
        kf9Var.setAdapter(fg2Var);
        kf9Var.setDrawSelection(false);
        kf9Var.setClipChildren(false);
        kf9Var.setClipToPadding(false);
        kf9Var.setHasFixedSize(true);
        kf9Var.setItemAnimator(null);
        kf9Var.setNestedScrollingEnabled(false);
        getContext();
        tb6 tb6Var = new tb6(0, false);
        this.v1 = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        kf9Var.setOnItemClickListener(new t(this, (byte) 13));
        kf9Var.setOnScrollListener(new x(this, (byte) 28));
        kp4 kp4Var = new kp4(getContext(), this.K0);
        this.w1 = kp4Var;
        kp4Var.setViewType(14);
        kp4Var.setVisibility(0);
        frameLayout.addView(kp4Var, nqh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(kf9Var, nqh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = nm.M(24.0f);
        int u02 = aje.u0(i2, this.K0);
        int i3 = aje.zi;
        int u03 = aje.u0(i3, this.K0);
        Drawable h0 = aje.h0(M3, M3, M3, M3, u02, u03, u03);
        yje M4 = cke.M(i2);
        yje M5 = cke.M(i3);
        wie wieVar = this.K0;
        view.setBackground(h0);
        cke.j(view, h0, M4, M5, wieVar);
        view.setOnClickListener(new uf2(this, (byte) 3));
        frameLayout.addView(view, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(ki6.M0(2131752061, null));
        } else {
            textView2.setText(ki6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar = new vo(getContext(), true, true, true);
        this.B1 = voVar;
        voVar.getDrawable().q(true);
        voVar.n = false;
        voVar.setGravity(17);
        int i4 = aje.Bi;
        cke.U(voVar, i4, this.K0);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        frameLayout.addView(voVar, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar2 = new vo(getContext(), true, true, true);
        this.C1 = voVar2;
        voVar2.getDrawable().q(true);
        voVar2.n = false;
        voVar2.setGravity(17);
        cke.U(voVar2, i4, this.K0);
        voVar2.setTextSize(nm.M(12.0f));
        voVar2.setAlpha(0.0f);
        voVar2.setTranslationY(nm.M(11.0f));
        frameLayout.addView(voVar2, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(ki6.M0(2131745646, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new gd1(this, yv1Var, (byte) 20));
            frameLayout.addView(textView3, nqh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (yv1Var.i() != null) {
                str = n6f.k(yv1Var.i(), true);
            } else {
                tub tubVar = yv1Var.e;
                if (tubVar != null) {
                    str = tubVar.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(ki6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, nqh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(vle vleVar) {
        if (vleVar == null) {
            return;
        }
        float width = vleVar.getWidth() / 2.0f;
        float max = Math.max(width, vleVar.getWidth() - width);
        float max2 = Math.max(0.0f, vleVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vleVar, vle.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(sw3.e);
        ofFloat.addListener(new sz0(vleVar, (byte) 29));
        ofFloat.start();
    }

    public static zie z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (aje.Q0(string) != null && !aje.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (aje.Q0(string2) != null && aje.Q0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return aje.Q0(str2);
        }
        return aje.Q0(str);
    }

    public final void A0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.A0(boolean):void");
    }

    public final defpackage.vle B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.B0():vle");
    }

    public final void C0() {
        if (F0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = ki6.M0(2131752119, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131752120, null);
            alertDialog$Builder.j(ki6.M0(2131752122, null), new re(this) {
                public final hg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    hg2 hg2Var = this.b;
                    switch (b) {
                        case 0:
                            hg2Var.A0(false);
                            return;
                        default:
                            hg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131752121, null), new re(this) {
                public final hg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    hg2 hg2Var = this.b;
                    switch (b) {
                        case 0:
                            hg2Var.A0(false);
                            return;
                        default:
                            hg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
            return;
        }
        dismiss();
    }

    public final void D0() {
        try {
            int u0 = aje.u0(aje.xi, this.K0);
            pa9 pa9Var = this.x1;
            if (pa9Var != null && u0 != this.c2) {
                this.c2 = u0;
                pa9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ff0 ff0Var = this.l1;
            if (ff0Var != null) {
                int i = aje.d5;
                ff0Var.a(aje.u0(i, this.K0));
                ff0Var.b(aje.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = aje.u0(aje.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void E0() {
        s1d s1dVar;
        if (!this.L && !this.G1) {
            aje.b = false;
            if (F0()) {
                s1dVar = null;
            } else {
                s1dVar = this.q1.g;
            }
            s1d s1dVar2 = s1dVar;
            x24 x24Var = this.E1.a;
            boolean z = x24Var.a;
            boolean z2 = this.F1;
            wv1 wv1Var = this.q1;
            if (z) {
                wv1Var.s(null, s1dVar2, false, Boolean.valueOf(z2), true);
            } else {
                wv1Var.s(x24Var, s1dVar2, false, Boolean.valueOf(z2), true);
            }
            v22 v22Var = this.Q1;
            if (v22Var != null) {
                t32 t32Var = v22Var.A1;
                if (t32Var != null) {
                    boolean z3 = this.F1;
                    zq0 zq0Var = t32Var.P;
                    ((ArrayList) zq0Var.d).clear();
                    WallpapersListActivity.I0((ArrayList) zq0Var.d, z3);
                    zq0Var.f();
                }
                this.Q1.N();
            }
            fg2 fg2Var = this.p1;
            if (fg2Var != null && fg2Var.d != null) {
                for (int i = 0; i < fg2Var.d.size(); i++) {
                    ((gg2) fg2Var.d.get(i)).c = this.F1 ? 1 : 0;
                }
                fg2Var.f();
            }
        }
    }

    public final boolean F0() {
        hke hkeVar;
        if (this.E1 == null) {
            return false;
        }
        x24 x24Var = this.O1;
        hke hkeVar2 = null;
        if (x24Var != null) {
            hkeVar = x24Var.c;
        } else {
            hkeVar = null;
        }
        if (hkeVar == null) {
            hkeVar = hke.d("❌");
        }
        x24 x24Var2 = this.E1.a;
        if (x24Var2 != null) {
            hkeVar2 = x24Var2.c;
        }
        if (hkeVar2 == null) {
            hkeVar2 = hke.d("❌");
        }
        return !hke.a(hkeVar, hkeVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (!this.T1) {
            sg2 e = sg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.T1 = true;
            if (e.f.c) {
                e.o(new dg2(this, e), false);
                return;
            }
            eg2 eg2Var = new eg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            rg2 rg2Var = e.f;
            if (currentTimeMillis - rg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) rg2Var.d) != null && rg2Var.c && !z) {
                return;
            }
            ?? tLMethod = new TLMethod();
            rg2 rg2Var2 = e.f;
            tLMethod.offset = (String) rg2Var2.e;
            tLMethod.hash = rg2Var2.a;
            tLMethod.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            is3 is3Var = sg2.s;
            Objects.requireNonNull(is3Var);
            connectionsManager.sendRequestTyped(tLMethod, new ig2(is3Var, (byte) 0), new jg2(e, eg2Var, (byte) 0));
        }
    }

    public final void H0(ArrayList arrayList) {
        hke hkeVar;
        if (arrayList.isEmpty()) {
            return;
        }
        gg2 gg2Var = new gg2((x24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            x24 x24Var = this.q1.f;
            this.O1 = x24Var;
            if (x24Var != null) {
                x24Var.l();
            }
        }
        arrayList2.add(0, gg2Var);
        if (!this.N1) {
            this.E1 = gg2Var;
        }
        x24 x24Var2 = this.O1;
        if (x24Var2 != null) {
            hkeVar = x24Var2.c;
        } else {
            hkeVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            x24 x24Var3 = (x24) arrayList.get(i);
            gg2 gg2Var2 = new gg2(x24Var3);
            x24Var3.n(this.a);
            gg2Var2.c = this.F1 ? 1 : 0;
            if (hke.a(x24Var3.c, hkeVar)) {
                arrayList2.add(1, gg2Var2);
                z = true;
            } else {
                arrayList2.add(gg2Var2);
            }
            i++;
            z = z;
        }
        x24 x24Var4 = this.O1;
        if (x24Var4 != null && !z) {
            gg2 gg2Var3 = new gg2(x24Var4);
            x24Var4.n(this.a);
            gg2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, gg2Var3);
        }
        fg2 fg2Var = this.p1;
        fg2Var.d = arrayList2;
        fg2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            J0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        Q0(true);
    }

    public final void I0() {
        s1d s1dVar;
        if (!this.L && !this.G1) {
            this.H1 = false;
            this.t1.getClass();
            if (F0()) {
                s1dVar = null;
            } else {
                s1dVar = this.o1;
            }
            s1d s1dVar2 = s1dVar;
            x24 x24Var = this.E1.a;
            boolean z = x24Var.a;
            boolean z2 = this.F1;
            wv1 wv1Var = this.q1;
            if (z) {
                wv1Var.s(null, s1dVar2, true, Boolean.valueOf(z2), false);
            } else {
                wv1Var.s(x24Var, s1dVar2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void J0(boolean z) {
        fg2 fg2Var = this.p1;
        ArrayList arrayList = fg2Var.d;
        x24 x24Var = this.O1;
        tb6 tb6Var = this.v1;
        kf9 kf9Var = this.u1;
        if (x24Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (hke.a(((gg2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (gg2) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                this.I1 = i;
                fg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, fg2Var.d.size() - 1);
                if (z) {
                    kf9Var.E0(min);
                } else {
                    tb6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (gg2) arrayList.get(0);
            fg2Var.E(0);
            if (z) {
                kf9Var.E0(0);
            } else {
                tb6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        int i;
        if (this.F1 != z) {
            this.F1 = z;
            nm.r3(this.c, !z);
            qj1 qj1Var = this.y1;
            pa9 pa9Var = this.x1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = pa9Var.e[0];
                }
                pa9Var.L(i2);
                if (qj1Var != null) {
                    qj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = pa9Var.e[0] - 1;
            } else {
                i = 0;
            }
            pa9Var.J(i, false, true);
            pa9Var.L(i);
            if (qj1Var != null) {
                qj1Var.invalidate();
            }
        }
    }

    public final void L0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.L0(boolean):void");
    }

    public final void M0(ple pleVar) {
        ?? obj = new Object();
        obj.a = true;
        yv1 yv1Var = this.t1;
        pleVar.a.a = yv1Var.getResourceProvider();
        pleVar.u1 = new pp6(this, (byte) 23);
        obj.c = new sd((byte) 24);
        obj.d = new sf2(this, (byte) 5);
        obj.b = new sf2(this, (byte) 6);
        obj.e = true;
        this.P1 = pleVar;
        yv1Var.showAsSheet(pleVar, obj);
    }

    @Override
    public final ArrayList O() {
        wf2 wf2Var = new wf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof ple) {
                arrayList.addAll(((ple) eVar).c1());
                return arrayList;
            }
        }
        v22 v22Var = this.Q1;
        if (v22Var != null) {
            arrayList.addAll(v22Var.h());
        }
        int i = 0;
        arrayList.add(new eke((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, wf2Var, aje.b5));
        int i2 = aje.xi;
        View view = this.A1;
        arrayList.add(new eke(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eke) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(zie zieVar) {
        if (zieVar != null && zieVar != aje.I) {
            this.a2 = true;
            try {
                yv7.e().k(yv7.C4, zieVar, Boolean.FALSE, null, -1);
            } finally {
                this.a2 = false;
            }
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            cke.X(textView, aje.j5, this.K0);
            int M = nm.M(24.0f);
            int i = aje.xi;
            int p = ro2.p(aje.u0(i, this.K0), 76);
            wu9 h0 = aje.h0(M, M, M, M, 0, p, p);
            yje g = cke.g(i, 76);
            wie wieVar = this.K0;
            textView.setBackground(h0);
            cke.j(textView, h0, null, g, wieVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = aje.j7;
            cke.X(textView2, i2, this.K0);
            int M2 = nm.M(24.0f);
            int p2 = ro2.p(aje.u0(i2, this.K0), 76);
            wu9 h02 = aje.h0(M2, M2, M2, M2, 0, p2, p2);
            yje g2 = cke.g(i2, 76);
            wie wieVar2 = this.K0;
            textView2.setBackground(h02);
            cke.j(textView2, h02, null, g2, wieVar2);
        }
        int i3 = aje.d5;
        wu9 d0 = aje.d0(ro2.p(aje.u0(i3, this.K0), 30), 1, -1);
        yje g3 = cke.g(i3, 30);
        wie wieVar3 = this.K0;
        ImageView imageView = this.k1;
        cke.R(imageView, d0, null, g3, wieVar3);
        int u0 = aje.u0(i3, this.K0);
        ff0 ff0Var = this.l1;
        ff0Var.a(u0);
        ff0Var.b(aje.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = aje.xi;
        cke.R(this.y1, aje.d0(ro2.p(aje.u0(i4, this.K0), 30), 1, -1), null, cke.g(i4, 30), this.K0);
        int i5 = aje.g5;
        wie wieVar4 = this.K0;
        TextView textView3 = this.D1;
        cke.X(textView3, i5, wieVar4);
        int M3 = nm.M(24.0f);
        int p3 = ro2.p(aje.u0(i4, this.K0), 76);
        cke.R(textView3, aje.h0(M3, M3, M3, M3, 0, p3, p3), null, cke.g(i4, 76), this.K0);
    }

    public final void Q0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.Q0(boolean):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent != null && F0()) {
            int x = (int) motionEvent.getX();
            if (((int) motionEvent.getY()) < this.b.getTop() || x < this.b.getLeft() || x > this.b.getRight()) {
                this.t1.getFragmentView().dispatchTouchEvent(motionEvent);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b0(float f) {
        zm5 zm5Var = this.M1;
        if (zm5Var != null) {
            zm5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            yv7.f(this.a).d(new sf2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        vle vleVar;
        zie z0;
        wua wuaVar;
        boolean z;
        yv7.e().n(this, yv7.r4);
        super.dismiss();
        yv1 yv1Var = this.t1;
        yv1Var.getClass();
        boolean z2 = this.G1;
        boolean z3 = this.s1;
        if (!z2 && this.F1 != z3) {
            vleVar = B0();
        } else {
            vleVar = null;
        }
        if (!this.G1) {
            wv1 wv1Var = this.q1;
            s1d s1dVar = wv1Var.g;
            if (s1dVar == null) {
                s1dVar = this.o1;
            }
            s1d s1dVar2 = s1dVar;
            if (vleVar == null) {
                z = true;
            } else {
                z = false;
            }
            wv1Var.s(this.r1, s1dVar2, z, Boolean.valueOf(z3), false);
        }
        if (this.F1 != z3) {
            if (aje.I.o() == z3) {
                z0 = aje.I;
            } else {
                z0 = z0(z3);
            }
            if (this.b2) {
                O0(z0);
            } else {
                aje.q(z0, false, z3);
            }
            if ((yv1Var.getFragmentView() instanceof zua) && (wuaVar = ((zua) yv1Var.getFragmentView()).P) != null) {
                wuaVar.invalidate();
            }
        }
        this.b2 = false;
        N0(vleVar);
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        D0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.H0 == -1 && this.I0 != (u0 = aje.u0(aje.c5, this.K0))) {
                this.I0 = u0;
                boolean z = false;
                nm.t3(this, u0, false, null);
                if (nm.B(u0) > 0.721d) {
                    z = true;
                }
                nm.n3(this, z);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        C0();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        sg2 e = sg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        yv7.e().b(this, yv7.r4);
        this.G1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            H0(e.d(7));
        } else {
            G0();
        }
        if (this.t1.i() != null && fna.a1 > 0 && !this.t1.i().self) {
            fna.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", fna.a1).apply();
            zm5 zm5Var = new zm5(9, this.t1.getResourceProvider(), getContext(), false);
            this.M1 = zm5Var;
            zm5Var.setVisibility(4);
            this.M1.setShowingDuration(5000L);
            this.M1.setBottomOffset(-nm.M(8.0f));
            boolean z = this.F1;
            zm5 zm5Var2 = this.M1;
            if (z) {
                zm5Var2.setText(nm.X2(ki6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
            } else {
                zm5Var2.setText(nm.X2(ki6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
            }
            nm.i3(new sf2(this, (byte) 7), 1500L);
            this.c.addView(this.M1, nqh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.c5));
    }
}
