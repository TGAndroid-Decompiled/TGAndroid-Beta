package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class dha extends LinearLayout implements ptb {
    public final stb a;
    public final q97 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public dha(Context context, stb stbVar) {
        super(context);
        this.n = true;
        this.a = stbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        q97 q97Var = new q97((byte) 1);
        this.b = q97Var;
        frameLayout.setBackground(q97Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, tye.e(24, 24, 17));
        LinearLayout j = dn9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = op8.m(j, textView, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = op8.m(j, m, tye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (pf6.a0) {
            addView(m2, tye.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, tye.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, tye.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, tye.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, tye.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, tye.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.n6));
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(f), 1073741824));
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
        int i = xtb.G6;
        stb stbVar = this.a;
        this.e.setTextColor(xtb.v0(i, stbVar));
        this.f.setTextColor(xtb.v0(xtb.y6, stbVar));
        this.h.setTextColor(xtb.v0(xtb.n6, stbVar));
        if (this.n && (stbVar == null ? xtb.I.o() : stbVar.b())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
