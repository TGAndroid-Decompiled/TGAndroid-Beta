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
public final class oi7 extends FrameLayout {
    public final ewb a;
    public final qd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public oi7(Context context, ewb ewbVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = ewbVar;
        setWillNotDraw(false);
        qd0 qd0Var = new qd0(this, false);
        this.b = qd0Var;
        qd0Var.l = true;
        qd0Var.p = am.M(75.0f);
        qd0Var.o = am.M(48.0f);
        qd0Var.x = true;
        qd0Var.s = am.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            hxb.X(this.c[i2], jwb.G6, ewbVar);
            this.c[i2].setTypeface(am.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], b1f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            hxb.X(this.d[i2], jwb.z6, ewbVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], b1f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = ah4.k(context, 2131232069);
        hxb.s(k, jwb.P5, ewbVar, PorterDuff.Mode.SRC_IN);
        addView(k, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(aeb aebVar) {
        String str;
        qd0 qd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = aebVar.i;
            str = aebVar.D;
            int size = arrayList.size();
            qd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            ca7 ca7Var = (ca7) aebVar.i.get(i);
            long j = ca7Var.l.dialogId;
            TextUtils.isEmpty(str);
            qd0Var.j(i2, aebVar.c, ca7Var.l);
            i2++;
            i++;
        }
        qd0Var.i(i2);
        qd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(jh6.K("HashtagStoriesFoundChannel", aebVar.J, ' ', j10.i("@", str))));
        } else {
            textViewArr[0].setText(jh6.H(' ', "HashtagStoriesFound", aebVar.J));
        }
        this.d[0].setText(jh6.a0(null, null, 2131749078, aebVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(jh6.K("HashtagMessagesFoundChannel", i, ' ', j10.i("@", str2))));
        } else {
            textViewArr[1].setText(jh6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(jh6.a0(null, null, 2131749087, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = jwb.Di;
        ewb ewbVar = this.a;
        SpannableStringBuilder P2 = am.P2(str, i, ewbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) P2.getSpans(0, P2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = P2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = P2.getSpanEnd(characterStyleArr[i2]);
                P2.removeSpan(characterStyleArr[i2]);
                P2.setSpan(new pr4(jwb.Di, ewbVar), spanStart, spanEnd, 0);
            }
            return P2;
        } catch (Exception e) {
            lf4.g(e, true);
            return P2;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(am.X1(this.e, 0, -am.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = jwb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = jwb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
    }
}
