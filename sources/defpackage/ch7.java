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
public final class ch7 extends FrameLayout {
    public final stb a;
    public final fd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public ch7(Context context, stb stbVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = stbVar;
        setWillNotDraw(false);
        fd0 fd0Var = new fd0(this, false);
        this.b = fd0Var;
        fd0Var.l = true;
        fd0Var.p = ol.M(75.0f);
        fd0Var.o = ol.M(48.0f);
        fd0Var.x = true;
        fd0Var.s = ol.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            vub.X(this.c[i2], xtb.G6, stbVar);
            this.c[i2].setTypeface(ol.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], tye.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            vub.X(this.d[i2], xtb.z6, stbVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], tye.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = jg4.k(context, 2131232067);
        vub.s(k, xtb.P5, stbVar, PorterDuff.Mode.SRC_IN);
        addView(k, tye.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(lbb lbbVar) {
        String str;
        fd0 fd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = lbbVar.i;
            str = lbbVar.D;
            int size = arrayList.size();
            fd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            t87 t87Var = (t87) lbbVar.i.get(i);
            long j = t87Var.l.dialogId;
            TextUtils.isEmpty(str);
            fd0Var.j(i2, lbbVar.c, t87Var.l);
            i2++;
            i++;
        }
        fd0Var.i(i2);
        fd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(pf6.K("HashtagStoriesFoundChannel", lbbVar.J, ' ', z00.i("@", str))));
        } else {
            textViewArr[0].setText(pf6.H(' ', "HashtagStoriesFound", lbbVar.J));
        }
        this.d[0].setText(pf6.a0(null, null, 2131749094, lbbVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(pf6.K("HashtagMessagesFoundChannel", i, ' ', z00.i("@", str2))));
        } else {
            textViewArr[1].setText(pf6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(pf6.a0(null, null, 2131749103, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = xtb.Fi;
        stb stbVar = this.a;
        SpannableStringBuilder N2 = ol.N2(str, i, stbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) N2.getSpans(0, N2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = N2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = N2.getSpanEnd(characterStyleArr[i2]);
                N2.removeSpan(characterStyleArr[i2]);
                N2.setSpan(new ar4(xtb.Fi, stbVar), spanStart, spanEnd, 0);
            }
            return N2;
        } catch (Exception e) {
            ve4.g(e, true);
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
        canvas.translate(ol.V1(this.e, 0, -ol.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint U0 = xtb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = xtb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), U0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
    }
}
