package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bi8 extends FrameLayout {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bi8(di8 di8Var, Context context) {
        super(context);
        this.f = di8Var;
        View mf0Var = new mf0(context);
        this.b = mf0Var;
        addView(mf0Var, j3f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230870);
        addView(linearLayout, j3f.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView m = dt8.m(linearLayout, textView, j3f.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setMaxLines(1);
        m.setGravity(80);
        linearLayout.addView(m, j3f.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(eyb.K0(false));
        addView(view, j3f.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Paint paint = (Paint) this.e;
                Paint paint2 = (Paint) this.d;
                RectF rectF = bm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = bm.M(8.0f);
                Paint paint3 = (Paint) this.c;
                paint3.setColor(0);
                float O = bm.O(1.0f);
                float O2 = bm.O(0.33f);
                y0c y0cVar = (y0c) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, hp2.o(-16777216, (int) (y0cVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                o0c o0cVar = y0cVar.z0;
                yha yhaVar = (yha) this.b;
                eyb.G1(this, o0cVar, yhaVar);
                canvas.drawRoundRect(rectF, M, M, yhaVar.b(y0cVar.T1.getAlpha(), 1));
                if (y0cVar.O1) {
                    float f = y0cVar.p1;
                    if (f > 0.0f) {
                        paint.setColor(hp2.o(-16777216, (int) (f * 255.0f * y0cVar.q1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (y0cVar.T1.getAlpha() * 30.0f));
                canvas.drawRoundRect(rectF, M, M, paint2);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                Paint paint = ((di8) this.f).e;
                mf0 mf0Var = (mf0) this.b;
                if (!mf0Var.getImageReceiver().E() || mf0Var.getImageReceiver().i1 != 1.0f) {
                    paint.setColor(eyb.v0(null, eyb.R9, false));
                    canvas.drawRect(0.0f, 0.0f, mf0Var.getMeasuredWidth(), mf0Var.getMeasuredHeight(), paint);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ((View) this.e).drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public bi8(y0c y0cVar, Activity activity) {
        super(activity);
        this.f = y0cVar;
        this.b = new yha(y0cVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
