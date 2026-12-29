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
public final class gib extends FrameLayout implements rle {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final y73 f;

    public gib(Context context, y73 y73Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = y73Var;
        paint.setColor(yle.u0(yle.k7, y73Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        eu2.q(14.0f, 1, 2131744084, textView, null);
        textView.setTextColor(-1);
        addView(textView, euh.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(yle.q1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(nm.M(9.0f));
        addView(textView2, euh.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(nm.M(13.0f), 0, nm.M(13.0f), 0);
        int M = nm.M(16.0f);
        textView3.setBackground(yle.h0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(nm.o());
        sh4.u(14.0f, 2131743358, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, euh.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = nm.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, nm.M(10.0f), this.a);
        RectF rectF = nm.P;
        rectF.set(M - nm.M(1.0f), height - nm.O(4.6f), nm.M(1.0f) + M, nm.O(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), paint);
        rectF.set(M - nm.M(1.0f), nm.O(2.6f) + height, M + nm.M(1.0f), nm.O(4.6f) + height);
        canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(-nm.O(5.33f));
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
            this.a.setColor(yle.u0(yle.k7, this.f));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
