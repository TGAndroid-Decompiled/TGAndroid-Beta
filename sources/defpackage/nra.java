package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class nra extends FrameLayout implements vxb {
    public final yxb a;
    public final g49 b;
    public final View c;

    public nra(int i, Context context, boolean z, yxb yxbVar, zea zeaVar) {
        super(context);
        int i2;
        int i3;
        this.a = yxbVar;
        g49 g49Var = new g49(context, yxbVar);
        g49Var.F0 = true;
        this.b = g49Var;
        int i4 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i4, yxbVar), 2, -1);
        azb M = ezb.M(i4);
        g49Var.setBackground(c0);
        ezb.j(g49Var, c0, null, M, yxbVar);
        addView(g49Var, h3f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{cyb.p1(0.4f, cyb.r0(yxbVar)), cyb.r0(yxbVar)}));
        addView(view, h3f.c(60.0f, -1));
        o61 o61Var = new o61(yxbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748040;
        } else {
            i2 = 2131748038;
        }
        spannableStringBuilder.append((CharSequence) hi6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new ip2(2131232252, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o61Var.i(spannableStringBuilder, false, true);
        addView(o61Var, h3f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o61Var.setOnClickListener(new mra(zeaVar, (byte) 0));
        fd6 fd6Var = new fd6(context, yxbVar);
        fd6Var.setTextSize(1, 13.0f);
        fd6Var.setTextAlignment(4);
        fd6Var.setGravity(17);
        ezb.X(fd6Var, cyb.A6, yxbVar);
        ezb.G(fd6Var, cyb.h6, yxbVar);
        fd6Var.setLineSpacing(bm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748039;
        } else {
            i3 = 2131748037;
        }
        SpannableStringBuilder Q2 = bm.Q2(hi6.M0(i3, null), -1, 2, new zea(zeaVar, (byte) 10), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(lj7.s1(i).n4.a2.f()));
        spannableString2.setSpan(new dic(bm.o()), 0, spannableString2.length(), 33);
        fd6Var.setText(bm.J2(Q2, spannableString2, "%s"));
        addView(fd6Var, h3f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        yxb yxbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{cyb.p1(0.4f, cyb.r0(yxbVar)), cyb.r0(yxbVar)});
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }
}
