package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class jea extends LinearLayout implements tqb {
    public final wqb a;
    public final o77 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public jea(Context context, wqb wqbVar) {
        super(context);
        this.n = true;
        this.a = wqbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        o77 o77Var = new o77((byte) 1);
        this.b = o77Var;
        frameLayout.setBackground(o77Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, dve.e(24, 24, 17));
        LinearLayout j = mk9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = um8.m(j, textView, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = um8.m(j, m, dve.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (nd6.a0) {
            addView(m2, dve.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, dve.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, dve.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, dve.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, dve.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, dve.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.n6));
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(f), 1073741824));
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
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.e.setTextColor(brb.v0(i, wqbVar));
        this.f.setTextColor(brb.v0(brb.y6, wqbVar));
        this.h.setTextColor(brb.v0(brb.n6, wqbVar));
        if (this.n && (wqbVar == null ? brb.I.o() : wqbVar.a())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
