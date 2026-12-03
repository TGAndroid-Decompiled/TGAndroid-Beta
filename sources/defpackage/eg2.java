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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class eg2 extends ky0 implements zr7 {
    public static final int b2 = 0;
    public final TextView A1;
    public dg2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public qwb G1;
    public float H1;
    public ValueAnimator I1;
    public fk5 J1;
    public boolean K1;
    public h14 L1;
    public e M1;
    public w22 N1;
    public eu O1;
    public un P1;
    public boolean Q1;
    public mo2 R1;
    public boolean S1;
    public boolean T1;
    public TL_stories.TL_premium_boostsStatus U1;
    public float V1;
    public ValueAnimator W1;
    public boolean X1;
    public boolean Y1;
    public int Z1;
    public int a2;
    public final ImageView h1;
    public final de0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final cg2 m1;
    public final zv1 n1;
    public final h14 o1;
    public final boolean p1;
    public final bw1 q1;
    public final lc9 r1;
    public final u86 s1;
    public final kn4 t1;
    public final k79 u1;
    public final ej1 v1;
    public final zf2 w1;
    public final View x1;
    public final un y1;
    public final un z1;

    public eg2(bw1 bw1Var, zv1 zv1Var) {
        super(1, (rtb) zv1Var, (Context) bw1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = bw1Var;
        this.n1 = zv1Var;
        this.o1 = zv1Var.f;
        this.l1 = zv1Var.g;
        this.p1 = wtb.I.o();
        cg2 cg2Var = new cg2(this.a, bw1Var.a(), zv1Var, 0);
        this.m1 = cg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = wtb.i5;
            this.F0 = wtb.v0(i, this.H0);
            ol.p3(this, wtb.v0(i, this.H0), false, null);
            if (ol.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            ol.j3(this, z);
        } else {
            I(wtb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(of6.M0(2131745366, null));
        ig4.w(textView, wtb.j5, this.H0, 1, 20.0f);
        textView.setPadding(ol.M(12.0f), ol.M(6.0f), ol.M(12.0f), ol.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = ol.M(10.0f);
        imageView.setPadding(M, M, M, M);
        de0 de0Var = new de0(false);
        this.i1 = de0Var;
        imageView.setImageDrawable(de0Var);
        imageView.setOnClickListener(new pf2(this, (byte) 1));
        frameLayout.addView(imageView, sye.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, sye.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = wtb.Fi;
        int v0 = wtb.v0(i2, this.H0);
        int M2 = ol.M(28.0f);
        k79 k79Var = new k79(2131624237, M2, M2, false, null);
        this.u1 = k79Var;
        this.C1 = !wtb.I.o();
        J0(wtb.I.o(), false);
        k79Var.F(true);
        k79Var.h = true;
        this.Z1 = v0;
        k79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        ej1 ej1Var = new ej1((byte) 1, getContext(), this);
        this.v1 = ej1Var;
        ej1Var.setAnimation(k79Var);
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        ej1Var.setOnClickListener(new pf2(this, (byte) 2));
        frameLayout.addView(ej1Var, sye.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new v86(getContext());
        lc9 lc9Var = new lc9(getContext(), null);
        this.r1 = lc9Var;
        lc9Var.setAdapter(cg2Var);
        lc9Var.setDrawSelection(false);
        lc9Var.setClipChildren(false);
        lc9Var.setClipToPadding(false);
        lc9Var.setHasFixedSize(true);
        lc9Var.setItemAnimator(null);
        lc9Var.setNestedScrollingEnabled(false);
        getContext();
        u86 u86Var = new u86(0, false);
        this.s1 = u86Var;
        lc9Var.setLayoutManager(u86Var);
        lc9Var.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        lc9Var.setOnItemClickListener(new u(this, (byte) 12));
        lc9Var.setOnScrollListener(new y(this, (byte) 27));
        kn4 kn4Var = new kn4(getContext(), this.H0);
        this.t1 = kn4Var;
        kn4Var.setViewType(14);
        kn4Var.setVisibility(0);
        frameLayout.addView(kn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(lc9Var, sye.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = ol.M(6.0f);
        int v02 = wtb.v0(i2, this.H0);
        int i3 = wtb.Hi;
        int v03 = wtb.v0(i3, this.H0);
        Drawable i0 = wtb.i0(M3, M3, M3, M3, v02, v03, v03);
        qub M4 = uub.M(i2);
        qub M5 = uub.M(i3);
        rtb rtbVar = this.H0;
        view.setBackground(i0);
        uub.j(view, i0, M4, M5, rtbVar);
        view.setOnClickListener(new pf2(this, (byte) 3));
        frameLayout.addView(view, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(of6.M0(2131752095, null));
        } else {
            textView2.setText(of6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        un unVar = new un(getContext(), true, true, true);
        this.y1 = unVar;
        unVar.getDrawable().q(true);
        unVar.n = false;
        unVar.setGravity(17);
        int i4 = wtb.Ji;
        uub.U(unVar, i4, this.H0);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        frameLayout.addView(unVar, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        un unVar2 = new un(getContext(), true, true, true);
        this.z1 = unVar2;
        unVar2.getDrawable().q(true);
        unVar2.n = false;
        unVar2.setGravity(17);
        uub.U(unVar2, i4, this.H0);
        unVar2.setTextSize(ol.M(12.0f));
        unVar2.setAlpha(0.0f);
        unVar2.setTranslationY(ol.M(11.0f));
        frameLayout.addView(unVar2, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(of6.M0(2131745799, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new rc1(this, bw1Var, (byte) 20));
            frameLayout.addView(textView3, sye.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (bw1Var.i() != null) {
                str = lhc.k(bw1Var.i(), true);
            } else {
                TLRPC.Chat chat = bw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(of6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, sye.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(qwb qwbVar) {
        if (qwbVar == null) {
            return;
        }
        float width = qwbVar.getWidth() / 2.0f;
        float max = Math.max(width, qwbVar.getWidth() - width);
        float max2 = Math.max(0.0f, qwbVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qwbVar, qwb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(fv3.e);
        ofFloat.addListener(new z81(qwbVar, (byte) 27));
        ofFloat.start();
    }

    public static vtb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (wtb.O0(string) != null && !wtb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (wtb.O0(string2) != null && wtb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return wtb.O0(str2);
        }
        return wtb.O0(str);
    }

    public final defpackage.qwb A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.A0():qwb");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = of6.M0(2131752153, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131752154, null);
            alertDialog$Builder.j(of6.M0(2131752156, null), new md(this) {
                public final eg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(pd pdVar2, int i) {
                    byte b = r2;
                    eg2 eg2Var = this.b;
                    switch (b) {
                        case 0:
                            eg2Var.z0(false);
                            return;
                        default:
                            eg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(of6.M0(2131752155, null), new md(this) {
                public final eg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(pd pdVar2, int i) {
                    byte b = r2;
                    eg2 eg2Var = this.b;
                    switch (b) {
                        case 0:
                            eg2Var.z0(false);
                            return;
                        default:
                            eg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
            return;
        }
        dismiss();
    }

    public final void C0() {
        try {
            int v0 = wtb.v0(wtb.Fi, this.H0);
            k79 k79Var = this.u1;
            if (k79Var != null && v0 != this.Z1) {
                this.Z1 = v0;
                k79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            de0 de0Var = this.i1;
            if (de0Var != null) {
                int i = wtb.j5;
                de0Var.a(wtb.v0(i, this.H0));
                de0Var.b(wtb.v0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = wtb.v0(wtb.h5, this.H0);
            if (v02 != this.a2) {
                this.a2 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            wtb.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            h14 h14Var = this.B1.a;
            boolean z = h14Var.a;
            boolean z2 = this.C1;
            zv1 zv1Var = this.n1;
            if (z) {
                zv1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                zv1Var.q(h14Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            w22 w22Var = this.N1;
            if (w22Var != null) {
                u32 u32Var = w22Var.x1;
                if (u32Var != null) {
                    boolean z3 = this.C1;
                    jz0 jz0Var = u32Var.M;
                    ((ArrayList) jz0Var.e).clear();
                    WallpapersListActivity.A0((ArrayList) jz0Var.e, z3);
                    jz0Var.f();
                }
                this.N1.O();
            }
            cg2 cg2Var = this.m1;
            if (cg2Var != null && cg2Var.d != null) {
                for (int i = 0; i < cg2Var.d.size(); i++) {
                    ((dg2) cg2Var.d.get(i)).c = this.C1 ? 1 : 0;
                }
                cg2Var.f();
            }
        }
    }

    public final boolean E0() {
        zub zubVar;
        if (this.B1 == null) {
            return false;
        }
        h14 h14Var = this.L1;
        zub zubVar2 = null;
        if (h14Var != null) {
            zubVar = h14Var.c;
        } else {
            zubVar = null;
        }
        if (zubVar == null) {
            zubVar = zub.d("❌");
        }
        h14 h14Var2 = this.B1.a;
        if (h14Var2 != null) {
            zubVar2 = h14Var2.c;
        }
        if (zubVar2 == null) {
            zubVar2 = zub.d("❌");
        }
        return !zub.a(zubVar, zubVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.Q1) {
            qg2 e = qg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.Q1 = true;
            if (e.f.c) {
                e.o(new ag2(this, e), false);
                return;
            }
            bg2 bg2Var = new bg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            pg2 pg2Var = e.f;
            if (currentTimeMillis - pg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) pg2Var.d) != null && pg2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            pg2 pg2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) pg2Var2.e;
            tl_getUniqueGiftChatThemes.hash = pg2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            uq3 uq3Var = qg2.s;
            Objects.requireNonNull(uq3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new fg2(uq3Var, (byte) 0), new gg2(e, bg2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        zub zubVar;
        if (arrayList.isEmpty()) {
            return;
        }
        dg2 dg2Var = new dg2((h14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            h14 h14Var = this.n1.f;
            this.L1 = h14Var;
            if (h14Var != null) {
                h14Var.k();
            }
        }
        arrayList2.add(0, dg2Var);
        if (!this.K1) {
            this.B1 = dg2Var;
        }
        h14 h14Var2 = this.L1;
        if (h14Var2 != null) {
            zubVar = h14Var2.c;
        } else {
            zubVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            h14 h14Var3 = (h14) arrayList.get(i);
            dg2 dg2Var2 = new dg2(h14Var3);
            h14Var3.m(this.a);
            dg2Var2.c = this.C1 ? 1 : 0;
            if (zub.a(h14Var3.c, zubVar)) {
                arrayList2.add(1, dg2Var2);
                z = true;
            } else {
                arrayList2.add(dg2Var2);
            }
            i++;
            z = z;
        }
        h14 h14Var4 = this.L1;
        if (h14Var4 != null && !z) {
            dg2 dg2Var3 = new dg2(h14Var4);
            h14Var4.m(this.a);
            dg2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, dg2Var3);
        }
        cg2 cg2Var = this.m1;
        cg2Var.d = arrayList2;
        cg2Var.f();
        this.v1.setVisibility(0);
        if (!this.K1) {
            I0(false);
            this.r1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.K1 = true;
        P0(true);
    }

    public final void H0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            this.E1 = false;
            this.q1.getClass();
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            h14 h14Var = this.B1.a;
            boolean z = h14Var.a;
            boolean z2 = this.C1;
            zv1 zv1Var = this.n1;
            if (z) {
                zv1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                zv1Var.q(h14Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        cg2 cg2Var = this.m1;
        ArrayList arrayList = cg2Var.d;
        h14 h14Var = this.L1;
        u86 u86Var = this.s1;
        lc9 lc9Var = this.r1;
        if (h14Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (zub.a(((dg2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (dg2) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                this.F1 = i;
                cg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, cg2Var.d.size() - 1);
                if (z) {
                    lc9Var.C0(min);
                } else {
                    u86Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (dg2) arrayList.get(0);
            cg2Var.E(0);
            if (z) {
                lc9Var.C0(0);
            } else {
                u86Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            ej1 ej1Var = this.v1;
            k79 k79Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = k79Var.e[0];
                }
                k79Var.L(i2);
                if (ej1Var != null) {
                    ej1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = k79Var.e[0] - 1;
            } else {
                i = 0;
            }
            k79Var.J(i, false, true);
            k79Var.L(i);
            if (ej1Var != null) {
                ej1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.K0(boolean):void");
    }

    public final void L0(mwb mwbVar) {
        ?? obj = new Object();
        obj.a = true;
        bw1 bw1Var = this.q1;
        mwbVar.a.a = bw1Var.getResourceProvider();
        mwbVar.r1 = new yf2(this);
        obj.c = new rc((byte) 24);
        obj.d = new nf2(this, (byte) 5);
        obj.b = new nf2(this, (byte) 6);
        obj.e = true;
        this.M1 = mwbVar;
        bw1Var.showAsSheet(mwbVar, obj);
    }

    public final void N0(vtb vtbVar) {
        if (vtbVar != null && vtbVar != wtb.I) {
            this.X1 = true;
            try {
                ds7.e().k(ds7.w4, vtbVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            uub.X(textView, wtb.p5, this.H0);
            int M = ol.M(6.0f);
            int i = wtb.Fi;
            int o = lo2.o(wtb.v0(i, this.H0), 76);
            eg0 i0 = wtb.i0(M, M, M, M, 0, o, o);
            qub g = uub.g(i, 76);
            rtb rtbVar = this.H0;
            textView.setBackground(i0);
            uub.j(textView, i0, null, g, rtbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = wtb.p7;
            uub.X(textView2, i2, this.H0);
            int M2 = ol.M(6.0f);
            int o2 = lo2.o(wtb.v0(i2, this.H0), 76);
            eg0 i02 = wtb.i0(M2, M2, M2, M2, 0, o2, o2);
            qub g2 = uub.g(i2, 76);
            rtb rtbVar2 = this.H0;
            textView2.setBackground(i02);
            uub.j(textView2, i02, null, g2, rtbVar2);
        }
        int i3 = wtb.j5;
        eg0 f0 = wtb.f0(lo2.o(wtb.v0(i3, this.H0), 30), 1, -1);
        qub g3 = uub.g(i3, 30);
        rtb rtbVar3 = this.H0;
        ImageView imageView = this.h1;
        uub.R(imageView, f0, null, g3, rtbVar3);
        int v0 = wtb.v0(i3, this.H0);
        de0 de0Var = this.i1;
        de0Var.a(v0);
        de0Var.b(wtb.v0(i3, this.H0));
        imageView.invalidate();
        int i4 = wtb.Fi;
        uub.R(this.v1, wtb.f0(lo2.o(wtb.v0(i4, this.H0), 30), 1, -1), null, uub.g(i4, 30), this.H0);
        int i5 = wtb.m5;
        rtb rtbVar4 = this.H0;
        TextView textView3 = this.A1;
        uub.X(textView3, i5, rtbVar4);
        int M3 = ol.M(6.0f);
        int o3 = lo2.o(wtb.v0(i4, this.H0), 76);
        uub.R(textView3, wtb.i0(M3, M3, M3, M3, 0, o3, o3), null, uub.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        rf2 rf2Var = new rf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof mwb) {
                arrayList.addAll(((mwb) eVar).U0());
                return arrayList;
            }
        }
        w22 w22Var = this.N1;
        if (w22Var != null) {
            arrayList.addAll(w22Var.h());
        }
        int i = 0;
        arrayList.add(new wub((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, rf2Var, wtb.h5));
        int i2 = wtb.Fi;
        View view = this.x1;
        arrayList.add(new wub(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wub) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.P0(boolean):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent != null && E0()) {
            int x = (int) motionEvent.getX();
            if (((int) motionEvent.getY()) < this.b.getTop() || x < this.b.getLeft() || x > this.b.getRight()) {
                this.q1.getFragmentView().dispatchTouchEvent(motionEvent);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a0(float f) {
        fk5 fk5Var = this.J1;
        if (fk5Var != null) {
            fk5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            ds7.f(this.a).d(new nf2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        qwb qwbVar;
        vtb y0;
        boolean z;
        ds7.e().n(this, ds7.l4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            qwbVar = A0();
        } else {
            qwbVar = null;
        }
        if (!this.D1) {
            zv1 zv1Var = this.n1;
            TLRPC.WallPaper wallPaper = zv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (qwbVar == null) {
                z = true;
            } else {
                z = false;
            }
            zv1Var.q(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (wtb.I.o() == z3) {
                y0 = wtb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                wtb.t(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(qwbVar);
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (v0 = wtb.v0(wtb.i5, this.H0))) {
                this.F0 = v0;
                boolean z = false;
                ol.p3(this, v0, false, null);
                if (ol.B(v0) > 0.721d) {
                    z = true;
                }
                ol.j3(this, z);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        B0();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        qg2 e = qg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ds7.e().b(this, ds7.l4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.i() != null && lka.Z0 > 0 && !this.q1.i().self) {
            lka.Z0--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", lka.Z0).apply();
            fk5 fk5Var = new fk5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = fk5Var;
            fk5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-ol.M(8.0f));
            boolean z = this.C1;
            fk5 fk5Var2 = this.J1;
            if (z) {
                fk5Var2.setText(ol.T2(of6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
            } else {
                fk5Var2.setText(ol.T2(of6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
            }
            ol.e3(new nf2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, sye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.i5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.z0(boolean):void");
    }
}
