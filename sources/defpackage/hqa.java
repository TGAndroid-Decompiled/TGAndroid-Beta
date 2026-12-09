package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class hqa extends FrameLayout implements fwb {
    public final iwb a;
    public final m39 b;
    public final View c;

    public hqa(int i, Context context, boolean z, iwb iwbVar, jea jeaVar) {
        super(context);
        int i2;
        int i3;
        this.a = iwbVar;
        m39 m39Var = new m39(context, iwbVar);
        m39Var.F0 = true;
        this.b = m39Var;
        int i4 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i4, iwbVar), 2, -1);
        hxb M = lxb.M(i4);
        m39Var.setBackground(f0);
        lxb.j(m39Var, f0, null, M, iwbVar);
        addView(m39Var, k1f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.4f, nwb.t0(iwbVar)), nwb.t0(iwbVar)}));
        addView(view, k1f.c(60.0f, -1));
        l61 l61Var = new l61(iwbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748064;
        } else {
            i2 = 2131748062;
        }
        spannableStringBuilder.append((CharSequence) kh6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new wo2(2131232252, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        l61Var.i(spannableStringBuilder, false, true);
        addView(l61Var, k1f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        l61Var.setOnClickListener(new zt8(jeaVar, (byte) 29));
        ic6 ic6Var = new ic6(context, iwbVar);
        ic6Var.setTextSize(1, 13.0f);
        ic6Var.setTextAlignment(4);
        ic6Var.setGravity(17);
        lxb.X(ic6Var, nwb.G6, iwbVar);
        lxb.G(ic6Var, nwb.n6, iwbVar);
        ic6Var.setLineSpacing(bm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748063;
        } else {
            i3 = 2131748061;
        }
        SpannableStringBuilder Q2 = bm.Q2(kh6.M0(i3, null), -1, 2, new jea(jeaVar, (byte) 9), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(xi7.s1(i).n4.c2.f()));
        spannableString2.setSpan(new pgc(bm.o()), 0, spannableString2.length(), 33);
        ic6Var.setText(bm.J2(Q2, spannableString2, "%s"));
        addView(ic6Var, k1f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        iwb iwbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{nwb.r1(0.4f, nwb.t0(iwbVar)), nwb.t0(iwbVar)});
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
