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
public final class u9c extends FrameLayout implements ptb {
    public final stb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final di2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public u9c(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setClipToPadding(false);
        setPadding(ol.M(20.0f), ol.M(12.0f), ol.M(20.0f), ol.M(6.0f));
        LinearLayout j = dn9.j(context, 0);
        addView(j, tye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o1("fonts/rextrabold.ttf"));
        j.addView(textView, tye.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ol.M(6.0f), ol.M(1.0f), ol.M(2.0f), ol.M(1.0f));
        e5f.a(linearLayout);
        j.addView(linearLayout, tye.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, tye.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, tye.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(ol.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ol.o1("fonts/rextrabold.ttf"));
        j.addView(textView3, tye.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(ol.M(4.0f), ol.M(3.0f), ol.M(4.0f), ol.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        di2 di2Var = new di2(20, stbVar, context);
        this.n = di2Var;
        di2Var.b(xtb.h7, xtb.j7, xtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(di2Var, tye.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        jg4.w(textView4, xtb.j5, stbVar, 1, 14.0f);
        textView4.setText(pf6.M0(2131754992, null));
        linearLayout2.addView(textView4, tye.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, tye.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        e5f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(ol.M(6.0f), ol.M(3.0f), ol.M(6.0f), ol.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, tye.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        e5f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, tye.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(ol.o());
        textView5.setText(pf6.M0(2131755000, null));
        linearLayout3.addView(textView5, tye.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        eg0 eg0Var;
        int i = xtb.G6;
        stb stbVar = this.a;
        this.c.setTextColor(xtb.v0(i, stbVar));
        int i2 = xtb.L6;
        this.d.setTextColor(xtb.v0(i2, stbVar));
        this.e.setTextColor(xtb.v0(i, stbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(xtb.v0(i2, stbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            eg0Var = xtb.Y(xtb.p1(0.1f, xtb.w0(null, i2, false)), ol.M(10.0f), ol.M(10.0f));
        } else {
            eg0Var = null;
        }
        linearLayout.setBackground(eg0Var);
        if (linearLayout.isClickable()) {
            e5f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(xtb.Y(xtb.v0(xtb.i6, stbVar), 24, 24));
        int i3 = xtb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(xtb.v0(i3, stbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(xtb.v0(i3, stbVar));
        this.r.setBackground(xtb.Y(xtb.p1(0.1f, xtb.v0(i3, stbVar)), ol.M(8.0f), ol.M(8.0f)));
    }
}
