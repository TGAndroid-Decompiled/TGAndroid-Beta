package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ota extends LinearLayout implements w6c {
    public final z6c a;
    public final ni7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public ota(Context context, z6c z6cVar) {
        super(context);
        this.n = true;
        this.a = z6cVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ni7 ni7Var = new ni7((byte) 1);
        this.b = ni7Var;
        frameLayout.setBackground(ni7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, eff.e(24, 24, 17));
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = hd9.l(j, textView, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setTextSize(1, 13.0f);
        TextView l2 = hd9.l(j, l, eff.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = l2;
        l2.setTextSize(1, 16.0f);
        if (uo6.a0) {
            addView(l2, eff.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, eff.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, eff.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, eff.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, eff.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(l2, eff.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.h6));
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
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.e.setTextColor(d7c.u0(i, z6cVar));
        this.f.setTextColor(d7c.u0(d7c.s6, z6cVar));
        this.h.setTextColor(d7c.u0(d7c.h6, z6cVar));
        if (this.n && (z6cVar == null ? d7c.I.o() : z6cVar.a())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
