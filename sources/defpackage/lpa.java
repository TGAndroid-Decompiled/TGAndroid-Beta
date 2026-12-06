package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class lpa extends FrameLayout implements kvb {
    public final nvb a;
    public final c29 b;
    public final View c;

    public lpa(int i, Context context, boolean z, nvb nvbVar, kna knaVar) {
        super(context);
        int i2;
        int i3;
        this.a = nvbVar;
        c29 c29Var = new c29(context, nvbVar);
        c29Var.F0 = true;
        this.b = c29Var;
        int i4 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i4, nvbVar), 2, -1);
        mwb M = qwb.M(i4);
        c29Var.setBackground(f0);
        qwb.j(c29Var, f0, null, M, nvbVar);
        addView(c29Var, n0f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.4f, svb.t0(nvbVar)), svb.t0(nvbVar)}));
        addView(view, n0f.c(60.0f, -1));
        g61 g61Var = new g61(nvbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748073;
        } else {
            i2 = 2131748071;
        }
        spannableStringBuilder.append((CharSequence) fg6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new ro2(2131232250, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        g61Var.i(spannableStringBuilder, false, true);
        addView(g61Var, n0f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        g61Var.setOnClickListener(new gu8(knaVar, (byte) 27));
        db6 db6Var = new db6(context, nvbVar);
        db6Var.setTextSize(1, 13.0f);
        db6Var.setTextAlignment(4);
        db6Var.setGravity(17);
        qwb.X(db6Var, svb.G6, nvbVar);
        qwb.G(db6Var, svb.n6, nvbVar);
        db6Var.setLineSpacing(ul.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748072;
        } else {
            i3 = 2131748070;
        }
        SpannableStringBuilder P2 = ul.P2(fg6.M0(i3, null), -1, 2, new kna(knaVar, (byte) 3), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(qh7.s1(i).n4.c2.f()));
        spannableString2.setSpan(new vfc(ul.o()), 0, spannableString2.length(), 33);
        db6Var.setText(ul.I2(P2, spannableString2, "%s"));
        addView(db6Var, n0f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        nvb nvbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{svb.r1(0.4f, svb.t0(nvbVar)), svb.t0(nvbVar)});
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
