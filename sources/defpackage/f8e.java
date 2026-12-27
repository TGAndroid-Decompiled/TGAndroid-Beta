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
public class f8e extends FrameLayout implements hrd {
    public final krd a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final wk2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public f8e(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setClipToPadding(false);
        setPadding(an.M(20.0f), an.M(12.0f), an.M(20.0f), an.M(6.0f));
        LinearLayout j = de9.j(context, 0);
        addView(j, tzg.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.r1("fonts/rextrabold.ttf"));
        j.addView(textView, tzg.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(an.M(6.0f), an.M(1.0f), an.M(2.0f), an.M(1.0f));
        m6h.a(linearLayout);
        j.addView(linearLayout, tzg.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, tzg.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230877);
        linearLayout.addView(imageView, tzg.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(an.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.r1("fonts/rextrabold.ttf"));
        j.addView(textView3, tzg.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(an.M(4.0f), an.M(3.0f), an.M(4.0f), an.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        wk2 wk2Var = new wk2(20, krdVar, context);
        this.n = wk2Var;
        wk2Var.b(ord.b7, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(false, false);
        wk2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(wk2Var, tzg.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        kl4.w(textView4, ord.d5, krdVar, 1, 14.0f);
        textView4.setText(qo6.M0(2131754992, null));
        linearLayout2.addView(textView4, tzg.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, tzg.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        m6h.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(an.M(6.0f), an.M(3.0f), an.M(6.0f), an.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, tzg.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        m6h.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231981);
        linearLayout3.addView(imageView2, tzg.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(an.o());
        textView5.setText(qo6.M0(2131755000, null));
        linearLayout3.addView(textView5, tzg.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new tld(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public void updateColors() {
        e4a e4aVar;
        int i = ord.A6;
        krd krdVar = this.a;
        this.c.setTextColor(ord.u0(i, krdVar));
        int i2 = ord.F6;
        this.d.setTextColor(ord.u0(i2, krdVar));
        this.e.setTextColor(ord.u0(i, krdVar));
        this.f.setColorFilter(new PorterDuffColorFilter(ord.u0(i2, krdVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            e4aVar = ord.W(ord.q1(0.1f, ord.v0(null, i2, false)), an.M(10.0f), an.M(10.0f));
        } else {
            e4aVar = null;
        }
        linearLayout.setBackground(e4aVar);
        if (linearLayout.isClickable()) {
            m6h.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(ord.W(ord.u0(ord.c6, krdVar), 24, 24));
        int i3 = ord.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(ord.u0(i3, krdVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(ord.u0(i3, krdVar));
        this.r.setBackground(ord.W(ord.q1(0.1f, ord.u0(i3, krdVar)), an.M(8.0f), an.M(8.0f)));
    }
}
