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
public class ibc extends FrameLayout implements evb {
    public final hvb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final di2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public ibc(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        setClipToPadding(false);
        setPadding(pl.M(20.0f), pl.M(12.0f), pl.M(20.0f), pl.M(6.0f));
        LinearLayout i = io9.i(context, 0);
        addView(i, j0f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.p1("fonts/rextrabold.ttf"));
        i.addView(textView, j0f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(pl.M(6.0f), pl.M(1.0f), pl.M(2.0f), pl.M(1.0f));
        x6f.a(linearLayout);
        i.addView(linearLayout, j0f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.p1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, j0f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, j0f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(pl.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pl.p1("fonts/rextrabold.ttf"));
        i.addView(textView3, j0f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(pl.M(4.0f), pl.M(3.0f), pl.M(4.0f), pl.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        di2 di2Var = new di2(20, hvbVar, context);
        this.n = di2Var;
        di2Var.b(lvb.h7, lvb.j7, lvb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(di2Var, j0f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        tg4.x(textView4, lvb.j5, hvbVar, 1, 14.0f);
        textView4.setText(ag6.M0(2131754992, null));
        linearLayout2.addView(textView4, j0f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, j0f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        x6f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(pl.M(6.0f), pl.M(3.0f), pl.M(6.0f), pl.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, j0f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        x6f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, j0f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(pl.o());
        textView5.setText(ag6.M0(2131755000, null));
        linearLayout3.addView(textView5, j0f.r(-2, -2, 16));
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
        linearLayout3.setOnClickListener(new npb(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public void updateColors() {
        fg0 fg0Var;
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.c.setTextColor(lvb.v0(i, hvbVar));
        int i2 = lvb.L6;
        this.d.setTextColor(lvb.v0(i2, hvbVar));
        this.e.setTextColor(lvb.v0(i, hvbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(lvb.v0(i2, hvbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            fg0Var = lvb.Y(lvb.p1(0.1f, lvb.w0(null, i2, false)), pl.M(10.0f), pl.M(10.0f));
        } else {
            fg0Var = null;
        }
        linearLayout.setBackground(fg0Var);
        if (linearLayout.isClickable()) {
            x6f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(lvb.Y(lvb.v0(lvb.i6, hvbVar), 24, 24));
        int i3 = lvb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(lvb.v0(i3, hvbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(lvb.v0(i3, hvbVar));
        this.r.setBackground(lvb.Y(lvb.p1(0.1f, lvb.v0(i3, hvbVar)), pl.M(8.0f), pl.M(8.0f)));
    }
}
