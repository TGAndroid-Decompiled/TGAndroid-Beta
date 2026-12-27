package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class q0b extends FrameLayout implements hrd {
    public final krd a;
    public final pc9 b;
    public final View c;

    public q0b(int i, Context context, boolean z, krd krdVar, yja yjaVar) {
        super(context);
        int i2;
        int i3;
        this.a = krdVar;
        pc9 pc9Var = new pc9(context, krdVar);
        pc9Var.I0 = true;
        this.b = pc9Var;
        int i4 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i4, krdVar), 2, -1);
        msd M = qsd.M(i4);
        pc9Var.setBackground(d0);
        qsd.j(pc9Var, d0, null, M, krdVar);
        addView(pc9Var, tzg.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = ord.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{ord.q1(0.4f, ord.u0(i5, krdVar)), ord.u0(i5, krdVar)}));
        addView(view, tzg.c(60.0f, -1));
        z71 z71Var = new z71(krdVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131747963;
        } else {
            i2 = 2131747961;
        }
        spannableStringBuilder.append((CharSequence) qo6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new hr2(2131232257, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        z71Var.i(spannableStringBuilder, false, true);
        addView(z71Var, tzg.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        z71Var.setOnClickListener(new nta(yjaVar, (byte) 3));
        pj6 pj6Var = new pj6(context, krdVar);
        pj6Var.setTextSize(1, 13.0f);
        pj6Var.setTextAlignment(4);
        pj6Var.setGravity(17);
        qsd.X(pj6Var, ord.A6, krdVar);
        qsd.G(pj6Var, ord.h6, krdVar);
        pj6Var.setLineSpacing(an.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131747962;
        } else {
            i3 = 2131747960;
        }
        SpannableStringBuilder S2 = an.S2(qo6.M0(i3, null), -1, 2, new yja(yjaVar, (byte) 19), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(kq7.w1(i).r4.i2.f()));
        spannableString2.setSpan(new ice(an.o()), 0, spannableString2.length(), 33);
        pj6Var.setText(an.L2(S2, spannableString2, "%s"));
        addView(pj6Var, tzg.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        krd krdVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = ord.X5;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{ord.q1(0.4f, ord.u0(i, krdVar)), ord.u0(i, krdVar)});
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
