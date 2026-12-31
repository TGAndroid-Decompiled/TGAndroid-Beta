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
public final class khf extends sy0 {
    public final Drawable k1;
    public final ej2 l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    public khf(Context context, fj0 fj0Var) {
        super(context, false);
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = c50.e(context, 2131232760);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.b5, false), PorterDuff.Mode.MULTIPLY));
        kna knaVar = new kna((byte) 13, context, this);
        knaVar.setWillNotDraw(false);
        this.b = knaVar;
        ej2 ej2Var = new ej2(this, context, (byte) 1);
        this.l1 = ej2Var;
        ej2Var.setFillViewport(true);
        ej2Var.setWillNotDraw(false);
        ej2Var.setClipToPadding(false);
        ej2Var.setVerticalScrollBarEnabled(false);
        knaVar.addView(ej2Var, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        ej2Var.addView(linearLayout, g2i.x(-1, -2, 51));
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 20.0f);
        int i = ave.d5;
        textView.setTextColor(ave.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(rf6.M0(2131754182, null));
        linearLayout.addView(textView, g2i.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(ave.v0(null, ave.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new lm((byte) 0));
        int i2 = ave.e5;
        textView2.setLinkTextColor(ave.v0(null, i2, false));
        textView2.setText(rf6.a0(null, null, 2131754195, fj0Var.b, Integer.valueOf(fj0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, g2i.t(-2, -2, 49, 23, 0, 23, 5));
        String str = fj0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(ave.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new lm((byte) 0));
            textView3.setLinkTextColor(ave.v0(null, i2, false));
            textView3.setText(wx3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            ws7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, g2i.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams.bottomMargin = pm.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(ave.v0(null, ave.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        knaVar.addView(view, layoutParams);
        k61 k61Var = new k61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            k61Var.i(rf6.a0(null, null, 2131754178, new Object[0]), false, true);
            k61Var.setOnClickListener(new kpe(this, g, (byte) 10));
        } else {
            k61Var.i(rf6.a0(null, null, 2131754180, new Object[0]), false, true);
            k61Var.setOnClickListener(new View.OnClickListener(this) {
                public final khf b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    khf khfVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            ij0.e().b(false);
                            khfVar.dismiss();
                            return;
                        default:
                            khfVar.dismiss();
                            return;
                    }
                }
            });
        }
        knaVar.addView(k61Var, g2i.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        k61 k61Var2 = new k61(null, context, false);
        k61Var2.i(rf6.M0(2131754177, null), false, true);
        k61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final khf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                khf khfVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        ij0.e().b(false);
                        khfVar.dismiss();
                        return;
                    default:
                        khfVar.dismiss();
                        return;
                }
            }
        });
        knaVar.addView(k61Var2, g2i.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void y0(boolean z) {
        Integer num;
        float f;
        View view = this.n1;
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
        AnimatorSet animatorSet = this.m1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.m1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.m1.setDuration(150L);
        this.m1.addListener(new gka(this, z, (byte) 10));
        this.m1.start();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        LinearLayout linearLayout = this.o1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - pm.M(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - pm.M(113.0f))) {
            y0(false);
        } else {
            y0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
    }
}
