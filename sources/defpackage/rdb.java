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
public final class rdb extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final kp d;
    public final kp e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final io w;

    public rdb(Context context, z6c z6cVar) {
        super(context);
        this.w = new io(this, 0L, 500L, k93.h);
        Drawable e = y50.e(context, 2131232792);
        this.b = e;
        f8c.x(this, e, d7c.b5, z6cVar, PorterDuff.Mode.SRC_IN);
        this.c = y50.e(context, 2131232791);
        setWillNotDraw(false);
        kp kpVar = new kp(context, false, false, false);
        this.d = kpVar;
        f8c.U(kpVar, d7c.A6, z6cVar);
        kpVar.setTypeface(cn.o());
        kpVar.setTextSize(cn.M(16.0f));
        addView(kpVar, eff.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new do6(cn.M(90.0f), kpVar), 0, 1, 33);
        kp kpVar2 = new kp(context, false, true, true);
        this.e = kpVar2;
        int i = d7c.t6;
        f8c.U(kpVar2, i, z6cVar);
        kpVar2.setTextSize(cn.M(13.0f));
        addView(kpVar2, eff.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new do6(cn.M(70.0f), kpVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        f8c.X(textView, i, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(cn.M(20.0f));
        f8c.O(radioButton, d7c.d7, d7c.y5, z6cVar);
        addView(radioButton, eff.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.w.f(false, this.s);
        float M = cn.M(24.0f);
        float M2 = cn.M(24.0f);
        float M3 = cn.M(2.5f);
        float M4 = cn.M(64.0f);
        float M5 = cn.M(8.0f);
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
        this.d.setTranslationX((M3 * f) + cn.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }
}
