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
public final class g9f extends dz0 {
    public final Drawable k1;
    public final qk2 l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    public g9f(Context context, lj0 lj0Var) {
        super(context, false);
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = h50.e(context, 2131232760);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.b5, false), PorterDuff.Mode.MULTIPLY));
        c3b c3bVar = new c3b((byte) 11, context, this);
        c3bVar.setWillNotDraw(false);
        this.b = c3bVar;
        qk2 qk2Var = new qk2(this, context, (byte) 1);
        this.l1 = qk2Var;
        qk2Var.setFillViewport(true);
        qk2Var.setWillNotDraw(false);
        qk2Var.setClipToPadding(false);
        qk2Var.setVerticalScrollBarEnabled(false);
        c3bVar.addView(qk2Var, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        qk2Var.addView(linearLayout, euh.x(-1, -2, 51));
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 20.0f);
        int i = yle.d5;
        textView.setTextColor(yle.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(fj6.M0(2131754182, null));
        linearLayout.addView(textView, euh.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(yle.v0(null, yle.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new jm((byte) 0));
        int i2 = yle.e5;
        textView2.setLinkTextColor(yle.v0(null, i2, false));
        textView2.setText(fj6.a0(null, null, 2131754195, lj0Var.b, Integer.valueOf(lj0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, euh.t(-2, -2, 49, 23, 0, 23, 5));
        String str = lj0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(yle.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new jm((byte) 0));
            textView3.setLinkTextColor(yle.v0(null, i2, false));
            textView3.setText(oz3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            ex7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, euh.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 83);
        layoutParams.bottomMargin = nm.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(yle.v0(null, yle.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        c3bVar.addView(view, layoutParams);
        w61 w61Var = new w61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            w61Var.i(fj6.a0(null, null, 2131754178, new Object[0]), false, true);
            w61Var.setOnClickListener(new hge(this, g, (byte) 11));
        } else {
            w61Var.i(fj6.a0(null, null, 2131754180, new Object[0]), false, true);
            w61Var.setOnClickListener(new View.OnClickListener(this) {
                public final g9f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    g9f g9fVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            oj0.e().b(false);
                            g9fVar.dismiss();
                            return;
                        default:
                            g9fVar.dismiss();
                            return;
                    }
                }
            });
        }
        c3bVar.addView(w61Var, euh.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        w61 w61Var2 = new w61(null, context, false);
        w61Var2.i(fj6.M0(2131754177, null), false, true);
        w61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final g9f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g9f g9fVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        oj0.e().b(false);
                        g9fVar.dismiss();
                        return;
                    default:
                        g9fVar.dismiss();
                        return;
                }
            }
        });
        c3bVar.addView(w61Var2, euh.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void A0() {
        LinearLayout linearLayout = this.o1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - nm.M(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - nm.M(113.0f))) {
            z0(false);
        } else {
            z0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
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
        this.m1.addListener(new uqa(this, z, (byte) 10));
        this.m1.start();
    }
}
