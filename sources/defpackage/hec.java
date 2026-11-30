package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
public final class hec extends nx0 {
    public final Drawable l1;
    public final gec m1;
    public AnimatorSet n1;
    public final View o1;
    public final LinearLayout p1;
    public int q1;
    public final int[] r1;

    public hec(Context context, mh0 mh0Var) {
        super(context, false);
        this.r1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.v0 = false;
        this.w0 = false;
        Drawable e = b00.e(context, 2131232747);
        this.l1 = e;
        e.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.h5, false), PorterDuff.Mode.MULTIPLY));
        ecb ecbVar = new ecb((byte) 7, context, this);
        ecbVar.setWillNotDraw(false);
        this.b = ecbVar;
        gec gecVar = new gec(this, context);
        this.m1 = gecVar;
        gecVar.setFillViewport(true);
        gecVar.setWillNotDraw(false);
        gecVar.setClipToPadding(false);
        gecVar.setVerticalScrollBarEnabled(false);
        ecbVar.addView(gecVar, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.p1 = linearLayout;
        linearLayout.setOrientation(1);
        gecVar.addView(linearLayout, rwe.x(-1, -2, 51));
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 20.0f);
        int i = xrb.j5;
        textView.setTextColor(xrb.w0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(xd6.M0(2131754214, null));
        linearLayout.addView(textView, rwe.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(xrb.w0(null, xrb.r5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new dl((byte) 0));
        int i2 = xrb.k5;
        textView2.setLinkTextColor(xrb.w0(null, i2, false));
        textView2.setText(xd6.a0(null, null, 2131754227, mh0Var.b, Integer.valueOf(mh0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, rwe.t(-2, -2, 49, 23, 0, 23, 5));
        String str = mh0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(xrb.w0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new dl((byte) 0));
            textView3.setLinkTextColor(xrb.w0(null, i2, false));
            textView3.setText(bw3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            lq7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, rwe.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hl.f1(), 83);
        layoutParams.bottomMargin = hl.M(130.0f);
        View view = new View(context);
        this.o1 = view;
        view.setBackgroundColor(xrb.w0(null, xrb.V5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        ecbVar.addView(view, layoutParams);
        d51 d51Var = new d51(null, context, true);
        File g = a.a.g();
        if (g != null) {
            d51Var.i(xd6.a0(null, null, 2131754210, new Object[0]), false, true);
            d51Var.setOnClickListener(new anb(this, g, (byte) 9));
        } else {
            d51Var.i(xd6.a0(null, null, 2131754212, new Object[0]), false, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) {
                public final hec b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    hec hecVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            ph0.e().b(false);
                            hecVar.dismiss();
                            return;
                        default:
                            hecVar.dismiss();
                            return;
                    }
                }
            });
        }
        ecbVar.addView(d51Var, rwe.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        d51 d51Var2 = new d51(null, context, false);
        d51Var2.i(xd6.M0(2131754209, null), false, true);
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final hec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hec hecVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        ph0.e().b(false);
                        hecVar.dismiss();
                        return;
                    default:
                        hecVar.dismiss();
                        return;
                }
            }
        });
        ecbVar.addView(d51Var2, rwe.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0(boolean z) {
        Integer num;
        float f;
        View view = this.o1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.n1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.n1.setDuration(150L);
        this.n1.addListener(new a5a((byte) 13, this, z));
        this.n1.start();
    }

    public final void F0() {
        LinearLayout linearLayout = this.p1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.r1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - hl.M(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - hl.M(113.0f))) {
            E0(false);
        } else {
            E0(true);
        }
        if (this.q1 != max) {
            this.q1 = max;
            this.m1.invalidate();
        }
    }
}
