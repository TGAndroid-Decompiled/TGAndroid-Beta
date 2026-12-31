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
public final class cbb extends FrameLayout implements tue {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final j63 f;

    public cbb(Context context, j63 j63Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = j63Var;
        paint.setColor(ave.u0(ave.k7, j63Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        os2.q(14.0f, 1, 2131744082, textView, null);
        textView.setTextColor(-1);
        addView(textView, g2i.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(ave.q1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(pm.M(9.0f));
        addView(textView2, g2i.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(pm.M(13.0f), 0, pm.M(13.0f), 0);
        int M = pm.M(16.0f);
        textView3.setBackground(ave.h0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(pm.o());
        of4.v(14.0f, 2131743356, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, g2i.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = pm.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, pm.M(10.0f), this.a);
        RectF rectF = pm.P;
        rectF.set(M - pm.M(1.0f), height - pm.O(4.6f), pm.M(1.0f) + M, pm.O(1.6f) + height);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), paint);
        rectF.set(M - pm.M(1.0f), pm.O(2.6f) + height, M + pm.M(1.0f), pm.O(4.6f) + height);
        canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), paint);
    }

    public void set(jxb jxbVar) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (jxbVar != null && !TextUtils.isEmpty(jxbVar.text)) {
            textView.setTranslationY(-pm.O(5.33f));
            textView2.setText(jxbVar.text);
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
            this.a.setColor(ave.u0(ave.k7, this.f));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
