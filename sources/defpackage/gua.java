package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class gua extends LinearLayout implements hrd {
    public final krd a;
    public final si7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public gua(Context context, krd krdVar) {
        super(context);
        this.n = true;
        this.a = krdVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        si7 si7Var = new si7((byte) 1);
        this.b = si7Var;
        frameLayout.setBackground(si7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, tzg.e(24, 24, 17));
        LinearLayout j = de9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = de9.l(j, textView, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setTextSize(1, 13.0f);
        TextView l2 = de9.l(j, l, tzg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = l2;
        l2.setTextSize(1, 16.0f);
        if (qo6.a0) {
            addView(l2, tzg.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, tzg.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, tzg.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, tzg.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, tzg.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(l2, tzg.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.h6));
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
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
        int i = ord.A6;
        krd krdVar = this.a;
        this.e.setTextColor(ord.u0(i, krdVar));
        this.f.setTextColor(ord.u0(ord.s6, krdVar));
        this.h.setTextColor(ord.u0(ord.h6, krdVar));
        if (this.n && (krdVar == null ? ord.I.o() : krdVar.a())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
