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
public class icc extends FrameLayout implements fwb {
    public final iwb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final mi2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public icc(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), bm.M(12.0f), bm.M(20.0f), bm.M(6.0f));
        LinearLayout j = op9.j(context, 0);
        addView(j, k1f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        j.addView(textView, k1f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        w7f.a(linearLayout);
        j.addView(linearLayout, k1f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, k1f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, k1f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(bm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.q1("fonts/rextrabold.ttf"));
        j.addView(textView3, k1f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(bm.M(4.0f), bm.M(3.0f), bm.M(4.0f), bm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        mi2 mi2Var = new mi2(20, iwbVar, context);
        this.n = mi2Var;
        mi2Var.b(nwb.h7, nwb.j7, nwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(mi2Var, k1f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        bh4.w(textView4, nwb.j5, iwbVar, 1, 14.0f);
        textView4.setText(kh6.M0(2131754992, null));
        linearLayout2.addView(textView4, k1f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, k1f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        w7f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(bm.M(6.0f), bm.M(3.0f), bm.M(6.0f), bm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        w7f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231976);
        linearLayout3.addView(imageView2, k1f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(bm.o());
        textView5.setText(kh6.M0(2131755000, null));
        linearLayout3.addView(textView5, k1f.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new ahb(this, onClickListener3, (byte) 9));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.Di));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public void updateColors() {
        pg0 pg0Var;
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.c.setTextColor(nwb.w0(i, iwbVar));
        int i2 = nwb.L6;
        this.d.setTextColor(nwb.w0(i2, iwbVar));
        this.e.setTextColor(nwb.w0(i, iwbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(nwb.w0(i2, iwbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            pg0Var = nwb.Y(nwb.r1(0.1f, nwb.x0(null, i2, false)), bm.M(10.0f), bm.M(10.0f));
        } else {
            pg0Var = null;
        }
        linearLayout.setBackground(pg0Var);
        if (linearLayout.isClickable()) {
            w7f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(nwb.Y(nwb.w0(nwb.i6, iwbVar), 24, 24));
        int i3 = nwb.Di;
        this.s.setColorFilter(new PorterDuffColorFilter(nwb.w0(i3, iwbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(nwb.w0(i3, iwbVar));
        this.r.setBackground(nwb.Y(nwb.r1(0.1f, nwb.w0(i3, iwbVar)), bm.M(8.0f), bm.M(8.0f)));
    }
}
