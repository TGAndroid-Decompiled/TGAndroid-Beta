package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class qka extends FrameLayout implements hqb {
    public final kqb a;
    public final hx8 b;
    public final View c;

    public qka(int i, Context context, boolean z, kqb kqbVar, jz9 jz9Var) {
        super(context);
        int i2;
        int i3;
        this.a = kqbVar;
        hx8 hx8Var = new hx8(context, kqbVar);
        this.b = hx8Var;
        int i4 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i4, kqbVar), 2, -1);
        jrb M = nrb.M(i4);
        hx8Var.setBackground(f0);
        nrb.j(hx8Var, f0, null, M, kqbVar);
        addView(hx8Var, que.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = pqb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{pqb.p1(0.4f, pqb.v0(i5, kqbVar)), pqb.v0(i5, kqbVar)}));
        addView(view, que.c(60.0f, -1));
        d51 d51Var = new d51(kqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748075;
        } else {
            i2 = 2131748073;
        }
        spannableStringBuilder.append((CharSequence) sc6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new fn2(2131232250, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        d51Var.i(spannableStringBuilder, false, true);
        addView(d51Var, que.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        d51Var.setOnClickListener(new up8(jz9Var, (byte) 26));
        s76 s76Var = new s76(context, kqbVar);
        s76Var.setTextSize(1, 13.0f);
        s76Var.setTextAlignment(4);
        s76Var.setGravity(17);
        nrb.X(s76Var, pqb.G6, kqbVar);
        nrb.G(s76Var, pqb.n6, kqbVar);
        s76Var.setLineSpacing(gl.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748074;
        } else {
            i3 = 2131748072;
        }
        SpannableStringBuilder O2 = gl.O2(sc6.M0(i3, null), -1, 2, new jz9(jz9Var, (byte) 25), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(ce7.s1(i).l4.Z1.f()));
        spannableString2.setSpan(new qac(gl.o()), 0, spannableString2.length(), 33);
        s76Var.setText(gl.H2(O2, spannableString2, "%s"));
        addView(s76Var, que.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        kqb kqbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = pqb.d6;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{pqb.p1(0.4f, pqb.v0(i, kqbVar)), pqb.v0(i, kqbVar)});
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
