package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class nra extends FrameLayout implements rle {
    public final ule a;
    public final l59 b;
    public final View c;

    public nra(int i, Context context, boolean z, ule uleVar, l8a l8aVar) {
        super(context);
        int i2;
        int i3;
        this.a = uleVar;
        l59 l59Var = new l59(context, uleVar);
        l59Var.I0 = true;
        this.b = l59Var;
        int i4 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i4, uleVar), 2, -1);
        wme M = ane.M(i4);
        l59Var.setBackground(d0);
        ane.j(l59Var, d0, null, M, uleVar);
        addView(l59Var, euh.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = yle.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{yle.q1(0.4f, yle.u0(i5, uleVar)), yle.u0(i5, uleVar)}));
        addView(view, euh.c(60.0f, -1));
        w61 w61Var = new w61(uleVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131747930;
        } else {
            i2 = 2131747928;
        }
        spannableStringBuilder.append((CharSequence) fj6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new to2(2131232257, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        w61Var.i(spannableStringBuilder, false, true);
        addView(w61Var, euh.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        w61Var.setOnClickListener(new yka(l8aVar, (byte) 3));
        od6 od6Var = new od6(context, uleVar);
        od6Var.setTextSize(1, 13.0f);
        od6Var.setTextAlignment(4);
        od6Var.setGravity(17);
        ane.X(od6Var, yle.A6, uleVar);
        ane.G(od6Var, yle.h6, uleVar);
        od6Var.setLineSpacing(nm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131747929;
        } else {
            i3 = 2131747927;
        }
        SpannableStringBuilder S2 = nm.S2(fj6.M0(i3, null), -1, 2, new l8a(l8aVar, (byte) 24), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(mk7.w1(i).r4.j2.f()));
        spannableString2.setSpan(new s6f(nm.o()), 0, spannableString2.length(), 33);
        od6Var.setText(nm.L2(S2, spannableString2, "%s"));
        addView(od6Var, euh.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ule uleVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = yle.X5;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{yle.q1(0.4f, yle.u0(i, uleVar)), yle.u0(i, uleVar)});
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
