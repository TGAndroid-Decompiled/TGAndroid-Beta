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
public class dze extends FrameLayout implements tie {
    public final wie a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final ji2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public dze(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        setClipToPadding(false);
        setPadding(nm.M(20.0f), nm.M(12.0f), nm.M(20.0f), nm.M(6.0f));
        LinearLayout j = g59.j(context, 0);
        addView(j, nqh.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.r1("fonts/rextrabold.ttf"));
        j.addView(textView, nqh.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(nm.M(6.0f), nm.M(1.0f), nm.M(2.0f), nm.M(1.0f));
        cxh.a(linearLayout);
        j.addView(linearLayout, nqh.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, nqh.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230877);
        linearLayout.addView(imageView, nqh.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(nm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.r1("fonts/rextrabold.ttf"));
        j.addView(textView3, nqh.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(nm.M(4.0f), nm.M(3.0f), nm.M(4.0f), nm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        ji2 ji2Var = new ji2(20, wieVar, context);
        this.n = ji2Var;
        ji2Var.b(aje.b7, aje.d7, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(false, false);
        ji2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ji2Var, nqh.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        rh4.w(textView4, aje.d5, wieVar, 1, 14.0f);
        textView4.setText(ki6.M0(2131754992, null));
        linearLayout2.addView(textView4, nqh.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, nqh.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        cxh.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(nm.M(6.0f), nm.M(3.0f), nm.M(6.0f), nm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        cxh.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231981);
        linearLayout3.addView(imageView2, nqh.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(nm.o());
        textView5.setText(ki6.M0(2131755000, null));
        linearLayout3.addView(textView5, nqh.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new lde(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public void updateColors() {
        wu9 wu9Var;
        int i = aje.A6;
        wie wieVar = this.a;
        this.c.setTextColor(aje.u0(i, wieVar));
        int i2 = aje.F6;
        this.d.setTextColor(aje.u0(i2, wieVar));
        this.e.setTextColor(aje.u0(i, wieVar));
        this.f.setColorFilter(new PorterDuffColorFilter(aje.u0(i2, wieVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            wu9Var = aje.W(aje.q1(0.1f, aje.v0(null, i2, false)), nm.M(10.0f), nm.M(10.0f));
        } else {
            wu9Var = null;
        }
        linearLayout.setBackground(wu9Var);
        if (linearLayout.isClickable()) {
            cxh.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(aje.W(aje.u0(aje.c6, wieVar), 24, 24));
        int i3 = aje.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(aje.u0(i3, wieVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(aje.u0(i3, wieVar));
        this.r.setBackground(aje.W(aje.q1(0.1f, aje.u0(i3, wieVar)), nm.M(8.0f), nm.M(8.0f)));
    }
}
