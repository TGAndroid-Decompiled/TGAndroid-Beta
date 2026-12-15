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
public final class rj7 extends FrameLayout {
    public final cyb a;
    public final rd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public rj7(Context context, cyb cybVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = cybVar;
        setWillNotDraw(false);
        rd0 rd0Var = new rd0(this, false);
        this.b = rd0Var;
        rd0Var.l = true;
        rd0Var.p = bm.M(75.0f);
        rd0Var.o = bm.M(48.0f);
        rd0Var.x = true;
        rd0Var.s = bm.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            izb.X(this.c[i2], gyb.A6, cybVar);
            this.c[i2].setTypeface(bm.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], l3f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            izb.X(this.d[i2], gyb.t6, cybVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], l3f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = jo4.k(context, 2131232069);
        izb.s(k, gyb.J5, cybVar, PorterDuff.Mode.SRC_IN);
        addView(k, l3f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(sfb sfbVar) {
        String str;
        rd0 rd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = sfbVar.i;
            str = sfbVar.D;
            int size = arrayList.size();
            rd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            db7 db7Var = (db7) sfbVar.i.get(i);
            long j = db7Var.l.dialogId;
            TextUtils.isEmpty(str);
            rd0Var.j(i2, sfbVar.c, db7Var.l);
            i2++;
            i++;
        }
        rd0Var.i(i2);
        rd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(ki6.K("HashtagStoriesFoundChannel", sfbVar.J, ' ', o40.j("@", str))));
        } else {
            textViewArr[0].setText(ki6.H(' ', "HashtagStoriesFound", sfbVar.J));
        }
        this.d[0].setText(ki6.a0(null, null, 2131749069, sfbVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(ki6.K("HashtagMessagesFoundChannel", i, ' ', o40.j("@", str2))));
        } else {
            textViewArr[1].setText(ki6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(ki6.a0(null, null, 2131749078, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = gyb.xi;
        cyb cybVar = this.a;
        SpannableStringBuilder P2 = bm.P2(str, i, cybVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) P2.getSpans(0, P2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = P2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = P2.getSpanEnd(characterStyleArr[i2]);
                P2.removeSpan(characterStyleArr[i2]);
                P2.setSpan(new fs4(gyb.xi, cybVar), spanStart, spanEnd, 0);
            }
            return P2;
        } catch (Exception e) {
            cg4.g(e, true);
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
        canvas.translate(bm.X1(this.e, 0, -bm.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint T0 = gyb.T0(this.a);
        if (T0 == null) {
            T0 = gyb.h0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), T0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }
}
