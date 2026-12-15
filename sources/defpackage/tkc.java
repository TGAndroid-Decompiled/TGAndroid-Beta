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
public final class tkc extends vy0 {
    public final Drawable h1;
    public final skc i1;
    public AnimatorSet j1;
    public final View k1;
    public final LinearLayout l1;
    public int m1;
    public final int[] n1;

    public tkc(Context context, vi0 vi0Var) {
        super(context, false);
        this.n1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.t0 = false;
        this.u0 = false;
        Drawable e = o40.e(context, 2131232755);
        this.h1 = e;
        e.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.b5, false), PorterDuff.Mode.MULTIPLY));
        nib nibVar = new nib((byte) 7, context, this);
        nibVar.setWillNotDraw(false);
        this.b = nibVar;
        skc skcVar = new skc(this, context);
        this.i1 = skcVar;
        skcVar.setFillViewport(true);
        skcVar.setWillNotDraw(false);
        skcVar.setClipToPadding(false);
        skcVar.setVerticalScrollBarEnabled(false);
        nibVar.addView(skcVar, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.l1 = linearLayout;
        linearLayout.setOrientation(1);
        skcVar.addView(linearLayout, l3f.x(-1, -2, 51));
        TextView textView = new TextView(context);
        ft8.w(textView, 1, 20.0f);
        int i = gyb.d5;
        textView.setTextColor(gyb.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(ki6.M0(2131754214, null));
        linearLayout.addView(textView, l3f.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(gyb.v0(null, gyb.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new xl((byte) 0));
        int i2 = gyb.e5;
        textView2.setLinkTextColor(gyb.v0(null, i2, false));
        textView2.setText(ki6.a0(null, null, 2131754227, vi0Var.b, Integer.valueOf(vi0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, l3f.t(-2, -2, 49, 23, 0, 23, 5));
        String str = vi0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(gyb.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new xl((byte) 0));
            textView3.setLinkTextColor(gyb.v0(null, i2, false));
            textView3.setText(ry3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            uv7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, l3f.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 83);
        layoutParams.bottomMargin = bm.M(130.0f);
        View view = new View(context);
        this.k1 = view;
        view.setBackgroundColor(gyb.v0(null, gyb.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        nibVar.addView(view, layoutParams);
        o61 o61Var = new o61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            o61Var.i(ki6.a0(null, null, 2131754210, new Object[0]), false, true);
            o61Var.setOnClickListener(new msb(this, g, (byte) 11));
        } else {
            o61Var.i(ki6.a0(null, null, 2131754212, new Object[0]), false, true);
            o61Var.setOnClickListener(new View.OnClickListener(this) {
                public final tkc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    tkc tkcVar = this.b;
                    switch (b) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            yi0.e().b(false);
                            tkcVar.dismiss();
                            return;
                        default:
                            tkcVar.dismiss();
                            return;
                    }
                }
            });
        }
        nibVar.addView(o61Var, l3f.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        o61 o61Var2 = new o61(null, context, false);
        o61Var2.i(ki6.M0(2131754209, null), false, true);
        o61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final tkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tkc tkcVar = this.b;
                switch (b) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        yi0.e().b(false);
                        tkcVar.dismiss();
                        return;
                    default:
                        tkcVar.dismiss();
                        return;
                }
            }
        });
        nibVar.addView(o61Var2, l3f.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void y0(boolean z) {
        Integer num;
        float f;
        View view = this.k1;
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
        AnimatorSet animatorSet = this.j1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.j1.setDuration(150L);
        this.j1.addListener(new kaa((byte) 12, this, z));
        this.j1.start();
    }

    public final void z0() {
        LinearLayout linearLayout = this.l1;
        View childAt = linearLayout.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - bm.M(24.0f), 0);
        if (linearLayout.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - bm.M(113.0f))) {
            y0(false);
        } else {
            y0(true);
        }
        if (this.m1 != max) {
            this.m1 = max;
            this.i1.invalidate();
        }
    }
}
