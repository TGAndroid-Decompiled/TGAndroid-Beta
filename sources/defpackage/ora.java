package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ora extends FrameLayout implements xxb {
    public final ayb a;
    public final h49 b;
    public final View c;

    public ora(int i, Context context, boolean z, ayb aybVar, afa afaVar) {
        super(context);
        int i2;
        int i3;
        this.a = aybVar;
        h49 h49Var = new h49(context, aybVar);
        h49Var.F0 = true;
        this.b = h49Var;
        int i4 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i4, aybVar), 2, -1);
        czb M = gzb.M(i4);
        h49Var.setBackground(c0);
        gzb.j(h49Var, c0, null, M, aybVar);
        addView(h49Var, j3f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.4f, eyb.r0(aybVar)), eyb.r0(aybVar)}));
        addView(view, j3f.c(60.0f, -1));
        o61 o61Var = new o61(aybVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748040;
        } else {
            i2 = 2131748038;
        }
        spannableStringBuilder.append((CharSequence) ii6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new ip2(2131232252, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o61Var.i(spannableStringBuilder, false, true);
        addView(o61Var, j3f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o61Var.setOnClickListener(new nra(afaVar, (byte) 0));
        gd6 gd6Var = new gd6(context, aybVar);
        gd6Var.setTextSize(1, 13.0f);
        gd6Var.setTextAlignment(4);
        gd6Var.setGravity(17);
        gzb.X(gd6Var, eyb.A6, aybVar);
        gzb.G(gd6Var, eyb.h6, aybVar);
        gd6Var.setLineSpacing(bm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748039;
        } else {
            i3 = 2131748037;
        }
        SpannableStringBuilder Q2 = bm.Q2(ii6.M0(i3, null), -1, 2, new afa(afaVar, (byte) 10), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(mj7.s1(i).n4.a2.f()));
        spannableString2.setSpan(new fic(bm.o()), 0, spannableString2.length(), 33);
        gd6Var.setText(bm.J2(Q2, spannableString2, "%s"));
        addView(gd6Var, j3f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ayb aybVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{eyb.p1(0.4f, eyb.r0(aybVar)), eyb.r0(aybVar)});
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
