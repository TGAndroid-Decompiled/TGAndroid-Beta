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
public final class n6c extends FrameLayout implements hqb {
    public final kqb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final xg2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public n6c(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), gl.M(12.0f), gl.M(20.0f), gl.M(6.0f));
        LinearLayout j = ck9.j(context, 0);
        addView(j, que.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        j.addView(textView, que.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(gl.M(6.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        g1f.a(linearLayout);
        j.addView(linearLayout, que.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, que.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, que.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(gl.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        j.addView(textView3, que.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(gl.M(4.0f), gl.M(3.0f), gl.M(4.0f), gl.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        xg2 xg2Var = new xg2(20, kqbVar, context);
        this.n = xg2Var;
        xg2Var.b(pqb.h7, pqb.j7, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(xg2Var, que.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        me4.w(textView4, pqb.j5, kqbVar, 1, 14.0f);
        textView4.setText(sc6.M0(2131754992, null));
        linearLayout2.addView(textView4, que.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, que.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        g1f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(gl.M(6.0f), gl.M(3.0f), gl.M(6.0f), gl.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, que.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        g1f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, que.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(gl.o());
        textView5.setText(sc6.M0(2131755000, null));
        linearLayout3.addView(textView5, que.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        hf0 hf0Var;
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.c.setTextColor(pqb.v0(i, kqbVar));
        int i2 = pqb.L6;
        this.d.setTextColor(pqb.v0(i2, kqbVar));
        this.e.setTextColor(pqb.v0(i, kqbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(pqb.v0(i2, kqbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            hf0Var = pqb.Y(pqb.p1(0.1f, pqb.w0(null, i2, false)), gl.M(10.0f), gl.M(10.0f));
        } else {
            hf0Var = null;
        }
        linearLayout.setBackground(hf0Var);
        if (linearLayout.isClickable()) {
            g1f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(pqb.Y(pqb.v0(pqb.i6, kqbVar), 24, 24));
        int i3 = pqb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(pqb.v0(i3, kqbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(pqb.v0(i3, kqbVar));
        this.r.setBackground(pqb.Y(pqb.p1(0.1f, pqb.v0(i3, kqbVar)), gl.M(8.0f), gl.M(8.0f)));
    }
}
