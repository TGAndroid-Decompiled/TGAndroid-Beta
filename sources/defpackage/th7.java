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
public final class th7 extends FrameLayout {
    public final nvb a;
    public final ld0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public th7(Context context, nvb nvbVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = nvbVar;
        setWillNotDraw(false);
        ld0 ld0Var = new ld0(this, false);
        this.b = ld0Var;
        ld0Var.l = true;
        ld0Var.p = ul.M(75.0f);
        ld0Var.o = ul.M(48.0f);
        ld0Var.x = true;
        ld0Var.s = ul.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            qwb.X(this.c[i2], svb.G6, nvbVar);
            this.c[i2].setTypeface(ul.o());
            this.c[i2].setTextSize(1, 14.0f);
            TextView textView = this.c[i2];
            int i3 = 8;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            addView(this.c[i2], n0f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            qwb.X(this.d[i2], svb.z6, nvbVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], n0f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = xg4.k(context, 2131232067);
        qwb.s(k, svb.P5, nvbVar, PorterDuff.Mode.SRC_IN);
        addView(k, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(jdb jdbVar) {
        String str;
        ld0 ld0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = jdbVar.i;
            str = jdbVar.D;
            int size = arrayList.size();
            ld0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            k97 k97Var = (k97) jdbVar.i.get(i);
            long j = k97Var.l.dialogId;
            TextUtils.isEmpty(str);
            ld0Var.j(i2, jdbVar.c, k97Var.l);
            i2++;
            i++;
        }
        ld0Var.i(i2);
        ld0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(fg6.K("HashtagStoriesFoundChannel", jdbVar.J, ' ', f10.i("@", str))));
        } else {
            textViewArr[0].setText(fg6.H(' ', "HashtagStoriesFound", jdbVar.J));
        }
        this.d[0].setText(fg6.a0(null, null, 2131749095, jdbVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(fg6.K("HashtagMessagesFoundChannel", i, ' ', f10.i("@", str2))));
        } else {
            textViewArr[1].setText(fg6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(fg6.a0(null, null, 2131749104, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = svb.Di;
        nvb nvbVar = this.a;
        SpannableStringBuilder O2 = ul.O2(str, i, nvbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) O2.getSpans(0, O2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = O2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = O2.getSpanEnd(characterStyleArr[i2]);
                O2.removeSpan(characterStyleArr[i2]);
                O2.setSpan(new lr4(svb.Di, nvbVar), spanStart, spanEnd, 0);
            }
            return O2;
        } catch (Exception e) {
            if4.g(e, true);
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
        canvas.translate(ul.W1(this.e, 0, -ul.M(62.0f)), 0.0f);
        this.b.g(canvas);
        canvas.restore();
        super.onDraw(canvas);
        Paint V0 = svb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = svb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }
}
