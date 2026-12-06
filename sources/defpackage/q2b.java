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
public final class q2b extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final ao d;
    public final ao e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final zm w;

    public q2b(Context context, nvb nvbVar) {
        super(context);
        this.w = new zm(this, 0L, 500L, n63.h);
        Drawable e = f10.e(context, 2131232784);
        this.b = e;
        qwb.x(this, e, svb.h5, nvbVar, PorterDuff.Mode.SRC_IN);
        this.c = f10.e(context, 2131232783);
        setWillNotDraw(false);
        ao aoVar = new ao(context, false, false, false);
        this.d = aoVar;
        qwb.U(aoVar, svb.G6, nvbVar);
        aoVar.setTypeface(ul.o());
        aoVar.setTextSize(ul.M(16.0f));
        addView(aoVar, n0f.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new of6(ul.M(90.0f), aoVar), 0, 1, 33);
        ao aoVar2 = new ao(context, false, true, true);
        this.e = aoVar2;
        int i = svb.z6;
        qwb.U(aoVar2, i, nvbVar);
        aoVar2.setTextSize(ul.M(13.0f));
        addView(aoVar2, n0f.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new of6(ul.M(70.0f), aoVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        qwb.X(textView, i, nvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(ul.M(20.0f));
        qwb.O(radioButton, svb.j7, svb.E5, nvbVar);
        addView(radioButton, n0f.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.w.e(false, this.s);
        float M = ul.M(24.0f);
        float M2 = ul.M(24.0f);
        float M3 = ul.M(2.5f);
        float M4 = ul.M(64.0f);
        float M5 = ul.M(8.0f);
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
        this.d.setTranslationX((M3 * e) + ul.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
    }
}
