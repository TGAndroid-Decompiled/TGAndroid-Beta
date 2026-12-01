package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class nga extends LinearLayout implements vsb {
    public final ysb a;
    public final x87 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public nga(Context context, ysb ysbVar) {
        super(context);
        this.n = true;
        this.a = ysbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        x87 x87Var = new x87((byte) 1);
        this.b = x87Var;
        frameLayout.setBackground(x87Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, uxe.e(24, 24, 17));
        LinearLayout i = mm9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = yo8.m(i, textView, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = yo8.m(i, m, uxe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (ve6.a0) {
            addView(m2, uxe.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, uxe.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, uxe.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, uxe.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, uxe.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, uxe.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.n6));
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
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
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.e.setTextColor(ctb.v0(i, ysbVar));
        this.f.setTextColor(ctb.v0(ctb.y6, ysbVar));
        this.h.setTextColor(ctb.v0(ctb.n6, ysbVar));
        if (this.n && (ysbVar == null ? ctb.I.o() : ysbVar.b())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
