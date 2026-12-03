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
public final class fg2 extends ly0 implements as7 {
    public static final int b2 = 0;
    public final TextView A1;
    public eg2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public qwb G1;
    public float H1;
    public ValueAnimator I1;
    public hk5 J1;
    public boolean K1;
    public i14 L1;
    public e M1;
    public x22 N1;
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
    public final dg2 m1;
    public final aw1 n1;
    public final i14 o1;
    public final boolean p1;
    public final cw1 q1;
    public final mc9 r1;
    public final w86 s1;
    public final mn4 t1;
    public final l79 u1;
    public final fj1 v1;
    public final ag2 w1;
    public final View x1;
    public final vn y1;
    public final vn z1;

    public fg2(cw1 cw1Var, aw1 aw1Var) {
        super(1, (stb) aw1Var, (Context) cw1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = cw1Var;
        this.n1 = aw1Var;
        this.o1 = aw1Var.f;
        this.l1 = aw1Var.g;
        this.p1 = wtb.I.o();
        dg2 dg2Var = new dg2(this.a, cw1Var.a(), aw1Var, 0);
        this.m1 = dg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = wtb.i5;
            this.F0 = wtb.v0(i, this.H0);
            pl.q3(this, wtb.v0(i, this.H0), false, null);
            if (pl.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            pl.k3(this, z);
        } else {
            I(wtb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(qf6.M0(2131745364, null));
        zt2.t(textView, wtb.j5, this.H0, 1, 20.0f);
        textView.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = pl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ee0 ee0Var = new ee0(false);
        this.i1 = ee0Var;
        imageView.setImageDrawable(ee0Var);
        imageView.setOnClickListener(new qf2(this, (byte) 1));
        frameLayout.addView(imageView, sye.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, sye.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = wtb.Fi;
        int v0 = wtb.v0(i2, this.H0);
        int M2 = pl.M(28.0f);
        l79 l79Var = new l79(2131624237, M2, M2, false, null);
        this.u1 = l79Var;
        this.C1 = !wtb.I.o();
        J0(wtb.I.o(), false);
        l79Var.F(true);
        l79Var.h = true;
        this.Z1 = v0;
        l79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        fj1 fj1Var = new fj1((byte) 1, getContext(), this);
        this.v1 = fj1Var;
        fj1Var.setAnimation(l79Var);
        fj1Var.setScaleType(ImageView.ScaleType.CENTER);
        fj1Var.setOnClickListener(new qf2(this, (byte) 2));
        frameLayout.addView(fj1Var, sye.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new x86(getContext());
        mc9 mc9Var = new mc9(getContext(), null);
        this.r1 = mc9Var;
        mc9Var.setAdapter(dg2Var);
        mc9Var.setDrawSelection(false);
        mc9Var.setClipChildren(false);
        mc9Var.setClipToPadding(false);
        mc9Var.setHasFixedSize(true);
        mc9Var.setItemAnimator(null);
        mc9Var.setNestedScrollingEnabled(false);
        getContext();
        w86 w86Var = new w86(0, false);
        this.s1 = w86Var;
        mc9Var.setLayoutManager(w86Var);
        mc9Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        mc9Var.setOnItemClickListener(new u(this, (byte) 12));
        mc9Var.setOnScrollListener(new y(this, (byte) 27));
        mn4 mn4Var = new mn4(getContext(), this.H0);
        this.t1 = mn4Var;
        mn4Var.setViewType(14);
        mn4Var.setVisibility(0);
        frameLayout.addView(mn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(mc9Var, sye.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = pl.M(6.0f);
        int v02 = wtb.v0(i2, this.H0);
        int i3 = wtb.Hi;
        int v03 = wtb.v0(i3, this.H0);
        Drawable i0 = wtb.i0(M3, M3, M3, M3, v02, v03, v03);
        qub M4 = uub.M(i2);
        qub M5 = uub.M(i3);
        stb stbVar = this.H0;
        view.setBackground(i0);
        uub.j(view, i0, M4, M5, stbVar);
        view.setOnClickListener(new qf2(this, (byte) 3));
        frameLayout.addView(view, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(qf6.M0(2131752095, null));
        } else {
            textView2.setText(qf6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vn vnVar = new vn(getContext(), true, true, true);
        this.y1 = vnVar;
        vnVar.getDrawable().q(true);
        vnVar.n = false;
        vnVar.setGravity(17);
        int i4 = wtb.Ji;
        uub.U(vnVar, i4, this.H0);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        frameLayout.addView(vnVar, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vn vnVar2 = new vn(getContext(), true, true, true);
        this.z1 = vnVar2;
        vnVar2.getDrawable().q(true);
        vnVar2.n = false;
        vnVar2.setGravity(17);
        uub.U(vnVar2, i4, this.H0);
        vnVar2.setTextSize(pl.M(12.0f));
        vnVar2.setAlpha(0.0f);
        vnVar2.setTranslationY(pl.M(11.0f));
        frameLayout.addView(vnVar2, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(qf6.M0(2131745797, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new sc1(this, cw1Var, (byte) 20));
            frameLayout.addView(textView3, sye.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (cw1Var.i() != null) {
                str = mhc.k(cw1Var.i(), true);
            } else {
                TLRPC.Chat chat = cw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(qf6.a0("ChatThemeApplyHint", null, 2131752163, str));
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
        ofFloat.setInterpolator(gv3.e);
        ofFloat.addListener(new a91(qwbVar, (byte) 27));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg2.A0():qwb");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = qf6.M0(2131752153, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131752154, null);
            alertDialog$Builder.j(qf6.M0(2131752156, null), new nd(this) {
                public final fg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
                    byte b = r2;
                    fg2 fg2Var = this.b;
                    switch (b) {
                        case 0:
                            fg2Var.z0(false);
                            return;
                        default:
                            fg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(qf6.M0(2131752155, null), new nd(this) {
                public final fg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
                    byte b = r2;
                    fg2 fg2Var = this.b;
                    switch (b) {
                        case 0:
                            fg2Var.z0(false);
                            return;
                        default:
                            fg2Var.dismiss();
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
            l79 l79Var = this.u1;
            if (l79Var != null && v0 != this.Z1) {
                this.Z1 = v0;
                l79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            ee0 ee0Var = this.i1;
            if (ee0Var != null) {
                int i = wtb.j5;
                ee0Var.a(wtb.v0(i, this.H0));
                ee0Var.b(wtb.v0(i, this.H0));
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
            ve4.g(e, true);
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
            i14 i14Var = this.B1.a;
            boolean z = i14Var.a;
            boolean z2 = this.C1;
            aw1 aw1Var = this.n1;
            if (z) {
                aw1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                aw1Var.q(i14Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            x22 x22Var = this.N1;
            if (x22Var != null) {
                v32 v32Var = x22Var.x1;
                if (v32Var != null) {
                    boolean z3 = this.C1;
                    kz0 kz0Var = v32Var.M;
                    ((ArrayList) kz0Var.e).clear();
                    WallpapersListActivity.A0((ArrayList) kz0Var.e, z3);
                    kz0Var.f();
                }
                this.N1.O();
            }
            dg2 dg2Var = this.m1;
            if (dg2Var != null && dg2Var.d != null) {
                for (int i = 0; i < dg2Var.d.size(); i++) {
                    ((eg2) dg2Var.d.get(i)).c = this.C1 ? 1 : 0;
                }
                dg2Var.f();
            }
        }
    }

    public final boolean E0() {
        zub zubVar;
        if (this.B1 == null) {
            return false;
        }
        i14 i14Var = this.L1;
        zub zubVar2 = null;
        if (i14Var != null) {
            zubVar = i14Var.c;
        } else {
            zubVar = null;
        }
        if (zubVar == null) {
            zubVar = zub.d("❌");
        }
        i14 i14Var2 = this.B1.a;
        if (i14Var2 != null) {
            zubVar2 = i14Var2.c;
        }
        if (zubVar2 == null) {
            zubVar2 = zub.d("❌");
        }
        return !zub.a(zubVar, zubVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.Q1) {
            rg2 e = rg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.Q1 = true;
            if (e.f.c) {
                e.o(new bg2(this, e), false);
                return;
            }
            cg2 cg2Var = new cg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            qg2 qg2Var = e.f;
            if (currentTimeMillis - qg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) qg2Var.d) != null && qg2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            qg2 qg2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) qg2Var2.e;
            tl_getUniqueGiftChatThemes.hash = qg2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            vq3 vq3Var = rg2.s;
            Objects.requireNonNull(vq3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new gg2(vq3Var, (byte) 0), new hg2(e, cg2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        zub zubVar;
        if (arrayList.isEmpty()) {
            return;
        }
        eg2 eg2Var = new eg2((i14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            i14 i14Var = this.n1.f;
            this.L1 = i14Var;
            if (i14Var != null) {
                i14Var.k();
            }
        }
        arrayList2.add(0, eg2Var);
        if (!this.K1) {
            this.B1 = eg2Var;
        }
        i14 i14Var2 = this.L1;
        if (i14Var2 != null) {
            zubVar = i14Var2.c;
        } else {
            zubVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            i14 i14Var3 = (i14) arrayList.get(i);
            eg2 eg2Var2 = new eg2(i14Var3);
            i14Var3.m(this.a);
            eg2Var2.c = this.C1 ? 1 : 0;
            if (zub.a(i14Var3.c, zubVar)) {
                arrayList2.add(1, eg2Var2);
                z = true;
            } else {
                arrayList2.add(eg2Var2);
            }
            i++;
            z = z;
        }
        i14 i14Var4 = this.L1;
        if (i14Var4 != null && !z) {
            eg2 eg2Var3 = new eg2(i14Var4);
            i14Var4.m(this.a);
            eg2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, eg2Var3);
        }
        dg2 dg2Var = this.m1;
        dg2Var.d = arrayList2;
        dg2Var.f();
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
            aw1 aw1Var = this.n1;
            if (z) {
                aw1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                aw1Var.q(i14Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        dg2 dg2Var = this.m1;
        ArrayList arrayList = dg2Var.d;
        i14 i14Var = this.L1;
        w86 w86Var = this.s1;
        mc9 mc9Var = this.r1;
        if (i14Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (zub.a(((eg2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (eg2) arrayList.get(i);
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
                dg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, dg2Var.d.size() - 1);
                if (z) {
                    mc9Var.C0(min);
                } else {
                    w86Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (eg2) arrayList.get(0);
            dg2Var.E(0);
            if (z) {
                mc9Var.C0(0);
            } else {
                w86Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            fj1 fj1Var = this.v1;
            l79 l79Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = l79Var.e[0];
                }
                l79Var.L(i2);
                if (fj1Var != null) {
                    fj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = l79Var.e[0] - 1;
            } else {
                i = 0;
            }
            l79Var.J(i, false, true);
            l79Var.L(i);
            if (fj1Var != null) {
                fj1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg2.K0(boolean):void");
    }

    public final void L0(mwb mwbVar) {
        ?? obj = new Object();
        obj.a = true;
        cw1 cw1Var = this.q1;
        mwbVar.a.a = cw1Var.getResourceProvider();
        mwbVar.r1 = new zf2(this);
        obj.c = new sc((byte) 24);
        obj.d = new of2(this, (byte) 5);
        obj.b = new of2(this, (byte) 6);
        obj.e = true;
        this.M1 = mwbVar;
        cw1Var.showAsSheet(mwbVar, obj);
    }

    public final void N0(vtb vtbVar) {
        if (vtbVar != null && vtbVar != wtb.I) {
            this.X1 = true;
            try {
                es7.e().k(es7.w4, vtbVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            uub.X(textView, wtb.p5, this.H0);
            int M = pl.M(6.0f);
            int i = wtb.Fi;
            int o = mo2.o(wtb.v0(i, this.H0), 76);
            fg0 i0 = wtb.i0(M, M, M, M, 0, o, o);
            qub g = uub.g(i, 76);
            stb stbVar = this.H0;
            textView.setBackground(i0);
            uub.j(textView, i0, null, g, stbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = wtb.p7;
            uub.X(textView2, i2, this.H0);
            int M2 = pl.M(6.0f);
            int o2 = mo2.o(wtb.v0(i2, this.H0), 76);
            fg0 i02 = wtb.i0(M2, M2, M2, M2, 0, o2, o2);
            qub g2 = uub.g(i2, 76);
            stb stbVar2 = this.H0;
            textView2.setBackground(i02);
            uub.j(textView2, i02, null, g2, stbVar2);
        }
        int i3 = wtb.j5;
        fg0 f0 = wtb.f0(mo2.o(wtb.v0(i3, this.H0), 30), 1, -1);
        qub g3 = uub.g(i3, 30);
        stb stbVar3 = this.H0;
        ImageView imageView = this.h1;
        uub.R(imageView, f0, null, g3, stbVar3);
        int v0 = wtb.v0(i3, this.H0);
        ee0 ee0Var = this.i1;
        ee0Var.a(v0);
        ee0Var.b(wtb.v0(i3, this.H0));
        imageView.invalidate();
        int i4 = wtb.Fi;
        uub.R(this.v1, wtb.f0(mo2.o(wtb.v0(i4, this.H0), 30), 1, -1), null, uub.g(i4, 30), this.H0);
        int i5 = wtb.m5;
        stb stbVar4 = this.H0;
        TextView textView3 = this.A1;
        uub.X(textView3, i5, stbVar4);
        int M3 = pl.M(6.0f);
        int o3 = mo2.o(wtb.v0(i4, this.H0), 76);
        uub.R(textView3, wtb.i0(M3, M3, M3, M3, 0, o3, o3), null, uub.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        sf2 sf2Var = new sf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof mwb) {
                arrayList.addAll(((mwb) eVar).U0());
                return arrayList;
            }
        }
        x22 x22Var = this.N1;
        if (x22Var != null) {
            arrayList.addAll(x22Var.h());
        }
        int i = 0;
        arrayList.add(new wub((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, sf2Var, wtb.h5));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg2.P0(boolean):void");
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
        hk5 hk5Var = this.J1;
        if (hk5Var != null) {
            hk5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            es7.f(this.a).d(new of2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        qwb qwbVar;
        vtb y0;
        boolean z;
        es7.e().n(this, es7.l4);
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
            aw1 aw1Var = this.n1;
            TLRPC.WallPaper wallPaper = aw1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (qwbVar == null) {
                z = true;
            } else {
                z = false;
            }
            aw1Var.q(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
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
                pl.q3(this, v0, false, null);
                if (pl.B(v0) > 0.721d) {
                    z = true;
                }
                pl.k3(this, z);
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        rg2 e = rg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        es7.e().b(this, es7.l4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.i() != null && mka.Z0 > 0 && !this.q1.i().self) {
            mka.Z0--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", mka.Z0).apply();
            hk5 hk5Var = new hk5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = hk5Var;
            hk5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-pl.M(8.0f));
            boolean z = this.C1;
            hk5 hk5Var2 = this.J1;
            if (z) {
                hk5Var2.setText(pl.U2(qf6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
            } else {
                hk5Var2.setText(pl.U2(qf6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
            }
            pl.f3(new of2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, sye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.i5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg2.z0(boolean):void");
    }
}
