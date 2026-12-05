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
public final class nh7 extends FrameLayout {
    public final hvb a;
    public final gd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public nh7(Context context, hvb hvbVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = hvbVar;
        setWillNotDraw(false);
        gd0 gd0Var = new gd0(this, false);
        this.b = gd0Var;
        gd0Var.l = true;
        gd0Var.p = pl.M(75.0f);
        gd0Var.o = pl.M(48.0f);
        gd0Var.x = true;
        gd0Var.s = pl.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            jwb.X(this.c[i2], lvb.G6, hvbVar);
            this.c[i2].setTypeface(pl.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], j0f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            jwb.X(this.d[i2], lvb.z6, hvbVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], j0f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = tg4.k(context, 2131232067);
        jwb.s(k, lvb.P5, hvbVar, PorterDuff.Mode.SRC_IN);
        addView(k, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(adb adbVar) {
        String str;
        gd0 gd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = adbVar.i;
            str = adbVar.D;
            int size = arrayList.size();
            gd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            e97 e97Var = (e97) adbVar.i.get(i);
            long j = e97Var.l.dialogId;
            TextUtils.isEmpty(str);
            gd0Var.j(i2, adbVar.c, e97Var.l);
            i2++;
            i++;
        }
        gd0Var.i(i2);
        gd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(ag6.K("HashtagStoriesFoundChannel", adbVar.J, ' ', a10.i("@", str))));
        } else {
            textViewArr[0].setText(ag6.H(' ', "HashtagStoriesFound", adbVar.J));
        }
        this.d[0].setText(ag6.a0(null, null, 2131749094, adbVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(ag6.K("HashtagMessagesFoundChannel", i, ' ', a10.i("@", str2))));
        } else {
            textViewArr[1].setText(ag6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(ag6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = lvb.Fi;
        hvb hvbVar = this.a;
        SpannableStringBuilder O2 = pl.O2(str, i, hvbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) O2.getSpans(0, O2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = O2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = O2.getSpanEnd(characterStyleArr[i2]);
                O2.removeSpan(characterStyleArr[i2]);
                O2.setSpan(new jr4(lvb.Fi, hvbVar), spanStart, spanEnd, 0);
            }
            return O2;
        } catch (Exception e) {
            ef4.g(e, true);
            return O2;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(pl.W1(this.e, 0, -pl.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = lvb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = lvb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
    }
}
