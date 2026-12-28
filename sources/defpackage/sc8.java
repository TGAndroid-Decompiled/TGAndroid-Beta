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
public final class sc8 extends kf9 {
    public final byte i3;
    public final Object j3;

    public sc8(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        switch (this.i3) {
            case 7:
                return true;
            case 11:
                if (!((sff) this.j3).n) {
                    return true;
                }
                int M = nm.M(6.0f);
                RectF rectF = ((qff) view).c;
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
            case 10:
                if (getAdapter() != null && ((k7f) this.j3).A1 && getAdapter().b() <= 2) {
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
            case 11:
                super.addView(view, i, layoutParams);
                if (((sff) this.j3).c0) {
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
            case 3:
                return 0;
            case 4:
            default:
                return super.d1(i);
            case 5:
                i2 = ((SessionsActivity) this.j3).terminateAllSessionsRow;
                wie wieVar = this.r2;
                if (i == i2) {
                    return Integer.valueOf(aje.q1(0.1f, aje.u0(aje.j7, wieVar)));
                }
                return Integer.valueOf(aje.u0(aje.c6, wieVar));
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
                tc8 tc8Var = (tc8) obj;
                Paint paint = tc8Var.x;
                RectF rectF = tc8Var.s;
                RectF rectF2 = tc8Var.r;
                RectF rectF3 = tc8Var.n;
                tb6 tb6Var = tc8Var.b;
                if (!tc8Var.f.isEmpty()) {
                    float f = tc8Var.e.f(false, tc8Var.d);
                    double d = f;
                    int j = Utilities.j((int) Math.floor(d), arrayList.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), arrayList.size() - 1, 0);
                    View m = tb6Var.m(j);
                    View m2 = tb6Var.m(j2);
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
                    nm.Z1(f - j, rectF3, rectF2, rectF);
                    paint.setColor(tc8Var.y);
                    float height = rectF.height() / 2.0f;
                    canvas.drawRoundRect(rectF, height, height, paint);
                    super.dispatchDraw(canvas);
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 4:
                hm3 hm3Var = (hm3) obj;
                tb6 tb6Var2 = hm3Var.i0;
                qe3 qe3Var = hm3Var.g0;
                i5a i5aVar = hm3Var.h0;
                if (i5aVar != null && qe3Var != null && tb6Var2 != null && i5aVar.q0) {
                    canvas.save();
                    invalidate();
                    int b2 = i5aVar.b() - 1;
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
                if (i5aVar != null && qe3Var != null && tb6Var2 != null && i5aVar.q0) {
                    canvas.restore();
                }
                if (i5aVar != null && i5aVar.s0 != null) {
                    canvas.save();
                    canvas.translate(i5aVar.s0.getLeft(), i5aVar.s0.getTranslationY() + i5aVar.s0.getTop());
                    i5aVar.s0.draw(canvas);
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
            case 1:
                vc9 vc9Var = (vc9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && vc9Var.getPullingLeftProgress() > 0.95f) {
                        vc9Var.o();
                    } else if (vc9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator = vc9Var.C0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(vc9Var.F0, 0.0f);
                        vc9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new py8(vc9Var, (byte) 11));
                        vc9Var.C0.setDuration(150L);
                        vc9Var.C0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 3:
                LinearLayout linearLayout = ((r4a) obj).f;
                if (linearLayout != null && linearLayout.getAlpha() > 0.5f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
                yye yyeVar = (yye) obj;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < yyeVar.C0(true) - getTop()) {
                    yyeVar.dismiss();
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
            case 1:
                id9 id9Var = ((vc9) obj).p0;
                if (id9Var != null && (view instanceof tc9) && ((tc9) view).e.equals(id9Var)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 8:
                tcb tcbVar = (tcb) obj;
                qq qqVar = tcbVar.e2;
                if ((view instanceof xab) && tcbVar.K1) {
                    int b2 = tcbVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) qqVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) qqVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) qqVar.f;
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
                bc8 bc8Var = ((tc8) this.j3).J;
                if (bc8Var != null) {
                    bc8Var.run();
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
        wie wieVar = this.r2;
        Object obj = this.j3;
        switch (b) {
            case 6:
                boolean h = my2.e().h(motionEvent, ((rra) obj).k1, null, wieVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 7:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 8:
                tcb tcbVar = (tcb) obj;
                if (tcbVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = my2.e().h(motionEvent, tcbVar.l1, tcbVar.f2, wieVar);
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
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((e4a) obj).a();
                return;
            case 7:
                ((gza) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        switch (this.i3) {
            case 9:
                return true;
            default:
                return super.onRequestFocusInDescendants(i, rect);
        }
    }

    @Override
    public final void requestChildFocus(View view, View view2) {
        switch (this.i3) {
            case 9:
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
            case 6:
                if (!((rra) obj).p1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 7:
            default:
                super.requestLayout();
                return;
            case 8:
                if (!((tcb) obj).Z1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 11:
                super.setAlpha(f);
                ((sff) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.i3) {
            case 10:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public sc8(KeyEvent.Callback callback, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.i3 = b;
        this.j3 = callback;
    }

    private final void I1(View view, View view2) {
    }
}
