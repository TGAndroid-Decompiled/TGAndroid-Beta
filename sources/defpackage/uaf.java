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
public class uaf extends FrameLayout implements tue {
    public final wue a;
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

    public uaf(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setClipToPadding(false);
        setPadding(pm.M(20.0f), pm.M(12.0f), pm.M(20.0f), pm.M(6.0f));
        LinearLayout j = dd8.j(context, 0);
        addView(j, g2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.r1("fonts/rextrabold.ttf"));
        j.addView(textView, g2i.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(pm.M(6.0f), pm.M(1.0f), pm.M(2.0f), pm.M(1.0f));
        u8i.a(linearLayout);
        j.addView(linearLayout, g2i.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, g2i.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230877);
        linearLayout.addView(imageView, g2i.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(pm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.r1("fonts/rextrabold.ttf"));
        j.addView(textView3, g2i.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(pm.M(4.0f), pm.M(3.0f), pm.M(4.0f), pm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        xg2 xg2Var = new xg2(20, wueVar, context);
        this.n = xg2Var;
        xg2Var.b(ave.b7, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(xg2Var, g2i.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        of4.x(textView4, ave.d5, wueVar, 1, 14.0f);
        textView4.setText(rf6.M0(2131754992, null));
        linearLayout2.addView(textView4, g2i.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, g2i.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        u8i.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(pm.M(6.0f), pm.M(3.0f), pm.M(6.0f), pm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        u8i.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231981);
        linearLayout3.addView(imageView2, g2i.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(pm.o());
        textView5.setText(rf6.M0(2131755000, null));
        linearLayout3.addView(textView5, g2i.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new kpe(this, onClickListener3, (byte) 6));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void updateColors() {
        rq9 rq9Var;
        int i = ave.A6;
        wue wueVar = this.a;
        this.c.setTextColor(ave.u0(i, wueVar));
        int i2 = ave.F6;
        this.d.setTextColor(ave.u0(i2, wueVar));
        this.e.setTextColor(ave.u0(i, wueVar));
        this.f.setColorFilter(new PorterDuffColorFilter(ave.u0(i2, wueVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            rq9Var = ave.W(ave.q1(0.1f, ave.v0(null, i2, false)), pm.M(10.0f), pm.M(10.0f));
        } else {
            rq9Var = null;
        }
        linearLayout.setBackground(rq9Var);
        if (linearLayout.isClickable()) {
            u8i.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(ave.W(ave.u0(ave.c6, wueVar), 24, 24));
        int i3 = ave.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(ave.u0(i3, wueVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(ave.u0(i3, wueVar));
        this.r.setBackground(ave.W(ave.q1(0.1f, ave.u0(i3, wueVar)), pm.M(8.0f), pm.M(8.0f)));
    }
}
