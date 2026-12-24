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
public class apc extends FrameLayout implements e8c {
    public final h8c a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final fl2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public apc(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        setClipToPadding(false);
        setPadding(cn.M(20.0f), cn.M(12.0f), cn.M(20.0f), cn.M(6.0f));
        LinearLayout j = dg9.j(context, 0);
        addView(j, mgf.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.r1("fonts/rextrabold.ttf"));
        j.addView(textView, mgf.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(cn.M(6.0f), cn.M(1.0f), cn.M(2.0f), cn.M(1.0f));
        anf.a(linearLayout);
        j.addView(linearLayout, mgf.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.r1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, mgf.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230877);
        linearLayout.addView(imageView, mgf.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(cn.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.r1("fonts/rextrabold.ttf"));
        j.addView(textView3, mgf.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(cn.M(4.0f), cn.M(3.0f), cn.M(4.0f), cn.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        fl2 fl2Var = new fl2(20, h8cVar, context);
        this.n = fl2Var;
        fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(false, false);
        fl2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(fl2Var, mgf.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        rl4.w(textView4, l8c.d5, h8cVar, 1, 14.0f);
        textView4.setText(xo6.M0(2131754992, null));
        linearLayout2.addView(textView4, mgf.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, mgf.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        anf.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(cn.M(6.0f), cn.M(3.0f), cn.M(6.0f), cn.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, mgf.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        anf.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231981);
        linearLayout3.addView(imageView2, mgf.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(cn.o());
        textView5.setText(xo6.M0(2131755000, null));
        linearLayout3.addView(textView5, mgf.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new o2c(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void updateColors() {
        l4a l4aVar;
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.c.setTextColor(l8c.u0(i, h8cVar));
        int i2 = l8c.F6;
        this.d.setTextColor(l8c.u0(i2, h8cVar));
        this.e.setTextColor(l8c.u0(i, h8cVar));
        this.f.setColorFilter(new PorterDuffColorFilter(l8c.u0(i2, h8cVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            l4aVar = l8c.W(l8c.q1(0.1f, l8c.v0(null, i2, false)), cn.M(10.0f), cn.M(10.0f));
        } else {
            l4aVar = null;
        }
        linearLayout.setBackground(l4aVar);
        if (linearLayout.isClickable()) {
            anf.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(l8c.W(l8c.u0(l8c.c6, h8cVar), 24, 24));
        int i3 = l8c.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(l8c.u0(i3, h8cVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(l8c.u0(i3, h8cVar));
        this.r.setBackground(l8c.W(l8c.q1(0.1f, l8c.u0(i3, h8cVar)), cn.M(8.0f), cn.M(8.0f)));
    }
}
