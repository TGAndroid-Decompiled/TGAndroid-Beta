package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class cha extends LinearLayout implements otb {
    public final rtb a;
    public final p97 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public cha(Context context, rtb rtbVar) {
        super(context);
        this.n = true;
        this.a = rtbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        p97 p97Var = new p97((byte) 1);
        this.b = p97Var;
        frameLayout.setBackground(p97Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, sye.e(24, 24, 17));
        LinearLayout j = cn9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = np8.m(j, textView, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = np8.m(j, m, sye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (of6.a0) {
            addView(m2, sye.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, sye.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, sye.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, sye.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, sye.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, sye.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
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
        int i = wtb.G6;
        rtb rtbVar = this.a;
        this.e.setTextColor(wtb.v0(i, rtbVar));
        this.f.setTextColor(wtb.v0(wtb.y6, rtbVar));
        this.h.setTextColor(wtb.v0(wtb.n6, rtbVar));
        if (this.n && (rtbVar == null ? wtb.I.o() : rtbVar.b())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
