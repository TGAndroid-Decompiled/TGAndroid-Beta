package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class jg7 extends FrameLayout {
    public final wue a;
    public final ce0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public jg7(Context context, wue wueVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = wueVar;
        setWillNotDraw(false);
        ce0 ce0Var = new ce0(this, false);
        this.b = ce0Var;
        ce0Var.l = true;
        ce0Var.p = pm.M(75.0f);
        ce0Var.o = pm.M(48.0f);
        ce0Var.x = true;
        ce0Var.s = pm.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            bwe.X(this.c[i2], ave.A6, wueVar);
            this.c[i2].setTypeface(pm.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], g2i.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            bwe.X(this.d[i2], ave.t6, wueVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], g2i.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView m = of4.m(context, 2131232074);
        bwe.s(m, ave.J5, wueVar, PorterDuff.Mode.SRC_IN);
        addView(m, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(g8b g8bVar) {
        String str;
        ce0 ce0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = g8bVar.i;
            str = g8bVar.D;
            int size = arrayList.size();
            ce0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            z77 z77Var = (z77) g8bVar.i.get(i);
            long j = z77Var.l.dialogId;
            TextUtils.isEmpty(str);
            ce0Var.j(i2, g8bVar.c, z77Var.l);
            i2++;
            i++;
        }
        ce0Var.i(i2);
        ce0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(rf6.K("HashtagStoriesFoundChannel", g8bVar.J, ' ', c50.i("@", str))));
        } else {
            textViewArr[0].setText(rf6.H(' ', "HashtagStoriesFound", g8bVar.J));
        }
        this.d[0].setText(rf6.a0(null, null, 2131748990, g8bVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(rf6.K("HashtagMessagesFoundChannel", i, ' ', c50.i("@", str2))));
        } else {
            textViewArr[1].setText(rf6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(rf6.a0(null, null, 2131748999, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = ave.xi;
        wue wueVar = this.a;
        SpannableStringBuilder R2 = pm.R2(str, i, wueVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) R2.getSpans(0, R2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = R2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = R2.getSpanEnd(characterStyleArr[i2]);
                R2.removeSpan(characterStyleArr[i2]);
                R2.setSpan(new nq4(ave.xi, wueVar), spanStart, spanEnd, 0);
            }
            return R2;
        } catch (Exception e) {
            qe4.g(e, true);
            return R2;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(pm.Y1(this.e, 0, -pm.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = ave.V0(this.a);
        if (V0 == null) {
            V0 = ave.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }
}
