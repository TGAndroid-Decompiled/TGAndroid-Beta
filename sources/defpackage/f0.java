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
public final class f0 extends nz0 implements kp7 {
    public final TL_aicompose.AiComposeTone S1;
    public final jd T1;
    public final ImageView U1;
    public final FrameLayout V1;
    public final TextView W1;
    public final TextView X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final c61 a2;
    public ncc b2;
    public int c2;
    public final TL_aicompose.aiComposeToneExample[] d2;
    public int e2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, wqb wqbVar) {
        super(context, null, false, false, 2, wqbVar);
        int i;
        this.c2 = 0;
        jd R1 = ye7.t1(this.a).R1();
        this.T1 = R1;
        R1.b();
        this.S1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[ye7.t1(this.a).m4.a0.f()];
        this.d2 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.U1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231273);
        int i2 = brb.G6;
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_ATOP);
        hg0 f0 = brb.f0(brb.p1(0.1f, brb.v0(i2, this.J0)), 1, -1);
        wrb K = asb.K(0.1f, i2);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, K, wqbVar);
        this.b.addView(imageView, dve.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        s1f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int L = hm.L(100.0f);
        int i3 = brb.d6;
        ShapeDrawable K2 = brb.K(L, brb.v0(i3, wqbVar));
        wrb M = asb.M(i3);
        frameLayout2.setBackground(K2);
        asb.j(frameLayout2, K2, M, null, wqbVar);
        frameLayout.addView(frameLayout2, dve.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        df0Var.setAnimatedEmojiDrawable(new wm(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(df0Var, dve.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.W1 = textView;
        te4.w(textView, i2, wqbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.X1 = textView2;
        asb.X(textView2, i2, wqbVar);
        textView2.setTextSize(1, 14.0f);
        mk9.q(textView2, 17, null, 2131754963);
        this.o1.setTitle(aiComposeTone.title);
        int i4 = brb.a7;
        this.b0 = i4;
        t0(brb.v0(i4, this.J0));
        u99 u99Var = this.n1;
        int i5 = this.u0;
        u99Var.setPadding(i5, 0, i5, hm.L(66.0f));
        this.n1.setClipToPadding(false);
        this.n1.t1();
        this.n1.setOnItemClickListener(new u(this, (byte) 1));
        this.F1 = false;
        this.E1 = hm.L(36.0f);
        this.u1 = 0.35f;
        this.I1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(r53.h);
        e0Var.n(350L);
        this.n1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Y1 = frameLayout3;
        frameLayout3.setPadding(hm.L(16.0f), hm.L(6.0f), hm.L(16.0f), hm.L(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, brb.v0(i4, this.J0)), brb.v0(i4, this.J0), brb.v0(i4, this.J0)}));
        FrameLayout.LayoutParams e = dve.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.u0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Z1 = frameLayout4;
        FrameLayout.LayoutParams d = dve.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.u0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        c61 i10 = yqb.i(24, wqbVar, context, true);
        this.a2 = i10;
        if (Z0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(nd6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, wqbVar, (byte) 0));
        frameLayout3.addView(i10, dve.e(-1, 48, 119));
        this.b2.O(false);
    }

    public static SpannableStringBuilder a1() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int L = hm.L((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131748501, null));
            xc6 xc6Var = new xc6(null, L, 0, null);
            xc6Var.f = hm.L(6.0f);
            xc6Var.h = 0.5f;
            xc6Var.n = true;
            spannableStringBuilder.setSpan(xc6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.J0);
        this.b2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.S1;
        if (aiComposeTone == null) {
            return "";
        }
        return aiComposeTone.title;
    }

    @Override
    public final void M0(float f) {
        jz0 jz0Var = this.o1;
        yoa titleTextView = jz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = jz0Var.getTranslationY() + hm.m;
        ImageView imageView = this.U1;
        imageView.setTranslationY(((1.0f - f) * hm.L(28.0f)) + (((jz0Var.getHeight() - hm.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean Z0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.S1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                jd jdVar = this.T1;
                if (i >= jdVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) jdVar.b.get(i);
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
        if (i == op7.a4) {
            if (Z0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.a2.setText(nd6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        op7.f(this.a).n(this, op7.a4);
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            int v0 = brb.v0(brb.a7, this.J0);
            if (v0 != this.e2) {
                this.e2 = v0;
                t0(v0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        op7.f(this.a).b(this, op7.a4);
    }
}
