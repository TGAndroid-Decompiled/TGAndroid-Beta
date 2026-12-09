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
public final class ng2 extends vy0 implements zu7 {
    public static final int b2 = 0;
    public final TextView A1;
    public mg2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public hzb G1;
    public float H1;
    public ValueAnimator I1;
    public zl5 J1;
    public boolean K1;
    public r14 L1;
    public e M1;
    public f32 N1;
    public pu O1;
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
    public final lg2 m1;
    public final iw1 n1;
    public final r14 o1;
    public final boolean p1;
    public final kw1 q1;
    public final hf9 r1;
    public final ra6 s1;
    public final bo4 t1;
    public final ia9 u1;
    public final oj1 v1;
    public final ig2 w1;
    public final View x1;
    public final io y1;
    public final io z1;

    public ng2(kw1 kw1Var, iw1 iw1Var) {
        super(1, (iwb) iw1Var, (Context) kw1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = kw1Var;
        this.n1 = iw1Var;
        this.o1 = iw1Var.f;
        this.l1 = iw1Var.g;
        this.p1 = nwb.I.o();
        lg2 lg2Var = new lg2(this.a, kw1Var.a(), iw1Var, 0);
        this.m1 = lg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = nwb.i5;
            this.F0 = nwb.w0(i, this.H0);
            bm.r3(this, nwb.w0(i, this.H0), false, null);
            if (bm.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            bm.l3(this, z);
        } else {
            I(nwb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(kh6.M0(2131745315, null));
        bh4.w(textView, nwb.j5, this.H0, 1, 20.0f);
        textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = bm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        oe0 oe0Var = new oe0(false);
        this.i1 = oe0Var;
        imageView.setImageDrawable(oe0Var);
        imageView.setOnClickListener(new yf2(this, (byte) 1));
        frameLayout.addView(imageView, k1f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, k1f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = nwb.Di;
        int w0 = nwb.w0(i2, this.H0);
        int M2 = bm.M(28.0f);
        ia9 ia9Var = new ia9(2131624238, M2, M2, false, null);
        this.u1 = ia9Var;
        this.C1 = !nwb.I.o();
        J0(nwb.I.o(), false);
        ia9Var.F(true);
        ia9Var.h = true;
        this.Z1 = w0;
        ia9Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        oj1 oj1Var = new oj1((byte) 1, getContext(), this);
        this.v1 = oj1Var;
        oj1Var.setAnimation(ia9Var);
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        oj1Var.setOnClickListener(new yf2(this, (byte) 2));
        frameLayout.addView(oj1Var, k1f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new sa6(getContext());
        hf9 hf9Var = new hf9(getContext(), null);
        this.r1 = hf9Var;
        hf9Var.setAdapter(lg2Var);
        hf9Var.setDrawSelection(false);
        hf9Var.setClipChildren(false);
        hf9Var.setClipToPadding(false);
        hf9Var.setHasFixedSize(true);
        hf9Var.setItemAnimator(null);
        hf9Var.setNestedScrollingEnabled(false);
        getContext();
        ra6 ra6Var = new ra6(0, false);
        this.s1 = ra6Var;
        hf9Var.setLayoutManager(ra6Var);
        hf9Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        hf9Var.setOnItemClickListener(new u(this, (byte) 12));
        hf9Var.setOnScrollListener(new y(this, (byte) 27));
        bo4 bo4Var = new bo4(getContext(), this.H0);
        this.t1 = bo4Var;
        bo4Var.setViewType(14);
        bo4Var.setVisibility(0);
        frameLayout.addView(bo4Var, k1f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(hf9Var, k1f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = bm.M(6.0f);
        int w02 = nwb.w0(i2, this.H0);
        int i3 = nwb.Fi;
        int w03 = nwb.w0(i3, this.H0);
        Drawable i0 = nwb.i0(M3, M3, M3, M3, w02, w03, w03);
        hxb M4 = lxb.M(i2);
        hxb M5 = lxb.M(i3);
        iwb iwbVar = this.H0;
        view.setBackground(i0);
        lxb.j(view, i0, M4, M5, iwbVar);
        view.setOnClickListener(new yf2(this, (byte) 3));
        frameLayout.addView(view, k1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(kh6.M0(2131752096, null));
        } else {
            textView2.setText(kh6.M0(2131752098, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, k1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        io ioVar = new io(getContext(), true, true, true);
        this.y1 = ioVar;
        ioVar.getDrawable().q(true);
        ioVar.n = false;
        ioVar.setGravity(17);
        int i4 = nwb.Hi;
        lxb.U(ioVar, i4, this.H0);
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setTypeface(bm.o());
        frameLayout.addView(ioVar, k1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        io ioVar2 = new io(getContext(), true, true, true);
        this.z1 = ioVar2;
        ioVar2.getDrawable().q(true);
        ioVar2.n = false;
        ioVar2.setGravity(17);
        lxb.U(ioVar2, i4, this.H0);
        ioVar2.setTextSize(bm.M(12.0f));
        ioVar2.setAlpha(0.0f);
        ioVar2.setTranslationY(bm.M(11.0f));
        frameLayout.addView(ioVar2, k1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(kh6.M0(2131745748, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new cd1(this, kw1Var, (byte) 20));
            frameLayout.addView(textView3, k1f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (kw1Var.i() != null) {
                str = bkc.k(kw1Var.i(), true);
            } else {
                TLRPC.Chat chat = kw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(kh6.a0("ChatThemeApplyHint", null, 2131752164, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, k1f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(hzb hzbVar) {
        if (hzbVar == null) {
            return;
        }
        float width = hzbVar.getWidth() / 2.0f;
        float max = Math.max(width, hzbVar.getWidth() - width);
        float max2 = Math.max(0.0f, hzbVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hzbVar, hzb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(pv3.e);
        ofFloat.addListener(new l91(hzbVar, (byte) 27));
        ofFloat.start();
    }

    public static mwb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (nwb.P0(string) != null && !nwb.P0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (nwb.P0(string2) != null && nwb.P0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return nwb.P0(str2);
        }
        return nwb.P0(str);
    }

    public final defpackage.hzb A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng2.A0():hzb");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = kh6.M0(2131752154, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131752155, null);
            alertDialog$Builder.j(kh6.M0(2131752157, null), new vd(this) {
                public final ng2 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i) {
                    byte b = r2;
                    ng2 ng2Var = this.b;
                    switch (b) {
                        case 0:
                            ng2Var.z0(false);
                            return;
                        default:
                            ng2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(kh6.M0(2131752156, null), new vd(this) {
                public final ng2 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i) {
                    byte b = r2;
                    ng2 ng2Var = this.b;
                    switch (b) {
                        case 0:
                            ng2Var.z0(false);
                            return;
                        default:
                            ng2Var.dismiss();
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
            int w0 = nwb.w0(nwb.Di, this.H0);
            ia9 ia9Var = this.u1;
            if (ia9Var != null && w0 != this.Z1) {
                this.Z1 = w0;
                ia9Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            oe0 oe0Var = this.i1;
            if (oe0Var != null) {
                int i = nwb.j5;
                oe0Var.a(nwb.w0(i, this.H0));
                oe0Var.b(nwb.w0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int w02 = nwb.w0(nwb.h5, this.H0);
            if (w02 != this.a2) {
                this.a2 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            nwb.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            r14 r14Var = this.B1.a;
            boolean z = r14Var.a;
            boolean z2 = this.C1;
            iw1 iw1Var = this.n1;
            if (z) {
                iw1Var.r(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                iw1Var.r(r14Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            f32 f32Var = this.N1;
            if (f32Var != null) {
                d42 d42Var = f32Var.x1;
                if (d42Var != null) {
                    boolean z3 = this.C1;
                    uz0 uz0Var = d42Var.M;
                    ((ArrayList) uz0Var.e).clear();
                    WallpapersListActivity.A0((ArrayList) uz0Var.e, z3);
                    uz0Var.f();
                }
                this.N1.O();
            }
            lg2 lg2Var = this.m1;
            if (lg2Var != null && lg2Var.d != null) {
                for (int i = 0; i < lg2Var.d.size(); i++) {
                    ((mg2) lg2Var.d.get(i)).c = this.C1 ? 1 : 0;
                }
                lg2Var.f();
            }
        }
    }

    public final boolean E0() {
        qxb qxbVar;
        if (this.B1 == null) {
            return false;
        }
        r14 r14Var = this.L1;
        qxb qxbVar2 = null;
        if (r14Var != null) {
            qxbVar = r14Var.c;
        } else {
            qxbVar = null;
        }
        if (qxbVar == null) {
            qxbVar = qxb.d("❌");
        }
        r14 r14Var2 = this.B1.a;
        if (r14Var2 != null) {
            qxbVar2 = r14Var2.c;
        }
        if (qxbVar2 == null) {
            qxbVar2 = qxb.d("❌");
        }
        return !qxb.a(qxbVar, qxbVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.Q1) {
            zg2 e = zg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.Q1 = true;
            if (e.f.c) {
                e.o(new jg2(this, e), false);
                return;
            }
            kg2 kg2Var = new kg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            yg2 yg2Var = e.f;
            if (currentTimeMillis - yg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) yg2Var.d) != null && yg2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            yg2 yg2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) yg2Var2.e;
            tl_getUniqueGiftChatThemes.hash = yg2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            dr3 dr3Var = zg2.s;
            Objects.requireNonNull(dr3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new og2(dr3Var, (byte) 0), new pg2(e, kg2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        qxb qxbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        mg2 mg2Var = new mg2((r14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            r14 r14Var = this.n1.f;
            this.L1 = r14Var;
            if (r14Var != null) {
                r14Var.k();
            }
        }
        arrayList2.add(0, mg2Var);
        if (!this.K1) {
            this.B1 = mg2Var;
        }
        r14 r14Var2 = this.L1;
        if (r14Var2 != null) {
            qxbVar = r14Var2.c;
        } else {
            qxbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            r14 r14Var3 = (r14) arrayList.get(i);
            mg2 mg2Var2 = new mg2(r14Var3);
            r14Var3.m(this.a);
            mg2Var2.c = this.C1 ? 1 : 0;
            if (qxb.a(r14Var3.c, qxbVar)) {
                arrayList2.add(1, mg2Var2);
                z = true;
            } else {
                arrayList2.add(mg2Var2);
            }
            i++;
            z = z;
        }
        r14 r14Var4 = this.L1;
        if (r14Var4 != null && !z) {
            mg2 mg2Var3 = new mg2(r14Var4);
            r14Var4.m(this.a);
            mg2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, mg2Var3);
        }
        lg2 lg2Var = this.m1;
        lg2Var.d = arrayList2;
        lg2Var.f();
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
            r14 r14Var = this.B1.a;
            boolean z = r14Var.a;
            boolean z2 = this.C1;
            iw1 iw1Var = this.n1;
            if (z) {
                iw1Var.r(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                iw1Var.r(r14Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        lg2 lg2Var = this.m1;
        ArrayList arrayList = lg2Var.d;
        r14 r14Var = this.L1;
        ra6 ra6Var = this.s1;
        hf9 hf9Var = this.r1;
        if (r14Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (qxb.a(((mg2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (mg2) arrayList.get(i);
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
                lg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, lg2Var.d.size() - 1);
                if (z) {
                    hf9Var.C0(min);
                } else {
                    ra6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (mg2) arrayList.get(0);
            lg2Var.E(0);
            if (z) {
                hf9Var.C0(0);
            } else {
                ra6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            oj1 oj1Var = this.v1;
            ia9 ia9Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = ia9Var.e[0];
                }
                ia9Var.L(i2);
                if (oj1Var != null) {
                    oj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = ia9Var.e[0] - 1;
            } else {
                i = 0;
            }
            ia9Var.J(i, false, true);
            ia9Var.L(i);
            if (oj1Var != null) {
                oj1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng2.K0(boolean):void");
    }

    public final void L0(dzb dzbVar) {
        ?? obj = new Object();
        obj.a = true;
        kw1 kw1Var = this.q1;
        dzbVar.a.a = kw1Var.getResourceProvider();
        dzbVar.r1 = new hg2(this);
        obj.c = new vc((byte) 24);
        obj.d = new wf2(this, (byte) 5);
        obj.b = new wf2(this, (byte) 6);
        obj.e = true;
        this.M1 = dzbVar;
        kw1Var.showAsSheet(dzbVar, obj);
    }

    public final void N0(mwb mwbVar) {
        if (mwbVar != null && mwbVar != nwb.I) {
            this.X1 = true;
            try {
                dv7.e().k(dv7.y4, mwbVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            lxb.X(textView, nwb.p5, this.H0);
            int M = bm.M(6.0f);
            int i = nwb.Di;
            int o = vo2.o(nwb.w0(i, this.H0), 76);
            pg0 i0 = nwb.i0(M, M, M, M, 0, o, o);
            hxb g = lxb.g(i, 76);
            iwb iwbVar = this.H0;
            textView.setBackground(i0);
            lxb.j(textView, i0, null, g, iwbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = nwb.p7;
            lxb.X(textView2, i2, this.H0);
            int M2 = bm.M(6.0f);
            int o2 = vo2.o(nwb.w0(i2, this.H0), 76);
            pg0 i02 = nwb.i0(M2, M2, M2, M2, 0, o2, o2);
            hxb g2 = lxb.g(i2, 76);
            iwb iwbVar2 = this.H0;
            textView2.setBackground(i02);
            lxb.j(textView2, i02, null, g2, iwbVar2);
        }
        int i3 = nwb.j5;
        pg0 f0 = nwb.f0(vo2.o(nwb.w0(i3, this.H0), 30), 1, -1);
        hxb g3 = lxb.g(i3, 30);
        iwb iwbVar3 = this.H0;
        ImageView imageView = this.h1;
        lxb.R(imageView, f0, null, g3, iwbVar3);
        int w0 = nwb.w0(i3, this.H0);
        oe0 oe0Var = this.i1;
        oe0Var.a(w0);
        oe0Var.b(nwb.w0(i3, this.H0));
        imageView.invalidate();
        int i4 = nwb.Di;
        lxb.R(this.v1, nwb.f0(vo2.o(nwb.w0(i4, this.H0), 30), 1, -1), null, lxb.g(i4, 30), this.H0);
        int i5 = nwb.m5;
        iwb iwbVar4 = this.H0;
        TextView textView3 = this.A1;
        lxb.X(textView3, i5, iwbVar4);
        int M3 = bm.M(6.0f);
        int o3 = vo2.o(nwb.w0(i4, this.H0), 76);
        lxb.R(textView3, nwb.i0(M3, M3, M3, M3, 0, o3, o3), null, lxb.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        ag2 ag2Var = new ag2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof dzb) {
                arrayList.addAll(((dzb) eVar).U0());
                return arrayList;
            }
        }
        f32 f32Var = this.N1;
        if (f32Var != null) {
            arrayList.addAll(f32Var.h());
        }
        int i = 0;
        arrayList.add(new nxb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ag2Var, nwb.h5));
        int i2 = nwb.Di;
        View view = this.x1;
        arrayList.add(new nxb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Fi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nxb) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng2.P0(boolean):void");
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
        zl5 zl5Var = this.J1;
        if (zl5Var != null) {
            zl5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.n4) {
            dv7.f(this.a).d(new wf2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        hzb hzbVar;
        mwb y0;
        boolean z;
        dv7.e().n(this, dv7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            hzbVar = A0();
        } else {
            hzbVar = null;
        }
        if (!this.D1) {
            iw1 iw1Var = this.n1;
            TLRPC.WallPaper wallPaper = iw1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (hzbVar == null) {
                z = true;
            } else {
                z = false;
            }
            iw1Var.r(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (nwb.I.o() == z3) {
                y0 = nwb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                nwb.t(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(hzbVar);
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (w0 = nwb.w0(nwb.i5, this.H0))) {
                this.F0 = w0;
                boolean z = false;
                bm.r3(this, w0, false, null);
                if (bm.B(w0) > 0.721d) {
                    z = true;
                }
                bm.l3(this, z);
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
        zg2 e = zg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        dv7.e().b(this, dv7.n4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.i() != null && bna.Z0 > 0 && !this.q1.i().self) {
            bna.Z0--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", bna.Z0).apply();
            zl5 zl5Var = new zl5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = zl5Var;
            zl5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-bm.M(8.0f));
            boolean z = this.C1;
            zl5 zl5Var2 = this.J1;
            if (z) {
                zl5Var2.setText(bm.V2(kh6.a0("ChatThemeDaySwitchTooltip", null, 2131752161, new Object[0])));
            } else {
                zl5Var2.setText(bm.V2(kh6.a0("ChatThemeNightSwitchTooltip", null, 2131752158, new Object[0])));
            }
            bm.g3(new wf2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, k1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.i5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng2.z0(boolean):void");
    }
}
