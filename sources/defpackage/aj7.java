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
public final class aj7 extends FrameLayout {
    public final iwb a;
    public final qd0 b;
    public final TextView[] c;
    public final TextView[] d;
    public float e;
    public ValueAnimator f;

    public aj7(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.c = new TextView[2];
        this.d = new TextView[2];
        this.a = iwbVar;
        setWillNotDraw(false);
        qd0 qd0Var = new qd0(this, false);
        this.b = qd0Var;
        qd0Var.l = true;
        qd0Var.p = bm.M(75.0f);
        qd0Var.o = bm.M(48.0f);
        qd0Var.x = true;
        qd0Var.s = bm.M(22.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.c[i2] = new TextView(context);
            lxb.X(this.c[i2], nwb.G6, iwbVar);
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
            addView(this.c[i2], k1f.d(-1, -2.0f, 48, 76.0f, 7.0f, 40.0f, 0.0f));
            this.d[i2] = new TextView(context);
            lxb.X(this.d[i2], nwb.z6, iwbVar);
            this.d[i2].setTextSize(1, 12.0f);
            TextView textView2 = this.d[i2];
            if (i2 == 0) {
                i3 = 0;
            }
            textView2.setVisibility(i3);
            addView(this.d[i2], k1f.d(-1, -2.0f, 48, 76.0f, 26.33f, 40.0f, 0.0f));
        }
        ImageView k = bh4.k(context, 2131232069);
        lxb.s(k, nwb.P5, iwbVar, PorterDuff.Mode.SRC_IN);
        addView(k, k1f.d(24, 24.0f, 21, 0.0f, 0.0f, 8.66f, 0.0f));
    }

    public final boolean a(feb febVar) {
        String str;
        qd0 qd0Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = febVar.i;
            str = febVar.D;
            int size = arrayList.size();
            qd0Var = this.b;
            if (i >= size || i2 >= 3) {
                break;
            }
            pa7 pa7Var = (pa7) febVar.i.get(i);
            long j = pa7Var.l.dialogId;
            TextUtils.isEmpty(str);
            qd0Var.j(i2, febVar.c, pa7Var.l);
            i2++;
            i++;
        }
        qd0Var.i(i2);
        qd0Var.a(false, true);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[0].setText(c(kh6.K("HashtagStoriesFoundChannel", febVar.J, ' ', k10.i("@", str))));
        } else {
            textViewArr[0].setText(kh6.H(' ', "HashtagStoriesFound", febVar.J));
        }
        this.d[0].setText(kh6.a0(null, null, 2131749086, febVar.C));
        if (i2 <= 0) {
            return false;
        }
        return true;
    }

    public final void b(int i, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str2);
        TextView[] textViewArr = this.c;
        if (!isEmpty) {
            textViewArr[1].setText(c(kh6.K("HashtagMessagesFoundChannel", i, ' ', k10.i("@", str2))));
        } else {
            textViewArr[1].setText(kh6.H(' ', "HashtagMessagesFound", i));
        }
        this.d[1].setText(kh6.a0(null, null, 2131749095, str));
    }

    public final SpannableStringBuilder c(String str) {
        int i = nwb.Di;
        iwb iwbVar = this.a;
        SpannableStringBuilder P2 = bm.P2(str, i, iwbVar, null, false);
        try {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) P2.getSpans(0, P2.length(), CharacterStyle.class);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                int spanStart = P2.getSpanStart(characterStyleArr[i2]);
                int spanEnd = P2.getSpanEnd(characterStyleArr[i2]);
                P2.removeSpan(characterStyleArr[i2]);
                P2.setSpan(new rr4(nwb.Di, iwbVar), spanStart, spanEnd, 0);
            }
            return P2;
        } catch (Exception e) {
            mf4.g(e, true);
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
        Paint V0 = nwb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = nwb.j0;
        }
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), V0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }
}
