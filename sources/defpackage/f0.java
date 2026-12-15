package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_aicompose;
public final class f0 extends wz0 implements kv7 {
    public final TL_aicompose.AiComposeTone O1;
    public final uc P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final o61 W1;
    public kjc X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, rxb rxbVar) {
        super(context, null, false, false, 2, rxbVar);
        int i;
        this.Y1 = 0;
        uc Q1 = ij7.s1(this.a).Q1();
        this.P1 = Q1;
        Q1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[ij7.s1(this.a).n4.c0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i2 = vxb.A6;
        xyb.s(imageView, i2, rxbVar, PorterDuff.Mode.SRC_ATOP);
        tv9 c0 = vxb.c0(vxb.p1(0.1f, vxb.u0(i2, this.H0)), 1, -1);
        tyb K = xyb.K(0.1f, i2);
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, K, rxbVar);
        this.b.addView(imageView, x2f.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        h9f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = bm.M(100.0f);
        int i3 = vxb.X5;
        ShapeDrawable H = vxb.H(M, vxb.u0(i3, rxbVar));
        tyb M2 = xyb.M(i3);
        frameLayout2.setBackground(H);
        xyb.j(frameLayout2, H, M2, null, rxbVar);
        frameLayout.addView(frameLayout2, x2f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAnimatedEmojiDrawable(new qm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(mf0Var, x2f.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        zu2.s(textView, i2, rxbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        xyb.X(textView2, i2, rxbVar);
        textView2.setTextSize(1, 14.0f);
        ms9.p(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i4 = vxb.U6;
        this.a0 = i4;
        o0(vxb.u0(i4, this.H0));
        ag9 ag9Var = this.j1;
        int i5 = this.s0;
        ag9Var.setPadding(i5, 0, i5, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(f73.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(bm.M(16.0f), bm.M(6.0f), bm.M(16.0f), bm.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vxb.p1(0.0f, vxb.u0(i4, this.H0)), vxb.u0(i4, this.H0), vxb.u0(i4, this.H0)}));
        FrameLayout.LayoutParams e = x2f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = x2f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        o61 i10 = c4c.i(24, rxbVar, context, true);
        this.W1 = i10;
        if (T0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(fi6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, rxbVar, (byte) 0));
        frameLayout3.addView(i10, x2f.e(-1, 48, 119));
        this.X1.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = bm.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fi6.M0(2131748497, null));
            oh6 oh6Var = new oh6(null, M, 0, null);
            oh6Var.f = bm.M(6.0f);
            oh6Var.h = 0.5f;
            oh6Var.n = true;
            spannableStringBuilder.setSpan(oh6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone == null) {
            return "";
        }
        return aiComposeTone.title;
    }

    @Override
    public final void G0(float f) {
        sz0 sz0Var = this.k1;
        sva titleTextView = sz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = sz0Var.getTranslationY() + bm.m;
        ImageView imageView = this.Q1;
        imageView.setTranslationY(((1.0f - f) * bm.M(28.0f)) + (((sz0Var.getHeight() - bm.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                uc ucVar = this.P1;
                if (i >= ucVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) ucVar.b.get(i);
                if ((aiComposeTone2 instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) aiComposeTone2).id == tL_aiComposeTone.id) {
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
        if (i == ov7.c4) {
            if (T0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.W1.setText(fi6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ov7.f(this.a).n(this, ov7.c4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = vxb.u0(vxb.U6, this.H0);
            if (u0 != this.a2) {
                this.a2 = u0;
                o0(u0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vxb.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ov7.f(this.a).b(this, ov7.c4);
    }
}
