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
public final class abb extends FrameLayout implements tqb {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final f73 f;

    public abb(Context context, f73 f73Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = f73Var;
        paint.setColor(brb.v0(brb.q7, f73Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        ht2.r(14.0f, 1, 2131744290, textView, null);
        textView.setTextColor(-1);
        addView(textView, dve.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(brb.p1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(hm.L(9.0f));
        addView(textView2, dve.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(hm.L(13.0f), 0, hm.L(13.0f), 0);
        int L = hm.L(16.0f);
        textView3.setBackground(brb.i0(L, L, L, L, 536870911, 956301311, 956301311));
        textView3.setTypeface(hm.o());
        te4.u(14.0f, 2131743566, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, dve.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float L = hm.L(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(L, height, hm.L(10.0f), this.a);
        RectF rectF = hm.P;
        rectF.set(L - hm.L(1.0f), height - hm.N(4.6f), hm.L(1.0f) + L, hm.N(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), paint);
        rectF.set(L - hm.L(1.0f), hm.N(2.6f) + height, L + hm.L(1.0f), hm.N(4.6f) + height);
        canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(-hm.N(5.33f));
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
            this.a.setColor(brb.v0(brb.q7, this.f));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
