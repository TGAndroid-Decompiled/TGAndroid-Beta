package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class jfa extends LinearLayout implements qrb {
    public final trb a;
    public final w77 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public jfa(Context context, trb trbVar) {
        super(context);
        this.n = true;
        this.a = trbVar;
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
        LinearLayout i = jl9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = tn8.m(i, textView, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = tn8.m(i, m, rwe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (xd6.a0) {
            addView(m2, rwe.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, rwe.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, rwe.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, rwe.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, rwe.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, rwe.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.n6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.r) {
            f = 60.0f;
        } else {
            f = 50.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        int i;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        } else {
            i = 8;
        }
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i = xrb.G6;
        trb trbVar = this.a;
        this.e.setTextColor(xrb.v0(i, trbVar));
        this.f.setTextColor(xrb.v0(xrb.y6, trbVar));
        this.h.setTextColor(xrb.v0(xrb.n6, trbVar));
        if (this.n && (trbVar == null ? xrb.I.o() : trbVar.a())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
