package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
public final class h7 extends LinearLayout {
    public final byte a = 2;
    public Object b;
    public final Object c;

    public h7(y56 y56Var, Context context) {
        super(context);
        this.c = y56Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setWillNotDraw(false);
    }

    public static boolean a(View view, View view2) {
        if (view != view2) {
            if (view.getParent() != null) {
                if (view.getParent() instanceof View) {
                    return a((View) view.getParent(), view2);
                }
                if (view.getParent() == view2 || view.getRootView() == view2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                super.dispatchDraw(canvas);
                ((dxb) this.b).e(canvas, ((uz7) obj).getX() - bm.M(50.0f), getHeight() / 2.0f);
                return;
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                dxc dxcVar = (dxc) obj;
                dxcVar.d(getX(), getY());
                canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), dxcVar.b());
                super.dispatchDraw(canvas);
                return;
            case 6:
                canvas.save();
                jec jecVar = (jec) obj;
                float e = ((gn) this.b).e(jecVar.y);
                if (e > 0.0f) {
                    if (jecVar.c == null) {
                        jecVar.c = new boa(this);
                    }
                    canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                    jecVar.c.a(canvas, e);
                    canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
                }
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 3:
                int[] iArr = (int[]) this.c;
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (!dispatchTouchEvent) {
                    getLocationOnScreen(iArr);
                    motionEvent.offsetLocation(iArr[0], iArr[1]);
                    if (motionEvent.getAction() == 0) {
                        List j = bm.j();
                        if (j != null && j.size() > 1) {
                            for (int size = j.size() - 2; size >= 0; size--) {
                                View view = (View) j.get(size);
                                if (!a(this, view)) {
                                    view.getLocationOnScreen(iArr);
                                    motionEvent.offsetLocation(-iArr[0], -iArr[1]);
                                    dispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
                                    if (dispatchTouchEvent) {
                                        this.b = view;
                                        return true;
                                    }
                                    motionEvent.offsetLocation(iArr[0], iArr[1]);
                                }
                            }
                        }
                    } else {
                        View view2 = (View) this.b;
                        if (view2 != null) {
                            view2.getLocationOnScreen(iArr);
                            motionEvent.offsetLocation(-iArr[0], -iArr[1]);
                            dispatchTouchEvent = view2.dispatchTouchEvent(motionEvent);
                        }
                    }
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.b = null;
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 7:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((nd) this.b);
                getViewTreeObserver().addOnWindowFocusChangeListener(((e8d) this.c).L);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 7:
                getViewTreeObserver().removeOnPreDrawListener((nd) this.b);
                getViewTreeObserver().removeOnWindowFocusChangeListener(((e8d) this.c).L);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        TextView textView;
        float interpolation;
        float f;
        TextView textView2;
        float interpolation2;
        float f2;
        byte b = this.a;
        Object obj = this.c;
        float f3 = 0.0f;
        Layout layout = null;
        switch (b) {
            case 4:
                Paint paint = (Paint) this.b;
                super.onDraw(canvas);
                y56 y56Var = (y56) obj;
                TextView textView3 = (TextView) getChildAt(y56Var.H0);
                int i = y56Var.I0;
                if (i != -1) {
                    textView = (TextView) getChildAt(i);
                } else {
                    textView = null;
                }
                paint.setColor(textView3.getCurrentTextColor());
                float y = ((textView3.getY() + textView3.getHeight()) - textView3.getPaddingBottom()) + bm.M(3.0f);
                Layout layout2 = textView3.getLayout();
                if (textView != null) {
                    layout = textView.getLayout();
                }
                if (layout == null) {
                    interpolation = 0.0f;
                } else {
                    interpolation = a73.f.getInterpolation(y56Var.J0);
                }
                float primaryHorizontal = layout2.getPrimaryHorizontal(layout2.getLineStart(0)) + textView3.getX();
                if (textView != null) {
                    f = layout.getPrimaryHorizontal(layout2.getLineStart(0)) + textView.getX();
                } else {
                    f = 0.0f;
                }
                float V1 = bm.V1(primaryHorizontal, f, interpolation);
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(layout2.getLineEnd(0)) - layout2.getPrimaryHorizontal(layout2.getLineStart(0));
                if (layout != null) {
                    f3 = layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0));
                }
                canvas.drawLine(V1, y, bm.V1(primaryHorizontal2, f3, interpolation) + V1, y, paint);
                return;
            case 5:
                Paint paint2 = (Paint) this.b;
                super.onDraw(canvas);
                l78 l78Var = (l78) obj;
                TextView textView4 = (TextView) getChildAt(l78Var.z0);
                int i2 = l78Var.A0;
                if (i2 != -1) {
                    textView2 = (TextView) getChildAt(i2);
                } else {
                    textView2 = null;
                }
                paint2.setColor(textView4.getCurrentTextColor());
                float y2 = ((textView4.getY() + textView4.getHeight()) - textView4.getPaddingBottom()) + bm.M(3.0f);
                Layout layout3 = textView4.getLayout();
                if (layout3 != null) {
                    if (textView2 != null) {
                        layout = textView2.getLayout();
                    }
                    if (layout == null) {
                        interpolation2 = 0.0f;
                    } else {
                        interpolation2 = a73.f.getInterpolation(l78Var.B0);
                    }
                    float primaryHorizontal3 = layout3.getPrimaryHorizontal(layout3.getLineStart(0)) + textView4.getX();
                    if (layout != null) {
                        f2 = layout.getPrimaryHorizontal(layout3.getLineStart(0)) + textView2.getX();
                    } else {
                        f2 = 0.0f;
                    }
                    float V12 = bm.V1(primaryHorizontal3, f2, interpolation2);
                    float primaryHorizontal4 = layout3.getPrimaryHorizontal(layout3.getLineEnd(0)) - layout3.getPrimaryHorizontal(layout3.getLineStart(0));
                    if (layout != null) {
                        f3 = layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0));
                    }
                    canvas.drawLine(V12, y2, bm.V1(primaryHorizontal4, f3, interpolation2) + V12, y2, paint2);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f = 0.0f;
        float f2 = 14.0f;
        int i3 = 0;
        switch (this.a) {
            case 0:
                t7 t7Var = (t7) this.c;
                t7Var.b.measure(i, i2);
                tt8 swipeBack = t7Var.b.getSwipeBack();
                View view = (View) this.b;
                if (swipeBack != null) {
                    view.getLayoutParams().width = t7Var.b.getSwipeBack().getChildAt(0).getMeasuredWidth();
                } else {
                    view.getLayoutParams().width = t7Var.b.getMeasuredWidth() - bm.M(16.0f);
                }
                super.onMeasure(i, i2);
                return;
            case 4:
                int size = (View.MeasureSpec.getSize(i) / getChildCount()) - bm.M(8.0f);
                for (int i4 = 0; i4 < getChildCount(); i4++) {
                    TextView textView = (TextView) getChildAt(i4);
                    f = Math.max(f, (vu8.e(textView, textView.getPaint()) / textView.getPaint().getTextSize()) * bm.M(14.0f));
                }
                float f3 = size;
                if (f > f3 && size > 0) {
                    f2 = (f3 * 14.0f) / f;
                }
                while (i3 < getChildCount()) {
                    ((TextView) getChildAt(i3)).setTextSize(1, f2);
                    i3++;
                }
                super.onMeasure(i, i2);
                return;
            case 5:
                int size2 = (View.MeasureSpec.getSize(i) / getChildCount()) - bm.M(8.0f);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    TextView textView2 = (TextView) getChildAt(i5);
                    f = Math.max(f, (vu8.e(textView2, textView2.getPaint()) / textView2.getPaint().getTextSize()) * bm.M(14.0f));
                }
                float f4 = size2;
                if (f > f4 && size2 > 0) {
                    f2 = (f4 * 14.0f) / f;
                }
                while (i3 < getChildCount()) {
                    ((TextView) getChildAt(i3)).setTextSize(1, f2);
                    i3++;
                }
                super.onMeasure(i, i2);
                return;
            case 7:
                super.onMeasure(i, 0);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public h7(t7 t7Var, Context context, View view) {
        super(context);
        this.c = t7Var;
        this.b = view;
    }

    public h7(e8d e8dVar, Context context) {
        super(context);
        this.c = e8dVar;
        this.b = new nd(this, (byte) 13);
    }

    public h7(jec jecVar, Context context) {
        super(context);
        this.c = jecVar;
        this.b = new gn(360L, this, a73.h);
    }

    public h7(Activity activity, dxc dxcVar) {
        super(activity);
        this.b = new RectF();
        this.c = dxcVar;
        dxcVar.a(this);
    }

    public h7(Context context) {
        super(context);
        this.c = new int[2];
        this.b = null;
    }

    public h7(l78 l78Var, Context context) {
        super(context);
        this.c = l78Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setWillNotDraw(false);
    }

    public h7(Context context, dxb dxbVar, uz7 uz7Var) {
        super(context);
        this.b = dxbVar;
        this.c = uz7Var;
    }
}
