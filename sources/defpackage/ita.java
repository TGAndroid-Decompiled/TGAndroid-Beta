package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ita extends FrameLayout implements h0c {
    public final k0c a;
    public final d69 b;
    public final View c;

    public ita(int i, Context context, boolean z, k0c k0cVar, jha jhaVar) {
        super(context);
        int i2;
        int i3;
        this.a = k0cVar;
        d69 d69Var = new d69(context, k0cVar);
        d69Var.F0 = true;
        this.b = d69Var;
        int i4 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i4, k0cVar), 2, -1);
        n1c M = r1c.M(i4);
        d69Var.setBackground(d0);
        r1c.j(d69Var, d0, null, M, k0cVar);
        addView(d69Var, o6f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = p0c.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{p0c.p1(0.4f, p0c.u0(i5, k0cVar)), p0c.u0(i5, k0cVar)}));
        addView(view, o6f.c(60.0f, -1));
        l61 l61Var = new l61(k0cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131747991;
        } else {
            i2 = 2131747989;
        }
        spannableStringBuilder.append((CharSequence) wi6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new gp2(2131232256, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        l61Var.i(spannableStringBuilder, false, true);
        addView(l61Var, o6f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        l61Var.setOnClickListener(new wsa(jhaVar, (byte) 1));
        ud6 ud6Var = new ud6(context, k0cVar);
        ud6Var.setTextSize(1, 13.0f);
        ud6Var.setTextAlignment(4);
        ud6Var.setGravity(17);
        r1c.X(ud6Var, p0c.A6, k0cVar);
        r1c.G(ud6Var, p0c.h6, k0cVar);
        ud6Var.setLineSpacing(bm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131747990;
        } else {
            i3 = 2131747988;
        }
        SpannableStringBuilder R2 = bm.R2(wi6.M0(i3, null), -1, 2, new jha(jhaVar, (byte) 9), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(pk7.u1(i).n4.g2.f()));
        spannableString2.setSpan(new vkc(bm.o()), 0, spannableString2.length(), 33);
        ud6Var.setText(bm.K2(R2, spannableString2, "%s"));
        addView(ud6Var, o6f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        k0c k0cVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = p0c.X5;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{p0c.p1(0.4f, p0c.u0(i, k0cVar)), p0c.u0(i, k0cVar)});
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
