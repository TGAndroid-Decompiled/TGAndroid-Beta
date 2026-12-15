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
public final class vg2 extends vy0 implements ov7 {
    public static final int b2 = 0;
    public final TextView A1;
    public ug2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public e1c G1;
    public float H1;
    public ValueAnimator I1;
    public wm5 J1;
    public boolean K1;
    public f24 L1;
    public e M1;
    public b32 N1;
    public n7a O1;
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
    public final eg9 r1;
    public final ob6 s1;
    public final ro4 t1;
    public final eb9 u1;
    public final oj1 v1;
    public final qg2 w1;
    public final View x1;
    public final jo y1;
    public final jo z1;

    public vg2(gw1 gw1Var, ew1 ew1Var) {
        super(1, (ayb) ew1Var, (Context) gw1Var.getParentActivity(), true);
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
        this.p1 = eyb.I.o();
        tg2 tg2Var = new tg2(this.a, gw1Var.a(), ew1Var, 0);
        this.m1 = tg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = eyb.c5;
            this.F0 = eyb.u0(i, this.H0);
            bm.r3(this, eyb.u0(i, this.H0), false, null);
            if (bm.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            bm.l3(this, z);
        } else {
            I(eyb.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(ii6.M0(2131745285, null));
        zu2.s(textView, eyb.d5, this.H0, 1, 20.0f);
        textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = bm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        pe0 pe0Var = new pe0(false);
        this.i1 = pe0Var;
        imageView.setImageDrawable(pe0Var);
        imageView.setOnClickListener(new gg2(this, (byte) 1));
        frameLayout.addView(imageView, j3f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, j3f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = eyb.xi;
        int u0 = eyb.u0(i2, this.H0);
        int M2 = bm.M(28.0f);
        eb9 eb9Var = new eb9(2131624238, M2, M2, false, null);
        this.u1 = eb9Var;
        this.C1 = !eyb.I.o();
        J0(eyb.I.o(), false);
        eb9Var.F(true);
        eb9Var.h = true;
        this.Z1 = u0;
        eb9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        oj1 oj1Var = new oj1((byte) 1, getContext(), this);
        this.v1 = oj1Var;
        oj1Var.setAnimation(eb9Var);
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        oj1Var.setOnClickListener(new gg2(this, (byte) 2));
        frameLayout.addView(oj1Var, j3f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new pb6(getContext());
        eg9 eg9Var = new eg9(getContext(), null);
        this.r1 = eg9Var;
        eg9Var.setAdapter(tg2Var);
        eg9Var.setDrawSelection(false);
        eg9Var.setClipChildren(false);
        eg9Var.setClipToPadding(false);
        eg9Var.setHasFixedSize(true);
        eg9Var.setItemAnimator(null);
        eg9Var.setNestedScrollingEnabled(false);
        getContext();
        ob6 ob6Var = new ob6(0, false);
        this.s1 = ob6Var;
        eg9Var.setLayoutManager(ob6Var);
        eg9Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        eg9Var.setOnItemClickListener(new u(this, (byte) 12));
        eg9Var.setOnScrollListener(new y(this, (byte) 27));
        ro4 ro4Var = new ro4(getContext(), this.H0);
        this.t1 = ro4Var;
        ro4Var.setViewType(14);
        ro4Var.setVisibility(0);
        frameLayout.addView(ro4Var, j3f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(eg9Var, j3f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = bm.M(6.0f);
        int u02 = eyb.u0(i2, this.H0);
        int i3 = eyb.zi;
        int u03 = eyb.u0(i3, this.H0);
        Drawable g0 = eyb.g0(M3, M3, M3, M3, u02, u03, u03);
        czb M4 = gzb.M(i2);
        czb M5 = gzb.M(i3);
        ayb aybVar = this.H0;
        view.setBackground(g0);
        gzb.j(view, g0, M4, M5, aybVar);
        view.setOnClickListener(new gg2(this, (byte) 3));
        frameLayout.addView(view, j3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(ii6.M0(2131752097, null));
        } else {
            textView2.setText(ii6.M0(2131752099, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, j3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar = new jo(getContext(), true, true, true);
        this.y1 = joVar;
        joVar.getDrawable().q(true);
        joVar.n = false;
        joVar.setGravity(17);
        int i4 = eyb.Bi;
        gzb.U(joVar, i4, this.H0);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        frameLayout.addView(joVar, j3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar2 = new jo(getContext(), true, true, true);
        this.z1 = joVar2;
        joVar2.getDrawable().q(true);
        joVar2.n = false;
        joVar2.setGravity(17);
        gzb.U(joVar2, i4, this.H0);
        joVar2.setTextSize(bm.M(12.0f));
        joVar2.setAlpha(0.0f);
        joVar2.setTranslationY(bm.M(11.0f));
        frameLayout.addView(joVar2, j3f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(ii6.M0(2131745724, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new fd1(this, gw1Var, (byte) 20));
            frameLayout.addView(textView3, j3f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (gw1Var.h() != null) {
                str = tlc.k(gw1Var.h(), true);
            } else {
                TLRPC.Chat chat = gw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(ii6.a0("ChatThemeApplyHint", null, 2131752165, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, j3f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(e1c e1cVar) {
        if (e1cVar == null) {
            return;
        }
        float width = e1cVar.getWidth() / 2.0f;
        float max = Math.max(width, e1cVar.getWidth() - width);
        float max2 = Math.max(0.0f, e1cVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e1cVar, e1c.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(ew3.e);
        ofFloat.addListener(new o91(e1cVar, (byte) 27));
        ofFloat.start();
    }

    public static dyb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (eyb.O0(string) != null && !eyb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (eyb.O0(string2) != null && eyb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return eyb.O0(str2);
        }
        return eyb.O0(str);
    }

    public final defpackage.e1c A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.A0():e1c");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = ii6.M0(2131752155, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131752156, null);
            alertDialog$Builder.j(ii6.M0(2131752158, null), new vd(this) {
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
            alertDialog$Builder.g(ii6.M0(2131752157, null), new vd(this) {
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
            int u0 = eyb.u0(eyb.xi, this.H0);
            eb9 eb9Var = this.u1;
            if (eb9Var != null && u0 != this.Z1) {
                this.Z1 = u0;
                eb9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            pe0 pe0Var = this.i1;
            if (pe0Var != null) {
                int i = eyb.d5;
                pe0Var.a(eyb.u0(i, this.H0));
                pe0Var.b(eyb.u0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = eyb.u0(eyb.b5, this.H0);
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
            eyb.b = false;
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
        lzb lzbVar;
        if (this.B1 == null) {
            return false;
        }
        f24 f24Var = this.L1;
        lzb lzbVar2 = null;
        if (f24Var != null) {
            lzbVar = f24Var.c;
        } else {
            lzbVar = null;
        }
        if (lzbVar == null) {
            lzbVar = lzb.d("❌");
        }
        f24 f24Var2 = this.B1.a;
        if (f24Var2 != null) {
            lzbVar2 = f24Var2.c;
        }
        if (lzbVar2 == null) {
            lzbVar2 = lzb.d("❌");
        }
        return !lzb.a(lzbVar, lzbVar2);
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
        lzb lzbVar;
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
            lzbVar = f24Var2.c;
        } else {
            lzbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            f24 f24Var3 = (f24) arrayList.get(i);
            ug2 ug2Var2 = new ug2(f24Var3);
            f24Var3.m(this.a);
            ug2Var2.c = this.C1 ? 1 : 0;
            if (lzb.a(f24Var3.c, lzbVar)) {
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
        ob6 ob6Var = this.s1;
        eg9 eg9Var = this.r1;
        if (f24Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (lzb.a(((ug2) arrayList.get(i)).a.c, this.L1.c)) {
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
                    eg9Var.D0(min);
                } else {
                    ob6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (ug2) arrayList.get(0);
            tg2Var.E(0);
            if (z) {
                eg9Var.D0(0);
            } else {
                ob6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            oj1 oj1Var = this.v1;
            eb9 eb9Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = eb9Var.e[0];
                }
                eb9Var.L(i2);
                if (oj1Var != null) {
                    oj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = eb9Var.e[0] - 1;
            } else {
                i = 0;
            }
            eb9Var.J(i, false, true);
            eb9Var.L(i);
            if (oj1Var != null) {
                oj1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.K0(boolean):void");
    }

    public final void L0(y0c y0cVar) {
        ?? obj = new Object();
        obj.a = true;
        gw1 gw1Var = this.q1;
        y0cVar.a.a = gw1Var.getResourceProvider();
        y0cVar.r1 = new pg2(this);
        obj.c = new vc((byte) 24);
        obj.d = new eg2(this, (byte) 5);
        obj.b = new eg2(this, (byte) 6);
        obj.e = true;
        this.M1 = y0cVar;
        gw1Var.showAsSheet(y0cVar, obj);
    }

    public final void N0(dyb dybVar) {
        if (dybVar != null && dybVar != eyb.I) {
            this.X1 = true;
            try {
                sv7.e().k(sv7.y4, dybVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            gzb.X(textView, eyb.j5, this.H0);
            int M = bm.M(6.0f);
            int i = eyb.xi;
            int o = hp2.o(eyb.u0(i, this.H0), 76);
            xv9 g0 = eyb.g0(M, M, M, M, 0, o, o);
            czb g = gzb.g(i, 76);
            ayb aybVar = this.H0;
            textView.setBackground(g0);
            gzb.j(textView, g0, null, g, aybVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = eyb.j7;
            gzb.X(textView2, i2, this.H0);
            int M2 = bm.M(6.0f);
            int o2 = hp2.o(eyb.u0(i2, this.H0), 76);
            xv9 g02 = eyb.g0(M2, M2, M2, M2, 0, o2, o2);
            czb g2 = gzb.g(i2, 76);
            ayb aybVar2 = this.H0;
            textView2.setBackground(g02);
            gzb.j(textView2, g02, null, g2, aybVar2);
        }
        int i3 = eyb.d5;
        xv9 c0 = eyb.c0(hp2.o(eyb.u0(i3, this.H0), 30), 1, -1);
        czb g3 = gzb.g(i3, 30);
        ayb aybVar3 = this.H0;
        ImageView imageView = this.h1;
        gzb.R(imageView, c0, null, g3, aybVar3);
        int u0 = eyb.u0(i3, this.H0);
        pe0 pe0Var = this.i1;
        pe0Var.a(u0);
        pe0Var.b(eyb.u0(i3, this.H0));
        imageView.invalidate();
        int i4 = eyb.xi;
        gzb.R(this.v1, eyb.c0(hp2.o(eyb.u0(i4, this.H0), 30), 1, -1), null, gzb.g(i4, 30), this.H0);
        int i5 = eyb.g5;
        ayb aybVar4 = this.H0;
        TextView textView3 = this.A1;
        gzb.X(textView3, i5, aybVar4);
        int M3 = bm.M(6.0f);
        int o3 = hp2.o(eyb.u0(i4, this.H0), 76);
        gzb.R(textView3, eyb.g0(M3, M3, M3, M3, 0, o3, o3), null, gzb.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        ig2 ig2Var = new ig2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof y0c) {
                arrayList.addAll(((y0c) eVar).V0());
                return arrayList;
            }
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            arrayList.addAll(b32Var.h());
        }
        int i = 0;
        arrayList.add(new izb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ig2Var, eyb.b5));
        int i2 = eyb.xi;
        View view = this.x1;
        arrayList.add(new izb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((izb) obj).n = this.n1;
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
        wm5 wm5Var = this.J1;
        if (wm5Var != null) {
            wm5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.n4) {
            sv7.f(this.a).d(new eg2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        e1c e1cVar;
        dyb y0;
        boolean z;
        sv7.e().n(this, sv7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            e1cVar = A0();
        } else {
            e1cVar = null;
        }
        if (!this.D1) {
            ew1 ew1Var = this.n1;
            TLRPC.WallPaper wallPaper = ew1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (e1cVar == null) {
                z = true;
            } else {
                z = false;
            }
            ew1Var.r(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (eyb.I.o() == z3) {
                y0 = eyb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                eyb.q(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(e1cVar);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (u0 = eyb.u0(eyb.c5, this.H0))) {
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
        sv7.e().b(this, sv7.n4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.h() != null && hoa.a1 > 0 && !this.q1.h().self) {
            hoa.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", hoa.a1).apply();
            wm5 wm5Var = new wm5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = wm5Var;
            wm5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-bm.M(8.0f));
            boolean z = this.C1;
            wm5 wm5Var2 = this.J1;
            if (z) {
                wm5Var2.setText(bm.V2(ii6.a0("ChatThemeDaySwitchTooltip", null, 2131752162, new Object[0])));
            } else {
                wm5Var2.setText(bm.V2(ii6.a0("ChatThemeNightSwitchTooltip", null, 2131752159, new Object[0])));
            }
            bm.g3(new eg2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, j3f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.c5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.z0(boolean):void");
    }
}
