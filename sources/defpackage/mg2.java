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
public final class mg2 extends vy0 implements nu7 {
    public static final int b2 = 0;
    public final TextView A1;
    public lg2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public dzb G1;
    public float H1;
    public ValueAnimator I1;
    public yl5 J1;
    public boolean K1;
    public p14 L1;
    public e M1;
    public b32 N1;
    public f6a O1;
    public io P1;
    public boolean Q1;
    public wo2 R1;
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
    public final oe0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final kg2 m1;
    public final fw1 n1;
    public final p14 o1;
    public final boolean p1;
    public final hw1 q1;
    public final ye9 r1;
    public final pa6 s1;
    public final ao4 t1;
    public final z99 u1;
    public final lj1 v1;
    public final hg2 w1;
    public final View x1;
    public final io y1;
    public final io z1;

    public mg2(hw1 hw1Var, fw1 fw1Var) {
        super(1, (ewb) fw1Var, (Context) hw1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = hw1Var;
        this.n1 = fw1Var;
        this.o1 = fw1Var.f;
        this.l1 = fw1Var.g;
        this.p1 = jwb.I.o();
        kg2 kg2Var = new kg2(this.a, hw1Var.a(), fw1Var, 0);
        this.m1 = kg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = jwb.i5;
            this.F0 = jwb.w0(i, this.H0);
            am.r3(this, jwb.w0(i, this.H0), false, null);
            if (am.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            am.l3(this, z);
        } else {
            H(jwb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(jh6.M0(2131745301, null));
        ah4.w(textView, jwb.j5, this.H0, 1, 20.0f);
        textView.setPadding(am.M(12.0f), am.M(6.0f), am.M(12.0f), am.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = am.M(10.0f);
        imageView.setPadding(M, M, M, M);
        oe0 oe0Var = new oe0(false);
        this.i1 = oe0Var;
        imageView.setImageDrawable(oe0Var);
        imageView.setOnClickListener(new xf2(this, (byte) 1));
        frameLayout.addView(imageView, b1f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = jwb.Di;
        int w0 = jwb.w0(i2, this.H0);
        int M2 = am.M(28.0f);
        z99 z99Var = new z99(2131624238, M2, M2, false, null);
        this.u1 = z99Var;
        this.C1 = !jwb.I.o();
        J0(jwb.I.o(), false);
        z99Var.F(true);
        z99Var.h = true;
        this.Z1 = w0;
        z99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        lj1 lj1Var = new lj1((byte) 1, getContext(), this);
        this.v1 = lj1Var;
        lj1Var.setAnimation(z99Var);
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        lj1Var.setOnClickListener(new xf2(this, (byte) 2));
        frameLayout.addView(lj1Var, b1f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new qa6(getContext());
        ye9 ye9Var = new ye9(getContext(), null);
        this.r1 = ye9Var;
        ye9Var.setAdapter(kg2Var);
        ye9Var.setDrawSelection(false);
        ye9Var.setClipChildren(false);
        ye9Var.setClipToPadding(false);
        ye9Var.setHasFixedSize(true);
        ye9Var.setItemAnimator(null);
        ye9Var.setNestedScrollingEnabled(false);
        getContext();
        pa6 pa6Var = new pa6(0, false);
        this.s1 = pa6Var;
        ye9Var.setLayoutManager(pa6Var);
        ye9Var.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        ye9Var.setOnItemClickListener(new u(this, (byte) 12));
        ye9Var.setOnScrollListener(new y(this, (byte) 27));
        ao4 ao4Var = new ao4(getContext(), this.H0);
        this.t1 = ao4Var;
        ao4Var.setViewType(14);
        ao4Var.setVisibility(0);
        frameLayout.addView(ao4Var, b1f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ye9Var, b1f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = am.M(6.0f);
        int w02 = jwb.w0(i2, this.H0);
        int i3 = jwb.Fi;
        int w03 = jwb.w0(i3, this.H0);
        Drawable i0 = jwb.i0(M3, M3, M3, M3, w02, w03, w03);
        dxb M4 = hxb.M(i2);
        dxb M5 = hxb.M(i3);
        ewb ewbVar = this.H0;
        view.setBackground(i0);
        hxb.j(view, i0, M4, M5, ewbVar);
        view.setOnClickListener(new xf2(this, (byte) 3));
        frameLayout.addView(view, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(jh6.M0(2131752097, null));
        } else {
            textView2.setText(jh6.M0(2131752099, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        io ioVar = new io(getContext(), true, true, true);
        this.y1 = ioVar;
        ioVar.getDrawable().q(true);
        ioVar.n = false;
        ioVar.setGravity(17);
        int i4 = jwb.Hi;
        hxb.U(ioVar, i4, this.H0);
        ioVar.setTextSize(am.M(15.0f));
        ioVar.setTypeface(am.o());
        frameLayout.addView(ioVar, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        io ioVar2 = new io(getContext(), true, true, true);
        this.z1 = ioVar2;
        ioVar2.getDrawable().q(true);
        ioVar2.n = false;
        ioVar2.setGravity(17);
        hxb.U(ioVar2, i4, this.H0);
        ioVar2.setTextSize(am.M(12.0f));
        ioVar2.setAlpha(0.0f);
        ioVar2.setTranslationY(am.M(11.0f));
        frameLayout.addView(ioVar2, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(jh6.M0(2131745740, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new cd1(this, hw1Var, (byte) 20));
            frameLayout.addView(textView3, b1f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (hw1Var.i() != null) {
                str = rjc.k(hw1Var.i(), true);
            } else {
                TLRPC.Chat chat = hw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(jh6.a0("ChatThemeApplyHint", null, 2131752165, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, b1f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(dzb dzbVar) {
        if (dzbVar == null) {
            return;
        }
        float width = dzbVar.getWidth() / 2.0f;
        float max = Math.max(width, dzbVar.getWidth() - width);
        float max2 = Math.max(0.0f, dzbVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dzbVar, dzb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(nv3.e);
        ofFloat.addListener(new l91(dzbVar, (byte) 27));
        ofFloat.start();
    }

    public static iwb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (jwb.P0(string) != null && !jwb.P0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (jwb.P0(string2) != null && jwb.P0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return jwb.P0(str2);
        }
        return jwb.P0(str);
    }

    public final defpackage.dzb A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg2.A0():dzb");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = jh6.M0(2131752155, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131752156, null);
            alertDialog$Builder.j(jh6.M0(2131752158, null), new ud(this) {
                public final mg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i) {
                    byte b = r2;
                    mg2 mg2Var = this.b;
                    switch (b) {
                        case 0:
                            mg2Var.z0(false);
                            return;
                        default:
                            mg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(jh6.M0(2131752157, null), new ud(this) {
                public final mg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i) {
                    byte b = r2;
                    mg2 mg2Var = this.b;
                    switch (b) {
                        case 0:
                            mg2Var.z0(false);
                            return;
                        default:
                            mg2Var.dismiss();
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
            int w0 = jwb.w0(jwb.Di, this.H0);
            z99 z99Var = this.u1;
            if (z99Var != null && w0 != this.Z1) {
                this.Z1 = w0;
                z99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            oe0 oe0Var = this.i1;
            if (oe0Var != null) {
                int i = jwb.j5;
                oe0Var.a(jwb.w0(i, this.H0));
                oe0Var.b(jwb.w0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int w02 = jwb.w0(jwb.h5, this.H0);
            if (w02 != this.a2) {
                this.a2 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            jwb.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            p14 p14Var = this.B1.a;
            boolean z = p14Var.a;
            boolean z2 = this.C1;
            fw1 fw1Var = this.n1;
            if (z) {
                fw1Var.r(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                fw1Var.r(p14Var, wallPaper2, false, Boolean.valueOf(z2), true);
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
            kg2 kg2Var = this.m1;
            if (kg2Var != null && kg2Var.d != null) {
                for (int i = 0; i < kg2Var.d.size(); i++) {
                    ((lg2) kg2Var.d.get(i)).c = this.C1 ? 1 : 0;
                }
                kg2Var.f();
            }
        }
    }

    public final boolean E0() {
        mxb mxbVar;
        if (this.B1 == null) {
            return false;
        }
        p14 p14Var = this.L1;
        mxb mxbVar2 = null;
        if (p14Var != null) {
            mxbVar = p14Var.c;
        } else {
            mxbVar = null;
        }
        if (mxbVar == null) {
            mxbVar = mxb.d("❌");
        }
        p14 p14Var2 = this.B1.a;
        if (p14Var2 != null) {
            mxbVar2 = p14Var2.c;
        }
        if (mxbVar2 == null) {
            mxbVar2 = mxb.d("❌");
        }
        return !mxb.a(mxbVar, mxbVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.Q1) {
            yg2 e = yg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.Q1 = true;
            if (e.f.c) {
                e.o(new ig2(this, e), false);
                return;
            }
            jg2 jg2Var = new jg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            xg2 xg2Var = e.f;
            if (currentTimeMillis - xg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) xg2Var.d) != null && xg2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            xg2 xg2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) xg2Var2.e;
            tl_getUniqueGiftChatThemes.hash = xg2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            cr3 cr3Var = yg2.s;
            Objects.requireNonNull(cr3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new ng2(cr3Var, (byte) 0), new og2(e, jg2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        mxb mxbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        lg2 lg2Var = new lg2((p14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            p14 p14Var = this.n1.f;
            this.L1 = p14Var;
            if (p14Var != null) {
                p14Var.k();
            }
        }
        arrayList2.add(0, lg2Var);
        if (!this.K1) {
            this.B1 = lg2Var;
        }
        p14 p14Var2 = this.L1;
        if (p14Var2 != null) {
            mxbVar = p14Var2.c;
        } else {
            mxbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            p14 p14Var3 = (p14) arrayList.get(i);
            lg2 lg2Var2 = new lg2(p14Var3);
            p14Var3.m(this.a);
            lg2Var2.c = this.C1 ? 1 : 0;
            if (mxb.a(p14Var3.c, mxbVar)) {
                arrayList2.add(1, lg2Var2);
                z = true;
            } else {
                arrayList2.add(lg2Var2);
            }
            i++;
            z = z;
        }
        p14 p14Var4 = this.L1;
        if (p14Var4 != null && !z) {
            lg2 lg2Var3 = new lg2(p14Var4);
            p14Var4.m(this.a);
            lg2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, lg2Var3);
        }
        kg2 kg2Var = this.m1;
        kg2Var.d = arrayList2;
        kg2Var.f();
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
            p14 p14Var = this.B1.a;
            boolean z = p14Var.a;
            boolean z2 = this.C1;
            fw1 fw1Var = this.n1;
            if (z) {
                fw1Var.r(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                fw1Var.r(p14Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        kg2 kg2Var = this.m1;
        ArrayList arrayList = kg2Var.d;
        p14 p14Var = this.L1;
        pa6 pa6Var = this.s1;
        ye9 ye9Var = this.r1;
        if (p14Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (mxb.a(((lg2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (lg2) arrayList.get(i);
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
                kg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, kg2Var.d.size() - 1);
                if (z) {
                    ye9Var.C0(min);
                } else {
                    pa6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (lg2) arrayList.get(0);
            kg2Var.E(0);
            if (z) {
                ye9Var.C0(0);
            } else {
                pa6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            lj1 lj1Var = this.v1;
            z99 z99Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = z99Var.e[0];
                }
                z99Var.L(i2);
                if (lj1Var != null) {
                    lj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = z99Var.e[0] - 1;
            } else {
                i = 0;
            }
            z99Var.J(i, false, true);
            z99Var.L(i);
            if (lj1Var != null) {
                lj1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg2.K0(boolean):void");
    }

    public final void L0(zyb zybVar) {
        ?? obj = new Object();
        obj.a = true;
        hw1 hw1Var = this.q1;
        zybVar.a.a = hw1Var.getResourceProvider();
        zybVar.r1 = new gg2(this);
        obj.c = new uc((byte) 24);
        obj.d = new vf2(this, (byte) 5);
        obj.b = new vf2(this, (byte) 6);
        obj.e = true;
        this.M1 = zybVar;
        hw1Var.showAsSheet(zybVar, obj);
    }

    public final void N0(iwb iwbVar) {
        if (iwbVar != null && iwbVar != jwb.I) {
            this.X1 = true;
            try {
                ru7.e().k(ru7.y4, iwbVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            hxb.X(textView, jwb.p5, this.H0);
            int M = am.M(6.0f);
            int i = jwb.Di;
            int o = vo2.o(jwb.w0(i, this.H0), 76);
            pg0 i0 = jwb.i0(M, M, M, M, 0, o, o);
            dxb g = hxb.g(i, 76);
            ewb ewbVar = this.H0;
            textView.setBackground(i0);
            hxb.j(textView, i0, null, g, ewbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = jwb.p7;
            hxb.X(textView2, i2, this.H0);
            int M2 = am.M(6.0f);
            int o2 = vo2.o(jwb.w0(i2, this.H0), 76);
            pg0 i02 = jwb.i0(M2, M2, M2, M2, 0, o2, o2);
            dxb g2 = hxb.g(i2, 76);
            ewb ewbVar2 = this.H0;
            textView2.setBackground(i02);
            hxb.j(textView2, i02, null, g2, ewbVar2);
        }
        int i3 = jwb.j5;
        pg0 f0 = jwb.f0(vo2.o(jwb.w0(i3, this.H0), 30), 1, -1);
        dxb g3 = hxb.g(i3, 30);
        ewb ewbVar3 = this.H0;
        ImageView imageView = this.h1;
        hxb.R(imageView, f0, null, g3, ewbVar3);
        int w0 = jwb.w0(i3, this.H0);
        oe0 oe0Var = this.i1;
        oe0Var.a(w0);
        oe0Var.b(jwb.w0(i3, this.H0));
        imageView.invalidate();
        int i4 = jwb.Di;
        hxb.R(this.v1, jwb.f0(vo2.o(jwb.w0(i4, this.H0), 30), 1, -1), null, hxb.g(i4, 30), this.H0);
        int i5 = jwb.m5;
        ewb ewbVar4 = this.H0;
        TextView textView3 = this.A1;
        hxb.X(textView3, i5, ewbVar4);
        int M3 = am.M(6.0f);
        int o3 = vo2.o(jwb.w0(i4, this.H0), 76);
        hxb.R(textView3, jwb.i0(M3, M3, M3, M3, 0, o3, o3), null, hxb.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        zf2 zf2Var = new zf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof zyb) {
                arrayList.addAll(((zyb) eVar).V0());
                return arrayList;
            }
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            arrayList.addAll(b32Var.h());
        }
        int i = 0;
        arrayList.add(new jxb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, zf2Var, jwb.h5));
        int i2 = jwb.Di;
        View view = this.x1;
        arrayList.add(new jxb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Fi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jxb) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg2.P0(boolean):void");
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
        yl5 yl5Var = this.J1;
        if (yl5Var != null) {
            yl5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            ru7.f(this.a).d(new vf2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        dzb dzbVar;
        iwb y0;
        boolean z;
        ru7.e().n(this, ru7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            dzbVar = A0();
        } else {
            dzbVar = null;
        }
        if (!this.D1) {
            fw1 fw1Var = this.n1;
            TLRPC.WallPaper wallPaper = fw1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (dzbVar == null) {
                z = true;
            } else {
                z = false;
            }
            fw1Var.r(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (jwb.I.o() == z3) {
                y0 = jwb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                jwb.t(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(dzbVar);
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (w0 = jwb.w0(jwb.i5, this.H0))) {
                this.F0 = w0;
                boolean z = false;
                am.r3(this, w0, false, null);
                if (am.B(w0) > 0.721d) {
                    z = true;
                }
                am.l3(this, z);
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
        yg2 e = yg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ru7.e().b(this, ru7.n4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.i() != null && uma.Z0 > 0 && !this.q1.i().self) {
            uma.Z0--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", uma.Z0).apply();
            yl5 yl5Var = new yl5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = yl5Var;
            yl5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-am.M(8.0f));
            boolean z = this.C1;
            yl5 yl5Var2 = this.J1;
            if (z) {
                yl5Var2.setText(am.V2(jh6.a0("ChatThemeDaySwitchTooltip", null, 2131752162, new Object[0])));
            } else {
                yl5Var2.setText(am.V2(jh6.a0("ChatThemeNightSwitchTooltip", null, 2131752159, new Object[0])));
            }
            am.g3(new vf2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, b1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.i5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg2.z0(boolean):void");
    }
}
