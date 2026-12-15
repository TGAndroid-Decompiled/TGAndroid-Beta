package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class kra extends FrameLayout implements oxb {
    public final rxb a;
    public final d49 b;
    public final View c;

    public kra(int i, Context context, boolean z, rxb rxbVar, wea weaVar) {
        super(context);
        int i2;
        int i3;
        this.a = rxbVar;
        d49 d49Var = new d49(context, rxbVar);
        d49Var.F0 = true;
        this.b = d49Var;
        int i4 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i4, rxbVar), 2, -1);
        tyb M = xyb.M(i4);
        d49Var.setBackground(c0);
        xyb.j(d49Var, c0, null, M, rxbVar);
        addView(d49Var, x2f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vxb.p1(0.4f, vxb.r0(rxbVar)), vxb.r0(rxbVar)}));
        addView(view, x2f.c(60.0f, -1));
        o61 o61Var = new o61(rxbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748040;
        } else {
            i2 = 2131748038;
        }
        spannableStringBuilder.append((CharSequence) fi6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new ip2(2131232252, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o61Var.i(spannableStringBuilder, false, true);
        addView(o61Var, x2f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o61Var.setOnClickListener(new jra(weaVar, (byte) 0));
        dd6 dd6Var = new dd6(context, rxbVar);
        dd6Var.setTextSize(1, 13.0f);
        dd6Var.setTextAlignment(4);
        dd6Var.setGravity(17);
        xyb.X(dd6Var, vxb.A6, rxbVar);
        xyb.G(dd6Var, vxb.h6, rxbVar);
        dd6Var.setLineSpacing(bm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748039;
        } else {
            i3 = 2131748037;
        }
        SpannableStringBuilder Q2 = bm.Q2(fi6.M0(i3, null), -1, 2, new wea(weaVar, (byte) 10), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(ij7.s1(i).n4.a2.f()));
        spannableString2.setSpan(new whc(bm.o()), 0, spannableString2.length(), 33);
        dd6Var.setText(bm.J2(Q2, spannableString2, "%s"));
        addView(dd6Var, x2f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        rxb rxbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{vxb.p1(0.4f, vxb.r0(rxbVar)), vxb.r0(rxbVar)});
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
