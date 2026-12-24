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
public final class sj8 extends FrameLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sj8(uj8 uj8Var, Context context) {
        super(context);
        this.f = uj8Var;
        View mf0Var = new mf0(context);
        this.b = mf0Var;
        addView(mf0Var, n6f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230870);
        addView(linearLayout, n6f.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView j = nu9.j(linearLayout, textView, n6f.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = j;
        j.setTextSize(1, 13.0f);
        j.setTextColor(-1);
        j.setSingleLine(true);
        j.setEllipsize(truncateAt);
        j.setMaxLines(1);
        j.setGravity(80);
        linearLayout.addView(j, n6f.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(p0c.L0(false));
        addView(view, n6f.c(-1.0f, -1));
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
                k3c k3cVar = (k3c) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, fp2.p(-16777216, (int) (k3cVar.T1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                a3c a3cVar = k3cVar.z0;
                wja wjaVar = (wja) this.b;
                p0c.G1(this, a3cVar, wjaVar);
                canvas.drawRoundRect(rectF, M, M, wjaVar.b(k3cVar.T1.getAlpha(), 1));
                if (k3cVar.O1) {
                    float f = k3cVar.p1;
                    if (f > 0.0f) {
                        paint.setColor(fp2.p(-16777216, (int) (f * 255.0f * k3cVar.q1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (k3cVar.T1.getAlpha() * 30.0f));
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
                Paint paint = ((uj8) this.f).e;
                mf0 mf0Var = (mf0) this.b;
                if (!mf0Var.getImageReceiver().D() || mf0Var.getImageReceiver().i1 != 1.0f) {
                    paint.setColor(p0c.v0(null, p0c.R9, false));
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

    public sj8(k3c k3cVar, Activity activity) {
        super(activity);
        this.f = k3cVar;
        this.b = new wja(k3cVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
