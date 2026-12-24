package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class oua extends LinearLayout implements e8c {
    public final h8c a;
    public final bj7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public oua(Context context, h8c h8cVar) {
        super(context);
        this.n = true;
        this.a = h8cVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        bj7 bj7Var = new bj7((byte) 1);
        this.b = bj7Var;
        frameLayout.setBackground(bj7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, mgf.e(24, 24, 17));
        LinearLayout j = dg9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = dg9.l(j, textView, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setTextSize(1, 13.0f);
        TextView l2 = dg9.l(j, l, mgf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = l2;
        l2.setTextSize(1, 16.0f);
        if (xo6.a0) {
            addView(l2, mgf.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, mgf.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, mgf.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, mgf.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, mgf.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(l2, mgf.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.h6));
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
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
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.e.setTextColor(l8c.u0(i, h8cVar));
        this.f.setTextColor(l8c.u0(l8c.s6, h8cVar));
        this.h.setTextColor(l8c.u0(l8c.h6, h8cVar));
        if (this.n && (h8cVar == null ? l8c.I.o() : h8cVar.a())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
