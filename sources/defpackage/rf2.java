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
public final class rf2 extends yx0 implements jr7 {
    public static final int b2 = 0;
    public final TextView A1;
    public qf2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public wvb G1;
    public float H1;
    public ValueAnimator I1;
    public mj5 J1;
    public boolean K1;
    public n04 L1;
    public e M1;
    public j22 N1;
    public rt O1;
    public hn P1;
    public boolean Q1;
    public zn2 R1;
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
    public final qd0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final pf2 m1;
    public final mv1 n1;
    public final n04 o1;
    public final boolean p1;
    public final ov1 q1;
    public final tb9 r1;
    public final b86 s1;
    public final sm4 t1;
    public final r69 u1;
    public final ri1 v1;
    public final mf2 w1;
    public final View x1;
    public final hn y1;
    public final hn z1;

    public rf2(ov1 ov1Var, mv1 mv1Var) {
        super(1, (ysb) mv1Var, (Context) ov1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = ov1Var;
        this.n1 = mv1Var;
        this.o1 = mv1Var.f;
        this.l1 = mv1Var.g;
        this.p1 = ctb.I.o();
        pf2 pf2Var = new pf2(this.a, ov1Var.a(), mv1Var, 0);
        this.m1 = pf2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = ctb.i5;
            this.F0 = ctb.v0(i, this.H0);
            gl.p3(this, ctb.v0(i, this.H0), false, null);
            if (gl.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            gl.j3(this, z);
        } else {
            I(ctb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(ve6.M0(2131745371, null));
        of4.x(textView, ctb.j5, this.H0, 1, 20.0f);
        textView.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = gl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        qd0 qd0Var = new qd0(false);
        this.i1 = qd0Var;
        imageView.setImageDrawable(qd0Var);
        imageView.setOnClickListener(new cf2(this, (byte) 1));
        frameLayout.addView(imageView, uxe.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, uxe.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = ctb.Fi;
        int v0 = ctb.v0(i2, this.H0);
        int M2 = gl.M(28.0f);
        r69 r69Var = new r69(2131624237, M2, M2, false, null);
        this.u1 = r69Var;
        this.C1 = !ctb.I.o();
        J0(ctb.I.o(), false);
        r69Var.E(true);
        r69Var.h = true;
        this.Z1 = v0;
        r69Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        ri1 ri1Var = new ri1((byte) 1, getContext(), this);
        this.v1 = ri1Var;
        ri1Var.setAnimation(r69Var);
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        ri1Var.setOnClickListener(new cf2(this, (byte) 2));
        frameLayout.addView(ri1Var, uxe.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new c86(getContext());
        tb9 tb9Var = new tb9(getContext(), null);
        this.r1 = tb9Var;
        tb9Var.setAdapter(pf2Var);
        tb9Var.setDrawSelection(false);
        tb9Var.setClipChildren(false);
        tb9Var.setClipToPadding(false);
        tb9Var.setHasFixedSize(true);
        tb9Var.setItemAnimator(null);
        tb9Var.setNestedScrollingEnabled(false);
        getContext();
        b86 b86Var = new b86(0, false);
        this.s1 = b86Var;
        tb9Var.setLayoutManager(b86Var);
        tb9Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        tb9Var.setOnItemClickListener(new u(this, (byte) 12));
        tb9Var.setOnScrollListener(new y(this, (byte) 27));
        sm4 sm4Var = new sm4(getContext(), this.H0);
        this.t1 = sm4Var;
        sm4Var.setViewType(14);
        sm4Var.setVisibility(0);
        frameLayout.addView(sm4Var, uxe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(tb9Var, uxe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = gl.M(6.0f);
        int v02 = ctb.v0(i2, this.H0);
        int i3 = ctb.Hi;
        int v03 = ctb.v0(i3, this.H0);
        Drawable i0 = ctb.i0(M3, M3, M3, M3, v02, v03, v03);
        wtb M4 = aub.M(i2);
        wtb M5 = aub.M(i3);
        ysb ysbVar = this.H0;
        view.setBackground(i0);
        aub.j(view, i0, M4, M5, ysbVar);
        view.setOnClickListener(new cf2(this, (byte) 3));
        frameLayout.addView(view, uxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(ve6.M0(2131752095, null));
        } else {
            textView2.setText(ve6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, uxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar = new hn(getContext(), true, true, true);
        this.y1 = hnVar;
        hnVar.getDrawable().q(true);
        hnVar.n = false;
        hnVar.setGravity(17);
        int i4 = ctb.Ji;
        aub.U(hnVar, i4, this.H0);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        frameLayout.addView(hnVar, uxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar2 = new hn(getContext(), true, true, true);
        this.z1 = hnVar2;
        hnVar2.getDrawable().q(true);
        hnVar2.n = false;
        hnVar2.setGravity(17);
        aub.U(hnVar2, i4, this.H0);
        hnVar2.setTextSize(gl.M(12.0f));
        hnVar2.setAlpha(0.0f);
        hnVar2.setTranslationY(gl.M(11.0f));
        frameLayout.addView(hnVar2, uxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(ve6.M0(2131745804, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new fc1(this, ov1Var, (byte) 20));
            frameLayout.addView(textView3, uxe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (ov1Var.i() != null) {
                str = ogc.k(ov1Var.i(), true);
            } else {
                TLRPC.Chat chat = ov1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(ve6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, uxe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(wvb wvbVar) {
        if (wvbVar == null) {
            return;
        }
        float width = wvbVar.getWidth() / 2.0f;
        float max = Math.max(width, wvbVar.getWidth() - width);
        float max2 = Math.max(0.0f, wvbVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wvbVar, wvb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(mu3.e);
        ofFloat.addListener(new n81(wvbVar, (byte) 27));
        ofFloat.start();
    }

    public static btb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (ctb.O0(string) != null && !ctb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (ctb.O0(string2) != null && ctb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return ctb.O0(str2);
        }
        return ctb.O0(str);
    }

    public final defpackage.wvb A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf2.A0():wvb");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = ve6.M0(2131752153, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131752154, null);
            alertDialog$Builder.j(ve6.M0(2131752156, null), new ed(this) {
                public final rf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(hd hdVar2, int i) {
                    byte b = r2;
                    rf2 rf2Var = this.b;
                    switch (b) {
                        case 0:
                            rf2Var.z0(false);
                            return;
                        default:
                            rf2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ve6.M0(2131752155, null), new ed(this) {
                public final rf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(hd hdVar2, int i) {
                    byte b = r2;
                    rf2 rf2Var = this.b;
                    switch (b) {
                        case 0:
                            rf2Var.z0(false);
                            return;
                        default:
                            rf2Var.dismiss();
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
            int v0 = ctb.v0(ctb.Fi, this.H0);
            r69 r69Var = this.u1;
            if (r69Var != null && v0 != this.Z1) {
                this.Z1 = v0;
                r69Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            qd0 qd0Var = this.i1;
            if (qd0Var != null) {
                int i = ctb.j5;
                qd0Var.a(ctb.v0(i, this.H0));
                qd0Var.b(ctb.v0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = ctb.v0(ctb.h5, this.H0);
            if (v02 != this.a2) {
                this.a2 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            ctb.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            n04 n04Var = this.B1.a;
            boolean z = n04Var.a;
            boolean z2 = this.C1;
            mv1 mv1Var = this.n1;
            if (z) {
                mv1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                mv1Var.q(n04Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            j22 j22Var = this.N1;
            if (j22Var != null) {
                h32 h32Var = j22Var.x1;
                if (h32Var != null) {
                    boolean z3 = this.C1;
                    xy0 xy0Var = h32Var.M;
                    ((ArrayList) xy0Var.e).clear();
                    WallpapersListActivity.z0((ArrayList) xy0Var.e, z3);
                    xy0Var.f();
                }
                this.N1.O();
            }
            pf2 pf2Var = this.m1;
            if (pf2Var != null && pf2Var.d != null) {
                for (int i = 0; i < pf2Var.d.size(); i++) {
                    ((qf2) pf2Var.d.get(i)).c = this.C1 ? 1 : 0;
                }
                pf2Var.f();
            }
        }
    }

    public final boolean E0() {
        fub fubVar;
        if (this.B1 == null) {
            return false;
        }
        n04 n04Var = this.L1;
        fub fubVar2 = null;
        if (n04Var != null) {
            fubVar = n04Var.c;
        } else {
            fubVar = null;
        }
        if (fubVar == null) {
            fubVar = fub.d("❌");
        }
        n04 n04Var2 = this.B1.a;
        if (n04Var2 != null) {
            fubVar2 = n04Var2.c;
        }
        if (fubVar2 == null) {
            fubVar2 = fub.d("❌");
        }
        return !fub.a(fubVar, fubVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.Q1) {
            dg2 e = dg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.Q1 = true;
            if (e.f.c) {
                e.o(new nf2(this, e), false);
                return;
            }
            of2 of2Var = new of2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            cg2 cg2Var = e.f;
            if (currentTimeMillis - cg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) cg2Var.d) != null && cg2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            cg2 cg2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) cg2Var2.e;
            tl_getUniqueGiftChatThemes.hash = cg2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            aq3 aq3Var = dg2.s;
            Objects.requireNonNull(aq3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new sf2(aq3Var, (byte) 0), new tf2(e, of2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        fub fubVar;
        if (arrayList.isEmpty()) {
            return;
        }
        qf2 qf2Var = new qf2((n04) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            n04 n04Var = this.n1.f;
            this.L1 = n04Var;
            if (n04Var != null) {
                n04Var.k();
            }
        }
        arrayList2.add(0, qf2Var);
        if (!this.K1) {
            this.B1 = qf2Var;
        }
        n04 n04Var2 = this.L1;
        if (n04Var2 != null) {
            fubVar = n04Var2.c;
        } else {
            fubVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            n04 n04Var3 = (n04) arrayList.get(i);
            qf2 qf2Var2 = new qf2(n04Var3);
            n04Var3.m(this.a);
            qf2Var2.c = this.C1 ? 1 : 0;
            if (fub.a(n04Var3.c, fubVar)) {
                arrayList2.add(1, qf2Var2);
                z = true;
            } else {
                arrayList2.add(qf2Var2);
            }
            i++;
            z = z;
        }
        n04 n04Var4 = this.L1;
        if (n04Var4 != null && !z) {
            qf2 qf2Var3 = new qf2(n04Var4);
            n04Var4.m(this.a);
            qf2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, qf2Var3);
        }
        pf2 pf2Var = this.m1;
        pf2Var.d = arrayList2;
        pf2Var.f();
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
            n04 n04Var = this.B1.a;
            boolean z = n04Var.a;
            boolean z2 = this.C1;
            mv1 mv1Var = this.n1;
            if (z) {
                mv1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                mv1Var.q(n04Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        pf2 pf2Var = this.m1;
        ArrayList arrayList = pf2Var.d;
        n04 n04Var = this.L1;
        b86 b86Var = this.s1;
        tb9 tb9Var = this.r1;
        if (n04Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (fub.a(((qf2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (qf2) arrayList.get(i);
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
                pf2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, pf2Var.d.size() - 1);
                if (z) {
                    tb9Var.C0(min);
                } else {
                    b86Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (qf2) arrayList.get(0);
            pf2Var.E(0);
            if (z) {
                tb9Var.C0(0);
            } else {
                b86Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            ri1 ri1Var = this.v1;
            r69 r69Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = r69Var.e[0];
                }
                r69Var.K(i2);
                if (ri1Var != null) {
                    ri1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = r69Var.e[0] - 1;
            } else {
                i = 0;
            }
            r69Var.I(i, false, true);
            r69Var.K(i);
            if (ri1Var != null) {
                ri1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf2.K0(boolean):void");
    }

    public final void L0(svb svbVar) {
        ?? obj = new Object();
        obj.a = true;
        ov1 ov1Var = this.q1;
        svbVar.a.a = ov1Var.getResourceProvider();
        svbVar.r1 = new lf2(this);
        obj.c = new jc((byte) 24);
        obj.d = new af2(this, (byte) 5);
        obj.b = new af2(this, (byte) 6);
        obj.e = true;
        this.M1 = svbVar;
        ov1Var.showAsSheet(svbVar, obj);
    }

    public final void N0(btb btbVar) {
        if (btbVar != null && btbVar != ctb.I) {
            this.X1 = true;
            try {
                nr7.e().k(nr7.w4, btbVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            aub.X(textView, ctb.p5, this.H0);
            int M = gl.M(6.0f);
            int i = ctb.Fi;
            int o = yn2.o(ctb.v0(i, this.H0), 76);
            rf0 i0 = ctb.i0(M, M, M, M, 0, o, o);
            wtb g = aub.g(i, 76);
            ysb ysbVar = this.H0;
            textView.setBackground(i0);
            aub.j(textView, i0, null, g, ysbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = ctb.p7;
            aub.X(textView2, i2, this.H0);
            int M2 = gl.M(6.0f);
            int o2 = yn2.o(ctb.v0(i2, this.H0), 76);
            rf0 i02 = ctb.i0(M2, M2, M2, M2, 0, o2, o2);
            wtb g2 = aub.g(i2, 76);
            ysb ysbVar2 = this.H0;
            textView2.setBackground(i02);
            aub.j(textView2, i02, null, g2, ysbVar2);
        }
        int i3 = ctb.j5;
        rf0 f0 = ctb.f0(yn2.o(ctb.v0(i3, this.H0), 30), 1, -1);
        wtb g3 = aub.g(i3, 30);
        ysb ysbVar3 = this.H0;
        ImageView imageView = this.h1;
        aub.R(imageView, f0, null, g3, ysbVar3);
        int v0 = ctb.v0(i3, this.H0);
        qd0 qd0Var = this.i1;
        qd0Var.a(v0);
        qd0Var.b(ctb.v0(i3, this.H0));
        imageView.invalidate();
        int i4 = ctb.Fi;
        aub.R(this.v1, ctb.f0(yn2.o(ctb.v0(i4, this.H0), 30), 1, -1), null, aub.g(i4, 30), this.H0);
        int i5 = ctb.m5;
        ysb ysbVar4 = this.H0;
        TextView textView3 = this.A1;
        aub.X(textView3, i5, ysbVar4);
        int M3 = gl.M(6.0f);
        int o3 = yn2.o(ctb.v0(i4, this.H0), 76);
        aub.R(textView3, ctb.i0(M3, M3, M3, M3, 0, o3, o3), null, aub.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        ef2 ef2Var = new ef2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof svb) {
                arrayList.addAll(((svb) eVar).T0());
                return arrayList;
            }
        }
        j22 j22Var = this.N1;
        if (j22Var != null) {
            arrayList.addAll(j22Var.h());
        }
        int i = 0;
        arrayList.add(new cub((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ef2Var, ctb.h5));
        int i2 = ctb.Fi;
        View view = this.x1;
        arrayList.add(new cub(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cub) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf2.P0(boolean):void");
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
        mj5 mj5Var = this.J1;
        if (mj5Var != null) {
            mj5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            nr7.f(this.a).d(new af2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        wvb wvbVar;
        btb y0;
        boolean z;
        nr7.e().n(this, nr7.l4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            wvbVar = A0();
        } else {
            wvbVar = null;
        }
        if (!this.D1) {
            mv1 mv1Var = this.n1;
            TLRPC.WallPaper wallPaper = mv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (wvbVar == null) {
                z = true;
            } else {
                z = false;
            }
            mv1Var.q(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (ctb.I.o() == z3) {
                y0 = ctb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                ctb.t(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(wvbVar);
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (v0 = ctb.v0(ctb.i5, this.H0))) {
                this.F0 = v0;
                boolean z = false;
                gl.p3(this, v0, false, null);
                if (gl.B(v0) > 0.721d) {
                    z = true;
                }
                gl.j3(this, z);
            }
        } catch (Exception e) {
            ae4.g(e, true);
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
        dg2 e = dg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        nr7.e().b(this, nr7.l4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.i() != null && vja.a1 > 0 && !this.q1.i().self) {
            vja.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", vja.a1).apply();
            mj5 mj5Var = new mj5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = mj5Var;
            mj5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-gl.M(8.0f));
            boolean z = this.C1;
            mj5 mj5Var2 = this.J1;
            if (z) {
                mj5Var2.setText(gl.T2(ve6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
            } else {
                mj5Var2.setText(gl.T2(ve6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
            }
            gl.e3(new af2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, uxe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.i5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf2.z0(boolean):void");
    }
}
