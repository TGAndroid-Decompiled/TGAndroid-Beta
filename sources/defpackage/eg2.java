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
public final class eg2 extends ly0 implements nt7 {
    public static final int b2 = 0;
    public final TextView A1;
    public dg2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public gyb G1;
    public float H1;
    public ValueAnimator I1;
    public pk5 J1;
    public boolean K1;
    public i14 L1;
    public e M1;
    public w22 N1;
    public fu O1;
    public vn P1;
    public boolean Q1;
    public no2 R1;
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
    public final ee0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final cg2 m1;
    public final zv1 n1;
    public final i14 o1;
    public final boolean p1;
    public final bw1 q1;
    public final td9 r1;
    public final g96 s1;
    public final vn4 t1;
    public final u89 u1;
    public final ej1 v1;
    public final zf2 w1;
    public final View x1;
    public final vn y1;
    public final vn z1;

    public eg2(bw1 bw1Var, zv1 zv1Var) {
        super(1, (hvb) zv1Var, (Context) bw1Var.getParentActivity(), true);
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
        this.p1 = lvb.I.o();
        cg2 cg2Var = new cg2(this.a, bw1Var.a(), zv1Var, 0);
        this.m1 = cg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = lvb.i5;
            this.F0 = lvb.v0(i, this.H0);
            pl.q3(this, lvb.v0(i, this.H0), false, null);
            if (pl.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            pl.k3(this, z);
        } else {
            H(lvb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(ag6.M0(2131745323, null));
        tg4.x(textView, lvb.j5, this.H0, 1, 20.0f);
        textView.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = pl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ee0 ee0Var = new ee0(false);
        this.i1 = ee0Var;
        imageView.setImageDrawable(ee0Var);
        imageView.setOnClickListener(new pf2(this, (byte) 1));
        frameLayout.addView(imageView, j0f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, j0f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = lvb.Fi;
        int v0 = lvb.v0(i2, this.H0);
        int M2 = pl.M(28.0f);
        u89 u89Var = new u89(2131624237, M2, M2, false, null);
        this.u1 = u89Var;
        this.C1 = !lvb.I.o();
        J0(lvb.I.o(), false);
        u89Var.F(true);
        u89Var.h = true;
        this.Z1 = v0;
        u89Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        ej1 ej1Var = new ej1((byte) 1, getContext(), this);
        this.v1 = ej1Var;
        ej1Var.setAnimation(u89Var);
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        ej1Var.setOnClickListener(new pf2(this, (byte) 2));
        frameLayout.addView(ej1Var, j0f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new h96(getContext());
        td9 td9Var = new td9(getContext(), null);
        this.r1 = td9Var;
        td9Var.setAdapter(cg2Var);
        td9Var.setDrawSelection(false);
        td9Var.setClipChildren(false);
        td9Var.setClipToPadding(false);
        td9Var.setHasFixedSize(true);
        td9Var.setItemAnimator(null);
        td9Var.setNestedScrollingEnabled(false);
        getContext();
        g96 g96Var = new g96(0, false);
        this.s1 = g96Var;
        td9Var.setLayoutManager(g96Var);
        td9Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        td9Var.setOnItemClickListener(new u(this, (byte) 12));
        td9Var.setOnScrollListener(new y(this, (byte) 27));
        vn4 vn4Var = new vn4(getContext(), this.H0);
        this.t1 = vn4Var;
        vn4Var.setViewType(14);
        vn4Var.setVisibility(0);
        frameLayout.addView(vn4Var, j0f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(td9Var, j0f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = pl.M(6.0f);
        int v02 = lvb.v0(i2, this.H0);
        int i3 = lvb.Hi;
        int v03 = lvb.v0(i3, this.H0);
        Drawable i0 = lvb.i0(M3, M3, M3, M3, v02, v03, v03);
        fwb M4 = jwb.M(i2);
        fwb M5 = jwb.M(i3);
        hvb hvbVar = this.H0;
        view.setBackground(i0);
        jwb.j(view, i0, M4, M5, hvbVar);
        view.setOnClickListener(new pf2(this, (byte) 3));
        frameLayout.addView(view, j0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(ag6.M0(2131752095, null));
        } else {
            textView2.setText(ag6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, j0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vn vnVar = new vn(getContext(), true, true, true);
        this.y1 = vnVar;
        vnVar.getDrawable().q(true);
        vnVar.n = false;
        vnVar.setGravity(17);
        int i4 = lvb.Ji;
        jwb.U(vnVar, i4, this.H0);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        frameLayout.addView(vnVar, j0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vn vnVar2 = new vn(getContext(), true, true, true);
        this.z1 = vnVar2;
        vnVar2.getDrawable().q(true);
        vnVar2.n = false;
        vnVar2.setGravity(17);
        jwb.U(vnVar2, i4, this.H0);
        vnVar2.setTextSize(pl.M(12.0f));
        vnVar2.setAlpha(0.0f);
        vnVar2.setTranslationY(pl.M(11.0f));
        frameLayout.addView(vnVar2, j0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(ag6.M0(2131745756, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new sc1(this, bw1Var, (byte) 20));
            frameLayout.addView(textView3, j0f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (bw1Var.h() != null) {
                str = bjc.k(bw1Var.h(), true);
            } else {
                TLRPC.Chat chat = bw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(ag6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, j0f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(gyb gybVar) {
        if (gybVar == null) {
            return;
        }
        float width = gybVar.getWidth() / 2.0f;
        float max = Math.max(width, gybVar.getWidth() - width);
        float max2 = Math.max(0.0f, gybVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gybVar, gyb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(hv3.e);
        ofFloat.addListener(new a91(gybVar, (byte) 27));
        ofFloat.start();
    }

    public static kvb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (lvb.O0(string) != null && !lvb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (lvb.O0(string2) != null && lvb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return lvb.O0(str2);
        }
        return lvb.O0(str);
    }

    public final defpackage.gyb A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.A0():gyb");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = ag6.M0(2131752153, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131752154, null);
            alertDialog$Builder.j(ag6.M0(2131752156, null), new nd(this) {
                public final eg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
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
            alertDialog$Builder.g(ag6.M0(2131752155, null), new nd(this) {
                public final eg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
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
            int v0 = lvb.v0(lvb.Fi, this.H0);
            u89 u89Var = this.u1;
            if (u89Var != null && v0 != this.Z1) {
                this.Z1 = v0;
                u89Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            ee0 ee0Var = this.i1;
            if (ee0Var != null) {
                int i = lvb.j5;
                ee0Var.a(lvb.v0(i, this.H0));
                ee0Var.b(lvb.v0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = lvb.v0(lvb.h5, this.H0);
            if (v02 != this.a2) {
                this.a2 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            lvb.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            i14 i14Var = this.B1.a;
            boolean z = i14Var.a;
            boolean z2 = this.C1;
            zv1 zv1Var = this.n1;
            if (z) {
                zv1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                zv1Var.q(i14Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            w22 w22Var = this.N1;
            if (w22Var != null) {
                u32 u32Var = w22Var.x1;
                if (u32Var != null) {
                    boolean z3 = this.C1;
                    kz0 kz0Var = u32Var.M;
                    ((ArrayList) kz0Var.e).clear();
                    WallpapersListActivity.A0((ArrayList) kz0Var.e, z3);
                    kz0Var.f();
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
        owb owbVar;
        if (this.B1 == null) {
            return false;
        }
        i14 i14Var = this.L1;
        owb owbVar2 = null;
        if (i14Var != null) {
            owbVar = i14Var.c;
        } else {
            owbVar = null;
        }
        if (owbVar == null) {
            owbVar = owb.d("❌");
        }
        i14 i14Var2 = this.B1.a;
        if (i14Var2 != null) {
            owbVar2 = i14Var2.c;
        }
        if (owbVar2 == null) {
            owbVar2 = owb.d("❌");
        }
        return !owb.a(owbVar, owbVar2);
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
            vq3 vq3Var = qg2.s;
            Objects.requireNonNull(vq3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new fg2(vq3Var, (byte) 0), new gg2(e, bg2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        owb owbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        dg2 dg2Var = new dg2((i14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            i14 i14Var = this.n1.f;
            this.L1 = i14Var;
            if (i14Var != null) {
                i14Var.k();
            }
        }
        arrayList2.add(0, dg2Var);
        if (!this.K1) {
            this.B1 = dg2Var;
        }
        i14 i14Var2 = this.L1;
        if (i14Var2 != null) {
            owbVar = i14Var2.c;
        } else {
            owbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            i14 i14Var3 = (i14) arrayList.get(i);
            dg2 dg2Var2 = new dg2(i14Var3);
            i14Var3.m(this.a);
            dg2Var2.c = this.C1 ? 1 : 0;
            if (owb.a(i14Var3.c, owbVar)) {
                arrayList2.add(1, dg2Var2);
                z = true;
            } else {
                arrayList2.add(dg2Var2);
            }
            i++;
            z = z;
        }
        i14 i14Var4 = this.L1;
        if (i14Var4 != null && !z) {
            dg2 dg2Var3 = new dg2(i14Var4);
            i14Var4.m(this.a);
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
            i14 i14Var = this.B1.a;
            boolean z = i14Var.a;
            boolean z2 = this.C1;
            zv1 zv1Var = this.n1;
            if (z) {
                zv1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                zv1Var.q(i14Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        cg2 cg2Var = this.m1;
        ArrayList arrayList = cg2Var.d;
        i14 i14Var = this.L1;
        g96 g96Var = this.s1;
        td9 td9Var = this.r1;
        if (i14Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (owb.a(((dg2) arrayList.get(i)).a.c, this.L1.c)) {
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
                    td9Var.C0(min);
                } else {
                    g96Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (dg2) arrayList.get(0);
            cg2Var.E(0);
            if (z) {
                td9Var.C0(0);
            } else {
                g96Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            ej1 ej1Var = this.v1;
            u89 u89Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = u89Var.e[0];
                }
                u89Var.L(i2);
                if (ej1Var != null) {
                    ej1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = u89Var.e[0] - 1;
            } else {
                i = 0;
            }
            u89Var.J(i, false, true);
            u89Var.L(i);
            if (ej1Var != null) {
                ej1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.K0(boolean):void");
    }

    public final void L0(cyb cybVar) {
        ?? obj = new Object();
        obj.a = true;
        bw1 bw1Var = this.q1;
        cybVar.a.a = bw1Var.getResourceProvider();
        cybVar.r1 = new yf2(this);
        obj.c = new sc((byte) 24);
        obj.d = new nf2(this, (byte) 5);
        obj.b = new nf2(this, (byte) 6);
        obj.e = true;
        this.M1 = cybVar;
        bw1Var.showAsSheet(cybVar, obj);
    }

    public final void N0(kvb kvbVar) {
        if (kvbVar != null && kvbVar != lvb.I) {
            this.X1 = true;
            try {
                rt7.e().k(rt7.y4, kvbVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            jwb.X(textView, lvb.p5, this.H0);
            int M = pl.M(6.0f);
            int i = lvb.Fi;
            int o = mo2.o(lvb.v0(i, this.H0), 76);
            fg0 i0 = lvb.i0(M, M, M, M, 0, o, o);
            fwb g = jwb.g(i, 76);
            hvb hvbVar = this.H0;
            textView.setBackground(i0);
            jwb.j(textView, i0, null, g, hvbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = lvb.p7;
            jwb.X(textView2, i2, this.H0);
            int M2 = pl.M(6.0f);
            int o2 = mo2.o(lvb.v0(i2, this.H0), 76);
            fg0 i02 = lvb.i0(M2, M2, M2, M2, 0, o2, o2);
            fwb g2 = jwb.g(i2, 76);
            hvb hvbVar2 = this.H0;
            textView2.setBackground(i02);
            jwb.j(textView2, i02, null, g2, hvbVar2);
        }
        int i3 = lvb.j5;
        fg0 f0 = lvb.f0(mo2.o(lvb.v0(i3, this.H0), 30), 1, -1);
        fwb g3 = jwb.g(i3, 30);
        hvb hvbVar3 = this.H0;
        ImageView imageView = this.h1;
        jwb.R(imageView, f0, null, g3, hvbVar3);
        int v0 = lvb.v0(i3, this.H0);
        ee0 ee0Var = this.i1;
        ee0Var.a(v0);
        ee0Var.b(lvb.v0(i3, this.H0));
        imageView.invalidate();
        int i4 = lvb.Fi;
        jwb.R(this.v1, lvb.f0(mo2.o(lvb.v0(i4, this.H0), 30), 1, -1), null, jwb.g(i4, 30), this.H0);
        int i5 = lvb.m5;
        hvb hvbVar4 = this.H0;
        TextView textView3 = this.A1;
        jwb.X(textView3, i5, hvbVar4);
        int M3 = pl.M(6.0f);
        int o3 = mo2.o(lvb.v0(i4, this.H0), 76);
        jwb.R(textView3, lvb.i0(M3, M3, M3, M3, 0, o3, o3), null, jwb.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        rf2 rf2Var = new rf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof cyb) {
                arrayList.addAll(((cyb) eVar).U0());
                return arrayList;
            }
        }
        w22 w22Var = this.N1;
        if (w22Var != null) {
            arrayList.addAll(w22Var.h());
        }
        int i = 0;
        arrayList.add(new lwb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, rf2Var, lvb.h5));
        int i2 = lvb.Fi;
        View view = this.x1;
        arrayList.add(new lwb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lwb) obj).n = this.n1;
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
        pk5 pk5Var = this.J1;
        if (pk5Var != null) {
            pk5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            rt7.f(this.a).d(new nf2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        gyb gybVar;
        kvb y0;
        boolean z;
        rt7.e().n(this, rt7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            gybVar = A0();
        } else {
            gybVar = null;
        }
        if (!this.D1) {
            zv1 zv1Var = this.n1;
            TLRPC.WallPaper wallPaper = zv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (gybVar == null) {
                z = true;
            } else {
                z = false;
            }
            zv1Var.q(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (lvb.I.o() == z3) {
                y0 = lvb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                lvb.t(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(gybVar);
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (v0 = lvb.v0(lvb.i5, this.H0))) {
                this.F0 = v0;
                boolean z = false;
                pl.q3(this, v0, false, null);
                if (pl.B(v0) > 0.721d) {
                    z = true;
                }
                pl.k3(this, z);
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
        rt7.e().b(this, rt7.n4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.h() != null && tla.Z0 > 0 && !this.q1.h().self) {
            tla.Z0--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", tla.Z0).apply();
            pk5 pk5Var = new pk5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = pk5Var;
            pk5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-pl.M(8.0f));
            boolean z = this.C1;
            pk5 pk5Var2 = this.J1;
            if (z) {
                pk5Var2.setText(pl.U2(ag6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
            } else {
                pk5Var2.setText(pl.U2(ag6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
            }
            pl.f3(new nf2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, j0f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.i5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.z0(boolean):void");
    }
}
