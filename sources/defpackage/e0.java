package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class e0 extends sz0 implements ss7 {
    public final ikb R1;
    public final td S1;
    public final ImageView T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final TextView W1;
    public final FrameLayout X1;
    public final FrameLayout Y1;
    public final k61 Z1;
    public kgf a2;
    public int b2;
    public final jkb[] c2;
    public int d2;

    public e0(Context context, ikb ikbVar, wue wueVar) {
        super(context, null, false, false, 2, wueVar);
        int i;
        this.b2 = 0;
        td U1 = gg7.w1(this.a).U1();
        this.S1 = U1;
        U1.b();
        this.R1 = ikbVar;
        jkb[] jkbVarArr = new jkb[gg7.w1(this.a).r4.h0.f()];
        this.c2 = jkbVarArr;
        if (ikbVar instanceof kkb) {
            jkbVarArr[0] = ((kkb) ikbVar).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i2 = ave.A6;
        bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_ATOP);
        rq9 d0 = ave.d0(ave.q1(0.1f, ave.u0(i2, this.K0)), 1, -1);
        xve K = bwe.K(0.1f, i2);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, K, wueVar);
        this.b.addView(imageView, g2i.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        u8i.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new a0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = pm.M(100.0f);
        int i3 = ave.X5;
        ShapeDrawable I = ave.I(M, ave.u0(i3, wueVar));
        xve M2 = bwe.M(i3);
        frameLayout2.setBackground(I);
        bwe.j(frameLayout2, I, M2, null, wueVar);
        frameLayout.addView(frameLayout2, g2i.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        wf0Var.setAnimatedEmojiDrawable(new en(4, this.a, ikbVar.emoji_id));
        frameLayout2.addView(wf0Var, g2i.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.V1 = textView;
        of4.x(textView, i2, wueVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(ikbVar.title);
        TextView textView2 = new TextView(context);
        this.W1 = textView2;
        bwe.X(textView2, i2, wueVar);
        textView2.setTextSize(1, 14.0f);
        dd8.o(textView2, 17, null, 2131754963);
        this.n1.setTitle(ikbVar.title);
        int i4 = ave.U6;
        this.d0 = i4;
        o0(ave.u0(i4, this.K0));
        rb9 rb9Var = this.m1;
        int i5 = this.v0;
        rb9Var.setPadding(i5, 0, i5, pm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 1));
        this.E1 = false;
        this.D1 = pm.M(36.0f);
        this.t1 = 0.35f;
        this.H1 = true;
        d0 d0Var = new d0(this);
        d0Var.m = false;
        d0Var.C = false;
        d0Var.o(t43.h);
        d0Var.n(350L);
        this.m1.setItemAnimator(d0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        frameLayout3.setPadding(pm.M(16.0f), pm.M(6.0f), pm.M(16.0f), pm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, ave.u0(i4, this.K0)), ave.u0(i4, this.K0), ave.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = g2i.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        FrameLayout.LayoutParams d = g2i.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        k61 i10 = loa.i(24, wueVar, context, true);
        this.Z1 = i10;
        if (U0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(rf6.M0(i, null));
        i10.setOnClickListener(new b0(this, ikbVar, wueVar, (byte) 0));
        frameLayout3.addView(i10, g2i.e(-1, 48, 119));
        this.a2.O(false);
    }

    public static SpannableStringBuilder V0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = pm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131748415, null));
            je6 je6Var = new je6(null, M, 0, null);
            je6Var.f = pm.M(6.0f);
            je6Var.h = 0.5f;
            je6Var.n = true;
            spannableStringBuilder.setSpan(je6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new d(this, (byte) 1), this.K0);
        this.a2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        ikb ikbVar = this.R1;
        if (ikbVar == null) {
            return "";
        }
        return ikbVar.title;
    }

    @Override
    public final void H0(float f) {
        pz0 pz0Var = this.n1;
        kpa titleTextView = pz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = pz0Var.getTranslationY() + pm.m;
        ImageView imageView = this.T1;
        imageView.setTranslationY(((1.0f - f) * pm.M(28.0f)) + (((pz0Var.getHeight() - pm.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean U0() {
        ikb ikbVar = this.R1;
        if (ikbVar instanceof kkb) {
            kkb kkbVar = (kkb) ikbVar;
            int i = 0;
            while (true) {
                td tdVar = this.S1;
                if (i >= tdVar.b.size()) {
                    break;
                }
                ikb ikbVar2 = (ikb) tdVar.b.get(i);
                if ((ikbVar2 instanceof kkb) && ((kkb) ikbVar2).id == kkbVar.id) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == ws7.f4) {
            if (U0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.Z1.setText(rf6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ws7.f(this.a).n(this, ws7.f4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = ave.u0(ave.U6, this.K0);
            if (u0 != this.d2) {
                this.d2 = u0;
                o0(u0);
                this.X1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ws7.f(this.a).b(this, ws7.f4);
    }
}
