package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class ay4 extends my0 {
    public boolean A1;
    public final yx4 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public zx4 E1;
    public boolean F1;
    public final vxa l1;
    public final gyc m1;
    public final l15 n1;
    public final lm0 o1;
    public final db2 p1;
    public final d6d q1;
    public final wx4 r1;
    public final FrameLayout s1;
    public final vh2 t1;
    public final TextView u1;
    public final jo v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public ay4(Context context, wqb wqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((wqb) null, context, true, true);
        boolean z;
        zv1 zv1Var;
        this.m1 = new gyc();
        d6d d6dVar = new d6d(new sx4(this, (byte) 0));
        this.q1 = d6dVar;
        hm.S(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = ye7.t1(this.a).m4.M1.f();
        ?? obj = new Object();
        this.n1 = obj;
        lm0 lm0Var = new lm0(obj, obj, obj);
        this.o1 = lm0Var;
        vx4 vx4Var = new vx4(this, context);
        this.b = vx4Var;
        int i = this.u0;
        vx4Var.setPadding(i, 0, i, 0);
        amc amcVar = new amc(this.b);
        ViewGroup viewGroup = this.b;
        lm0Var.h = amcVar;
        lm0Var.i = viewGroup;
        r4d r4dVar = new r4d(this.c);
        ViewGroup viewGroup2 = this.b;
        d6dVar.E = r4dVar;
        d6dVar.F = viewGroup2;
        r4dVar.d.add(d6dVar);
        Drawable d = ap8.d(null, this.a, j, brb.I.o());
        this.x1 = d;
        vx4Var.U(d);
        vxa vxaVar = new vxa(this.a, wqbVar, context);
        this.l1 = vxaVar;
        vxaVar.a(tL_starGiftUnique, aec.h(this.a).e(), null, nd6.M0(2131749658, null), false);
        vxaVar.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
        vxaVar.setLayoutBackground(new qqb(vxaVar, this.b, hm.L(18.0f), F0("paintChatActionBackground")));
        vx4Var.addView(vxaVar, dve.e(-2, -2, 48));
        db2 db2Var = new db2(context);
        this.p1 = db2Var;
        db2Var.setClipChildren(false);
        db2Var.setWindowInsetsProvider(d6dVar);
        db2Var.setInputIslandBubbleDrawable(lm0Var.c(db2Var, swd.b(wqbVar), false));
        db2Var.setUnderKeyboardBackgroundDrawable(lm0Var.c(db2Var, swd.b(wqbVar), false));
        FrameLayout inputIslandBubbleContainer = db2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = db2Var.getInAppKeyboardBubbleContainer();
        wx4 wx4Var = new wx4(this, hm.u0(), vx4Var);
        this.r1 = wx4Var;
        wx4Var.setInAppInsetsController(d6dVar);
        wx4Var.setOverrideHint(nd6.M0(2131749663, null));
        wx4Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        wx4Var.h6 = false;
        if (!hm.E && ((zv1Var = wx4Var.E3) == null || !zv1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        wx4Var.X2 = z;
        wx4Var.I1(false, false, false);
        wx4Var.T1(true, false);
        wx4Var.o2.setPadding(0, hm.L(1.0f), hm.L(20.0f), 0);
        wx4Var.getSendButton().setAlpha(0.0f);
        wx4Var.getEditField().setMaxLines(3);
        wx4Var.setCustomWindowView(this.c);
        wx4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(wx4Var, dve.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(db2Var.getFadeView(), dve.c(-1.0f, -1));
        this.b.addView(db2Var, dve.c(-1.0f, -1));
        wx4Var.setDelegate(new xx4(this, tL_starGiftUnique));
        ty1 ty1Var = wx4Var.F0;
        Object obj2 = new Object();
        InputFilter[] filters = ty1Var.getFilters();
        if (filters == null) {
            ty1Var.setFilters(new InputFilter[]{obj2});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = obj2;
            ty1Var.setFilters(inputFilterArr);
        }
        jo joVar = new jo(context, false, false, false);
        this.v1 = joVar;
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        joVar.setVisibility(8);
        joVar.setTextSize(hm.L(15.0f));
        asb.U(joVar, brb.y6, wqbVar);
        joVar.setTypeface(hm.o());
        joVar.setGravity(17);
        this.b.addView(joVar, dve.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? a02Var = new a02(2131232711, wqbVar, context, false);
        this.B1 = a02Var;
        int L = hm.L(38.0f);
        int L2 = hm.L(38.0f);
        a02Var.L = L;
        a02Var.M = L2;
        a02Var.P = hm.L(6.0f);
        a02Var.Q = hm.L(8.0f);
        a02Var.t0 = true;
        this.b.addView((View) a02Var, dve.e(110, 50, 85));
        a02Var.setScrimViewBackgroundColor(brb.v0(brb.d6, this.J0));
        a02Var.setOnClickListener(new View.OnClickListener(this) {
            public final ay4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ay4 ay4Var = this.b;
                switch (b) {
                    case 0:
                        if (ay4Var.y1 - ay4Var.z1 < 0) {
                            hm.z3(ay4Var.v1);
                            return;
                        }
                        zx4 zx4Var = ay4Var.E1;
                        if (zx4Var != null) {
                            zx4Var.b(ay4Var.r1.getTextWithEntities(), ay4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = ay4Var.A1;
                        ay4Var.A1 = !z2;
                        ay4Var.t1.a(z2, true);
                        return;
                    default:
                        ay4Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = brb.Zc;
        te4.w(textView, i2, wqbVar, 1, 14.0f);
        textView.setText(nd6.M0(2131749659, null));
        textView.setGravity(17);
        textView.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        textView.setBackground(new qqb(textView, this.b, hm.L(23.0f) / 2, F0("paintChatActionBackground")));
        this.b.addView(textView, dve.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        asb.X(textView2, i2, wqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setText(nd6.M0(2131749660, null));
        frameLayout.addView(textView2, dve.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        vh2 vh2Var = new vh2(18, wqbVar, context);
        this.t1 = vh2Var;
        vh2Var.getCheckBoxBase().j(true);
        vh2Var.getCheckBoxBase().e = 0.9f;
        vh2Var.b(i2, i2, brb.k7);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(!this.A1, false);
        vxaVar.getLayout().V = new sx4(this, (byte) 1);
        vxaVar.getLayout().U = new sx4(this, (byte) 2);
        vh2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(vh2Var, dve.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new qqb(frameLayout, this.b, hm.L(16.0f), F0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ay4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ay4 ay4Var = this.b;
                switch (b) {
                    case 0:
                        if (ay4Var.y1 - ay4Var.z1 < 0) {
                            hm.z3(ay4Var.v1);
                            return;
                        }
                        zx4 zx4Var = ay4Var.E1;
                        if (zx4Var != null) {
                            zx4Var.b(ay4Var.r1.getTextWithEntities(), ay4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = ay4Var.A1;
                        ay4Var.A1 = !z2;
                        ay4Var.t1.a(z2, true);
                        return;
                    default:
                        ay4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, dve.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231273);
        qqb qqbVar = new qqb(imageView, this.b, hm.L(16.0f), F0("paintChatActionBackground"));
        int L3 = hm.L(32.0f);
        int L4 = hm.L(32.0f);
        Matrix matrix = ul0.a;
        imageView.setBackground(new tl0(L3, L4, qqbVar));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ay4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ay4 ay4Var = this.b;
                switch (b) {
                    case 0:
                        if (ay4Var.y1 - ay4Var.z1 < 0) {
                            hm.z3(ay4Var.v1);
                            return;
                        }
                        zx4 zx4Var = ay4Var.E1;
                        if (zx4Var != null) {
                            zx4Var.b(ay4Var.r1.getTextWithEntities(), ay4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = ay4Var.A1;
                        ay4Var.A1 = !z2;
                        ay4Var.t1.a(z2, true);
                        return;
                    default:
                        ay4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, dve.e(56, 56, 53));
        s1f.b(frameLayout, 0.05f, 1.2f);
        s1f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        ux4 ux4Var = new ux4(this, (byte) 0);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(viewGroup3, ux4Var);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0() {
        d6d d6dVar = this.q1;
        int i = d6dVar.f(647).b;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + d6dVar.d() + hm.L(9.0f);
        int height = this.b.getHeight();
        vxa vxaVar = this.l1;
        float L = (((hm.L(36.0f) + i) - (hm.L(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - vxaVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - hm.L(14.0f);
        FrameLayout frameLayout = this.s1;
        vxaVar.setTranslationY(Math.min(L, ((height2 - frameLayout.getHeight()) - hm.L(10.0f)) - vxaVar.getHeight()));
        vxaVar.invalidate();
        float y = vxaVar.getY() - hm.L(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + hm.L(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final Paint F0(String str) {
        Paint paint;
        wqb wqbVar = this.J0;
        if (wqbVar != null) {
            paint = wqbVar.d("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return brb.T0("paintChatActionBackground");
    }

    public final void G0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override
    public final void H() {
        super.H();
        this.r1.i1();
    }

    @Override
    public final void onBackPressed() {
        wx4 wx4Var = this.r1;
        if (wx4Var != null && wx4Var.V0()) {
            wx4Var.N0(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            yx4 yx4Var = this.B1;
            if (yx4Var != null) {
                yx4Var.setScrimViewBackgroundColor(brb.v0(brb.d6, this.J0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void w() {
        s0(false);
        s20 s20Var = new s20(this, (byte) 10);
        dy0 dy0Var = this.c;
        v31.a(dy0Var, s20Var);
        gi5 gi5Var = gi5.s;
        if (gi5Var.c()) {
            gi5Var.b();
            TLObject c2 = ye7.t1(this.a).c2(this.D1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.C1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new d41(dy0Var, this.J0).V(Arrays.asList(c2), nd6.M0(2131749662, null), hm.S2(nd6.a0(null, null, 2131749664, fh3.t(c2), ow6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }
}
