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
public final class s6b extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final jo d;
    public final jo e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final gn w;

    public s6b(Context context, k0c k0cVar) {
        super(context);
        this.w = new gn(this, 0L, 500L, a73.h);
        Drawable e = o40.e(context, 2131232791);
        this.b = e;
        r1c.x(this, e, p0c.b5, k0cVar, PorterDuff.Mode.SRC_IN);
        this.c = o40.e(context, 2131232790);
        setWillNotDraw(false);
        jo joVar = new jo(context, false, false, false);
        this.d = joVar;
        r1c.U(joVar, p0c.A6, k0cVar);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(16.0f));
        addView(joVar, n6f.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new fi6(bm.M(90.0f), joVar), 0, 1, 33);
        jo joVar2 = new jo(context, false, true, true);
        this.e = joVar2;
        int i = p0c.t6;
        r1c.U(joVar2, i, k0cVar);
        joVar2.setTextSize(bm.M(13.0f));
        addView(joVar2, n6f.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new fi6(bm.M(70.0f), joVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        r1c.X(textView, i, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, n6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(bm.M(20.0f));
        r1c.O(radioButton, p0c.d7, p0c.y5, k0cVar);
        addView(radioButton, n6f.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.w.f(false, this.s);
        float M = bm.M(24.0f);
        float M2 = bm.M(24.0f);
        float M3 = bm.M(2.5f);
        float M4 = bm.M(64.0f);
        float M5 = bm.M(8.0f);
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
        this.d.setTranslationX((M3 * f) + bm.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
    }
}
