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
public final class vg2 extends vy0 implements qv7 {
    public static final int b2 = 0;
    public final TextView A1;
    public ug2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public g1c G1;
    public float H1;
    public ValueAnimator I1;
    public ym5 J1;
    public boolean K1;
    public f24 L1;
    public e M1;
    public b32 N1;
    public p7a O1;
    public jo P1;
    public boolean Q1;
    public ip2 R1;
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
    public final pe0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final tg2 m1;
    public final ew1 n1;
    public final f24 o1;
    public final boolean p1;
    public final gw1 q1;
    public final gg9 r1;
    public final qb6 s1;
    public final ro4 t1;
    public final gb9 u1;
    public final oj1 v1;
    public final qg2 w1;
    public final View x1;
    public final jo y1;
    public final jo z1;

    public vg2(gw1 gw1Var, ew1 ew1Var) {
        super(1, (cyb) ew1Var, (Context) gw1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = gw1Var;
        this.n1 = ew1Var;
        this.o1 = ew1Var.f;
        this.l1 = ew1Var.g;
        this.p1 = gyb.I.o();
        tg2 tg2Var = new tg2(this.a, gw1Var.a(), ew1Var, 0);
        this.m1 = tg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = gyb.c5;
            this.F0 = gyb.u0(i, this.H0);
            bm.r3(this, gyb.u0(i, this.H0), false, null);
            if (bm.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            bm.l3(this, z);
        } else {
            I(gyb.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(ki6.M0(2131745285, null));
        zu2.s(textView, gyb.d5, this.H0, 1, 20.0f);
        textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = bm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        pe0 pe0Var = new pe0(false);
        this.i1 = pe0Var;
        imageView.setImageDrawable(pe0Var);
        imageView.setOnClickListener(new gg2(this, (byte) 1));
        frameLayout.addView(imageView, l3f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, l3f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = gyb.xi;
        int u0 = gyb.u0(i2, this.H0);
        int M2 = bm.M(28.0f);
        gb9 gb9Var = new gb9(2131624238, M2, M2, false, null);
        this.u1 = gb9Var;
        this.C1 = !gyb.I.o();
        J0(gyb.I.o(), false);
        gb9Var.F(true);
        gb9Var.h = true;
        this.Z1 = u0;
        gb9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        oj1 oj1Var = new oj1((byte) 1, getContext(), this);
        this.v1 = oj1Var;
        oj1Var.setAnimation(gb9Var);
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        oj1Var.setOnClickListener(new gg2(this, (byte) 2));
        frameLayout.addView(oj1Var, l3f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new rb6(getContext());
        gg9 gg9Var = new gg9(getContext(), null);
        this.r1 = gg9Var;
        gg9Var.setAdapter(tg2Var);
        gg9Var.setDrawSelection(false);
        gg9Var.setClipChildren(false);
        gg9Var.setClipToPadding(false);
        gg9Var.setHasFixedSize(true);
        gg9Var.setItemAnimator(null);
        gg9Var.setNestedScrollingEnabled(false);
        getContext();
        qb6 qb6Var = new qb6(0, false);
        this.s1 = qb6Var;
        gg9Var.setLayoutManager(qb6Var);
        gg9Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        gg9Var.setOnItemClickListener(new u(this, (byte) 12));
        gg9Var.setOnScrollListener(new y(this, (byte) 27));
        ro4 ro4Var = new ro4(getContext(), this.H0);
        this.t1 = ro4Var;
        ro4Var.setViewType(14);
        ro4Var.setVisibility(0);
        frameLayout.addView(ro4Var, l3f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(gg9Var, l3f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = bm.M(6.0f);
        int u02 = gyb.u0(i2, this.H0);
        int i3 = gyb.zi;
        int u03 = gyb.u0(i3, this.H0);
        Drawable g0 = gyb.g0(M3, M3, M3, M3, u02, u03, u03);
        ezb M4 = izb.M(i2);
        ezb M5 = izb.M(i3);
        cyb cybVar = this.H0;
        view.setBackground(g0);
        izb.j(view, g0, M4, M5, cybVar);
        view.setOnClickListener(new gg2(this, (byte) 3));
        frameLayout.addView(view, l3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(ki6.M0(2131752097, null));
        } else {
            textView2.setText(ki6.M0(2131752099, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, l3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar = new jo(getContext(), true, true, true);
        this.y1 = joVar;
        joVar.getDrawable().q(true);
        joVar.n = false;
        joVar.setGravity(17);
        int i4 = gyb.Bi;
        izb.U(joVar, i4, this.H0);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        frameLayout.addView(joVar, l3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar2 = new jo(getContext(), true, true, true);
        this.z1 = joVar2;
        joVar2.getDrawable().q(true);
        joVar2.n = false;
        joVar2.setGravity(17);
        izb.U(joVar2, i4, this.H0);
        joVar2.setTextSize(bm.M(12.0f));
        joVar2.setAlpha(0.0f);
        joVar2.setTranslationY(bm.M(11.0f));
        frameLayout.addView(joVar2, l3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(ki6.M0(2131745724, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new fd1(this, gw1Var, (byte) 20));
            frameLayout.addView(textView3, l3f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (gw1Var.h() != null) {
                str = wlc.k(gw1Var.h(), true);
            } else {
                TLRPC.Chat chat = gw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(ki6.a0("ChatThemeApplyHint", null, 2131752165, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, l3f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(g1c g1cVar) {
        if (g1cVar == null) {
            return;
        }
        float width = g1cVar.getWidth() / 2.0f;
        float max = Math.max(width, g1cVar.getWidth() - width);
        float max2 = Math.max(0.0f, g1cVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g1cVar, g1c.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(ew3.e);
        ofFloat.addListener(new o91(g1cVar, (byte) 27));
        ofFloat.start();
    }

    public static fyb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (gyb.O0(string) != null && !gyb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (gyb.O0(string2) != null && gyb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return gyb.O0(str2);
        }
        return gyb.O0(str);
    }

    public final defpackage.g1c A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.A0():g1c");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = ki6.M0(2131752155, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(2131752156, null);
            alertDialog$Builder.j(ki6.M0(2131752158, null), new vd(this) {
                public final vg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    vg2 vg2Var = this.b;
                    switch (b) {
                        case 0:
                            vg2Var.z0(false);
                            return;
                        default:
                            vg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131752157, null), new vd(this) {
                public final vg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    vg2 vg2Var = this.b;
                    switch (b) {
                        case 0:
                            vg2Var.z0(false);
                            return;
                        default:
                            vg2Var.dismiss();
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
            int u0 = gyb.u0(gyb.xi, this.H0);
            gb9 gb9Var = this.u1;
            if (gb9Var != null && u0 != this.Z1) {
                this.Z1 = u0;
                gb9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            pe0 pe0Var = this.i1;
            if (pe0Var != null) {
                int i = gyb.d5;
                pe0Var.a(gyb.u0(i, this.H0));
                pe0Var.b(gyb.u0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = gyb.u0(gyb.b5, this.H0);
            if (u02 != this.a2) {
                this.a2 = u02;
                o0(u02);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            gyb.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            f24 f24Var = this.B1.a;
            boolean z = f24Var.a;
            boolean z2 = this.C1;
            ew1 ew1Var = this.n1;
            if (z) {
                ew1Var.r(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                ew1Var.r(f24Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            b32 b32Var = this.N1;
            if (b32Var != null) {
                z32 z32Var = b32Var.x1;
                if (z32Var != null) {
                    boolean z3 = this.C1;
                    uz0 uz0Var = z32Var.M;
                    ((ArrayList) uz0Var.e).clear();
                    WallpapersListActivity.B0((ArrayList) uz0Var.e, z3);
                    uz0Var.f();
                }
                this.N1.O();
            }
            tg2 tg2Var = this.m1;
            if (tg2Var != null && tg2Var.d != null) {
                for (int i = 0; i < tg2Var.d.size(); i++) {
                    ((ug2) tg2Var.d.get(i)).c = this.C1 ? 1 : 0;
                }
                tg2Var.f();
            }
        }
    }

    public final boolean E0() {
        nzb nzbVar;
        if (this.B1 == null) {
            return false;
        }
        f24 f24Var = this.L1;
        nzb nzbVar2 = null;
        if (f24Var != null) {
            nzbVar = f24Var.c;
        } else {
            nzbVar = null;
        }
        if (nzbVar == null) {
            nzbVar = nzb.d("❌");
        }
        f24 f24Var2 = this.B1.a;
        if (f24Var2 != null) {
            nzbVar2 = f24Var2.c;
        }
        if (nzbVar2 == null) {
            nzbVar2 = nzb.d("❌");
        }
        return !nzb.a(nzbVar, nzbVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.Q1) {
            hh2 e = hh2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.Q1 = true;
            if (e.f.c) {
                e.o(new rg2(this, e), false);
                return;
            }
            sg2 sg2Var = new sg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            gh2 gh2Var = e.f;
            if (currentTimeMillis - gh2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) gh2Var.d) != null && gh2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            gh2 gh2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) gh2Var2.e;
            tl_getUniqueGiftChatThemes.hash = gh2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            tr3 tr3Var = hh2.s;
            Objects.requireNonNull(tr3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new wg2(tr3Var, (byte) 0), new xg2(e, sg2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        nzb nzbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        ug2 ug2Var = new ug2((f24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            f24 f24Var = this.n1.f;
            this.L1 = f24Var;
            if (f24Var != null) {
                f24Var.k();
            }
        }
        arrayList2.add(0, ug2Var);
        if (!this.K1) {
            this.B1 = ug2Var;
        }
        f24 f24Var2 = this.L1;
        if (f24Var2 != null) {
            nzbVar = f24Var2.c;
        } else {
            nzbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            f24 f24Var3 = (f24) arrayList.get(i);
            ug2 ug2Var2 = new ug2(f24Var3);
            f24Var3.m(this.a);
            ug2Var2.c = this.C1 ? 1 : 0;
            if (nzb.a(f24Var3.c, nzbVar)) {
                arrayList2.add(1, ug2Var2);
                z = true;
            } else {
                arrayList2.add(ug2Var2);
            }
            i++;
            z = z;
        }
        f24 f24Var4 = this.L1;
        if (f24Var4 != null && !z) {
            ug2 ug2Var3 = new ug2(f24Var4);
            f24Var4.m(this.a);
            ug2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, ug2Var3);
        }
        tg2 tg2Var = this.m1;
        tg2Var.d = arrayList2;
        tg2Var.f();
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
            f24 f24Var = this.B1.a;
            boolean z = f24Var.a;
            boolean z2 = this.C1;
            ew1 ew1Var = this.n1;
            if (z) {
                ew1Var.r(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                ew1Var.r(f24Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        tg2 tg2Var = this.m1;
        ArrayList arrayList = tg2Var.d;
        f24 f24Var = this.L1;
        qb6 qb6Var = this.s1;
        gg9 gg9Var = this.r1;
        if (f24Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (nzb.a(((ug2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (ug2) arrayList.get(i);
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
                tg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, tg2Var.d.size() - 1);
                if (z) {
                    gg9Var.D0(min);
                } else {
                    qb6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (ug2) arrayList.get(0);
            tg2Var.E(0);
            if (z) {
                gg9Var.D0(0);
            } else {
                qb6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            oj1 oj1Var = this.v1;
            gb9 gb9Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = gb9Var.e[0];
                }
                gb9Var.L(i2);
                if (oj1Var != null) {
                    oj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = gb9Var.e[0] - 1;
            } else {
                i = 0;
            }
            gb9Var.J(i, false, true);
            gb9Var.L(i);
            if (oj1Var != null) {
                oj1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.K0(boolean):void");
    }

    public final void L0(a1c a1cVar) {
        ?? obj = new Object();
        obj.a = true;
        gw1 gw1Var = this.q1;
        a1cVar.a.a = gw1Var.getResourceProvider();
        a1cVar.r1 = new pg2(this);
        obj.c = new vc((byte) 24);
        obj.d = new eg2(this, (byte) 5);
        obj.b = new eg2(this, (byte) 6);
        obj.e = true;
        this.M1 = a1cVar;
        gw1Var.showAsSheet(a1cVar, obj);
    }

    public final void N0(fyb fybVar) {
        if (fybVar != null && fybVar != gyb.I) {
            this.X1 = true;
            try {
                uv7.e().k(uv7.y4, fybVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            izb.X(textView, gyb.j5, this.H0);
            int M = bm.M(6.0f);
            int i = gyb.xi;
            int o = hp2.o(gyb.u0(i, this.H0), 76);
            zv9 g0 = gyb.g0(M, M, M, M, 0, o, o);
            ezb g = izb.g(i, 76);
            cyb cybVar = this.H0;
            textView.setBackground(g0);
            izb.j(textView, g0, null, g, cybVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = gyb.j7;
            izb.X(textView2, i2, this.H0);
            int M2 = bm.M(6.0f);
            int o2 = hp2.o(gyb.u0(i2, this.H0), 76);
            zv9 g02 = gyb.g0(M2, M2, M2, M2, 0, o2, o2);
            ezb g2 = izb.g(i2, 76);
            cyb cybVar2 = this.H0;
            textView2.setBackground(g02);
            izb.j(textView2, g02, null, g2, cybVar2);
        }
        int i3 = gyb.d5;
        zv9 c0 = gyb.c0(hp2.o(gyb.u0(i3, this.H0), 30), 1, -1);
        ezb g3 = izb.g(i3, 30);
        cyb cybVar3 = this.H0;
        ImageView imageView = this.h1;
        izb.R(imageView, c0, null, g3, cybVar3);
        int u0 = gyb.u0(i3, this.H0);
        pe0 pe0Var = this.i1;
        pe0Var.a(u0);
        pe0Var.b(gyb.u0(i3, this.H0));
        imageView.invalidate();
        int i4 = gyb.xi;
        izb.R(this.v1, gyb.c0(hp2.o(gyb.u0(i4, this.H0), 30), 1, -1), null, izb.g(i4, 30), this.H0);
        int i5 = gyb.g5;
        cyb cybVar4 = this.H0;
        TextView textView3 = this.A1;
        izb.X(textView3, i5, cybVar4);
        int M3 = bm.M(6.0f);
        int o3 = hp2.o(gyb.u0(i4, this.H0), 76);
        izb.R(textView3, gyb.g0(M3, M3, M3, M3, 0, o3, o3), null, izb.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        ig2 ig2Var = new ig2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof a1c) {
                arrayList.addAll(((a1c) eVar).V0());
                return arrayList;
            }
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            arrayList.addAll(b32Var.h());
        }
        int i = 0;
        arrayList.add(new kzb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ig2Var, gyb.b5));
        int i2 = gyb.xi;
        View view = this.x1;
        arrayList.add(new kzb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kzb) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.P0(boolean):void");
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
        ym5 ym5Var = this.J1;
        if (ym5Var != null) {
            ym5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            uv7.f(this.a).d(new eg2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        g1c g1cVar;
        fyb y0;
        boolean z;
        uv7.e().n(this, uv7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            g1cVar = A0();
        } else {
            g1cVar = null;
        }
        if (!this.D1) {
            ew1 ew1Var = this.n1;
            TLRPC.WallPaper wallPaper = ew1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (g1cVar == null) {
                z = true;
            } else {
                z = false;
            }
            ew1Var.r(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (gyb.I.o() == z3) {
                y0 = gyb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                gyb.q(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(g1cVar);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (u0 = gyb.u0(gyb.c5, this.H0))) {
                this.F0 = u0;
                boolean z = false;
                bm.r3(this, u0, false, null);
                if (bm.B(u0) > 0.721d) {
                    z = true;
                }
                bm.l3(this, z);
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
        hh2 e = hh2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        uv7.e().b(this, uv7.n4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.h() != null && joa.a1 > 0 && !this.q1.h().self) {
            joa.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", joa.a1).apply();
            ym5 ym5Var = new ym5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = ym5Var;
            ym5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-bm.M(8.0f));
            boolean z = this.C1;
            ym5 ym5Var2 = this.J1;
            if (z) {
                ym5Var2.setText(bm.V2(ki6.a0("ChatThemeDaySwitchTooltip", null, 2131752162, new Object[0])));
            } else {
                ym5Var2.setText(bm.V2(ki6.a0("ChatThemeNightSwitchTooltip", null, 2131752159, new Object[0])));
            }
            bm.g3(new eg2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, l3f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.c5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.z0(boolean):void");
    }
}
