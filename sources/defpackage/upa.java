package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class upa extends FrameLayout implements tie {
    public final wie a;
    public final t39 b;
    public final View c;

    public upa(int i, Context context, boolean z, wie wieVar, i7a i7aVar) {
        super(context);
        int i2;
        int i3;
        this.a = wieVar;
        t39 t39Var = new t39(context, wieVar);
        t39Var.I0 = true;
        this.b = t39Var;
        int i4 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i4, wieVar), 2, -1);
        yje M = cke.M(i4);
        t39Var.setBackground(d0);
        cke.j(t39Var, d0, null, M, wieVar);
        addView(t39Var, nqh.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = aje.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{aje.q1(0.4f, aje.u0(i5, wieVar)), aje.u0(i5, wieVar)}));
        addView(view, nqh.c(60.0f, -1));
        v61 v61Var = new v61(wieVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131747963;
        } else {
            i2 = 2131747961;
        }
        spannableStringBuilder.append((CharSequence) ki6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new so2(2131232257, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        v61Var.i(spannableStringBuilder, false, true);
        addView(v61Var, nqh.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        v61Var.setOnClickListener(new dja(i7aVar, (byte) 3));
        kd6 kd6Var = new kd6(context, wieVar);
        kd6Var.setTextSize(1, 13.0f);
        kd6Var.setTextAlignment(4);
        kd6Var.setGravity(17);
        cke.X(kd6Var, aje.A6, wieVar);
        cke.G(kd6Var, aje.h6, wieVar);
        kd6Var.setLineSpacing(nm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131747962;
        } else {
            i3 = 2131747960;
        }
        SpannableStringBuilder S2 = nm.S2(ki6.M0(i3, null), -1, 2, new i7a(i7aVar, (byte) 22), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(gj7.w1(i).r4.h2.f()));
        spannableString2.setSpan(new a3f(nm.o()), 0, spannableString2.length(), 33);
        kd6Var.setText(nm.L2(S2, spannableString2, "%s"));
        addView(kd6Var, nqh.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        wie wieVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = aje.X5;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{aje.q1(0.4f, aje.u0(i, wieVar)), aje.u0(i, wieVar)});
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
