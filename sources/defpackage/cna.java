package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class cna extends FrameLayout implements vsb {
    public final ysb a;
    public final tz8 b;
    public final View c;

    public cna(int i, Context context, boolean z, ysb ysbVar, w0a w0aVar) {
        super(context);
        int i2;
        int i3;
        this.a = ysbVar;
        tz8 tz8Var = new tz8(context, ysbVar);
        this.b = tz8Var;
        int i4 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i4, ysbVar), 2, -1);
        wtb M = aub.M(i4);
        tz8Var.setBackground(f0);
        aub.j(tz8Var, f0, null, M, ysbVar);
        addView(tz8Var, uxe.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = ctb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{ctb.p1(0.4f, ctb.v0(i5, ysbVar)), ctb.v0(i5, ysbVar)}));
        addView(view, uxe.c(60.0f, -1));
        o51 o51Var = new o51(ysbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748075;
        } else {
            i2 = 2131748073;
        }
        spannableStringBuilder.append((CharSequence) ve6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new zn2(2131232250, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o51Var.i(spannableStringBuilder, false, true);
        addView(o51Var, uxe.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o51Var.setOnClickListener(new gs8(w0aVar, (byte) 26));
        t96 t96Var = new t96(context, ysbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setTextAlignment(4);
        t96Var.setGravity(17);
        aub.X(t96Var, ctb.G6, ysbVar);
        aub.G(t96Var, ctb.n6, ysbVar);
        t96Var.setLineSpacing(gl.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748074;
        } else {
            i3 = 2131748072;
        }
        SpannableStringBuilder O2 = gl.O2(ve6.M0(i3, null), -1, 2, new w0a(w0aVar, (byte) 27), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(fg7.s1(i).l4.a2.f()));
        spannableString2.setSpan(new cdc(gl.o()), 0, spannableString2.length(), 33);
        t96Var.setText(gl.H2(O2, spannableString2, "%s"));
        addView(t96Var, uxe.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ysb ysbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = ctb.d6;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{ctb.p1(0.4f, ctb.v0(i, ysbVar)), ctb.v0(i, ysbVar)});
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}
