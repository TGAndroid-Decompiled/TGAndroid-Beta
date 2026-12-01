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
public final class adb extends FrameLayout implements ssb {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final d73 f;

    public adb(Context context, d73 d73Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = d73Var;
        paint.setColor(zsb.v0(zsb.q7, d73Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        et2.q(14.0f, 1, 2131744314, textView, null);
        textView.setTextColor(-1);
        addView(textView, rxe.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(zsb.p1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(gl.M(9.0f));
        addView(textView2, rxe.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(gl.M(13.0f), 0, gl.M(13.0f), 0);
        int M = gl.M(16.0f);
        textView3.setBackground(zsb.i0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(gl.o());
        nf4.v(14.0f, 2131743590, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, rxe.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = gl.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, gl.M(10.0f), this.a);
        RectF rectF = gl.P;
        rectF.set(M - gl.M(1.0f), height - gl.O(4.6f), gl.M(1.0f) + M, gl.O(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), paint);
        rectF.set(M - gl.M(1.0f), gl.O(2.6f) + height, M + gl.M(1.0f), gl.O(4.6f) + height);
        canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(-gl.O(5.33f));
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
            this.a.setColor(zsb.v0(zsb.q7, this.f));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
