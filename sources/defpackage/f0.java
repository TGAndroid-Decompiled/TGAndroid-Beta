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
public final class f0 extends mz0 implements nt7 {
    public final TL_aicompose.AiComposeTone O1;
    public final rc P1;
    public final ImageView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final TextView T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final b61 W1;
    public ahc X1;
    public int Y1;
    public final TL_aicompose.aiComposeToneExample[] Z1;
    public int a2;

    public f0(Context context, TL_aicompose.AiComposeTone aiComposeTone, hvb hvbVar) {
        super(context, null, false, false, 2, hvbVar);
        int i;
        this.Y1 = 0;
        rc Q1 = kh7.s1(this.a).Q1();
        this.P1 = Q1;
        Q1.b();
        this.O1 = aiComposeTone;
        TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = new TL_aicompose.aiComposeToneExample[kh7.s1(this.a).n4.c0.f()];
        this.Z1 = aicomposetoneexampleArr;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            aicomposetoneexampleArr[0] = ((TL_aicompose.TL_aiComposeTone) aiComposeTone).example_english;
        }
        ImageView imageView = new ImageView(context);
        this.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i2 = lvb.G6;
        jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.SRC_ATOP);
        fg0 f0 = lvb.f0(lvb.p1(0.1f, lvb.v0(i2, this.H0)), 1, -1);
        fwb K = jwb.K(0.1f, i2);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, K, hvbVar);
        this.b.addView(imageView, j0f.d(54, 54.0f, 53, 0.0f, 0.0f, 8.0f, 0.0f));
        x6f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b0(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        int M = pl.M(100.0f);
        int i3 = lvb.d6;
        ShapeDrawable K2 = lvb.K(M, lvb.v0(i3, hvbVar));
        fwb M2 = jwb.M(i3);
        frameLayout2.setBackground(K2);
        jwb.j(frameLayout2, K2, M2, null, hvbVar);
        frameLayout.addView(frameLayout2, j0f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.setAnimatedEmojiDrawable(new em(4, this.a, aiComposeTone.emoji_id));
        frameLayout2.addView(bf0Var, j0f.e(64, 64, 17));
        TextView textView = new TextView(context);
        this.S1 = textView;
        tg4.x(textView, i2, hvbVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(aiComposeTone.title);
        TextView textView2 = new TextView(context);
        this.T1 = textView2;
        jwb.X(textView2, i2, hvbVar);
        textView2.setTextSize(1, 14.0f);
        io9.p(textView2, 17, null, 2131754963);
        this.k1.setTitle(aiComposeTone.title);
        int i4 = lvb.a7;
        this.a0 = i4;
        o0(lvb.v0(i4, this.H0));
        td9 td9Var = this.j1;
        int i5 = this.s0;
        td9Var.setPadding(i5, 0, i5, pl.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.x1();
        this.j1.setOnItemClickListener(new u(this, (byte) 1));
        this.B1 = false;
        this.A1 = pl.M(36.0f);
        this.q1 = 0.35f;
        this.E1 = true;
        e0 e0Var = new e0(this);
        e0Var.m = false;
        e0Var.C = false;
        e0Var.o(j63.h);
        e0Var.n(350L);
        this.j1.setItemAnimator(e0Var);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        frameLayout3.setPadding(pl.M(16.0f), pl.M(6.0f), pl.M(16.0f), pl.M(12.0f));
        frameLayout3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, lvb.v0(i4, this.H0)), lvb.v0(i4, this.H0), lvb.v0(i4, this.H0)}));
        FrameLayout.LayoutParams e = j0f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout3, e);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        FrameLayout.LayoutParams d = j0f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout4, d);
        b61 i10 = wub.i(24, hvbVar, context, true);
        this.W1 = i10;
        if (T0()) {
            i = 2131754977;
        } else {
            i = 2131755002;
        }
        i10.setText(ag6.M0(i, null));
        i10.setOnClickListener(new c0(this, aiComposeTone, hvbVar, (byte) 0));
        frameLayout3.addView(i10, j0f.e(-1, 48, 119));
        this.X1.O(false);
    }

    public static SpannableStringBuilder U0() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int M = pl.M((int) (Math.random() * 50.0d));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ag6.M0(2131748522, null));
            jf6 jf6Var = new jf6(null, M, 0, null);
            jf6Var.f = pl.M(6.0f);
            jf6Var.h = 0.5f;
            jf6Var.n = true;
            spannableStringBuilder.setSpan(jf6Var, length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, true, new c(this, (byte) 1), this.H0);
        this.X1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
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
        iz0 iz0Var = this.k1;
        gta titleTextView = iz0Var.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
        float translationY = iz0Var.getTranslationY() + pl.m;
        ImageView imageView = this.Q1;
        imageView.setTranslationY(((1.0f - f) * pl.M(28.0f)) + (((iz0Var.getHeight() - pl.m) - imageView.getHeight()) / 2.0f) + translationY);
    }

    public final boolean T0() {
        TL_aicompose.AiComposeTone aiComposeTone = this.O1;
        if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
            TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
            int i = 0;
            while (true) {
                rc rcVar = this.P1;
                if (i >= rcVar.b.size()) {
                    break;
                }
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) rcVar.b.get(i);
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
        if (i == rt7.c4) {
            if (T0()) {
                i3 = 2131754977;
            } else {
                i3 = 2131755002;
            }
            this.W1.setText(ag6.M0(i3, null));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        rt7.f(this.a).n(this, rt7.c4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = lvb.v0(lvb.a7, this.H0);
            if (v0 != this.a2) {
                this.a2 = v0;
                o0(v0);
                this.U1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, v0), v0, v0}));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        rt7.f(this.a).b(this, rt7.c4);
    }
}
