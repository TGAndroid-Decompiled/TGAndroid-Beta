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
    public final ysb a;
    public final sc0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public jg7(Context context, ysb ysbVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = ysbVar;
        setWillNotDraw(false);
        sc0 sc0Var = new sc0(this, false);
        this.b = sc0Var;
        sc0Var.l = true;
        sc0Var.p = gl.M(75.0f);
        sc0Var.o = gl.M(48.0f);
        sc0Var.x = true;
        sc0Var.s = gl.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            aub.X(this.c[i2], ctb.G6, ysbVar);
            this.c[i2].setTypeface(gl.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], uxe.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            aub.X(this.d[i2], ctb.z6, ysbVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], uxe.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = of4.k(context, 2131232067);
        aub.s(k, ctb.P5, ysbVar, PorterDuff.Mode.SRC_IN);
        addView(k, uxe.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(rab rabVar) {
        String str;
        sc0 sc0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = rabVar.i;
            str = rabVar.D;
            int size = arrayList.size();
            sc0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            a87 a87Var = (a87) rabVar.i.get(i);
            long j = a87Var.l.dialogId;
            TextUtils.isEmpty(str);
            sc0Var.j(i2, rabVar.c, a87Var.l);
            i2++;
            i++;
        }
        sc0Var.i(i2);
        sc0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(ve6.K("HashtagStoriesFoundChannel", rabVar.J, ' ', m00.i("@", str))));
        } else {
            textViewArr[0].setText(ve6.H(' ', "HashtagStoriesFound", rabVar.J));
        }
        this.d[0].setText(ve6.a0(null, null, 2131749094, rabVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(ve6.K("HashtagMessagesFoundChannel", i, ' ', m00.i("@", str2))));
        } else {
            textViewArr[1].setText(ve6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(ve6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = ctb.Fi;
        ysb ysbVar = this.a;
        SpannableStringBuilder N2 = gl.N2(str, i, ysbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) N2.getSpans(0, N2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = N2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = N2.getSpanEnd(characterStyleArr[i2]);
                N2.removeSpan(characterStyleArr[i2]);
                N2.setSpan(new hq4(ctb.Fi, ysbVar), spanStart, spanEnd, 0);
            }
            return N2;
        } catch (Exception e) {
            ae4.g(e, true);
            return N2;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(gl.V1(this.e, 0, -gl.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = ctb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = ctb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }
}
