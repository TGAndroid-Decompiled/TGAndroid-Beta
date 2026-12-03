package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class rna extends FrameLayout implements ptb {
    public final stb a;
    public final m09 b;
    public final View c;

    public rna(int i, Context context, boolean z, stb stbVar, d1a d1aVar) {
        super(context);
        int i2;
        int i3;
        this.a = stbVar;
        m09 m09Var = new m09(context, stbVar);
        this.b = m09Var;
        int i4 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i4, stbVar), 2, -1);
        qub M = uub.M(i4);
        m09Var.setBackground(f0);
        uub.j(m09Var, f0, null, M, stbVar);
        addView(m09Var, sye.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = wtb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{wtb.p1(0.4f, wtb.v0(i5, stbVar)), wtb.v0(i5, stbVar)}));
        addView(view, sye.c(60.0f, -1));
        b61 b61Var = new b61(stbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748072;
        } else {
            i2 = 2131748070;
        }
        spannableStringBuilder.append((CharSequence) qf6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new no2(2131232250, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        b61Var.i(spannableStringBuilder, false, true);
        addView(b61Var, sye.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        b61Var.setOnClickListener(new xs8(d1aVar, (byte) 26));
        oa6 oa6Var = new oa6(context, stbVar);
        oa6Var.setTextSize(1, 13.0f);
        oa6Var.setTextAlignment(4);
        oa6Var.setGravity(17);
        uub.X(oa6Var, wtb.G6, stbVar);
        uub.G(oa6Var, wtb.n6, stbVar);
        oa6Var.setLineSpacing(pl.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748071;
        } else {
            i3 = 2131748069;
        }
        SpannableStringBuilder P2 = pl.P2(qf6.M0(i3, null), -1, 2, new d1a(d1aVar, (byte) 29), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(ah7.s1(i).n4.b2.f()));
        spannableString2.setSpan(new zdc(pl.o()), 0, spannableString2.length(), 33);
        oa6Var.setText(pl.I2(P2, spannableString2, "%s"));
        addView(oa6Var, sye.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        stb stbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = wtb.d6;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{wtb.p1(0.4f, wtb.v0(i, stbVar)), wtb.v0(i, stbVar)});
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
