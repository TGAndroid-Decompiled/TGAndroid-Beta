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
public final class jg2 extends qy0 implements ut7 {
    public static final int b2 = 0;
    public final TextView A1;
    public ig2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public nyb G1;
    public float H1;
    public ValueAnimator I1;
    public vk5 J1;
    public boolean K1;
    public m14 L1;
    public e M1;
    public b32 N1;
    public ku O1;
    public ao P1;
    public boolean Q1;
    public ro2 R1;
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
    public final je0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final hg2 m1;
    public final ew1 n1;
    public final m14 o1;
    public final boolean p1;
    public final gw1 q1;
    public final ce9 r1;
    public final l96 s1;
    public final wn4 t1;
    public final d99 u1;
    public final kj1 v1;
    public final eg2 w1;
    public final View x1;
    public final ao y1;
    public final ao z1;

    public jg2(gw1 gw1Var, ew1 ew1Var) {
        super(1, (nvb) ew1Var, (Context) gw1Var.getParentActivity(), true);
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
        this.p1 = svb.I.o();
        hg2 hg2Var = new hg2(this.a, gw1Var.a(), ew1Var, 0);
        this.m1 = hg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = svb.i5;
            this.F0 = svb.w0(i, this.H0);
            ul.q3(this, svb.w0(i, this.H0), false, null);
            if (ul.B(this.F0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            ul.k3(this, z);
        } else {
            H(svb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(fg6.M0(2131745324, null));
        xg4.w(textView, svb.j5, this.H0, 1, 20.0f);
        textView.setPadding(ul.M(12.0f), ul.M(6.0f), ul.M(12.0f), ul.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = ul.M(10.0f);
        imageView.setPadding(M, M, M, M);
        je0 je0Var = new je0(false);
        this.i1 = je0Var;
        imageView.setImageDrawable(je0Var);
        imageView.setOnClickListener(new uf2(this, (byte) 1));
        frameLayout.addView(imageView, n0f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = svb.Di;
        int w0 = svb.w0(i2, this.H0);
        int M2 = ul.M(28.0f);
        d99 d99Var = new d99(2131624238, M2, M2, false, null);
        this.u1 = d99Var;
        this.C1 = !svb.I.o();
        J0(svb.I.o(), false);
        d99Var.F(true);
        d99Var.h = true;
        this.Z1 = w0;
        d99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        kj1 kj1Var = new kj1((byte) 1, getContext(), this);
        this.v1 = kj1Var;
        kj1Var.setAnimation(d99Var);
        kj1Var.setScaleType(ImageView.ScaleType.CENTER);
        kj1Var.setOnClickListener(new uf2(this, (byte) 2));
        frameLayout.addView(kj1Var, n0f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new m96(getContext());
        ce9 ce9Var = new ce9(getContext(), null);
        this.r1 = ce9Var;
        ce9Var.setAdapter(hg2Var);
        ce9Var.setDrawSelection(false);
        ce9Var.setClipChildren(false);
        ce9Var.setClipToPadding(false);
        ce9Var.setHasFixedSize(true);
        ce9Var.setItemAnimator(null);
        ce9Var.setNestedScrollingEnabled(false);
        getContext();
        l96 l96Var = new l96(0, false);
        this.s1 = l96Var;
        ce9Var.setLayoutManager(l96Var);
        ce9Var.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        ce9Var.setOnItemClickListener(new u(this, (byte) 12));
        ce9Var.setOnScrollListener(new y(this, (byte) 27));
        wn4 wn4Var = new wn4(getContext(), this.H0);
        this.t1 = wn4Var;
        wn4Var.setViewType(14);
        wn4Var.setVisibility(0);
        frameLayout.addView(wn4Var, n0f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ce9Var, n0f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = ul.M(6.0f);
        int w02 = svb.w0(i2, this.H0);
        int i3 = svb.Fi;
        int w03 = svb.w0(i3, this.H0);
        Drawable i0 = svb.i0(M3, M3, M3, M3, w02, w03, w03);
        mwb M4 = qwb.M(i2);
        mwb M5 = qwb.M(i3);
        nvb nvbVar = this.H0;
        view.setBackground(i0);
        qwb.j(view, i0, M4, M5, nvbVar);
        view.setOnClickListener(new uf2(this, (byte) 3));
        frameLayout.addView(view, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(fg6.M0(2131752096, null));
        } else {
            textView2.setText(fg6.M0(2131752098, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ao aoVar = new ao(getContext(), true, true, true);
        this.y1 = aoVar;
        aoVar.getDrawable().q(true);
        aoVar.n = false;
        aoVar.setGravity(17);
        int i4 = svb.Hi;
        qwb.U(aoVar, i4, this.H0);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTypeface(ul.o());
        frameLayout.addView(aoVar, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ao aoVar2 = new ao(getContext(), true, true, true);
        this.z1 = aoVar2;
        aoVar2.getDrawable().q(true);
        aoVar2.n = false;
        aoVar2.setGravity(17);
        qwb.U(aoVar2, i4, this.H0);
        aoVar2.setTextSize(ul.M(12.0f));
        aoVar2.setAlpha(0.0f);
        aoVar2.setTranslationY(ul.M(11.0f));
        frameLayout.addView(aoVar2, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(fg6.M0(2131745757, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new xc1(this, gw1Var, (byte) 20));
            frameLayout.addView(textView3, n0f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (gw1Var.i() != null) {
                str = ijc.k(gw1Var.i(), true);
            } else {
                TLRPC.Chat chat = gw1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(fg6.a0("ChatThemeApplyHint", null, 2131752164, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, n0f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(nyb nybVar) {
        if (nybVar == null) {
            return;
        }
        float width = nybVar.getWidth() / 2.0f;
        float max = Math.max(width, nybVar.getWidth() - width);
        float max2 = Math.max(0.0f, nybVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nybVar, nyb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(lv3.e);
        ofFloat.addListener(new f91(nybVar, (byte) 27));
        ofFloat.start();
    }

    public static rvb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (svb.P0(string) != null && !svb.P0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (svb.P0(string2) != null && svb.P0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return svb.P0(str2);
        }
        return svb.P0(str);
    }

    public final defpackage.nyb A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.A0():nyb");
    }

    public final void B0() {
        if (E0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = fg6.M0(2131752154, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131752155, null);
            alertDialog$Builder.j(fg6.M0(2131752157, null), new td(this) {
                public final jg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(wd wdVar2, int i) {
                    byte b = r2;
                    jg2 jg2Var = this.b;
                    switch (b) {
                        case 0:
                            jg2Var.z0(false);
                            return;
                        default:
                            jg2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(fg6.M0(2131752156, null), new td(this) {
                public final jg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(wd wdVar2, int i) {
                    byte b = r2;
                    jg2 jg2Var = this.b;
                    switch (b) {
                        case 0:
                            jg2Var.z0(false);
                            return;
                        default:
                            jg2Var.dismiss();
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
            int w0 = svb.w0(svb.Di, this.H0);
            d99 d99Var = this.u1;
            if (d99Var != null && w0 != this.Z1) {
                this.Z1 = w0;
                d99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            je0 je0Var = this.i1;
            if (je0Var != null) {
                int i = svb.j5;
                je0Var.a(svb.w0(i, this.H0));
                je0Var.b(svb.w0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int w02 = svb.w0(svb.h5, this.H0);
            if (w02 != this.a2) {
                this.a2 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void D0() {
        TLRPC.WallPaper wallPaper;
        if (!this.I && !this.D1) {
            svb.b = false;
            if (E0()) {
                wallPaper = null;
            } else {
                wallPaper = this.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            m14 m14Var = this.B1.a;
            boolean z = m14Var.a;
            boolean z2 = this.C1;
            ew1 ew1Var = this.n1;
            if (z) {
                ew1Var.r(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                ew1Var.r(m14Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            b32 b32Var = this.N1;
            if (b32Var != null) {
                z32 z32Var = b32Var.x1;
                if (z32Var != null) {
                    boolean z3 = this.C1;
                    pz0 pz0Var = z32Var.M;
                    ((ArrayList) pz0Var.e).clear();
                    WallpapersListActivity.A0((ArrayList) pz0Var.e, z3);
                    pz0Var.f();
                }
                this.N1.O();
            }
            hg2 hg2Var = this.m1;
            if (hg2Var != null && hg2Var.d != null) {
                for (int i = 0; i < hg2Var.d.size(); i++) {
                    ((ig2) hg2Var.d.get(i)).c = this.C1 ? 1 : 0;
                }
                hg2Var.f();
            }
        }
    }

    public final boolean E0() {
        vwb vwbVar;
        if (this.B1 == null) {
            return false;
        }
        m14 m14Var = this.L1;
        vwb vwbVar2 = null;
        if (m14Var != null) {
            vwbVar = m14Var.c;
        } else {
            vwbVar = null;
        }
        if (vwbVar == null) {
            vwbVar = vwb.d("❌");
        }
        m14 m14Var2 = this.B1.a;
        if (m14Var2 != null) {
            vwbVar2 = m14Var2.c;
        }
        if (vwbVar2 == null) {
            vwbVar2 = vwb.d("❌");
        }
        return !vwb.a(vwbVar, vwbVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (!this.Q1) {
            vg2 e = vg2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.Q1 = true;
            if (e.f.c) {
                e.o(new fg2(this, e), false);
                return;
            }
            gg2 gg2Var = new gg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            ug2 ug2Var = e.f;
            if (currentTimeMillis - ug2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) ug2Var.d) != null && ug2Var.c && !z) {
                return;
            }
            TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
            ug2 ug2Var2 = e.f;
            tl_getUniqueGiftChatThemes.offset = (String) ug2Var2.e;
            tl_getUniqueGiftChatThemes.hash = ug2Var2.a;
            tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            ar3 ar3Var = vg2.s;
            Objects.requireNonNull(ar3Var);
            connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new kg2(ar3Var, (byte) 0), new lg2(e, gg2Var, (byte) 0));
        }
    }

    public final void G0(ArrayList arrayList) {
        vwb vwbVar;
        if (arrayList.isEmpty()) {
            return;
        }
        ig2 ig2Var = new ig2((m14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            m14 m14Var = this.n1.f;
            this.L1 = m14Var;
            if (m14Var != null) {
                m14Var.k();
            }
        }
        arrayList2.add(0, ig2Var);
        if (!this.K1) {
            this.B1 = ig2Var;
        }
        m14 m14Var2 = this.L1;
        if (m14Var2 != null) {
            vwbVar = m14Var2.c;
        } else {
            vwbVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            m14 m14Var3 = (m14) arrayList.get(i);
            ig2 ig2Var2 = new ig2(m14Var3);
            m14Var3.m(this.a);
            ig2Var2.c = this.C1 ? 1 : 0;
            if (vwb.a(m14Var3.c, vwbVar)) {
                arrayList2.add(1, ig2Var2);
                z = true;
            } else {
                arrayList2.add(ig2Var2);
            }
            i++;
            z = z;
        }
        m14 m14Var4 = this.L1;
        if (m14Var4 != null && !z) {
            ig2 ig2Var3 = new ig2(m14Var4);
            m14Var4.m(this.a);
            ig2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, ig2Var3);
        }
        hg2 hg2Var = this.m1;
        hg2Var.d = arrayList2;
        hg2Var.f();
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
            m14 m14Var = this.B1.a;
            boolean z = m14Var.a;
            boolean z2 = this.C1;
            ew1 ew1Var = this.n1;
            if (z) {
                ew1Var.r(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                ew1Var.r(m14Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void I0(boolean z) {
        hg2 hg2Var = this.m1;
        ArrayList arrayList = hg2Var.d;
        m14 m14Var = this.L1;
        l96 l96Var = this.s1;
        ce9 ce9Var = this.r1;
        if (m14Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (vwb.a(((ig2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (ig2) arrayList.get(i);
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
                hg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, hg2Var.d.size() - 1);
                if (z) {
                    ce9Var.C0(min);
                } else {
                    l96Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (ig2) arrayList.get(0);
            hg2Var.E(0);
            if (z) {
                ce9Var.C0(0);
            } else {
                l96Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        int i;
        if (this.C1 != z) {
            this.C1 = z;
            kj1 kj1Var = this.v1;
            d99 d99Var = this.u1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = d99Var.e[0];
                }
                d99Var.L(i2);
                if (kj1Var != null) {
                    kj1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = d99Var.e[0] - 1;
            } else {
                i = 0;
            }
            d99Var.J(i, false, true);
            d99Var.L(i);
            if (kj1Var != null) {
                kj1Var.invalidate();
            }
        }
    }

    public final void K0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.K0(boolean):void");
    }

    public final void L0(jyb jybVar) {
        ?? obj = new Object();
        obj.a = true;
        gw1 gw1Var = this.q1;
        jybVar.a.a = gw1Var.getResourceProvider();
        jybVar.r1 = new dg2(this);
        obj.c = new uc((byte) 24);
        obj.d = new sf2(this, (byte) 5);
        obj.b = new sf2(this, (byte) 6);
        obj.e = true;
        this.M1 = jybVar;
        gw1Var.showAsSheet(jybVar, obj);
    }

    public final void N0(rvb rvbVar) {
        if (rvbVar != null && rvbVar != svb.I) {
            this.X1 = true;
            try {
                yt7.e().k(yt7.y4, rvbVar, Boolean.FALSE, null, -1);
            } finally {
                this.X1 = false;
            }
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            qwb.X(textView, svb.p5, this.H0);
            int M = ul.M(6.0f);
            int i = svb.Di;
            int o = qo2.o(svb.w0(i, this.H0), 76);
            kg0 i0 = svb.i0(M, M, M, M, 0, o, o);
            mwb g = qwb.g(i, 76);
            nvb nvbVar = this.H0;
            textView.setBackground(i0);
            qwb.j(textView, i0, null, g, nvbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = svb.p7;
            qwb.X(textView2, i2, this.H0);
            int M2 = ul.M(6.0f);
            int o2 = qo2.o(svb.w0(i2, this.H0), 76);
            kg0 i02 = svb.i0(M2, M2, M2, M2, 0, o2, o2);
            mwb g2 = qwb.g(i2, 76);
            nvb nvbVar2 = this.H0;
            textView2.setBackground(i02);
            qwb.j(textView2, i02, null, g2, nvbVar2);
        }
        int i3 = svb.j5;
        kg0 f0 = svb.f0(qo2.o(svb.w0(i3, this.H0), 30), 1, -1);
        mwb g3 = qwb.g(i3, 30);
        nvb nvbVar3 = this.H0;
        ImageView imageView = this.h1;
        qwb.R(imageView, f0, null, g3, nvbVar3);
        int w0 = svb.w0(i3, this.H0);
        je0 je0Var = this.i1;
        je0Var.a(w0);
        je0Var.b(svb.w0(i3, this.H0));
        imageView.invalidate();
        int i4 = svb.Di;
        qwb.R(this.v1, svb.f0(qo2.o(svb.w0(i4, this.H0), 30), 1, -1), null, qwb.g(i4, 30), this.H0);
        int i5 = svb.m5;
        nvb nvbVar4 = this.H0;
        TextView textView3 = this.A1;
        qwb.X(textView3, i5, nvbVar4);
        int M3 = ul.M(6.0f);
        int o3 = qo2.o(svb.w0(i4, this.H0), 76);
        qwb.R(textView3, svb.i0(M3, M3, M3, M3, 0, o3, o3), null, qwb.g(i4, 76), this.H0);
    }

    @Override
    public final ArrayList P() {
        wf2 wf2Var = new wf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof jyb) {
                arrayList.addAll(((jyb) eVar).U0());
                return arrayList;
            }
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            arrayList.addAll(b32Var.h());
        }
        int i = 0;
        arrayList.add(new swb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, wf2Var, svb.h5));
        int i2 = svb.Di;
        View view = this.x1;
        arrayList.add(new swb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Fi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((swb) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.P0(boolean):void");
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
        vk5 vk5Var = this.J1;
        if (vk5Var != null) {
            vk5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            yt7.f(this.a).d(new sf2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        nyb nybVar;
        rvb y0;
        boolean z;
        yt7.e().n(this, yt7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z2 = this.D1;
        boolean z3 = this.p1;
        if (!z2 && this.C1 != z3) {
            nybVar = A0();
        } else {
            nybVar = null;
        }
        if (!this.D1) {
            ew1 ew1Var = this.n1;
            TLRPC.WallPaper wallPaper = ew1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (nybVar == null) {
                z = true;
            } else {
                z = false;
            }
            ew1Var.r(this.o1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.C1 != z3) {
            if (svb.I.o() == z3) {
                y0 = svb.I;
            } else {
                y0 = y0(z3);
            }
            if (this.Y1) {
                N0(y0);
            } else {
                svb.t(y0, false, z3);
            }
        }
        this.Y1 = false;
        M0(nybVar);
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.E0 == -1 && this.F0 != (w0 = svb.w0(svb.i5, this.H0))) {
                this.F0 = w0;
                boolean z = false;
                ul.q3(this, w0, false, null);
                if (ul.B(w0) > 0.721d) {
                    z = true;
                }
                ul.k3(this, z);
            }
        } catch (Exception e) {
            if4.g(e, true);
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
        vg2 e = vg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        yt7.e().b(this, yt7.n4);
        this.D1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            G0(e.d(7));
        } else {
            F0();
        }
        if (this.q1.i() != null && fma.Z0 > 0 && !this.q1.i().self) {
            fma.Z0--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", fma.Z0).apply();
            vk5 vk5Var = new vk5(9, this.q1.getResourceProvider(), getContext(), false);
            this.J1 = vk5Var;
            vk5Var.setVisibility(4);
            this.J1.setShowingDuration(5000L);
            this.J1.setBottomOffset(-ul.M(8.0f));
            boolean z = this.C1;
            vk5 vk5Var2 = this.J1;
            if (z) {
                vk5Var2.setText(ul.U2(fg6.a0("ChatThemeDaySwitchTooltip", null, 2131752161, new Object[0])));
            } else {
                vk5Var2.setText(ul.U2(fg6.a0("ChatThemeNightSwitchTooltip", null, 2131752158, new Object[0])));
            }
            ul.f3(new sf2(this, (byte) 7), 1500L);
            this.c.addView(this.J1, n0f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.i5));
    }

    public final void z0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.z0(boolean):void");
    }
}
