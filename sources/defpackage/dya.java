package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadioButton;
public final class dya extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final xo d;
    public final xo e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public byc r;
    public int s;
    public final un w;

    public dya(Context context, wue wueVar) {
        super(context);
        this.w = new un(this, 0L, 500L, t43.h);
        Drawable e = c50.e(context, 2131232792);
        this.b = e;
        bwe.x(this, e, ave.b5, wueVar, PorterDuff.Mode.SRC_IN);
        this.c = c50.e(context, 2131232791);
        setWillNotDraw(false);
        xo xoVar = new xo(context, false, false, false);
        this.d = xoVar;
        bwe.U(xoVar, ave.A6, wueVar);
        xoVar.setTypeface(pm.o());
        xoVar.setTextSize(pm.M(16.0f));
        addView(xoVar, g2i.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new je6(pm.M(90.0f), xoVar), 0, 1, 33);
        xo xoVar2 = new xo(context, false, true, true);
        this.e = xoVar2;
        int i = ave.t6;
        bwe.U(xoVar2, i, wueVar);
        xoVar2.setTextSize(pm.M(13.0f));
        addView(xoVar2, g2i.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new je6(pm.M(70.0f), xoVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        bwe.X(textView, i, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, ave.d7, ave.y5, wueVar);
        addView(radioButton, g2i.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public byc getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.w.f(false, this.s);
        float M = pm.M(24.0f);
        float M2 = pm.M(24.0f);
        float M3 = pm.M(2.5f);
        float M4 = pm.M(64.0f);
        float M5 = pm.M(8.0f);
        for (int ceil = ((int) Math.ceil(f)) - 1; ceil >= 0; ceil--) {
            float i = Utilities.i(f - ceil, 1.0f, 0.0f);
            float f2 = (((ceil - 1) - (1.0f - i)) * M3 * 1.0f) + M4;
            int i2 = (int) f2;
            int i3 = (int) M5;
            int i4 = (int) (f2 + M);
            int i5 = (int) (M5 + M2);
            Drawable drawable = this.b;
            drawable.setBounds(i2, i3, i4, i5);
            int i6 = (int) (i * 255.0f);
            drawable.setAlpha(i6);
            drawable.draw(canvas);
            Drawable drawable2 = this.c;
            drawable2.setBounds(i2, i3, i4, i5);
            drawable2.setAlpha(i6);
            drawable2.draw(canvas);
        }
        this.d.setTranslationX((M3 * f) + pm.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
    }
}
