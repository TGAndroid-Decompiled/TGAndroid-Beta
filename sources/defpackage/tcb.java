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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadioButton;
public final class tcb extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final ko d;
    public final ko e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final hn w;

    public tcb(Context context, f6c f6cVar) {
        super(context);
        this.w = new hn(this, 0L, 500L, i83.h);
        Drawable e = y40.e(context, 2131232791);
        this.b = e;
        m7c.x(this, e, j6c.b5, f6cVar, PorterDuff.Mode.SRC_IN);
        this.c = y40.e(context, 2131232790);
        setWillNotDraw(false);
        ko koVar = new ko(context, false, false, false);
        this.d = koVar;
        m7c.U(koVar, j6c.A6, f6cVar);
        koVar.setTypeface(cm.o());
        koVar.setTextSize(cm.M(16.0f));
        addView(koVar, zdf.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new xm6(cm.M(90.0f), koVar), 0, 1, 33);
        ko koVar2 = new ko(context, false, true, true);
        this.e = koVar2;
        int i = j6c.t6;
        m7c.U(koVar2, i, f6cVar);
        koVar2.setTextSize(cm.M(13.0f));
        addView(koVar2, zdf.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new xm6(cm.M(70.0f), koVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        m7c.X(textView, i, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(cm.M(20.0f));
        m7c.O(radioButton, j6c.d7, j6c.y5, f6cVar);
        addView(radioButton, zdf.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.w.e(false, this.s);
        float M = cm.M(24.0f);
        float M2 = cm.M(24.0f);
        float M3 = cm.M(2.5f);
        float M4 = cm.M(64.0f);
        float M5 = cm.M(8.0f);
        for (int ceil = ((int) Math.ceil(e)) - 1; ceil >= 0; ceil--) {
            float i = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f = (((ceil - 1) - (1.0f - i)) * M3 * 1.0f) + M4;
            int i2 = (int) f;
            int i3 = (int) M5;
            int i4 = (int) (f + M);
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
        this.d.setTranslationX((M3 * e) + cm.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
    }
}
