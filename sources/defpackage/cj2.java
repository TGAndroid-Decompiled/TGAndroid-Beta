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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getUniqueGiftChatThemes;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class cj2 extends i01 implements f38 {
    public static final int e2 = 0;
    public final View A1;
    public final kp B1;
    public final kp C1;
    public final TextView D1;
    public bj2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public nbc J1;
    public float K1;
    public ValueAnimator L1;
    public xs5 M1;
    public boolean N1;
    public h64 O1;
    public e P1;
    public a52 Q1;
    public wga R1;
    public kp S1;
    public boolean T1;
    public pr2 U1;
    public boolean V1;
    public boolean W1;
    public TL_stories.TL_premium_boostsStatus X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final ag0 l1;
    public final TextView m1;
    public final TextView n1;
    public TLRPC.WallPaper o1;
    public final aj2 p1;
    public final wx1 q1;
    public final h64 r1;
    public final boolean s1;
    public final yx1 t1;
    public final uo9 u1;
    public final di6 v1;
    public final pt4 w1;
    public final vj9 x1;
    public final hl1 y1;
    public final wi2 z1;

    public cj2(yx1 yx1Var, wx1 wx1Var) {
        super(1, (h8c) wx1Var, (Context) yx1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = yx1Var;
        this.q1 = wx1Var;
        this.r1 = wx1Var.f;
        this.o1 = wx1Var.g;
        this.s1 = l8c.I.o();
        aj2 aj2Var = new aj2(this.a, yx1Var.a(), wx1Var, 0);
        this.p1 = aj2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = l8c.c5;
            this.I0 = l8c.u0(i, this.K0);
            cn.s3(this, l8c.u0(i, this.K0), false, null);
            if (cn.B(this.I0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            cn.m3(this, z);
        } else {
            H(l8c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(xo6.M0(2131745204, null));
        rl4.w(textView, l8c.d5, this.K0, 1, 20.0f);
        textView.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = cn.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ag0 ag0Var = new ag0(false);
        this.l1 = ag0Var;
        imageView.setImageDrawable(ag0Var);
        imageView.setOnClickListener(new mi2(this, (byte) 1));
        frameLayout.addView(imageView, mgf.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = l8c.xi;
        int u0 = l8c.u0(i2, this.K0);
        int M2 = cn.M(28.0f);
        vj9 vj9Var = new vj9(2131624252, M2, M2, false, null);
        this.x1 = vj9Var;
        this.F1 = !l8c.I.o();
        K0(l8c.I.o(), false);
        vj9Var.F(true);
        vj9Var.h = true;
        this.c2 = u0;
        vj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        hl1 hl1Var = new hl1((byte) 1, getContext(), this);
        this.y1 = hl1Var;
        hl1Var.setAnimation(vj9Var);
        hl1Var.setScaleType(ImageView.ScaleType.CENTER);
        hl1Var.setOnClickListener(new mi2(this, (byte) 2));
        frameLayout.addView(hl1Var, mgf.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new ei6(getContext());
        uo9 uo9Var = new uo9(getContext(), null);
        this.u1 = uo9Var;
        uo9Var.setAdapter(aj2Var);
        uo9Var.setDrawSelection(false);
        uo9Var.setClipChildren(false);
        uo9Var.setClipToPadding(false);
        uo9Var.setHasFixedSize(true);
        uo9Var.setItemAnimator(null);
        uo9Var.setNestedScrollingEnabled(false);
        getContext();
        di6 di6Var = new di6(0, false);
        this.v1 = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        uo9Var.setOnItemClickListener(new t(this, (byte) 13));
        uo9Var.setOnScrollListener(new x(this, (byte) 28));
        pt4 pt4Var = new pt4(getContext(), this.K0);
        this.w1 = pt4Var;
        pt4Var.setViewType(14);
        pt4Var.setVisibility(0);
        frameLayout.addView(pt4Var, mgf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(uo9Var, mgf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = cn.M(24.0f);
        int u02 = l8c.u0(i2, this.K0);
        int i3 = l8c.zi;
        int u03 = l8c.u0(i3, this.K0);
        Drawable h0 = l8c.h0(M3, M3, M3, M3, u02, u03, u03);
        j9c M4 = n9c.M(i2);
        j9c M5 = n9c.M(i3);
        h8c h8cVar = this.K0;
        view.setBackground(h0);
        n9c.j(view, h0, M4, M5, h8cVar);
        view.setOnClickListener(new mi2(this, (byte) 3));
        frameLayout.addView(view, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(xo6.M0(2131752061, null));
        } else {
            textView2.setText(xo6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar = new kp(getContext(), true, true, true);
        this.B1 = kpVar;
        kpVar.getDrawable().q(true);
        kpVar.n = false;
        kpVar.setGravity(17);
        int i4 = l8c.Bi;
        n9c.U(kpVar, i4, this.K0);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        frameLayout.addView(kpVar, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar2 = new kp(getContext(), true, true, true);
        this.C1 = kpVar2;
        kpVar2.getDrawable().q(true);
        kpVar2.n = false;
        kpVar2.setGravity(17);
        n9c.U(kpVar2, i4, this.K0);
        kpVar2.setTextSize(cn.M(12.0f));
        kpVar2.setAlpha(0.0f);
        kpVar2.setTranslationY(cn.M(11.0f));
        frameLayout.addView(kpVar2, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(xo6.M0(2131745643, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new ve1(this, yx1Var, (byte) 20));
            frameLayout.addView(textView3, mgf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (yx1Var.j() != null) {
                str = uwc.k(yx1Var.j(), true);
            } else {
                TLRPC.Chat chat = yx1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(xo6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, mgf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(nbc nbcVar) {
        if (nbcVar == null) {
            return;
        }
        float width = nbcVar.getWidth() / 2.0f;
        float max = Math.max(width, nbcVar.getWidth() - width);
        float max2 = Math.max(0.0f, nbcVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nbcVar, nbc.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(zz3.e);
        ofFloat.addListener(new zi2(nbcVar, (byte) 0));
        ofFloat.start();
    }

    public static k8c z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (l8c.Q0(string) != null && !l8c.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (l8c.Q0(string2) != null && l8c.Q0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return l8c.Q0(str2);
        }
        return l8c.Q0(str);
    }

    public final void A0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj2.A0(boolean):void");
    }

    public final defpackage.nbc B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj2.B0():nbc");
    }

    public final void C0() {
        if (F0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = xo6.M0(2131752119, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131752120, null);
            alertDialog$Builder.j(xo6.M0(2131752122, null), new we(this) {
                public final cj2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    cj2 cj2Var = this.b;
                    switch (b) {
                        case 0:
                            cj2Var.A0(false);
                            return;
                        default:
                            cj2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(xo6.M0(2131752121, null), new we(this) {
                public final cj2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    cj2 cj2Var = this.b;
                    switch (b) {
                        case 0:
                            cj2Var.A0(false);
                            return;
                        default:
                            cj2Var.dismiss();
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
            int u0 = l8c.u0(l8c.xi, this.K0);
            vj9 vj9Var = this.x1;
            if (vj9Var != null && u0 != this.c2) {
                this.c2 = u0;
                vj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ag0 ag0Var = this.l1;
            if (ag0Var != null) {
                int i = l8c.d5;
                ag0Var.a(l8c.u0(i, this.K0));
                ag0Var.b(l8c.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = l8c.u0(l8c.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                o0(u02);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void E0() {
        TLRPC.WallPaper wallPaper;
        if (!this.L && !this.G1) {
            l8c.b = false;
            if (F0()) {
                wallPaper = null;
            } else {
                wallPaper = this.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            h64 h64Var = this.E1.a;
            boolean z = h64Var.a;
            boolean z2 = this.F1;
            wx1 wx1Var = this.q1;
            if (z) {
                wx1Var.s(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                wx1Var.s(h64Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            a52 a52Var = this.Q1;
            if (a52Var != null) {
                y52 y52Var = a52Var.A1;
                if (y52Var != null) {
                    boolean z3 = this.F1;
                    i11 i11Var = y52Var.P;
                    ((ArrayList) i11Var.e).clear();
                    WallpapersListActivity.I0((ArrayList) i11Var.e, z3);
                    i11Var.f();
                }
                this.Q1.N();
            }
            aj2 aj2Var = this.p1;
            if (aj2Var != null && aj2Var.d != null) {
                for (int i = 0; i < aj2Var.d.size(); i++) {
                    ((bj2) aj2Var.d.get(i)).c = this.F1 ? 1 : 0;
                }
                aj2Var.f();
            }
        }
    }

    public final boolean F0() {
        s9c s9cVar;
        if (this.E1 == null) {
            return false;
        }
        h64 h64Var = this.O1;
        s9c s9cVar2 = null;
        if (h64Var != null) {
            s9cVar = h64Var.c;
        } else {
            s9cVar = null;
        }
        if (s9cVar == null) {
            s9cVar = s9c.d("❌");
        }
        h64 h64Var2 = this.E1.a;
        if (h64Var2 != null) {
            s9cVar2 = h64Var2.c;
        }
        if (s9cVar2 == null) {
            s9cVar2 = s9c.d("❌");
        }
        return !s9c.a(s9cVar, s9cVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (!this.T1) {
            oj2 e = oj2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.T1 = true;
            if (e.f.c) {
                e.o(new xi2(this, e), false);
                return;
            }
            yi2 yi2Var = new yi2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            nj2 nj2Var = e.f;
            if (currentTimeMillis - nj2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) nj2Var.d) != null && nj2Var.c && !z) {
                return;
            }
            TLMethod_account_getUniqueGiftChatThemes tLMethod_account_getUniqueGiftChatThemes = new TLMethod_account_getUniqueGiftChatThemes();
            nj2 nj2Var2 = e.f;
            tLMethod_account_getUniqueGiftChatThemes.offset = (String) nj2Var2.e;
            tLMethod_account_getUniqueGiftChatThemes.hash = nj2Var2.a;
            tLMethod_account_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            pv3 pv3Var = oj2.s;
            Objects.requireNonNull(pv3Var);
            connectionsManager.sendRequestTyped(tLMethod_account_getUniqueGiftChatThemes, new dj2(pv3Var, (byte) 0), new ej2(e, yi2Var, (byte) 0));
        }
    }

    public final void H0(ArrayList arrayList) {
        s9c s9cVar;
        if (arrayList.isEmpty()) {
            return;
        }
        bj2 bj2Var = new bj2((h64) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            h64 h64Var = this.q1.f;
            this.O1 = h64Var;
            if (h64Var != null) {
                h64Var.l();
            }
        }
        arrayList2.add(0, bj2Var);
        if (!this.N1) {
            this.E1 = bj2Var;
        }
        h64 h64Var2 = this.O1;
        if (h64Var2 != null) {
            s9cVar = h64Var2.c;
        } else {
            s9cVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            h64 h64Var3 = (h64) arrayList.get(i);
            bj2 bj2Var2 = new bj2(h64Var3);
            h64Var3.n(this.a);
            bj2Var2.c = this.F1 ? 1 : 0;
            if (s9c.a(h64Var3.c, s9cVar)) {
                arrayList2.add(1, bj2Var2);
                z = true;
            } else {
                arrayList2.add(bj2Var2);
            }
            i++;
            z = z;
        }
        h64 h64Var4 = this.O1;
        if (h64Var4 != null && !z) {
            bj2 bj2Var3 = new bj2(h64Var4);
            h64Var4.n(this.a);
            bj2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, bj2Var3);
        }
        aj2 aj2Var = this.p1;
        aj2Var.d = arrayList2;
        aj2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            J0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        Q0(true);
    }

    public final void I0() {
        TLRPC.WallPaper wallPaper;
        if (!this.L && !this.G1) {
            this.H1 = false;
            this.t1.getClass();
            if (F0()) {
                wallPaper = null;
            } else {
                wallPaper = this.o1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            h64 h64Var = this.E1.a;
            boolean z = h64Var.a;
            boolean z2 = this.F1;
            wx1 wx1Var = this.q1;
            if (z) {
                wx1Var.s(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                wx1Var.s(h64Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void J0(boolean z) {
        aj2 aj2Var = this.p1;
        ArrayList arrayList = aj2Var.d;
        h64 h64Var = this.O1;
        di6 di6Var = this.v1;
        uo9 uo9Var = this.u1;
        if (h64Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (s9c.a(((bj2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (bj2) arrayList.get(i);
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
                aj2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, aj2Var.d.size() - 1);
                if (z) {
                    uo9Var.E0(min);
                } else {
                    di6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (bj2) arrayList.get(0);
            aj2Var.E(0);
            if (z) {
                uo9Var.E0(0);
            } else {
                di6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        int i;
        if (this.F1 != z) {
            this.F1 = z;
            cn.q3(this.c, !z);
            hl1 hl1Var = this.y1;
            vj9 vj9Var = this.x1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = vj9Var.e[0];
                }
                vj9Var.L(i2);
                if (hl1Var != null) {
                    hl1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = vj9Var.e[0] - 1;
            } else {
                i = 0;
            }
            vj9Var.J(i, false, true);
            vj9Var.L(i);
            if (hl1Var != null) {
                hl1Var.invalidate();
            }
        }
    }

    public final void L0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj2.L0(boolean):void");
    }

    public final void M0(hbc hbcVar) {
        ?? obj = new Object();
        obj.a = true;
        yx1 yx1Var = this.t1;
        hbcVar.a.a = yx1Var.getResourceProvider();
        hbcVar.u1 = new vi2(this);
        obj.c = new wd((byte) 24);
        obj.d = new ki2(this, (byte) 5);
        obj.b = new ki2(this, (byte) 6);
        obj.e = true;
        this.P1 = hbcVar;
        yx1Var.showAsSheet(hbcVar, obj);
    }

    @Override
    public final ArrayList O() {
        oi2 oi2Var = new oi2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.A7) {
            e eVar = this.P1;
            if (eVar instanceof hbc) {
                arrayList.addAll(((hbc) eVar).c1());
                return arrayList;
            }
        }
        a52 a52Var = this.Q1;
        if (a52Var != null) {
            arrayList.addAll(a52Var.h());
        }
        int i = 0;
        arrayList.add(new p9c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, oi2Var, l8c.b5));
        int i2 = l8c.xi;
        View view = this.A1;
        arrayList.add(new p9c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p9c) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(k8c k8cVar) {
        if (k8cVar != null && k8cVar != l8c.I) {
            this.a2 = true;
            try {
                j38.e().k(j38.C4, k8cVar, Boolean.FALSE, null, -1);
            } finally {
                this.a2 = false;
            }
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            n9c.X(textView, l8c.j5, this.K0);
            int M = cn.M(24.0f);
            int i = l8c.xi;
            int p = or2.p(l8c.u0(i, this.K0), 76);
            l4a h0 = l8c.h0(M, M, M, M, 0, p, p);
            j9c g = n9c.g(i, 76);
            h8c h8cVar = this.K0;
            textView.setBackground(h0);
            n9c.j(textView, h0, null, g, h8cVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = l8c.j7;
            n9c.X(textView2, i2, this.K0);
            int M2 = cn.M(24.0f);
            int p2 = or2.p(l8c.u0(i2, this.K0), 76);
            l4a h02 = l8c.h0(M2, M2, M2, M2, 0, p2, p2);
            j9c g2 = n9c.g(i2, 76);
            h8c h8cVar2 = this.K0;
            textView2.setBackground(h02);
            n9c.j(textView2, h02, null, g2, h8cVar2);
        }
        int i3 = l8c.d5;
        l4a d0 = l8c.d0(or2.p(l8c.u0(i3, this.K0), 30), 1, -1);
        j9c g3 = n9c.g(i3, 30);
        h8c h8cVar3 = this.K0;
        ImageView imageView = this.k1;
        n9c.R(imageView, d0, null, g3, h8cVar3);
        int u0 = l8c.u0(i3, this.K0);
        ag0 ag0Var = this.l1;
        ag0Var.a(u0);
        ag0Var.b(l8c.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = l8c.xi;
        n9c.R(this.y1, l8c.d0(or2.p(l8c.u0(i4, this.K0), 30), 1, -1), null, n9c.g(i4, 30), this.K0);
        int i5 = l8c.g5;
        h8c h8cVar4 = this.K0;
        TextView textView3 = this.D1;
        n9c.X(textView3, i5, h8cVar4);
        int M3 = cn.M(24.0f);
        int p3 = or2.p(l8c.u0(i4, this.K0), 76);
        n9c.R(textView3, l8c.h0(M3, M3, M3, M3, 0, p3, p3), null, n9c.g(i4, 76), this.K0);
    }

    public final void Q0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj2.Q0(boolean):void");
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
    public final void a0(float f) {
        xs5 xs5Var = this.M1;
        if (xs5Var != null) {
            xs5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            j38.f(this.a).d(new ki2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        nbc nbcVar;
        k8c z0;
        f6b f6bVar;
        boolean z;
        j38.e().n(this, j38.r4);
        super.dismiss();
        yx1 yx1Var = this.t1;
        yx1Var.getClass();
        boolean z2 = this.G1;
        boolean z3 = this.s1;
        if (!z2 && this.F1 != z3) {
            nbcVar = B0();
        } else {
            nbcVar = null;
        }
        if (!this.G1) {
            wx1 wx1Var = this.q1;
            TLRPC.WallPaper wallPaper = wx1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (nbcVar == null) {
                z = true;
            } else {
                z = false;
            }
            wx1Var.s(this.r1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.F1 != z3) {
            if (l8c.I.o() == z3) {
                z0 = l8c.I;
            } else {
                z0 = z0(z3);
            }
            if (this.b2) {
                O0(z0);
            } else {
                l8c.q(z0, false, z3);
            }
            if ((yx1Var.getFragmentView() instanceof i6b) && (f6bVar = ((i6b) yx1Var.getFragmentView()).P) != null) {
                f6bVar.invalidate();
            }
        }
        this.b2 = false;
        N0(nbcVar);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        D0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.H0 == -1 && this.I0 != (u0 = l8c.u0(l8c.c5, this.K0))) {
                this.I0 = u0;
                boolean z = false;
                cn.s3(this, u0, false, null);
                if (cn.B(u0) > 0.721d) {
                    z = true;
                }
                cn.m3(this, z);
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        oj2 e = oj2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        j38.e().b(this, j38.r4);
        this.G1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            H0(e.d(7));
        } else {
            G0();
        }
        if (this.t1.j() != null && yxa.a1 > 0 && !this.t1.j().self) {
            yxa.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", yxa.a1).apply();
            xs5 xs5Var = new xs5(9, this.t1.getResourceProvider(), getContext(), false);
            this.M1 = xs5Var;
            xs5Var.setVisibility(4);
            this.M1.setShowingDuration(5000L);
            this.M1.setBottomOffset(-cn.M(8.0f));
            boolean z = this.F1;
            xs5 xs5Var2 = this.M1;
            if (z) {
                xs5Var2.setText(cn.W2(xo6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
            } else {
                xs5Var2.setText(cn.W2(xo6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
            }
            cn.h3(new ki2(this, (byte) 7), 1500L);
            this.c.addView(this.M1, mgf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.c5));
    }
}
