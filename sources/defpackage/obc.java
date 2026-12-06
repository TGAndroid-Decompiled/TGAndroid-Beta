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
public class obc extends FrameLayout implements kvb {
    public final nvb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final ii2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public obc(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        setClipToPadding(false);
        setPadding(ul.M(20.0f), ul.M(12.0f), ul.M(20.0f), ul.M(6.0f));
        LinearLayout j = to9.j(context, 0);
        addView(j, n0f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.p1("fonts/rextrabold.ttf"));
        j.addView(textView, n0f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ul.M(6.0f), ul.M(1.0f), ul.M(2.0f), ul.M(1.0f));
        b7f.a(linearLayout);
        j.addView(linearLayout, n0f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.p1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, n0f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, n0f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(ul.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ul.p1("fonts/rextrabold.ttf"));
        j.addView(textView3, n0f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(ul.M(4.0f), ul.M(3.0f), ul.M(4.0f), ul.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        ii2 ii2Var = new ii2(20, nvbVar, context);
        this.n = ii2Var;
        ii2Var.b(svb.h7, svb.j7, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(false, false);
        ii2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ii2Var, n0f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        xg4.w(textView4, svb.j5, nvbVar, 1, 14.0f);
        textView4.setText(fg6.M0(2131754992, null));
        linearLayout2.addView(textView4, n0f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, n0f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        b7f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(ul.M(6.0f), ul.M(3.0f), ul.M(6.0f), ul.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, n0f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        b7f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, n0f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(ul.o());
        textView5.setText(fg6.M0(2131755000, null));
        linearLayout3.addView(textView5, n0f.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new vpb(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.Di));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public void updateColors() {
        kg0 kg0Var;
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.c.setTextColor(svb.w0(i, nvbVar));
        int i2 = svb.L6;
        this.d.setTextColor(svb.w0(i2, nvbVar));
        this.e.setTextColor(svb.w0(i, nvbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(svb.w0(i2, nvbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            kg0Var = svb.Y(svb.r1(0.1f, svb.x0(null, i2, false)), ul.M(10.0f), ul.M(10.0f));
        } else {
            kg0Var = null;
        }
        linearLayout.setBackground(kg0Var);
        if (linearLayout.isClickable()) {
            b7f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(svb.Y(svb.w0(svb.i6, nvbVar), 24, 24));
        int i3 = svb.Di;
        this.s.setColorFilter(new PorterDuffColorFilter(svb.w0(i3, nvbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(svb.w0(i3, nvbVar));
        this.r.setBackground(svb.Y(svb.r1(0.1f, svb.w0(i3, nvbVar)), ul.M(8.0f), ul.M(8.0f)));
    }
}
