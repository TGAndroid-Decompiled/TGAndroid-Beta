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
public final class sq7 extends FrameLayout {
    public final h8c a;
    public final cf0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public sq7(Context context, h8c h8cVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = h8cVar;
        setWillNotDraw(false);
        cf0 cf0Var = new cf0(this, false);
        this.b = cf0Var;
        cf0Var.l = true;
        cf0Var.p = cn.M(75.0f);
        cf0Var.o = cn.M(48.0f);
        cf0Var.x = true;
        cf0Var.s = cn.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            n9c.X(this.c[i2], l8c.A6, h8cVar);
            this.c[i2].setTypeface(cn.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], mgf.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            n9c.X(this.d[i2], l8c.t6, h8cVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], mgf.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView l = rl4.l(context, 2131232074);
        n9c.s(l, l8c.J5, h8cVar, PorterDuff.Mode.SRC_IN);
        addView(l, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(hpb hpbVar) {
        String str;
        cf0 cf0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = hpbVar.i;
            str = hpbVar.D;
            int size = arrayList.size();
            cf0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            fi7 fi7Var = (fi7) hpbVar.i.get(i);
            long j = fi7Var.l.dialogId;
            TextUtils.isEmpty(str);
            cf0Var.j(i2, hpbVar.c, fi7Var.l);
            i2++;
            i++;
        }
        cf0Var.i(i2);
        cf0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(xo6.K("HashtagStoriesFoundChannel", hpbVar.J, ' ', y50.i("@", str))));
        } else {
            textViewArr[0].setText(xo6.H(' ', "HashtagStoriesFound", hpbVar.J));
        }
        this.d[0].setText(xo6.a0(null, null, 2131748987, hpbVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(xo6.K("HashtagMessagesFoundChannel", i, ' ', y50.i("@", str2))));
        } else {
            textViewArr[1].setText(xo6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(xo6.a0(null, null, 2131748996, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = l8c.xi;
        h8c h8cVar = this.a;
        SpannableStringBuilder Q2 = cn.Q2(str, i, h8cVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) Q2.getSpans(0, Q2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = Q2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = Q2.getSpanEnd(characterStyleArr[i2]);
                Q2.removeSpan(characterStyleArr[i2]);
                Q2.setSpan(new fx4(l8c.xi, h8cVar), spanStart, spanEnd, 0);
            }
            return Q2;
        } catch (Exception e) {
            tk4.g(e, true);
            return Q2;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e > 0.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.e) * 255.0f), 31);
        } else {
            canvas.save();
        }
        canvas.translate(cn.Y1(this.e, 0, -cn.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = l8c.V0(this.a);
        if (V0 == null) {
            V0 = l8c.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }
}
