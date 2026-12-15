package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class vq2 extends LinearLayout implements xxb {
    public final ayb a;
    public final yb7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public vq2(ayb aybVar, Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.a = aybVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        yb7 yb7Var = new yb7((byte) 1);
        this.b = yb7Var;
        frameLayout.setBackground(yb7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, j3f.e(24, 24, 17));
        LinearLayout i5 = qs9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = dt8.m(i5, textView, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(bm.M(20.66f));
        m.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (ii6.a0) {
            addView(m, j3f.j(13.33f, 0.0f));
            if (z) {
                i3 = 12;
            } else {
                i3 = 16;
            }
            addView(i5, j3f.q(0, -2, 1.0f, 23, 20, 0, i3, 0));
            if (z) {
                i4 = 9;
            } else {
                i4 = 14;
            }
            addView(frameLayout, j3f.t(28, 28, 21, 0, 0, i4, 0));
        } else {
            if (z) {
                i = 9;
            } else {
                i = 14;
            }
            addView(frameLayout, j3f.t(28, 28, 19, i, 0, 0, 0));
            if (z) {
                i2 = 12;
            } else {
                i2 = 16;
            }
            addView(i5, j3f.q(0, -2, 1.0f, 23, i2, 0, 20, 0));
            addView(m, j3f.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        int i4;
        float f;
        if (i3 != 0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        this.c.setVisibility(i4);
        if (i3 == 0) {
            f = bm.M(2.0f);
        } else {
            f = 0.0f;
        }
        this.e.setTranslationX(f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.O8));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.h) {
            f = 44.0f;
        } else {
            f = 50.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }

    public void setTitle(CharSequence charSequence) {
        this.e.setText(charSequence);
    }

    public void setUnreadMode(boolean z) {
        float f;
        Typeface typeface;
        int i;
        if (this.n != z) {
            this.n = z;
            if (z) {
                f = 13.0f;
            } else {
                f = 16.0f;
            }
            TextView textView = this.f;
            textView.setTextSize(1, f);
            ShapeDrawable shapeDrawable = null;
            if (z) {
                typeface = bm.o();
            } else {
                typeface = null;
            }
            textView.setTypeface(typeface);
            if (z) {
                i = eyb.Q8;
            } else {
                i = eyb.h6;
            }
            ayb aybVar = this.a;
            gzb.X(textView, i, aybVar);
            if (z) {
                shapeDrawable = eyb.Y(bm.M(10.33f), eyb.u0(eyb.O8, aybVar));
            }
            textView.setBackground(shapeDrawable);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        } else {
            i = 8;
        }
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i;
        ShapeDrawable shapeDrawable;
        boolean o;
        int i2 = eyb.A6;
        ayb aybVar = this.a;
        this.e.setTextColor(eyb.u0(i2, aybVar));
        if (this.n) {
            i = eyb.Q8;
        } else {
            i = eyb.h6;
        }
        int u0 = eyb.u0(i, aybVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        if (this.n) {
            shapeDrawable = eyb.Y(bm.M(10.33f), eyb.u0(eyb.O8, aybVar));
        } else {
            shapeDrawable = null;
        }
        textView.setBackground(shapeDrawable);
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        this.b.b = o;
    }
}
