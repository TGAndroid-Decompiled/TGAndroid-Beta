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
public final class b9c extends FrameLayout implements xsb {
    public final atb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final qh2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public b9c(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), gl.M(12.0f), gl.M(20.0f), gl.M(6.0f));
        LinearLayout i = nm9.i(context, 0);
        addView(i, vxe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        i.addView(textView, vxe.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(gl.M(6.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        g4f.a(linearLayout);
        i.addView(linearLayout, vxe.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, vxe.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, vxe.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(gl.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        i.addView(textView3, vxe.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(gl.M(4.0f), gl.M(3.0f), gl.M(4.0f), gl.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        qh2 qh2Var = new qh2(20, atbVar, context);
        this.n = qh2Var;
        qh2Var.b(etb.h7, etb.j7, etb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(qh2Var, vxe.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        nf4.x(textView4, etb.j5, atbVar, 1, 14.0f);
        textView4.setText(ue6.M0(2131754992, null));
        linearLayout2.addView(textView4, vxe.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, vxe.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        g4f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(gl.M(6.0f), gl.M(3.0f), gl.M(6.0f), gl.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, vxe.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        g4f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, vxe.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(gl.o());
        textView5.setText(ue6.M0(2131755000, null));
        linearLayout3.addView(textView5, vxe.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        rf0 rf0Var;
        int i = etb.G6;
        atb atbVar = this.a;
        this.c.setTextColor(etb.v0(i, atbVar));
        int i2 = etb.L6;
        this.d.setTextColor(etb.v0(i2, atbVar));
        this.e.setTextColor(etb.v0(i, atbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(etb.v0(i2, atbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            rf0Var = etb.Y(etb.p1(0.1f, etb.w0(null, i2, false)), gl.M(10.0f), gl.M(10.0f));
        } else {
            rf0Var = null;
        }
        linearLayout.setBackground(rf0Var);
        if (linearLayout.isClickable()) {
            g4f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(etb.Y(etb.v0(etb.i6, atbVar), 24, 24));
        int i3 = etb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(etb.v0(i3, atbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(etb.v0(i3, atbVar));
        this.r.setBackground(etb.Y(etb.p1(0.1f, etb.v0(i3, atbVar)), gl.M(8.0f), gl.M(8.0f)));
    }
}
