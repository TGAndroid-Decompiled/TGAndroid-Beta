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
public final class uo2 extends LinearLayout implements qrb {
    public final trb a;
    public final w77 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public uo2(trb trbVar, Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.a = trbVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        w77 w77Var = new w77((byte) 1);
        this.b = w77Var;
        frameLayout.setBackground(w77Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, rwe.e(24, 24, 17));
        LinearLayout i5 = jl9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = tn8.m(i5, textView, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(hl.M(20.66f));
        m.setPadding(hl.M(6.33f), 0, hl.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (xd6.a0) {
            addView(m, rwe.j(13.33f, 0.0f));
            if (z) {
                i3 = 12;
            } else {
                i3 = 16;
            }
            addView(i5, rwe.q(0, -2, 1.0f, 23, 20, 0, i3, 0));
            if (z) {
                i4 = 9;
            } else {
                i4 = 14;
            }
            addView(frameLayout, rwe.t(28, 28, 21, 0, 0, i4, 0));
        } else {
            if (z) {
                i = 9;
            } else {
                i = 14;
            }
            addView(frameLayout, rwe.t(28, 28, 19, i, 0, 0, 0));
            if (z) {
                i2 = 12;
            } else {
                i2 = 16;
            }
            addView(i5, rwe.q(0, -2, 1.0f, 23, i2, 0, 20, 0));
            addView(m, rwe.j(0.0f, 13.33f));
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
            f = hl.M(2.0f);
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
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.U8));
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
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
                typeface = hl.o();
            } else {
                typeface = null;
            }
            textView.setTypeface(typeface);
            if (z) {
                i = xrb.W8;
            } else {
                i = xrb.n6;
            }
            trb trbVar = this.a;
            vsb.X(textView, i, trbVar);
            if (z) {
                shapeDrawable = xrb.b0(hl.M(10.33f), xrb.v0(xrb.U8, trbVar));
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
        int i2 = xrb.G6;
        trb trbVar = this.a;
        this.e.setTextColor(xrb.v0(i2, trbVar));
        if (this.n) {
            i = xrb.W8;
        } else {
            i = xrb.n6;
        }
        int v0 = xrb.v0(i, trbVar);
        TextView textView = this.f;
        textView.setTextColor(v0);
        if (this.n) {
            shapeDrawable = xrb.b0(hl.M(10.33f), xrb.v0(xrb.U8, trbVar));
        } else {
            shapeDrawable = null;
        }
        textView.setBackground(shapeDrawable);
        if (trbVar != null) {
            o = trbVar.a();
        } else {
            o = xrb.I.o();
        }
        this.b.b = o;
    }
}
