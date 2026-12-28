package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.RadialProgressView;
public final class g64 extends FrameLayout {
    public final wie a;
    public final TextView b;
    public final RadialProgressView c;
    public final sa9 d;
    public boolean e;
    public int f;

    public g64(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        addView(radialProgressView, nqh.c(-2.0f, -2));
        this.c = radialProgressView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        linearLayout.setGravity(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImportantForAccessibility(2);
        imageView.setVisibility(8);
        linearLayout.addView((View) imageView, nqh.t(150, 150, 17, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        cke.X(textView, aje.W6, wieVar);
        g59.p(textView, 1, null, 2131747736);
        linearLayout.addView(textView, nqh.r(-2, -2, 17));
        addView(linearLayout, nqh.c(-2.0f, -2));
        nm.Y3(textView, false, 2.0f, true, false);
        nm.Y3(radialProgressView, false, 1.0f, true, false);
        setOnTouchListener(new q52((byte) 7));
    }

    public final void a(int i, int i2, int i3) {
        int i4;
        if (i != 0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        sa9 sa9Var = this.d;
        sa9Var.setVisibility(i4);
        if (i != 0) {
            sa9Var.f(i, i2, i3, null);
            sa9Var.d();
        }
    }

    public final void b() {
        nm.Y3(this.b, false, 0.9f, true, true);
        nm.Y3(this.c, true, 1.0f, true, true);
    }

    public final void c() {
        nm.Y3(this.b, true, 0.9f, true, true);
        nm.Y3(this.c, false, 1.0f, true, true);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        int paddingTop;
        this.e = true;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = (i5 - childAt.getMeasuredWidth()) / 2;
                int i8 = this.f;
                if (i8 == 2) {
                    measuredHeight = (nm.M(100.0f) - childAt.getMeasuredHeight()) / 2;
                    paddingTop = getPaddingTop();
                } else if (i8 == 1) {
                    measuredHeight = ((i6 / 2) - childAt.getMeasuredHeight()) / 2;
                    paddingTop = getPaddingTop();
                } else {
                    measuredHeight = (i6 - childAt.getMeasuredHeight()) / 2;
                    paddingTop = getPaddingTop();
                }
                int i9 = paddingTop + measuredHeight;
                childAt.layout(measuredWidth, i9, childAt.getMeasuredWidth() + measuredWidth, childAt.getMeasuredHeight() + i9);
            }
        }
        this.e = false;
    }

    @Override
    public final void requestLayout() {
        if (!this.e) {
            super.requestLayout();
        }
    }

    public void setProgressBarColor(int i) {
        RadialProgressView radialProgressView = this.c;
        if (vs8.B(radialProgressView)) {
            radialProgressView.setProgressColor(i);
        }
    }

    public void setShowAtCenter(boolean z) {
        this.f = z ? 1 : 0;
    }

    public void setShowAtTop(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        this.f = i;
    }

    public void setText(String str) {
        this.b.setText(str);
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        cke.q(textView);
        textView.setTextColor(i);
    }

    public void setTextSize(int i) {
        this.b.setTextSize(1, i);
    }

    public void setTopImage(int i) {
        TextView textView = this.b;
        if (i == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (mutate != null) {
            cke.x(this, mutate, aje.W6, this.a, PorterDuff.Mode.MULTIPLY);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(nm.M(1.0f));
    }
}
