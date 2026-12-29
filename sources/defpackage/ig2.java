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
public final class ig2 extends dz0 implements ax7 {
    public static final int e2 = 0;
    public final View A1;
    public final vo B1;
    public final vo C1;
    public final TextView D1;
    public hg2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public uoe J1;
    public float K1;
    public ValueAnimator L1;
    public bn5 M1;
    public boolean N1;
    public y24 O1;
    public e P1;
    public w22 Q1;
    public p8a R1;
    public vo S1;
    public boolean T1;
    public to2 U1;
    public boolean V1;
    public boolean W1;
    public ujd X1;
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
    public m4d o1;
    public final gg2 p1;
    public final wv1 q1;
    public final y24 r1;
    public final boolean s1;
    public final yv1 t1;
    public final ch9 u1;
    public final xb6 v1;
    public final lp4 w1;
    public final ic9 x1;
    public final rj1 y1;
    public final dg2 z1;

    public ig2(yv1 yv1Var, wv1 wv1Var) {
        super(1, (ule) wv1Var, (Context) yv1Var.getParentActivity(), true);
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
        this.s1 = yle.I.o();
        gg2 gg2Var = new gg2(this.a, yv1Var.a(), wv1Var, 0);
        this.p1 = gg2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = yle.c5;
            this.I0 = yle.u0(i, this.K0);
            nm.t3(this, yle.u0(i, this.K0), false, null);
            if (nm.B(this.I0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            nm.n3(this, z);
        } else {
            F(yle.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(fj6.M0(2131745174, null));
        sh4.w(textView, yle.d5, this.K0, 1, 20.0f);
        textView.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = nm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ff0 ff0Var = new ff0(false);
        this.l1 = ff0Var;
        imageView.setImageDrawable(ff0Var);
        imageView.setOnClickListener(new vf2(this, (byte) 1));
        frameLayout.addView(imageView, euh.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, euh.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = yle.xi;
        int u0 = yle.u0(i2, this.K0);
        int M2 = nm.M(28.0f);
        ic9 ic9Var = new ic9(2131624252, M2, M2, false, null);
        this.x1 = ic9Var;
        this.F1 = !yle.I.o();
        K0(yle.I.o(), false);
        ic9Var.F(true);
        ic9Var.h = true;
        this.c2 = u0;
        ic9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        rj1 rj1Var = new rj1((byte) 1, getContext(), this);
        this.y1 = rj1Var;
        rj1Var.setAnimation(ic9Var);
        rj1Var.setScaleType(ImageView.ScaleType.CENTER);
        rj1Var.setOnClickListener(new vf2(this, (byte) 2));
        frameLayout.addView(rj1Var, euh.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new yb6(getContext());
        ch9 ch9Var = new ch9(getContext(), null);
        this.u1 = ch9Var;
        ch9Var.setAdapter(gg2Var);
        ch9Var.setDrawSelection(false);
        ch9Var.setClipChildren(false);
        ch9Var.setClipToPadding(false);
        ch9Var.setHasFixedSize(true);
        ch9Var.setItemAnimator(null);
        ch9Var.setNestedScrollingEnabled(false);
        getContext();
        xb6 xb6Var = new xb6(0, false);
        this.v1 = xb6Var;
        ch9Var.setLayoutManager(xb6Var);
        ch9Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        ch9Var.setOnItemClickListener(new t(this, (byte) 13));
        ch9Var.setOnScrollListener(new x(this, (byte) 28));
        lp4 lp4Var = new lp4(getContext(), this.K0);
        this.w1 = lp4Var;
        lp4Var.setViewType(14);
        lp4Var.setVisibility(0);
        frameLayout.addView(lp4Var, euh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ch9Var, euh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = nm.M(24.0f);
        int u02 = yle.u0(i2, this.K0);
        int i3 = yle.zi;
        int u03 = yle.u0(i3, this.K0);
        Drawable h0 = yle.h0(M3, M3, M3, M3, u02, u03, u03);
        wme M4 = ane.M(i2);
        wme M5 = ane.M(i3);
        ule uleVar = this.K0;
        view.setBackground(h0);
        ane.j(view, h0, M4, M5, uleVar);
        view.setOnClickListener(new vf2(this, (byte) 3));
        frameLayout.addView(view, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(fj6.M0(2131752061, null));
        } else {
            textView2.setText(fj6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar = new vo(getContext(), true, true, true);
        this.B1 = voVar;
        voVar.getDrawable().q(true);
        voVar.n = false;
        voVar.setGravity(17);
        int i4 = yle.Bi;
        ane.U(voVar, i4, this.K0);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        frameLayout.addView(voVar, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar2 = new vo(getContext(), true, true, true);
        this.C1 = voVar2;
        voVar2.getDrawable().q(true);
        voVar2.n = false;
        voVar2.setGravity(17);
        ane.U(voVar2, i4, this.K0);
        voVar2.setTextSize(nm.M(12.0f));
        voVar2.setAlpha(0.0f);
        voVar2.setTranslationY(nm.M(11.0f));
        frameLayout.addView(voVar2, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(fj6.M0(2131745613, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new hd1(this, yv1Var, (byte) 20));
            frameLayout.addView(textView3, euh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (yv1Var.i() != null) {
                str = faf.k(yv1Var.i(), true);
            } else {
                bxb bxbVar = yv1Var.e;
                if (bxbVar != null) {
                    str = bxbVar.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(fj6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, euh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(uoe uoeVar) {
        if (uoeVar == null) {
            return;
        }
        float width = uoeVar.getWidth() / 2.0f;
        float max = Math.max(width, uoeVar.getWidth() - width);
        float max2 = Math.max(0.0f, uoeVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uoeVar, uoe.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(tw3.e);
        ofFloat.addListener(new sz0(uoeVar, (byte) 29));
        ofFloat.start();
    }

    public static xle z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (yle.Q0(string) != null && !yle.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (yle.Q0(string2) != null && yle.Q0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return yle.Q0(str2);
        }
        return yle.Q0(str);
    }

    public final void A0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.A0(boolean):void");
    }

    public final defpackage.uoe B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.B0():uoe");
    }

    public final void C0() {
        if (F0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = fj6.M0(2131752119, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131752120, null);
            alertDialog$Builder.j(fj6.M0(2131752122, null), new re(this) {
                public final ig2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    ig2 ig2Var = this.b;
                    switch (b) {
                        case 0:
                            ig2Var.A0(false);
                            return;
                        default:
                            ig2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(fj6.M0(2131752121, null), new re(this) {
                public final ig2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    ig2 ig2Var = this.b;
                    switch (b) {
                        case 0:
                            ig2Var.A0(false);
                            return;
                        default:
                            ig2Var.dismiss();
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
            int u0 = yle.u0(yle.xi, this.K0);
            ic9 ic9Var = this.x1;
            if (ic9Var != null && u0 != this.c2) {
                this.c2 = u0;
                ic9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ff0 ff0Var = this.l1;
            if (ff0Var != null) {
                int i = yle.d5;
                ff0Var.a(yle.u0(i, this.K0));
                ff0Var.b(yle.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = yle.u0(yle.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void E0() {
        m4d m4dVar;
        if (!this.L && !this.G1) {
            yle.b = false;
            if (F0()) {
                m4dVar = null;
            } else {
                m4dVar = this.q1.g;
            }
            m4d m4dVar2 = m4dVar;
            y24 y24Var = this.E1.a;
            boolean z = y24Var.a;
            boolean z2 = this.F1;
            wv1 wv1Var = this.q1;
            if (z) {
                wv1Var.s(null, m4dVar2, false, Boolean.valueOf(z2), true);
            } else {
                wv1Var.s(y24Var, m4dVar2, false, Boolean.valueOf(z2), true);
            }
            w22 w22Var = this.Q1;
            if (w22Var != null) {
                u32 u32Var = w22Var.A1;
                if (u32Var != null) {
                    boolean z3 = this.F1;
                    zq0 zq0Var = u32Var.P;
                    ((ArrayList) zq0Var.d).clear();
                    WallpapersListActivity.I0((ArrayList) zq0Var.d, z3);
                    zq0Var.f();
                }
                this.Q1.N();
            }
            gg2 gg2Var = this.p1;
            if (gg2Var != null && gg2Var.d != null) {
                for (int i = 0; i < gg2Var.d.size(); i++) {
                    ((hg2) gg2Var.d.get(i)).c = this.F1 ? 1 : 0;
                }
                gg2Var.f();
            }
        }
    }

    public final boolean F0() {
        fne fneVar;
        if (this.E1 == null) {
            return false;
        }
        y24 y24Var = this.O1;
        fne fneVar2 = null;
        if (y24Var != null) {
            fneVar = y24Var.c;
        } else {
            fneVar = null;
        }
        if (fneVar == null) {
            fneVar = fne.d("❌");
        }
        y24 y24Var2 = this.E1.a;
        if (y24Var2 != null) {
            fneVar2 = y24Var2.c;
        }
        if (fneVar2 == null) {
            fneVar2 = fne.d("❌");
        }
        return !fne.a(fneVar, fneVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (!this.T1) {
            tg2 e = tg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.T1 = true;
            if (e.f.c) {
                e.o(new eg2(this, e), false);
                return;
            }
            fg2 fg2Var = new fg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            sg2 sg2Var = e.f;
            if (currentTimeMillis - sg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) sg2Var.d) != null && sg2Var.c && !z) {
                return;
            }
            ?? tLMethod = new TLMethod();
            sg2 sg2Var2 = e.f;
            tLMethod.offset = (String) sg2Var2.e;
            tLMethod.hash = sg2Var2.a;
            tLMethod.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            js3 js3Var = tg2.s;
            Objects.requireNonNull(js3Var);
            connectionsManager.sendRequestTyped(tLMethod, new jg2(js3Var, (byte) 0), new kg2(e, fg2Var, (byte) 0));
        }
    }

    public final void H0(ArrayList arrayList) {
        fne fneVar;
        if (arrayList.isEmpty()) {
            return;
        }
        hg2 hg2Var = new hg2((y24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            y24 y24Var = this.q1.f;
            this.O1 = y24Var;
            if (y24Var != null) {
                y24Var.l();
            }
        }
        arrayList2.add(0, hg2Var);
        if (!this.N1) {
            this.E1 = hg2Var;
        }
        y24 y24Var2 = this.O1;
        if (y24Var2 != null) {
            fneVar = y24Var2.c;
        } else {
            fneVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            y24 y24Var3 = (y24) arrayList.get(i);
            hg2 hg2Var2 = new hg2(y24Var3);
            y24Var3.n(this.a);
            hg2Var2.c = this.F1 ? 1 : 0;
            if (fne.a(y24Var3.c, fneVar)) {
                arrayList2.add(1, hg2Var2);
                z = true;
            } else {
                arrayList2.add(hg2Var2);
            }
            i++;
            z = z;
        }
        y24 y24Var4 = this.O1;
        if (y24Var4 != null && !z) {
            hg2 hg2Var3 = new hg2(y24Var4);
            y24Var4.n(this.a);
            hg2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, hg2Var3);
        }
        gg2 gg2Var = this.p1;
        gg2Var.d = arrayList2;
        gg2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            J0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        Q0(true);
    }

    public final void I0() {
        m4d m4dVar;
        if (!this.L && !this.G1) {
            this.H1 = false;
            this.t1.getClass();
            if (F0()) {
                m4dVar = null;
            } else {
                m4dVar = this.o1;
            }
            m4d m4dVar2 = m4dVar;
            y24 y24Var = this.E1.a;
            boolean z = y24Var.a;
            boolean z2 = this.F1;
            wv1 wv1Var = this.q1;
            if (z) {
                wv1Var.s(null, m4dVar2, true, Boolean.valueOf(z2), false);
            } else {
                wv1Var.s(y24Var, m4dVar2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void J0(boolean z) {
        gg2 gg2Var = this.p1;
        ArrayList arrayList = gg2Var.d;
        y24 y24Var = this.O1;
        xb6 xb6Var = this.v1;
        ch9 ch9Var = this.u1;
        if (y24Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (fne.a(((hg2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (hg2) arrayList.get(i);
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
                gg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, gg2Var.d.size() - 1);
                if (z) {
                    ch9Var.E0(min);
                } else {
                    xb6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (hg2) arrayList.get(0);
            gg2Var.E(0);
            if (z) {
                ch9Var.E0(0);
            } else {
                xb6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        int i;
        if (this.F1 != z) {
            this.F1 = z;
            nm.r3(this.c, !z);
            rj1 rj1Var = this.y1;
            ic9 ic9Var = this.x1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = ic9Var.e[0];
                }
                ic9Var.L(i2);
                if (rj1Var != null) {
                    rj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = ic9Var.e[0] - 1;
            } else {
                i = 0;
            }
            ic9Var.J(i, false, true);
            ic9Var.L(i);
            if (rj1Var != null) {
                rj1Var.invalidate();
            }
        }
    }

    public final void L0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.L0(boolean):void");
    }

    public final void M0(ooe ooeVar) {
        ?? obj = new Object();
        obj.a = true;
        yv1 yv1Var = this.t1;
        ooeVar.a.a = yv1Var.getResourceProvider();
        ooeVar.u1 = new kq6(this, (byte) 23);
        obj.c = new sd((byte) 24);
        obj.d = new tf2(this, (byte) 5);
        obj.b = new tf2(this, (byte) 6);
        obj.e = true;
        this.P1 = ooeVar;
        yv1Var.showAsSheet(ooeVar, obj);
    }

    @Override
    public final ArrayList O() {
        xf2 xf2Var = new xf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof ooe) {
                arrayList.addAll(((ooe) eVar).c1());
                return arrayList;
            }
        }
        w22 w22Var = this.Q1;
        if (w22Var != null) {
            arrayList.addAll(w22Var.h());
        }
        int i = 0;
        arrayList.add(new cne((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, xf2Var, yle.b5));
        int i2 = yle.xi;
        View view = this.A1;
        arrayList.add(new cne(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cne) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(xle xleVar) {
        if (xleVar != null && xleVar != yle.I) {
            this.a2 = true;
            try {
                ex7.e().k(ex7.C4, xleVar, Boolean.FALSE, null, -1);
            } finally {
                this.a2 = false;
            }
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            ane.X(textView, yle.j5, this.K0);
            int M = nm.M(24.0f);
            int i = yle.xi;
            int p = so2.p(yle.u0(i, this.K0), 76);
            qw9 h0 = yle.h0(M, M, M, M, 0, p, p);
            wme g = ane.g(i, 76);
            ule uleVar = this.K0;
            textView.setBackground(h0);
            ane.j(textView, h0, null, g, uleVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = yle.j7;
            ane.X(textView2, i2, this.K0);
            int M2 = nm.M(24.0f);
            int p2 = so2.p(yle.u0(i2, this.K0), 76);
            qw9 h02 = yle.h0(M2, M2, M2, M2, 0, p2, p2);
            wme g2 = ane.g(i2, 76);
            ule uleVar2 = this.K0;
            textView2.setBackground(h02);
            ane.j(textView2, h02, null, g2, uleVar2);
        }
        int i3 = yle.d5;
        qw9 d0 = yle.d0(so2.p(yle.u0(i3, this.K0), 30), 1, -1);
        wme g3 = ane.g(i3, 30);
        ule uleVar3 = this.K0;
        ImageView imageView = this.k1;
        ane.R(imageView, d0, null, g3, uleVar3);
        int u0 = yle.u0(i3, this.K0);
        ff0 ff0Var = this.l1;
        ff0Var.a(u0);
        ff0Var.b(yle.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = yle.xi;
        ane.R(this.y1, yle.d0(so2.p(yle.u0(i4, this.K0), 30), 1, -1), null, ane.g(i4, 30), this.K0);
        int i5 = yle.g5;
        ule uleVar4 = this.K0;
        TextView textView3 = this.D1;
        ane.X(textView3, i5, uleVar4);
        int M3 = nm.M(24.0f);
        int p3 = so2.p(yle.u0(i4, this.K0), 76);
        ane.R(textView3, yle.h0(M3, M3, M3, M3, 0, p3, p3), null, ane.g(i4, 76), this.K0);
    }

    public final void Q0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.Q0(boolean):void");
    }

    @Override
    public final boolean a0(MotionEvent motionEvent) {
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
        bn5 bn5Var = this.M1;
        if (bn5Var != null) {
            bn5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            ex7.f(this.a).d(new tf2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        uoe uoeVar;
        xle z0;
        rwa rwaVar;
        boolean z;
        ex7.e().n(this, ex7.r4);
        super.dismiss();
        yv1 yv1Var = this.t1;
        yv1Var.getClass();
        boolean z2 = this.G1;
        boolean z3 = this.s1;
        if (!z2 && this.F1 != z3) {
            uoeVar = B0();
        } else {
            uoeVar = null;
        }
        if (!this.G1) {
            wv1 wv1Var = this.q1;
            m4d m4dVar = wv1Var.g;
            if (m4dVar == null) {
                m4dVar = this.o1;
            }
            m4d m4dVar2 = m4dVar;
            if (uoeVar == null) {
                z = true;
            } else {
                z = false;
            }
            wv1Var.s(this.r1, m4dVar2, z, Boolean.valueOf(z3), false);
        }
        if (this.F1 != z3) {
            if (yle.I.o() == z3) {
                z0 = yle.I;
            } else {
                z0 = z0(z3);
            }
            if (this.b2) {
                O0(z0);
            } else {
                yle.q(z0, false, z3);
            }
            if ((yv1Var.getFragmentView() instanceof uwa) && (rwaVar = ((uwa) yv1Var.getFragmentView()).P) != null) {
                rwaVar.invalidate();
            }
        }
        this.b2 = false;
        N0(uoeVar);
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        D0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.H0 == -1 && this.I0 != (u0 = yle.u0(yle.c5, this.K0))) {
                this.I0 = u0;
                boolean z = false;
                nm.t3(this, u0, false, null);
                if (nm.B(u0) > 0.721d) {
                    z = true;
                }
                nm.n3(this, z);
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
        tg2 e = tg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ex7.e().b(this, ex7.r4);
        this.G1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            H0(e.d(7));
        } else {
            G0();
        }
        if (this.t1.i() != null && apa.a1 > 0 && !this.t1.i().self) {
            apa.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", apa.a1).apply();
            bn5 bn5Var = new bn5(9, this.t1.getResourceProvider(), getContext(), false);
            this.M1 = bn5Var;
            bn5Var.setVisibility(4);
            this.M1.setShowingDuration(5000L);
            this.M1.setBottomOffset(-nm.M(8.0f));
            boolean z = this.F1;
            bn5 bn5Var2 = this.M1;
            if (z) {
                bn5Var2.setText(nm.X2(fj6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
            } else {
                bn5Var2.setText(nm.X2(fj6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
            }
            nm.i3(new tf2(this, (byte) 7), 1500L);
            this.c.addView(this.M1, euh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.c5));
    }
}
