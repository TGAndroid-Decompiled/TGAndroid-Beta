package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class bqa extends FrameLayout implements bwb {
    public final ewb a;
    public final b39 b;
    public final View c;

    public bqa(int i, Context context, boolean z, ewb ewbVar, jia jiaVar) {
        super(context);
        int i2;
        int i3;
        this.a = ewbVar;
        b39 b39Var = new b39(context, ewbVar);
        b39Var.F0 = true;
        this.b = b39Var;
        int i4 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i4, ewbVar), 2, -1);
        dxb M = hxb.M(i4);
        b39Var.setBackground(f0);
        hxb.j(b39Var, f0, null, M, ewbVar);
        addView(b39Var, b1f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.4f, jwb.t0(ewbVar)), jwb.t0(ewbVar)}));
        addView(view, b1f.c(60.0f, -1));
        l61 l61Var = new l61(ewbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748056;
        } else {
            i2 = 2131748054;
        }
        spannableStringBuilder.append((CharSequence) jh6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new wo2(2131232252, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        l61Var.i(spannableStringBuilder, false, true);
        addView(l61Var, b1f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        l61Var.setOnClickListener(new opa(jiaVar, (byte) 1));
        hc6 hc6Var = new hc6(context, ewbVar);
        hc6Var.setTextSize(1, 13.0f);
        hc6Var.setTextAlignment(4);
        hc6Var.setGravity(17);
        hxb.X(hc6Var, jwb.G6, ewbVar);
        hxb.G(hc6Var, jwb.n6, ewbVar);
        hc6Var.setLineSpacing(am.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748055;
        } else {
            i3 = 2131748053;
        }
        SpannableStringBuilder Q2 = am.Q2(jh6.M0(i3, null), -1, 2, new jia(jiaVar, (byte) 7), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(li7.s1(i).n4.b2.f()));
        spannableString2.setSpan(new dgc(am.o()), 0, spannableString2.length(), 33);
        hc6Var.setText(am.J2(Q2, spannableString2, "%s"));
        addView(hc6Var, b1f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ewb ewbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{jwb.r1(0.4f, jwb.t0(ewbVar)), jwb.t0(ewbVar)});
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
