package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class kh9 extends nz0 {
    public final LinearLayout S1;
    public final do2 T1;
    public final n86 U1;
    public ncc V1;

    public kh9(Context context, boolean z, wqb wqbVar, y0 y0Var) {
        super(context, null, false, false, wqbVar);
        wqb wqbVar2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        J();
        this.u1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i8 = brb.Fi;
        paint.setColor(brb.v0(i8, wqbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(hm.L(6.0f) + this.u0, 0, hm.L(6.0f) + this.u0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231605);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = brb.K(hm.L(80.0f), brb.v0(i8, wqbVar));
        wrb M = asb.M(i8);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, wqbVar);
        frameLayout.addView(imageView, dve.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231248));
            imageView2.setContentDescription(nd6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            asb.s(imageView2, brb.r5, null, PorterDuff.Mode.SRC_ATOP);
            int i9 = brb.i6;
            hg0 f0 = brb.f0(brb.w0(null, i9, false), 1, -1);
            wrb M2 = asb.M(i9);
            imageView2.setBackground(f0);
            asb.j(imageView2, f0, null, M2, null);
            wqbVar2 = wqbVar;
            imageView2.setOnClickListener(new ch(this, y0Var, wqbVar, imageView2, (byte) 16));
            frameLayout.addView(imageView2, dve.d(24, 24.0f, 53, 12.0f, 14.0f, 14.0f, 12.0f));
        } else {
            wqbVar2 = wqbVar;
        }
        linearLayout.addView(frameLayout, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131754939, null));
        textView.setTypeface(hm.o());
        int i10 = brb.G6;
        asb.X(textView, i10, wqbVar2);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        TextView m = um8.m(linearLayout, textView, dve.t(-2, -2, 1, 22, 14, 22, 0), context);
        m.setText(nd6.M0(2131745739, null));
        asb.X(m, i10, wqbVar2);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        linearLayout.addView(m, dve.t(-2, -2, 1, 22, 8, 22, 0));
        if (z) {
            i = 2131745735;
        } else {
            i = 2131745736;
        }
        String M0 = nd6.M0(i, null);
        if (z) {
            i2 = 2131745737;
        } else {
            i2 = 2131745738;
        }
        linearLayout.addView(new xt8(this, context, 2131231865, M0, nd6.M0(i2, null)), dve.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        if (z) {
            i3 = 2131745731;
        } else {
            i3 = 2131745732;
        }
        String M02 = nd6.M0(i3, null);
        if (z) {
            i4 = 2131745733;
        } else {
            i4 = 2131745734;
        }
        linearLayout.addView(new xt8(this, context, 2131231819, M02, nd6.M0(i4, null)), dve.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        if (z) {
            i5 = 2131745729;
        } else {
            i5 = 2131745730;
        }
        String a0 = nd6.a0(null, null, i5, Integer.valueOf(ye7.t1(aec.t0).m4.b2.f()));
        int i11 = brb.Xc;
        linearLayout.addView(new xt8(this, context, 2131231812, nd6.M0(2131745728, null), hm.N2(a0, i11, 0, new Runnable(this) {
            public final kh9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kh9 kh9Var = this.b;
                switch (b) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
                            kh9Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        kh9Var.dismiss();
                        m11.u(kh9Var.getContext(), nd6.M0(2131746313, null));
                        return;
                }
            }
        }, null)), dve.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        asb.h(brb.d7, wqbVar2, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(hm.L(24.0f), hm.L(20.0f), hm.L(24.0f), hm.L(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView2 = new TextView(context);
        if (z) {
            i6 = 2131745723;
        } else {
            i6 = 2131745724;
        }
        textView2.setText(nd6.M0(i6, null));
        textView2.setTypeface(hm.o());
        asb.X(textView2, i10, wqbVar2);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextAlignment(4);
        textView2.setGravity(17);
        linearLayout.addView(textView2, dve.t(-2, -2, 1, 22, 0, 22, 0));
        if (z) {
            i7 = 2131745726;
        } else {
            i7 = 2131745727;
        }
        SpannableStringBuilder S2 = hm.S2(nd6.M0(i7, null));
        SpannableStringBuilder N2 = hm.N2(nd6.M0(2131745725, null), i11, 0, new Runnable(this) {
            public final kh9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kh9 kh9Var = this.b;
                switch (b) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
                            kh9Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        kh9Var.dismiss();
                        m11.u(kh9Var.getContext(), nd6.M0(2131746313, null));
                        return;
                }
            }
        }, null);
        SpannableString spannableString = new SpannableString(">");
        do2 do2Var = new do2(2131230876, 0);
        this.T1 = do2Var;
        do2Var.y = brb.w0(null, i11, false);
        do2Var.I = 0.7f;
        do2Var.J = 0.7f;
        do2Var.F = hm.L(12.0f);
        do2Var.s = 1.0f;
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder G2 = hm.G2(hm.G2(S2, N2, "%1$s"), spannableString, ">");
        n86 n86Var = new n86(context, null);
        this.U1 = n86Var;
        n86Var.setText(G2);
        asb.X(n86Var, i10, wqbVar2);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setGravity(1);
        n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
        linearLayout.addView(n86Var, dve.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView3 = new TextView(context);
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(textView3, brb.Ji, wqbVar2);
        textView3.setTypeface(hm.o());
        textView3.setTextSize(1, 14.0f);
        textView3.setText(nd6.M0(2131745740, null));
        hg0 e = sqb.e(brb.v0(i8, wqbVar2), 6.0f);
        wrb M3 = asb.M(i8);
        wrb e2 = asb.e(i8);
        textView3.setBackground(e);
        asb.j(textView3, e, M3, e2, wqbVar2);
        textView3.setOnClickListener(new uo8(this, (byte) 11));
        linearLayout.addView(textView3, dve.t(-1, 48, 0, 14, 22, 14, 14));
        this.V1.O(false);
    }

    public static kh9 Z0(Context context, e eVar, boolean z, wqb wqbVar, y0 y0Var) {
        kh9 kh9Var = new kh9(context, z, wqbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(kh9Var);
            }
            return kh9Var;
        }
        kh9Var.show();
        return kh9Var;
    }

    public static void a1(zv1 zv1Var, wqb wqbVar, Context context) {
        Z0(context, zv1Var, false, wqbVar, null);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new tl8(this, (byte) 10), this.J0);
        this.V1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131754939, null);
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            do2 do2Var = this.T1;
            if (do2Var != null) {
                do2Var.y = brb.w0(null, brb.Xc, false);
                n86 n86Var = this.U1;
                if (n86Var != null) {
                    n86Var.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
