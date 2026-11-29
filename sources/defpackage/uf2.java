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
public final class uf2 extends my0 implements kp7 {
    public static final int f2 = 0;
    public final pf2 A1;
    public final View B1;
    public final jo C1;
    public final jo D1;
    public final TextView E1;
    public tf2 F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public wtb K1;
    public float L1;
    public ValueAnimator M1;
    public fi5 N1;
    public boolean O1;
    public j04 P1;
    public e Q1;
    public o22 R1;
    public su S1;
    public jo T1;
    public boolean U1;
    public do2 V1;
    public boolean W1;
    public boolean X1;
    public TL_stories.TL_premium_boostsStatus Y1;
    public float Z1;
    public ValueAnimator a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public int e2;
    public final ImageView l1;
    public final ge0 m1;
    public final TextView n1;
    public final TextView o1;
    public TLRPC.WallPaper p1;
    public final sf2 q1;
    public final xv1 r1;
    public final j04 s1;
    public final boolean t1;
    public final zv1 u1;
    public final u99 v1;
    public final v66 w1;
    public final xl4 x1;
    public final q49 y1;
    public final dj1 z1;

    public uf2(zv1 zv1Var, xv1 xv1Var) {
        super(1, (wqb) xv1Var, (Context) zv1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.J1 = -1;
        this.W1 = false;
        this.X1 = false;
        this.Z1 = 0.0f;
        this.u1 = zv1Var;
        this.r1 = xv1Var;
        this.s1 = xv1Var.f;
        this.p1 = xv1Var.g;
        this.t1 = brb.I.o();
        sf2 sf2Var = new sf2(this.a, zv1Var.a(), xv1Var, 0);
        this.q1 = sf2Var;
        this.p0 = false;
        this.c0 = false;
        this.w0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int i = brb.i5;
            this.H0 = brb.v0(i, this.J0);
            hm.o3(this, brb.v0(i, this.J0), false, null);
            if (hm.B(this.H0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            hm.i3(this, z);
        } else {
            L(brb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.O = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(nd6.M0(2131745347, null));
        te4.w(textView, brb.j5, this.J0, 1, 20.0f);
        textView.setPadding(hm.L(12.0f), hm.L(6.0f), hm.L(12.0f), hm.L(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.l1 = imageView;
        int L = hm.L(10.0f);
        imageView.setPadding(L, L, L, L);
        ge0 ge0Var = new ge0(false);
        this.m1 = ge0Var;
        imageView.setImageDrawable(ge0Var);
        imageView.setOnClickListener(new ff2(this, (byte) 1));
        frameLayout.addView(imageView, dve.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, dve.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = brb.Fi;
        int v0 = brb.v0(i2, this.J0);
        int L2 = hm.L(28.0f);
        q49 q49Var = new q49(2131624235, L2, L2, false, null);
        this.y1 = q49Var;
        this.G1 = !brb.I.o();
        P0(brb.I.o(), false);
        q49Var.E(true);
        q49Var.h = true;
        this.d2 = v0;
        q49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        dj1 dj1Var = new dj1((byte) 1, getContext(), this);
        this.z1 = dj1Var;
        dj1Var.setAnimation(q49Var);
        dj1Var.setScaleType(ImageView.ScaleType.CENTER);
        dj1Var.setOnClickListener(new ff2(this, (byte) 2));
        frameLayout.addView(dj1Var, dve.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.A1 = new w66(getContext());
        u99 u99Var = new u99(getContext(), null);
        this.v1 = u99Var;
        u99Var.setAdapter(sf2Var);
        u99Var.setDrawSelection(false);
        u99Var.setClipChildren(false);
        u99Var.setClipToPadding(false);
        u99Var.setHasFixedSize(true);
        u99Var.setItemAnimator(null);
        u99Var.setNestedScrollingEnabled(false);
        getContext();
        v66 v66Var = new v66(0, false);
        this.w1 = v66Var;
        u99Var.setLayoutManager(v66Var);
        u99Var.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        u99Var.setOnItemClickListener(new u(this, (byte) 13));
        u99Var.setOnScrollListener(new y(this, (byte) 27));
        xl4 xl4Var = new xl4(getContext(), this.J0);
        this.x1 = xl4Var;
        xl4Var.setViewType(14);
        xl4Var.setVisibility(0);
        frameLayout.addView(xl4Var, dve.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(u99Var, dve.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.B1 = view;
        int L3 = hm.L(6.0f);
        int v02 = brb.v0(i2, this.J0);
        int i3 = brb.Hi;
        int v03 = brb.v0(i3, this.J0);
        Drawable i0 = brb.i0(L3, L3, L3, L3, v02, v03, v03);
        wrb M = asb.M(i2);
        wrb M2 = asb.M(i3);
        wqb wqbVar = this.J0;
        view.setBackground(i0);
        asb.j(view, i0, M, M2, wqbVar);
        view.setOnClickListener(new ff2(this, (byte) 3));
        frameLayout.addView(view, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.E1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.p1 == null) {
            textView2.setText(nd6.M0(2131752071, null));
        } else {
            textView2.setText(nd6.M0(2131752073, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar = new jo(getContext(), true, true, true);
        this.C1 = joVar;
        joVar.getDrawable().q(true);
        joVar.n = false;
        joVar.setGravity(17);
        int i4 = brb.Ji;
        asb.U(joVar, i4, this.J0);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTypeface(hm.o());
        frameLayout.addView(joVar, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar2 = new jo(getContext(), true, true, true);
        this.D1 = joVar2;
        joVar2.getDrawable().q(true);
        joVar2.n = false;
        joVar2.setGravity(17);
        asb.U(joVar2, i4, this.J0);
        joVar2.setTextSize(hm.L(12.0f));
        joVar2.setAlpha(0.0f);
        joVar2.setTranslationY(hm.L(11.0f));
        frameLayout.addView(joVar2, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.p1 != null) {
            TextView textView3 = new TextView(getContext());
            this.n1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(nd6.M0(2131745780, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new tc1(this, zv1Var, (byte) 20));
            frameLayout.addView(textView3, dve.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.o1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (zv1Var.i() != null) {
                str = nec.k(zv1Var.i(), true);
            } else {
                TLRPC.Chat chat = zv1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(nd6.a0("ChatThemeApplyHint", null, 2131752139, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, dve.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        U0();
        V0(false);
    }

    public static arb E0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (brb.O0(string) != null && !brb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (brb.O0(string2) != null && brb.O0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return brb.O0(str2);
        }
        return brb.O0(str);
    }

    public static void S0(wtb wtbVar) {
        if (wtbVar == null) {
            return;
        }
        float width = wtbVar.getWidth() / 2.0f;
        float max = Math.max(width, wtbVar.getWidth() - width);
        float max2 = Math.max(0.0f, wtbVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wtbVar, wtb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(mu3.e);
        ofFloat.addListener(new c91(wtbVar, (byte) 27));
        ofFloat.start();
    }

    public final void F0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.F0(boolean):void");
    }

    public final defpackage.wtb G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.G0():wtb");
    }

    public final void H0() {
        if (K0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            String M0 = nd6.M0(2131752129, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131752130, null);
            alertDialog$Builder.j(nd6.M0(2131752132, null), new fe(this) {
                public final uf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i) {
                    byte b = r2;
                    uf2 uf2Var = this.b;
                    switch (b) {
                        case 0:
                            uf2Var.F0(false);
                            return;
                        default:
                            uf2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(nd6.M0(2131752131, null), new fe(this) {
                public final uf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i) {
                    byte b = r2;
                    uf2 uf2Var = this.b;
                    switch (b) {
                        case 0:
                            uf2Var.F0(false);
                            return;
                        default:
                            uf2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
            return;
        }
        dismiss();
    }

    public final void I0() {
        try {
            int v0 = brb.v0(brb.Fi, this.J0);
            q49 q49Var = this.y1;
            if (q49Var != null && v0 != this.d2) {
                this.d2 = v0;
                q49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            ge0 ge0Var = this.m1;
            if (ge0Var != null) {
                int i = brb.j5;
                ge0Var.a(brb.v0(i, this.J0));
                ge0Var.b(brb.v0(i, this.J0));
                ImageView imageView = this.l1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = brb.v0(brb.h5, this.J0);
            if (v02 != this.e2) {
                this.e2 = v02;
                t0(v02);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void J0() {
        TLRPC.WallPaper wallPaper;
        if (!this.J && !this.H1) {
            brb.b = false;
            if (K0()) {
                wallPaper = null;
            } else {
                wallPaper = this.r1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            j04 j04Var = this.F1.a;
            boolean z = j04Var.a;
            boolean z2 = this.G1;
            xv1 xv1Var = this.r1;
            if (z) {
                xv1Var.q(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                xv1Var.q(j04Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            o22 o22Var = this.R1;
            if (o22Var != null) {
                n32 n32Var = o22Var.l2;
                if (n32Var != null) {
                    boolean z3 = this.G1;
                    lz0 lz0Var = n32Var.w;
                    ((ArrayList) lz0Var.e).clear();
                    WallpapersListActivity.A0((ArrayList) lz0Var.e, z3);
                    lz0Var.f();
                }
                this.R1.I0();
            }
            sf2 sf2Var = this.q1;
            if (sf2Var != null && sf2Var.d != null) {
                for (int i = 0; i < sf2Var.d.size(); i++) {
                    ((tf2) sf2Var.d.get(i)).c = this.G1 ? 1 : 0;
                }
                sf2Var.f();
            }
        }
    }

    public final boolean K0() {
        fsb fsbVar;
        if (this.F1 == null) {
            return false;
        }
        j04 j04Var = this.P1;
        fsb fsbVar2 = null;
        if (j04Var != null) {
            fsbVar = j04Var.c;
        } else {
            fsbVar = null;
        }
        if (fsbVar == null) {
            fsbVar = fsb.d("❌");
        }
        j04 j04Var2 = this.F1.a;
        if (j04Var2 != null) {
            fsbVar2 = j04Var2.c;
        }
        if (fsbVar2 == null) {
            fsbVar2 = fsb.d("❌");
        }
        return !fsb.a(fsbVar, fsbVar2);
    }

    public final void L0() {
        ArrayList arrayList;
        if (!this.U1) {
            gg2 e = gg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.U1 = true;
            if (e.f.c) {
                e.o(new qf2(this, e), false);
                return;
            }
            rf2 rf2Var = new rf2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            fg2 fg2Var = e.f;
            if (currentTimeMillis - fg2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) fg2Var.d) != null && fg2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            fg2 fg2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) fg2Var2.e;
            tl_getUniqueGiftChatThemes.hash = fg2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            aq3 aq3Var = gg2.s;
            Objects.requireNonNull(aq3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new vf2(aq3Var, (byte) 0), new wf2(e, rf2Var, (byte) 0));
        }
    }

    public final void M0(ArrayList arrayList) {
        fsb fsbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        tf2 tf2Var = new tf2((j04) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.O1) {
            j04 j04Var = this.r1.f;
            this.P1 = j04Var;
            if (j04Var != null) {
                j04Var.k();
            }
        }
        arrayList2.add(0, tf2Var);
        if (!this.O1) {
            this.F1 = tf2Var;
        }
        j04 j04Var2 = this.P1;
        if (j04Var2 != null) {
            fsbVar = j04Var2.c;
        } else {
            fsbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            j04 j04Var3 = (j04) arrayList.get(i);
            tf2 tf2Var2 = new tf2(j04Var3);
            j04Var3.m(this.a);
            tf2Var2.c = this.G1 ? 1 : 0;
            if (fsb.a(j04Var3.c, fsbVar)) {
                arrayList2.add(1, tf2Var2);
                z = true;
            } else {
                arrayList2.add(tf2Var2);
            }
            i++;
            z = z;
        }
        j04 j04Var4 = this.P1;
        if (j04Var4 != null && !z) {
            tf2 tf2Var3 = new tf2(j04Var4);
            j04Var4.m(this.a);
            tf2Var3.c = this.G1 ? 1 : 0;
            arrayList2.add(1, tf2Var3);
        }
        sf2 sf2Var = this.q1;
        sf2Var.d = arrayList2;
        sf2Var.f();
        this.z1.setVisibility(0);
        if (!this.O1) {
            O0(false);
            this.v1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.O1 = true;
        V0(true);
    }

    public final void N0() {
        TLRPC.WallPaper wallPaper;
        if (!this.J && !this.H1) {
            this.I1 = false;
            this.u1.getClass();
            if (K0()) {
                wallPaper = null;
            } else {
                wallPaper = this.p1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            j04 j04Var = this.F1.a;
            boolean z = j04Var.a;
            boolean z2 = this.G1;
            xv1 xv1Var = this.r1;
            if (z) {
                xv1Var.q(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                xv1Var.q(j04Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void O0(boolean z) {
        sf2 sf2Var = this.q1;
        ArrayList arrayList = sf2Var.d;
        j04 j04Var = this.P1;
        v66 v66Var = this.w1;
        u99 u99Var = this.v1;
        if (j04Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (fsb.a(((tf2) arrayList.get(i)).a.c, this.P1.c)) {
                        this.F1 = (tf2) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                this.J1 = i;
                sf2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, sf2Var.d.size() - 1);
                if (z) {
                    u99Var.A0(min);
                } else {
                    v66Var.g1(min, 0);
                }
            }
        } else {
            this.F1 = (tf2) arrayList.get(0);
            sf2Var.E(0);
            if (z) {
                u99Var.A0(0);
            } else {
                v66Var.g1(0, 0);
            }
        }
        N0();
    }

    public final void P0(boolean z, boolean z2) {
        int i;
        if (this.G1 != z) {
            this.G1 = z;
            dj1 dj1Var = this.z1;
            q49 q49Var = this.y1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = q49Var.e[0];
                }
                q49Var.K(i2);
                if (dj1Var != null) {
                    dj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = q49Var.e[0] - 1;
            } else {
                i = 0;
            }
            q49Var.I(i, false, true);
            q49Var.K(i);
            if (dj1Var != null) {
                dj1Var.invalidate();
            }
        }
    }

    public final void Q0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.Q0(boolean):void");
    }

    public final void R0(stb stbVar) {
        ?? obj = new Object();
        obj.a = true;
        zv1 zv1Var = this.u1;
        stbVar.a.a = zv1Var.getResourceProvider();
        stbVar.r1 = new of2(this);
        obj.c = new kd((byte) 24);
        obj.d = new df2(this, (byte) 5);
        obj.b = new df2(this, (byte) 6);
        obj.e = true;
        this.Q1 = stbVar;
        zv1Var.showAsSheet(stbVar, obj);
    }

    @Override
    public final ArrayList S() {
        hf2 hf2Var = new hf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.u1.w7) {
            e eVar = this.Q1;
            if (eVar instanceof stb) {
                arrayList.addAll(((stb) eVar).U0());
                return arrayList;
            }
        }
        o22 o22Var = this.R1;
        if (o22Var != null) {
            arrayList.addAll(o22Var.S());
        }
        int i = 0;
        arrayList.add(new csb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, hf2Var, brb.h5));
        int i2 = brb.Fi;
        View view = this.B1;
        arrayList.add(new csb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((csb) obj).n = this.r1;
        }
        return arrayList;
    }

    public final void T0(arb arbVar) {
        if (arbVar != null && arbVar != brb.I) {
            this.b2 = true;
            try {
                op7.e().k(op7.w4, arbVar, Boolean.FALSE, null, -1);
            } finally {
                this.b2 = false;
            }
        }
    }

    public final void U0() {
        TextView textView = this.o1;
        if (textView != null) {
            asb.X(textView, brb.p5, this.J0);
            int L = hm.L(6.0f);
            int i = brb.Fi;
            int p = co2.p(brb.v0(i, this.J0), 76);
            hg0 i0 = brb.i0(L, L, L, L, 0, p, p);
            wrb g = asb.g(i, 76);
            wqb wqbVar = this.J0;
            textView.setBackground(i0);
            asb.j(textView, i0, null, g, wqbVar);
        }
        TextView textView2 = this.n1;
        if (textView2 != null) {
            int i2 = brb.p7;
            asb.X(textView2, i2, this.J0);
            int L2 = hm.L(6.0f);
            int p2 = co2.p(brb.v0(i2, this.J0), 76);
            hg0 i02 = brb.i0(L2, L2, L2, L2, 0, p2, p2);
            wrb g2 = asb.g(i2, 76);
            wqb wqbVar2 = this.J0;
            textView2.setBackground(i02);
            asb.j(textView2, i02, null, g2, wqbVar2);
        }
        int i3 = brb.j5;
        hg0 f0 = brb.f0(co2.p(brb.v0(i3, this.J0), 30), 1, -1);
        wrb g3 = asb.g(i3, 30);
        wqb wqbVar3 = this.J0;
        ImageView imageView = this.l1;
        asb.R(imageView, f0, null, g3, wqbVar3);
        int v0 = brb.v0(i3, this.J0);
        ge0 ge0Var = this.m1;
        ge0Var.a(v0);
        ge0Var.b(brb.v0(i3, this.J0));
        imageView.invalidate();
        int i4 = brb.Fi;
        asb.R(this.z1, brb.f0(co2.p(brb.v0(i4, this.J0), 30), 1, -1), null, asb.g(i4, 30), this.J0);
        int i5 = brb.m5;
        wqb wqbVar4 = this.J0;
        TextView textView3 = this.E1;
        asb.X(textView3, i5, wqbVar4);
        int L3 = hm.L(6.0f);
        int p3 = co2.p(brb.v0(i4, this.J0), 76);
        asb.R(textView3, brb.i0(L3, L3, L3, L3, 0, p3, p3), null, asb.g(i4, 76), this.J0);
    }

    public final void V0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.V0(boolean):void");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent) {
        if (motionEvent != null && K0()) {
            int x = (int) motionEvent.getX();
            if (((int) motionEvent.getY()) < this.b.getTop() || x < this.b.getLeft() || x > this.b.getRight()) {
                this.u1.getFragmentView().dispatchTouchEvent(motionEvent);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            op7.f(this.a).d(new df2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        wtb wtbVar;
        arb E0;
        boolean z;
        op7.e().n(this, op7.l4);
        super.dismiss();
        this.u1.getClass();
        boolean z2 = this.H1;
        boolean z3 = this.t1;
        if (!z2 && this.G1 != z3) {
            wtbVar = G0();
        } else {
            wtbVar = null;
        }
        if (!this.H1) {
            xv1 xv1Var = this.r1;
            TLRPC.WallPaper wallPaper = xv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.p1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (wtbVar == null) {
                z = true;
            } else {
                z = false;
            }
            xv1Var.q(this.s1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.G1 != z3) {
            if (brb.I.o() == z3) {
                E0 = brb.I;
            } else {
                E0 = E0(z3);
            }
            if (this.c2) {
                T0(E0);
            } else {
                brb.t(E0, false, z3);
            }
        }
        this.c2 = false;
        S0(wtbVar);
    }

    @Override
    public final void e0(float f) {
        fi5 fi5Var = this.N1;
        if (fi5Var != null) {
            fi5Var.a();
        }
    }

    @Override
    public final void onBackPressed() {
        H0();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        gg2 e = gg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        op7.e().b(this, op7.l4);
        this.H1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            M0(e.d(7));
        } else {
            L0();
        }
        if (this.u1.i() != null && rha.a1 > 0 && !this.u1.i().self) {
            rha.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", rha.a1).apply();
            fi5 fi5Var = new fi5(9, this.u1.getResourceProvider(), getContext(), false);
            this.N1 = fi5Var;
            fi5Var.setVisibility(4);
            this.N1.setShowingDuration(5000L);
            this.N1.setBottomOffset(-hm.L(8.0f));
            boolean z = this.G1;
            fi5 fi5Var2 = this.N1;
            if (z) {
                fi5Var2.setText(hm.S2(nd6.a0("ChatThemeDaySwitchTooltip", null, 2131752136, new Object[0])));
            } else {
                fi5Var2.setText(hm.S2(nd6.a0("ChatThemeNightSwitchTooltip", null, 2131752133, new Object[0])));
            }
            hm.d3(new df2(this, (byte) 7), 1500L);
            this.c.addView(this.N1, dve.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void q0() {
        int v0;
        super.q0();
        I0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.G0 == -1 && this.H0 != (v0 = brb.v0(brb.i5, this.J0))) {
                this.H0 = v0;
                boolean z = false;
                hm.o3(this, v0, false, null);
                if (hm.B(v0) > 0.721d) {
                    z = true;
                }
                hm.i3(this, z);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.i5));
    }
}
