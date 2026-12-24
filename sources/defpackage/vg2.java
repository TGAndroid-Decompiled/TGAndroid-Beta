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
public final class vg2 extends ry0 implements tw7 {
    public static final int b2 = 0;
    public final TextView A1;
    public ug2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public q3c G1;
    public float H1;
    public ValueAnimator I1;
    public jn5 J1;
    public boolean K1;
    public e24 L1;
    public e M1;
    public u22 N1;
    public k9a O1;
    public jo P1;
    public boolean Q1;
    public gp2 R1;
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
    public final xv1 n1;
    public final e24 o1;
    public final boolean p1;
    public final zv1 q1;
    public final bi9 r1;
    public final cc6 s1;
    public final po4 t1;
    public final cd9 u1;
    public final lj1 v1;
    public final qg2 w1;
    public final View x1;
    public final jo y1;
    public final jo z1;

    public vg2(zv1 zv1Var, xv1 xv1Var) {
        super(1, (k0c) xv1Var, (Context) zv1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = zv1Var;
        this.n1 = xv1Var;
        this.o1 = xv1Var.f;
        this.l1 = xv1Var.g;
        this.p1 = p0c.I.o();
        tg2 tg2Var = new tg2(this.a, zv1Var.a(), xv1Var, 0);
        this.m1 = tg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = p0c.c5;
            this.F0 = p0c.u0(i, this.H0);
            bm.s3(this, p0c.u0(i, this.H0), false, null);
            if (bm.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            bm.m3(this, z);
        } else {
            H(p0c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(wi6.M0(2131745235, null));
        xu2.s(textView, p0c.d5, this.H0, 1, 20.0f);
        textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = bm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        pe0 pe0Var = new pe0(false);
        this.i1 = pe0Var;
        imageView.setImageDrawable(pe0Var);
        imageView.setOnClickListener(new gg2(this, (byte) 1));
        frameLayout.addView(imageView, o6f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, o6f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = p0c.xi;
        int u0 = p0c.u0(i2, this.H0);
        int M2 = bm.M(28.0f);
        cd9 cd9Var = new cd9(2131624239, M2, M2, false, null);
        this.u1 = cd9Var;
        this.C1 = !p0c.I.o();
        K0(p0c.I.o(), false);
        cd9Var.F(true);
        cd9Var.h = true;
        this.Z1 = u0;
        cd9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        lj1 lj1Var = new lj1((byte) 1, getContext(), this);
        this.v1 = lj1Var;
        lj1Var.setAnimation(cd9Var);
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        lj1Var.setOnClickListener(new gg2(this, (byte) 2));
        frameLayout.addView(lj1Var, o6f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new dc6(getContext());
        bi9 bi9Var = new bi9(getContext(), null);
        this.r1 = bi9Var;
        bi9Var.setAdapter(tg2Var);
        bi9Var.setDrawSelection(false);
        bi9Var.setClipChildren(false);
        bi9Var.setClipToPadding(false);
        bi9Var.setHasFixedSize(true);
        bi9Var.setItemAnimator(null);
        bi9Var.setNestedScrollingEnabled(false);
        getContext();
        cc6 cc6Var = new cc6(0, false);
        this.s1 = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        bi9Var.setOnItemClickListener(new u(this, (byte) 12));
        bi9Var.setOnScrollListener(new y(this, (byte) 27));
        po4 po4Var = new po4(getContext(), this.H0);
        this.t1 = po4Var;
        po4Var.setViewType(14);
        po4Var.setVisibility(0);
        frameLayout.addView(po4Var, o6f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(bi9Var, o6f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = bm.M(6.0f);
        int u02 = p0c.u0(i2, this.H0);
        int i3 = p0c.zi;
        int u03 = p0c.u0(i3, this.H0);
        Drawable h0 = p0c.h0(M3, M3, M3, M3, u02, u03, u03);
        n1c M4 = r1c.M(i2);
        n1c M5 = r1c.M(i3);
        k0c k0cVar = this.H0;
        view.setBackground(h0);
        r1c.j(view, h0, M4, M5, k0cVar);
        view.setOnClickListener(new gg2(this, (byte) 3));
        frameLayout.addView(view, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(wi6.M0(2131752094, null));
        } else {
            textView2.setText(wi6.M0(2131752096, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar = new jo(getContext(), true, true, true);
        this.y1 = joVar;
        joVar.getDrawable().q(true);
        joVar.n = false;
        joVar.setGravity(17);
        int i4 = p0c.Bi;
        r1c.U(joVar, i4, this.H0);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        frameLayout.addView(joVar, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar2 = new jo(getContext(), true, true, true);
        this.z1 = joVar2;
        joVar2.getDrawable().q(true);
        joVar2.n = false;
        joVar2.setGravity(17);
        r1c.U(joVar2, i4, this.H0);
        joVar2.setTextSize(bm.M(12.0f));
        joVar2.setAlpha(0.0f);
        joVar2.setTranslationY(bm.M(11.0f));
        frameLayout.addView(joVar2, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(wi6.M0(2131745674, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new cd1(this, zv1Var, (byte) 20));
            frameLayout.addView(textView3, o6f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (zv1Var.i() != null) {
                str = moc.k(zv1Var.i(), true);
            } else {
                TLRPC.Chat chat = zv1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(wi6.a0("ChatThemeApplyHint", null, 2131752162, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, o6f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(q3c q3cVar) {
        if (q3cVar == null) {
            return;
        }
        float width = q3cVar.getWidth() / 2.0f;
        float max = Math.max(width, q3cVar.getWidth() - width);
        float max2 = Math.max(0.0f, q3cVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(q3cVar, q3c.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(fw3.e);
        ofFloat.addListener(new l91(q3cVar, (byte) 27));
        ofFloat.start();
    }

    public static o0c z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (p0c.P0(string) != null && !p0c.P0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (p0c.P0(string2) != null && p0c.P0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return p0c.P0(str2);
        }
        return p0c.P0(str);
    }

    public final void A0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.A0(boolean):void");
    }

    public final defpackage.q3c B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.B0():q3c");
    }

    public final void C0() {
        if (F0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = wi6.M0(2131752152, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131752153, null);
            alertDialog$Builder.j(wi6.M0(2131752155, null), new vd(this) {
                public final vg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i) {
                    byte b = r2;
                    vg2 vg2Var = this.b;
                    switch (b) {
                        case 0:
                            vg2Var.A0(false);
                            return;
                        default:
                            vg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(wi6.M0(2131752154, null), new vd(this) {
                public final vg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i) {
                    byte b = r2;
                    vg2 vg2Var = this.b;
                    switch (b) {
                        case 0:
                            vg2Var.A0(false);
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

    public final void D0() {
        try {
            int u0 = p0c.u0(p0c.xi, this.H0);
            cd9 cd9Var = this.u1;
            if (cd9Var != null && u0 != this.Z1) {
                this.Z1 = u0;
                cd9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            pe0 pe0Var = this.i1;
            if (pe0Var != null) {
                int i = p0c.d5;
                pe0Var.a(p0c.u0(i, this.H0));
                pe0Var.b(p0c.u0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = p0c.u0(p0c.b5, this.H0);
            if (u02 != this.a2) {
                this.a2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void E0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            p0c.b = false;
            if (F0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            e24 e24Var = this.B1.a;
            boolean z = e24Var.a;
            boolean z2 = this.C1;
            xv1 xv1Var = this.n1;
            if (z) {
                xv1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                xv1Var.q(e24Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            u22 u22Var = this.N1;
            if (u22Var != null) {
                t32 t32Var = u22Var.x1;
                if (t32Var != null) {
                    boolean z3 = this.C1;
                    qz0 qz0Var = t32Var.M;
                    ((ArrayList) qz0Var.e).clear();
                    WallpapersListActivity.B0((ArrayList) qz0Var.e, z3);
                    qz0Var.f();
                }
                this.N1.N();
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

    public final boolean F0() {
        w1c w1cVar;
        if (this.B1 == null) {
            return false;
        }
        e24 e24Var = this.L1;
        w1c w1cVar2 = null;
        if (e24Var != null) {
            w1cVar = e24Var.c;
        } else {
            w1cVar = null;
        }
        if (w1cVar == null) {
            w1cVar = w1c.d("❌");
        }
        e24 e24Var2 = this.B1.a;
        if (e24Var2 != null) {
            w1cVar2 = e24Var2.c;
        }
        if (w1cVar2 == null) {
            w1cVar2 = w1c.d("❌");
        }
        return !w1c.a(w1cVar, w1cVar2);
    }

    public final void G0() {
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
            TLMethod_account_getUniqueGiftChatThemes tLMethod_account_getUniqueGiftChatThemes = new TLMethod_account_getUniqueGiftChatThemes();
            gh2 gh2Var2 = e.f;
            tLMethod_account_getUniqueGiftChatThemes.offset = (String) gh2Var2.e;
            tLMethod_account_getUniqueGiftChatThemes.hash = gh2Var2.a;
            tLMethod_account_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            wr3 wr3Var = hh2.s;
            Objects.requireNonNull(wr3Var);
            connectionsManager.sendRequestTyped(tLMethod_account_getUniqueGiftChatThemes, new wg2(wr3Var, (byte) 0), new xg2(e, sg2Var, (byte) 0));
        }
    }

    public final void H0(ArrayList arrayList) {
        w1c w1cVar;
        if (arrayList.isEmpty()) {
            return;
        }
        ug2 ug2Var = new ug2((e24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            e24 e24Var = this.n1.f;
            this.L1 = e24Var;
            if (e24Var != null) {
                e24Var.k();
            }
        }
        arrayList2.add(0, ug2Var);
        if (!this.K1) {
            this.B1 = ug2Var;
        }
        e24 e24Var2 = this.L1;
        if (e24Var2 != null) {
            w1cVar = e24Var2.c;
        } else {
            w1cVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            e24 e24Var3 = (e24) arrayList.get(i);
            ug2 ug2Var2 = new ug2(e24Var3);
            e24Var3.m(this.a);
            ug2Var2.c = this.C1 ? 1 : 0;
            if (w1c.a(e24Var3.c, w1cVar)) {
                arrayList2.add(1, ug2Var2);
                z = true;
            } else {
                arrayList2.add(ug2Var2);
            }
            i++;
            z = z;
        }
        e24 e24Var4 = this.L1;
        if (e24Var4 != null && !z) {
            ug2 ug2Var3 = new ug2(e24Var4);
            e24Var4.m(this.a);
            ug2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, ug2Var3);
        }
        tg2 tg2Var = this.m1;
        tg2Var.d = arrayList2;
        tg2Var.f();
        this.v1.setVisibility(0);
        if (!this.K1) {
            J0(false);
            this.r1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.K1 = true;
        Q0(true);
    }

    public final void I0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            this.E1 = false;
            this.q1.getClass();
            if (F0()) {
                wallPaper = null;
            } else {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            e24 e24Var = this.B1.a;
            boolean z = e24Var.a;
            boolean z2 = this.C1;
            xv1 xv1Var = this.n1;
            if (z) {
                xv1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                xv1Var.q(e24Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void J0(boolean z) {
        tg2 tg2Var = this.m1;
        ArrayList arrayList = tg2Var.d;
        e24 e24Var = this.L1;
        cc6 cc6Var = this.s1;
        bi9 bi9Var = this.r1;
        if (e24Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (w1c.a(((ug2) arrayList.get(i)).a.c, this.L1.c)) {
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
                    bi9Var.E0(min);
                } else {
                    cc6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (ug2) arrayList.get(0);
            tg2Var.E(0);
            if (z) {
                bi9Var.E0(0);
            } else {
                cc6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            lj1 lj1Var = this.v1;
            cd9 cd9Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = cd9Var.e[0];
                }
                cd9Var.L(i2);
                if (lj1Var != null) {
                    lj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = cd9Var.e[0] - 1;
            } else {
                i = 0;
            }
            cd9Var.J(i, false, true);
            cd9Var.L(i);
            if (lj1Var != null) {
                lj1Var.invalidate();
            }
        }
    }

    public final void L0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.L0(boolean):void");
    }

    public final void M0(k3c k3cVar) {
        ?? obj = new Object();
        obj.a = true;
        zv1 zv1Var = this.q1;
        k3cVar.a.a = zv1Var.getResourceProvider();
        k3cVar.r1 = new pg2(this);
        obj.c = new vc((byte) 24);
        obj.d = new eg2(this, (byte) 5);
        obj.b = new eg2(this, (byte) 6);
        obj.e = true;
        this.M1 = k3cVar;
        zv1Var.showAsSheet(k3cVar, obj);
    }

    public final void O0(o0c o0cVar) {
        if (o0cVar != null && o0cVar != p0c.I) {
            this.X1 = true;
            try {
                xw7.e().k(xw7.B4, o0cVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    @Override
    public final ArrayList P() {
        ig2 ig2Var = new ig2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.x7) {
            e eVar = this.M1;
            if (eVar instanceof k3c) {
                arrayList.addAll(((k3c) eVar).V0());
                return arrayList;
            }
        }
        u22 u22Var = this.N1;
        if (u22Var != null) {
            arrayList.addAll(u22Var.h());
        }
        int i = 0;
        arrayList.add(new t1c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ig2Var, p0c.b5));
        int i2 = p0c.xi;
        View view = this.x1;
        arrayList.add(new t1c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t1c) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0() {
        TextView textView = this.k1;
        if (textView != null) {
            r1c.X(textView, p0c.j5, this.H0);
            int M = bm.M(6.0f);
            int i = p0c.xi;
            int p = fp2.p(p0c.u0(i, this.H0), 76);
            tx9 h0 = p0c.h0(M, M, M, M, 0, p, p);
            n1c g = r1c.g(i, 76);
            k0c k0cVar = this.H0;
            textView.setBackground(h0);
            r1c.j(textView, h0, null, g, k0cVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = p0c.j7;
            r1c.X(textView2, i2, this.H0);
            int M2 = bm.M(6.0f);
            int p2 = fp2.p(p0c.u0(i2, this.H0), 76);
            tx9 h02 = p0c.h0(M2, M2, M2, M2, 0, p2, p2);
            n1c g2 = r1c.g(i2, 76);
            k0c k0cVar2 = this.H0;
            textView2.setBackground(h02);
            r1c.j(textView2, h02, null, g2, k0cVar2);
        }
        int i3 = p0c.d5;
        tx9 d0 = p0c.d0(fp2.p(p0c.u0(i3, this.H0), 30), 1, -1);
        n1c g3 = r1c.g(i3, 30);
        k0c k0cVar3 = this.H0;
        ImageView imageView = this.h1;
        r1c.R(imageView, d0, null, g3, k0cVar3);
        int u0 = p0c.u0(i3, this.H0);
        pe0 pe0Var = this.i1;
        pe0Var.a(u0);
        pe0Var.b(p0c.u0(i3, this.H0));
        imageView.invalidate();
        int i4 = p0c.xi;
        r1c.R(this.v1, p0c.d0(fp2.p(p0c.u0(i4, this.H0), 30), 1, -1), null, r1c.g(i4, 30), this.H0);
        int i5 = p0c.g5;
        k0c k0cVar4 = this.H0;
        TextView textView3 = this.A1;
        r1c.X(textView3, i5, k0cVar4);
        int M3 = bm.M(6.0f);
        int p3 = fp2.p(p0c.u0(i4, this.H0), 76);
        r1c.R(textView3, p0c.h0(M3, M3, M3, M3, 0, p3, p3), null, r1c.g(i4, 76), this.H0);
    }

    public final void Q0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg2.Q0(boolean):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent != null && F0()) {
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
        jn5 jn5Var = this.J1;
        if (jn5Var != null) {
            jn5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            xw7.f(this.a).d(new eg2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        q3c q3cVar;
        o0c z0;
        boolean z;
        xw7.e().n(this, xw7.q4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            q3cVar = B0();
        } else {
            q3cVar = null;
        }
        if (!this.D1) {
            xv1 xv1Var = this.n1;
            TLRPC.WallPaper wallPaper = xv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (q3cVar == null) {
                z = true;
            } else {
                z = false;
            }
            xv1Var.q(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (p0c.I.o() == z3) {
                z0 = p0c.I;
            } else {
                z0 = z0(z3);
            }
            if (this.Y1) {
                O0(z0);
            } else {
                p0c.q(z0, false, z3);
            }
        }
        this.Y1 = false;
        N0(q3cVar);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        D0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (u0 = p0c.u0(p0c.c5, this.H0))) {
                this.F0 = u0;
                boolean z = false;
                bm.s3(this, u0, false, null);
                if (bm.B(u0) > 0.721d) {
                    z = true;
                }
                bm.m3(this, z);
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
        hh2 e = hh2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        xw7.e().b(this, xw7.q4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            H0(e.d(7));
        } else {
            G0();
        }
        if (this.q1.i() != null && hqa.b1 > 0 && !this.q1.i().self) {
            hqa.b1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", hqa.b1).apply();
            jn5 jn5Var = new jn5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = jn5Var;
            jn5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-bm.M(8.0f));
            boolean z = this.C1;
            jn5 jn5Var2 = this.J1;
            if (z) {
                jn5Var2.setText(bm.W2(wi6.a0("ChatThemeDaySwitchTooltip", null, 2131752159, new Object[0])));
            } else {
                jn5Var2.setText(bm.W2(wi6.a0("ChatThemeNightSwitchTooltip", null, 2131752156, new Object[0])));
            }
            bm.h3(new eg2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, o6f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.c5));
    }
}
