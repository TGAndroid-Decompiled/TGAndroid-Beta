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
public final class ig7 extends FrameLayout {
    public final vsb a;
    public final sc0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public ig7(Context context, vsb vsbVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = vsbVar;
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
            xtb.X(this.c[i2], zsb.G6, vsbVar);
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
            addView(this.c[i2], rxe.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            xtb.X(this.d[i2], zsb.z6, vsbVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], rxe.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = nf4.k(context, 2131232067);
        xtb.s(k, zsb.P5, vsbVar, PorterDuff.Mode.SRC_IN);
        addView(k, rxe.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(oab oabVar) {
        String str;
        sc0 sc0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = oabVar.i;
            str = oabVar.D;
            int size = arrayList.size();
            sc0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            z77 z77Var = (z77) oabVar.i.get(i);
            long j = z77Var.l.dialogId;
            TextUtils.isEmpty(str);
            sc0Var.j(i2, oabVar.c, z77Var.l);
            i2++;
            i++;
        }
        sc0Var.i(i2);
        sc0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(ue6.K("HashtagStoriesFoundChannel", oabVar.J, ' ', m00.i("@", str))));
        } else {
            textViewArr[0].setText(ue6.H(' ', "HashtagStoriesFound", oabVar.J));
        }
        this.d[0].setText(ue6.a0(null, null, 2131749094, oabVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(ue6.K("HashtagMessagesFoundChannel", i, ' ', m00.i("@", str2))));
        } else {
            textViewArr[1].setText(ue6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(ue6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = zsb.Fi;
        vsb vsbVar = this.a;
        SpannableStringBuilder N2 = gl.N2(str, i, vsbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) N2.getSpans(0, N2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = N2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = N2.getSpanEnd(characterStyleArr[i2]);
                N2.removeSpan(characterStyleArr[i2]);
                N2.setSpan(new gq4(zsb.Fi, vsbVar), spanStart, spanEnd, 0);
            }
            return N2;
        } catch (Exception e) {
            zd4.g(e, true);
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
        Paint U0 = zsb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = zsb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }
}
