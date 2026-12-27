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
public final class keb extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final ip d;
    public final ip e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final go w;

    public keb(Context context, krd krdVar) {
        super(context);
        this.w = new go(this, 0L, 500L, d93.h);
        Drawable e = w50.e(context, 2131232792);
        this.b = e;
        qsd.x(this, e, ord.b5, krdVar, PorterDuff.Mode.SRC_IN);
        this.c = w50.e(context, 2131232791);
        setWillNotDraw(false);
        ip ipVar = new ip(context, false, false, false);
        this.d = ipVar;
        qsd.U(ipVar, ord.A6, krdVar);
        ipVar.setTypeface(an.o());
        ipVar.setTextSize(an.M(16.0f));
        addView(ipVar, tzg.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new zn6(an.M(90.0f), ipVar), 0, 1, 33);
        ip ipVar2 = new ip(context, false, true, true);
        this.e = ipVar2;
        int i = ord.t6;
        qsd.U(ipVar2, i, krdVar);
        ipVar2.setTextSize(an.M(13.0f));
        addView(ipVar2, tzg.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new zn6(an.M(70.0f), ipVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        qsd.X(textView, i, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(an.M(20.0f));
        qsd.O(radioButton, ord.d7, ord.y5, krdVar);
        addView(radioButton, tzg.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.w.f(false, this.s);
        float M = an.M(24.0f);
        float M2 = an.M(24.0f);
        float M3 = an.M(2.5f);
        float M4 = an.M(64.0f);
        float M5 = an.M(8.0f);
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
        this.d.setTranslationX((M3 * f) + an.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), 1073741824));
    }
}
