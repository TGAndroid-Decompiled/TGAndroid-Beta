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
    public final ei2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public u9c(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setClipToPadding(false);
        setPadding(pl.M(20.0f), pl.M(12.0f), pl.M(20.0f), pl.M(6.0f));
        LinearLayout i = ep9.i(context, 0);
        addView(i, sye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.p1("fonts/rextrabold.ttf"));
        i.addView(textView, sye.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(pl.M(6.0f), pl.M(1.0f), pl.M(2.0f), pl.M(1.0f));
        d5f.a(linearLayout);
        i.addView(linearLayout, sye.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.p1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, sye.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, sye.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(pl.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pl.p1("fonts/rextrabold.ttf"));
        i.addView(textView3, sye.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(pl.M(4.0f), pl.M(3.0f), pl.M(4.0f), pl.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        ei2 ei2Var = new ei2(20, stbVar, context);
        this.n = ei2Var;
        ei2Var.b(wtb.h7, wtb.j7, wtb.k7);
        ei2Var.setDrawUnchecked(true);
        ei2Var.a(false, false);
        ei2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ei2Var, sye.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        zt2.t(textView4, wtb.j5, stbVar, 1, 14.0f);
        textView4.setText(qf6.M0(2131754992, null));
        linearLayout2.addView(textView4, sye.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, sye.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        d5f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(pl.M(6.0f), pl.M(3.0f), pl.M(6.0f), pl.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        d5f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, sye.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(pl.o());
        textView5.setText(qf6.M0(2131755000, null));
        linearLayout3.addView(textView5, sye.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        fg0 fg0Var;
        int i = wtb.G6;
        stb stbVar = this.a;
        this.c.setTextColor(wtb.v0(i, stbVar));
        int i2 = wtb.L6;
        this.d.setTextColor(wtb.v0(i2, stbVar));
        this.e.setTextColor(wtb.v0(i, stbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(wtb.v0(i2, stbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            fg0Var = wtb.Y(wtb.p1(0.1f, wtb.w0(null, i2, false)), pl.M(10.0f), pl.M(10.0f));
        } else {
            fg0Var = null;
        }
        linearLayout.setBackground(fg0Var);
        if (linearLayout.isClickable()) {
            d5f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(wtb.Y(wtb.v0(wtb.i6, stbVar), 24, 24));
        int i3 = wtb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(wtb.v0(i3, stbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(wtb.v0(i3, stbVar));
        this.r.setBackground(wtb.Y(wtb.p1(0.1f, wtb.v0(i3, stbVar)), pl.M(8.0f), pl.M(8.0f)));
    }
}
