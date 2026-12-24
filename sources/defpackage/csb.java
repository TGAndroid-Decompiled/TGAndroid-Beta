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
public final class csb extends FrameLayout implements e8c {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final cb3 f;

    public csb(Context context, cb3 cb3Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = cb3Var;
        paint.setColor(l8c.u0(l8c.k7, cb3Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        ax2.q(14.0f, 1, 2131744115, textView, null);
        textView.setTextColor(-1);
        addView(textView, mgf.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(l8c.q1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(cn.M(9.0f));
        addView(textView2, mgf.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(cn.M(13.0f), 0, cn.M(13.0f), 0);
        int M = cn.M(16.0f);
        textView3.setBackground(l8c.h0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(cn.o());
        rl4.u(14.0f, 2131743389, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, mgf.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = cn.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, cn.M(10.0f), this.a);
        RectF rectF = cn.P;
        rectF.set(M - cn.M(1.0f), height - cn.O(4.6f), cn.M(1.0f) + M, cn.O(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), paint);
        rectF.set(M - cn.M(1.0f), cn.O(2.6f) + height, M + cn.M(1.0f), cn.O(4.6f) + height);
        canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(-cn.O(5.33f));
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
            this.a.setColor(l8c.u0(l8c.k7, this.f));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
