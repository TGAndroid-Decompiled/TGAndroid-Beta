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
public class eec extends FrameLayout implements xxb {
    public final ayb a;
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

    public eec(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), bm.M(12.0f), bm.M(20.0f), bm.M(6.0f));
        LinearLayout i = qs9.i(context, 0);
        addView(i, j3f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        i.addView(textView, j3f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        t9f.a(linearLayout);
        i.addView(linearLayout, j3f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, j3f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, j3f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(bm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        i.addView(textView3, j3f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(bm.M(4.0f), bm.M(3.0f), bm.M(4.0f), bm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        yi2 yi2Var = new yi2(20, aybVar, context);
        this.n = yi2Var;
        yi2Var.b(eyb.b7, eyb.d7, eyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, j3f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        zu2.s(textView4, eyb.d5, aybVar, 1, 14.0f);
        textView4.setText(ii6.M0(2131754992, null));
        linearLayout2.addView(textView4, j3f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, j3f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        t9f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(bm.M(6.0f), bm.M(3.0f), bm.M(6.0f), bm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, j3f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        t9f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231976);
        linearLayout3.addView(imageView2, j3f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(bm.o());
        textView5.setText(ii6.M0(2131755000, null));
        linearLayout3.addView(textView5, j3f.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new jsb(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public void updateColors() {
        xv9 xv9Var;
        int i = eyb.A6;
        ayb aybVar = this.a;
        this.c.setTextColor(eyb.u0(i, aybVar));
        int i2 = eyb.F6;
        this.d.setTextColor(eyb.u0(i2, aybVar));
        this.e.setTextColor(eyb.u0(i, aybVar));
        this.f.setColorFilter(new PorterDuffColorFilter(eyb.u0(i2, aybVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            xv9Var = eyb.V(eyb.p1(0.1f, eyb.v0(null, i2, false)), bm.M(10.0f), bm.M(10.0f));
        } else {
            xv9Var = null;
        }
        linearLayout.setBackground(xv9Var);
        if (linearLayout.isClickable()) {
            t9f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(eyb.V(eyb.u0(eyb.c6, aybVar), 24, 24));
        int i3 = eyb.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(eyb.u0(i3, aybVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(eyb.u0(i3, aybVar));
        this.r.setBackground(eyb.V(eyb.p1(0.1f, eyb.u0(i3, aybVar)), bm.M(8.0f), bm.M(8.0f)));
    }
}
