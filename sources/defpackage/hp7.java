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
public final class hp7 extends FrameLayout {
    public final f6c a;
    public final ce0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public hp7(Context context, f6c f6cVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = f6cVar;
        setWillNotDraw(false);
        ce0 ce0Var = new ce0(this, false);
        this.b = ce0Var;
        ce0Var.l = true;
        ce0Var.p = cm.M(75.0f);
        ce0Var.o = cm.M(48.0f);
        ce0Var.x = true;
        ce0Var.s = cm.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            m7c.X(this.c[i2], j6c.A6, f6cVar);
            this.c[i2].setTypeface(cm.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], zdf.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            m7c.X(this.d[i2], j6c.t6, f6cVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], zdf.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView l = nk4.l(context, 2131232073);
        m7c.s(l, j6c.J5, f6cVar, PorterDuff.Mode.SRC_IN);
        addView(l, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(jnb jnbVar) {
        String str;
        ce0 ce0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = jnbVar.i;
            str = jnbVar.D;
            int size = arrayList.size();
            ce0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            ug7 ug7Var = (ug7) jnbVar.i.get(i);
            long j = ug7Var.l.dialogId;
            TextUtils.isEmpty(str);
            ce0Var.j(i2, jnbVar.c, ug7Var.l);
            i2++;
            i++;
        }
        ce0Var.i(i2);
        ce0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(on6.K("HashtagStoriesFoundChannel", jnbVar.J, ' ', y40.i("@", str))));
        } else {
            textViewArr[0].setText(on6.H(' ', "HashtagStoriesFound", jnbVar.J));
        }
        this.d[0].setText(on6.a0(null, null, 2131749033, jnbVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(on6.K("HashtagMessagesFoundChannel", i, ' ', y40.i("@", str2))));
        } else {
            textViewArr[1].setText(on6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(on6.a0(null, null, 2131749042, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = j6c.xi;
        f6c f6cVar = this.a;
        SpannableStringBuilder P2 = cm.P2(str, i, f6cVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) P2.getSpans(0, P2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = P2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = P2.getSpanEnd(characterStyleArr[i2]);
                P2.removeSpan(characterStyleArr[i2]);
                P2.setSpan(new bw4(j6c.xi, f6cVar), spanStart, spanEnd, 0);
            }
            return P2;
        } catch (Exception e) {
            pj4.g(e, true);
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
        canvas.translate(cm.X1(this.e, 0, -cm.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint T0 = j6c.T0(this.a);
        if (T0 == null) {
            T0 = j6c.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), T0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }
}
