package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public class vgc extends FrameLayout implements h0c {
    public final k0c a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final yi2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public vgc(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), bm.M(12.0f), bm.M(20.0f), bm.M(6.0f));
        LinearLayout i = nu9.i(context, 0);
        addView(i, o6f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.r1("fonts/rextrabold.ttf"));
        i.addView(textView, o6f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        cdf.a(linearLayout);
        i.addView(linearLayout, o6f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, o6f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, o6f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(bm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.r1("fonts/rextrabold.ttf"));
        i.addView(textView3, o6f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(bm.M(4.0f), bm.M(3.0f), bm.M(4.0f), bm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        yi2 yi2Var = new yi2(20, k0cVar, context);
        this.n = yi2Var;
        yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, o6f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        xu2.s(textView4, p0c.d5, k0cVar, 1, 14.0f);
        textView4.setText(wi6.M0(2131754992, null));
        linearLayout2.addView(textView4, o6f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, o6f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        cdf.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(bm.M(6.0f), bm.M(3.0f), bm.M(6.0f), bm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, o6f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        cdf.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231980);
        linearLayout3.addView(imageView2, o6f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(bm.o());
        textView5.setText(wi6.M0(2131755000, null));
        linearLayout3.addView(textView5, o6f.r(-2, -2, 16));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3) {
        int i;
        boolean z2;
        int i2;
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
        this.e.setText(charSequence3);
        int i3 = 8;
        if (onClickListener != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.f.setVisibility(i);
        LinearLayout linearLayout = this.b;
        linearLayout.setOnClickListener(onClickListener);
        if (onClickListener != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        linearLayout.setClickable(z2);
        this.n.a(z, false);
        if (onClickListener2 != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        LinearLayout linearLayout2 = this.h;
        linearLayout2.setVisibility(i2);
        linearLayout2.setOnClickListener(onClickListener2);
        if (onClickListener3 != null) {
            i3 = 0;
        }
        LinearLayout linearLayout3 = this.r;
        linearLayout3.setVisibility(i3);
        linearLayout3.setOnClickListener(new sub(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void updateColors() {
        tx9 tx9Var;
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.c.setTextColor(p0c.u0(i, k0cVar));
        int i2 = p0c.F6;
        this.d.setTextColor(p0c.u0(i2, k0cVar));
        this.e.setTextColor(p0c.u0(i, k0cVar));
        this.f.setColorFilter(new PorterDuffColorFilter(p0c.u0(i2, k0cVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            tx9Var = p0c.W(p0c.p1(0.1f, p0c.v0(null, i2, false)), bm.M(10.0f), bm.M(10.0f));
        } else {
            tx9Var = null;
        }
        linearLayout.setBackground(tx9Var);
        if (linearLayout.isClickable()) {
            cdf.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(p0c.W(p0c.u0(p0c.c6, k0cVar), 24, 24));
        int i3 = p0c.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(p0c.u0(i3, k0cVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(p0c.u0(i3, k0cVar));
        this.r.setBackground(p0c.W(p0c.p1(0.1f, p0c.u0(i3, k0cVar)), bm.M(8.0f), bm.M(8.0f)));
    }
}
