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
public final class g3b extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final vo d;
    public final vo e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public mqc r;
    public int s;
    public final sn w;

    public g3b(Context context, wie wieVar) {
        super(context);
        this.w = new sn(this, 0L, 500L, h63.h);
        Drawable e = h50.e(context, 2131232792);
        this.b = e;
        cke.x(this, e, aje.b5, wieVar, PorterDuff.Mode.SRC_IN);
        this.c = h50.e(context, 2131232791);
        setWillNotDraw(false);
        vo voVar = new vo(context, false, false, false);
        this.d = voVar;
        cke.U(voVar, aje.A6, wieVar);
        voVar.setTypeface(nm.o());
        voVar.setTextSize(nm.M(16.0f));
        addView(voVar, nqh.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new th6(nm.M(90.0f), voVar), 0, 1, 33);
        vo voVar2 = new vo(context, false, true, true);
        this.e = voVar2;
        int i = aje.t6;
        cke.U(voVar2, i, wieVar);
        voVar2.setTextSize(nm.M(13.0f));
        addView(voVar2, nqh.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new th6(nm.M(70.0f), voVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        cke.X(textView, i, wieVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(nm.M(20.0f));
        cke.O(radioButton, aje.d7, aje.y5, wieVar);
        addView(radioButton, nqh.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public mqc getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.w.f(false, this.s);
        float M = nm.M(24.0f);
        float M2 = nm.M(24.0f);
        float M3 = nm.M(2.5f);
        float M4 = nm.M(64.0f);
        float M5 = nm.M(8.0f);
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
        this.d.setTranslationX((M3 * f) + nm.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
    }
}
