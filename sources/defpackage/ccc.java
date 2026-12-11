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
public class ccc extends FrameLayout implements bwb {
    public final ewb a;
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

    public ccc(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        setClipToPadding(false);
        setPadding(am.M(20.0f), am.M(12.0f), am.M(20.0f), am.M(6.0f));
        LinearLayout j = gp9.j(context, 0);
        addView(j, b1f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.q1("fonts/rextrabold.ttf"));
        j.addView(textView, b1f.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(am.M(6.0f), am.M(1.0f), am.M(2.0f), am.M(1.0f));
        n7f.a(linearLayout);
        j.addView(linearLayout, b1f.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.q1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, b1f.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, b1f.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(am.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(am.q1("fonts/rextrabold.ttf"));
        j.addView(textView3, b1f.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(am.M(4.0f), am.M(3.0f), am.M(4.0f), am.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        mi2 mi2Var = new mi2(20, ewbVar, context);
        this.n = mi2Var;
        mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(mi2Var, b1f.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        ah4.w(textView4, jwb.j5, ewbVar, 1, 14.0f);
        textView4.setText(jh6.M0(2131754992, null));
        linearLayout2.addView(textView4, b1f.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, b1f.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        n7f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(am.M(6.0f), am.M(3.0f), am.M(6.0f), am.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, b1f.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        n7f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231976);
        linearLayout3.addView(imageView2, b1f.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(am.o());
        textView5.setText(jh6.M0(2131755000, null));
        linearLayout3.addView(textView5, b1f.r(-2, -2, 16));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3) {
        int i;
        boolean z2;
        int i2;
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
        this.e.setText(charSequence3);
        int i3 = 0;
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
        if (onClickListener3 == null) {
            i3 = 8;
        }
        LinearLayout linearLayout3 = this.r;
        linearLayout3.setVisibility(i3);
        linearLayout3.setOnClickListener(new tib(this, onClickListener3, (byte) 8));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.Di));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public void updateColors() {
        pg0 pg0Var;
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.c.setTextColor(jwb.w0(i, ewbVar));
        int i2 = jwb.L6;
        this.d.setTextColor(jwb.w0(i2, ewbVar));
        this.e.setTextColor(jwb.w0(i, ewbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(jwb.w0(i2, ewbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            pg0Var = jwb.Y(jwb.r1(0.1f, jwb.x0(null, i2, false)), am.M(10.0f), am.M(10.0f));
        } else {
            pg0Var = null;
        }
        linearLayout.setBackground(pg0Var);
        if (linearLayout.isClickable()) {
            n7f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(jwb.Y(jwb.w0(jwb.i6, ewbVar), 24, 24));
        int i3 = jwb.Di;
        this.s.setColorFilter(new PorterDuffColorFilter(jwb.w0(i3, ewbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(jwb.w0(i3, ewbVar));
        this.r.setBackground(jwb.Y(jwb.r1(0.1f, jwb.w0(i3, ewbVar)), am.M(8.0f), am.M(8.0f)));
    }
}
