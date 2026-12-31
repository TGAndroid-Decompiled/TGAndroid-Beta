package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SessionsActivity;
public final class u98 extends rb9 {
    public final byte i3;
    public final Object j3;

    public u98(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        switch (this.i3) {
            case 8:
                return true;
            case 12:
                if (!((trf) this.j3).n) {
                    return true;
                }
                int M = pm.M(6.0f);
                RectF rectF = ((rrf) view).c;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return true;
                }
                return false;
            default:
                return super.O0(view, f, f2);
        }
    }

    @Override
    public final boolean Z0() {
        switch (this.i3) {
            case 11:
                if (getAdapter() != null && ((fjf) this.j3).A1 && getAdapter().b() <= 2) {
                    return true;
                }
                return false;
            default:
                return super.Z0();
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.i3) {
            case 12:
                super.addView(view, i, layoutParams);
                if (((trf) this.j3).c0) {
                    view.setScaleX(0.3f);
                    view.setScaleY(0.3f);
                    view.setAlpha(0.0f);
                    return;
                }
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
                return;
            default:
                super.addView(view, i, layoutParams);
                return;
        }
    }

    @Override
    public final Integer d1(int i) {
        int i2;
        switch (this.i3) {
            case 4:
                return 0;
            case 5:
            default:
                return super.d1(i);
            case 6:
                i2 = ((SessionsActivity) this.j3).terminateAllSessionsRow;
                wue wueVar = this.r2;
                if (i == i2) {
                    return Integer.valueOf(ave.q1(0.1f, ave.u0(ave.j7, wueVar)));
                }
                return Integer.valueOf(ave.u0(ave.c6, wueVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        View view;
        byte b = this.i3;
        int i = 0;
        Object obj = this.j3;
        switch (b) {
            case 0:
                v98 v98Var = (v98) obj;
                Paint paint = v98Var.x;
                RectF rectF = v98Var.s;
                RectF rectF2 = v98Var.r;
                RectF rectF3 = v98Var.n;
                l86 l86Var = v98Var.b;
                if (!v98Var.f.isEmpty()) {
                    float f = v98Var.e.f(false, v98Var.d);
                    double d = f;
                    int j = Utilities.j((int) Math.floor(d), arrayList.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), arrayList.size() - 1, 0);
                    View m = l86Var.m(j);
                    View m2 = l86Var.m(j2);
                    if (m == null) {
                        if (m2 != null) {
                            view = m2;
                        }
                    } else {
                        view = m;
                    }
                    rectF3.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (m2 != null) {
                        m = m2;
                    }
                    rectF2.set(m.getLeft(), m.getTop(), m.getRight(), m.getBottom());
                    pm.Z1(f - j, rectF3, rectF2, rectF);
                    paint.setColor(v98Var.y);
                    float height = rectF.height() / 2.0f;
                    canvas.drawRoundRect(rectF, height, height, paint);
                    super.dispatchDraw(canvas);
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                sk3 sk3Var = (sk3) obj;
                l86 l86Var2 = sk3Var.i0;
                ad3 ad3Var = sk3Var.g0;
                e1a e1aVar = sk3Var.h0;
                if (e1aVar != null && ad3Var != null && l86Var2 != null && e1aVar.q0) {
                    canvas.save();
                    invalidate();
                    int b2 = e1aVar.b() - 1;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.U(childAt) == b2) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (e1aVar != null && ad3Var != null && l86Var2 != null && e1aVar.q0) {
                    canvas.restore();
                }
                if (e1aVar != null && e1aVar.s0 != null) {
                    canvas.save();
                    canvas.translate(e1aVar.s0.getLeft(), e1aVar.s0.getTranslationY() + e1aVar.s0.getTop());
                    e1aVar.s0.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                c99 c99Var = (c99) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && c99Var.getPullingLeftProgress() > 0.95f) {
                        c99Var.o();
                    } else if (c99Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator = c99Var.C0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(c99Var.F0, 0.0f);
                        c99Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new gv8(c99Var, (byte) 11));
                        c99Var.C0.setDuration(150L);
                        c99Var.C0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 4:
                LinearLayout linearLayout = ((n0a) obj).f;
                if (linearLayout != null && linearLayout.getAlpha() > 0.5f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                paf pafVar = (paf) obj;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < pafVar.C0(true) - getTop()) {
                    pafVar.dismiss();
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float floatValue;
        float floatValue2;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                p99 p99Var = ((c99) obj).p0;
                if (p99Var != null && (view instanceof a99) && ((a99) view).e.equals(p99Var)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 9:
                l7b l7bVar = (l7b) obj;
                sq sqVar = l7bVar.e2;
                if ((view instanceof p5b) && l7bVar.K1) {
                    int b2 = l7bVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) sqVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) sqVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) sqVar.f;
                    if (!arrayList3.isEmpty()) {
                        f = ((Float) arrayList3.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    canvas.translate(floatValue2, f);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    invalidate();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.i3) {
            case 0:
                super.invalidate();
                g98 g98Var = ((v98) this.j3).J;
                if (g98Var != null) {
                    g98Var.run();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        wue wueVar = this.r2;
        Object obj = this.j3;
        switch (b) {
            case 7:
                boolean h = zw2.e().h(motionEvent, ((sma) obj).k1, null, wueVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 8:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 9:
                l7b l7bVar = (l7b) obj;
                if (l7bVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = zw2.e().h(motionEvent, l7bVar.l1, l7bVar.f2, wueVar);
                if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((b0a) obj).a();
                return;
            case 8:
                ((iua) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 1:
                k89 k89Var = (k89) this.j3;
                y67 y67Var = k89Var.N;
                if (y67Var != null) {
                    y67Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
                }
                super.onMeasure(i, i2);
                k89Var.f();
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        switch (this.i3) {
            case 10:
                return true;
            default:
                return super.onRequestFocusInDescendants(i, rect);
        }
    }

    @Override
    public final void requestChildFocus(View view, View view2) {
        switch (this.i3) {
            case 10:
                return;
            default:
                super.requestChildFocus(view, view2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (!((sma) obj).p1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 8:
            default:
                super.requestLayout();
                return;
            case 9:
                if (!((l7b) obj).Z1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 12:
                super.setAlpha(f);
                ((trf) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.i3) {
            case 11:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public u98(KeyEvent.Callback callback, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.i3 = b;
        this.j3 = callback;
    }

    private final void I1(View view, View view2) {
    }
}
