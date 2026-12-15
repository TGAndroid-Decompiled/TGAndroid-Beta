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
public final class eib extends FrameLayout implements vxb {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final s83 f;

    public eib(Context context, s83 s83Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = s83Var;
        paint.setColor(cyb.u0(cyb.k7, s83Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        zu2.p(14.0f, 1, 2131744225, textView, null);
        textView.setTextColor(-1);
        addView(textView, h3f.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(cyb.p1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(bm.M(9.0f));
        addView(textView2, h3f.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        int M = bm.M(16.0f);
        textView3.setBackground(cyb.g0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(bm.o());
        io4.u(14.0f, 2131743501, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, h3f.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = bm.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, bm.M(10.0f), this.a);
        RectF rectF = bm.P;
        rectF.set(M - bm.M(1.0f), height - bm.O(4.6f), bm.M(1.0f) + M, bm.O(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), paint);
        rectF.set(M - bm.M(1.0f), bm.O(2.6f) + height, M + bm.M(1.0f), bm.O(4.6f) + height);
        canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(-bm.O(5.33f));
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
            this.a.setColor(cyb.u0(cyb.k7, this.f));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
