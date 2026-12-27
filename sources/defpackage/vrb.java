package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vrb extends FrameLayout implements hrd {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ua3 f;

    public vrb(Context context, ua3 ua3Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = ua3Var;
        paint.setColor(ord.u0(ord.k7, ua3Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        sw2.q(14.0f, 1, 2131744118, textView, null);
        textView.setTextColor(-1);
        addView(textView, tzg.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(ord.q1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(an.M(9.0f));
        addView(textView2, tzg.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(an.M(13.0f), 0, an.M(13.0f), 0);
        int M = an.M(16.0f);
        textView3.setBackground(ord.h0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(an.o());
        kl4.u(14.0f, 2131743392, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, tzg.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = an.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, an.M(10.0f), this.a);
        RectF rectF = an.P;
        rectF.set(M - an.M(1.0f), height - an.O(4.6f), an.M(1.0f) + M, an.O(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), paint);
        rectF.set(M - an.M(1.0f), an.O(2.6f) + height, M + an.M(1.0f), an.O(4.6f) + height);
        canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(-an.O(5.33f));
            textView2.setText(tL_error.text);
            textView2.setVisibility(0);
            return;
        }
        textView.setTranslationY(0.0f);
        textView2.setVisibility(8);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.e.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(ord.u0(ord.k7, this.f));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
