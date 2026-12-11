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
public final class lgb extends FrameLayout implements bwb {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final e83 f;

    public lgb(Context context, e83 e83Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = e83Var;
        paint.setColor(jwb.w0(jwb.q7, e83Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        ku2.q(14.0f, 1, 2131744241, textView, null);
        textView.setTextColor(-1);
        addView(textView, b1f.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(jwb.r1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(am.M(9.0f));
        addView(textView2, b1f.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(am.M(13.0f), 0, am.M(13.0f), 0);
        int M = am.M(16.0f);
        textView3.setBackground(jwb.i0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(am.o());
        ah4.u(14.0f, 2131743517, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, b1f.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = am.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, am.M(10.0f), this.a);
        RectF rectF = am.P;
        rectF.set(M - am.M(1.0f), height - am.O(4.6f), am.M(1.0f) + M, am.O(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), paint);
        rectF.set(M - am.M(1.0f), am.O(2.6f) + height, M + am.M(1.0f), am.O(4.6f) + height);
        canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(-am.O(5.33f));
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
            this.a.setColor(jwb.w0(jwb.q7, this.f));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
