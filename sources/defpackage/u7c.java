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
public final class u7c extends FrameLayout implements qrb {
    public final trb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final yg2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public u7c(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        setClipToPadding(false);
        setPadding(hl.M(20.0f), hl.M(12.0f), hl.M(20.0f), hl.M(6.0f));
        LinearLayout i = jl9.i(context, 0);
        addView(i, rwe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o1("fonts/rextrabold.ttf"));
        i.addView(textView, rwe.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hl.M(6.0f), hl.M(1.0f), hl.M(2.0f), hl.M(1.0f));
        c3f.a(linearLayout);
        i.addView(linearLayout, rwe.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, rwe.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, rwe.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(hl.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hl.o1("fonts/rextrabold.ttf"));
        i.addView(textView3, rwe.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(hl.M(4.0f), hl.M(3.0f), hl.M(4.0f), hl.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        yg2 yg2Var = new yg2(20, trbVar, context);
        this.n = yg2Var;
        yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
        yg2Var.setDrawUnchecked(true);
        yg2Var.a(false, false);
        yg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yg2Var, rwe.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        se4.x(textView4, xrb.j5, trbVar, 1, 14.0f);
        textView4.setText(xd6.M0(2131754992, null));
        linearLayout2.addView(textView4, rwe.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, rwe.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        c3f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(hl.M(6.0f), hl.M(3.0f), hl.M(6.0f), hl.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, rwe.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        c3f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, rwe.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(hl.o());
        textView5.setText(xd6.M0(2131755000, null));
        linearLayout3.addView(textView5, rwe.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        hf0 hf0Var;
        int i = xrb.G6;
        trb trbVar = this.a;
        this.c.setTextColor(xrb.v0(i, trbVar));
        int i2 = xrb.L6;
        this.d.setTextColor(xrb.v0(i2, trbVar));
        this.e.setTextColor(xrb.v0(i, trbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(xrb.v0(i2, trbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            hf0Var = xrb.Y(xrb.p1(0.1f, xrb.w0(null, i2, false)), hl.M(10.0f), hl.M(10.0f));
        } else {
            hf0Var = null;
        }
        linearLayout.setBackground(hf0Var);
        if (linearLayout.isClickable()) {
            c3f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(xrb.Y(xrb.v0(xrb.i6, trbVar), 24, 24));
        int i3 = xrb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(xrb.v0(i3, trbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(xrb.v0(i3, trbVar));
        this.r.setBackground(xrb.Y(xrb.p1(0.1f, xrb.v0(i3, trbVar)), hl.M(8.0f), hl.M(8.0f)));
    }
}
