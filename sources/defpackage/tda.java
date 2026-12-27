package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.SessionsActivity;
public final class tda extends oo9 {
    public final byte i3;
    public final Object j3;

    public tda(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        switch (this.i3) {
            case 5:
                return true;
            case 8:
                if (!((epe) this.j3).n) {
                    return true;
                }
                int M = an.M(6.0f);
                RectF rectF = ((cpe) view).c;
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
            case 7:
                if (getAdapter() != null && ((xge) this.j3).A1 && getAdapter().b() <= 2) {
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
            case 8:
                super.addView(view, i, layoutParams);
                if (((epe) this.j3).c0) {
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
            case 1:
                return 0;
            case 2:
            default:
                return super.d1(i);
            case 3:
                i2 = ((SessionsActivity) this.j3).terminateAllSessionsRow;
                krd krdVar = this.r2;
                if (i == i2) {
                    return Integer.valueOf(ord.q1(0.1f, ord.u0(ord.j7, krdVar)));
                }
                return Integer.valueOf(ord.u0(ord.c6, krdVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 2:
                gp3 gp3Var = (gp3) this.j3;
                xh6 xh6Var = gp3Var.i0;
                lh3 lh3Var = gp3Var.g0;
                dfa dfaVar = gp3Var.h0;
                if (dfaVar != null && lh3Var != null && xh6Var != null && dfaVar.q0) {
                    canvas.save();
                    invalidate();
                    int b = dfaVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.U(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (dfaVar != null && lh3Var != null && xh6Var != null && dfaVar.q0) {
                    canvas.restore();
                }
                if (dfaVar != null && dfaVar.s0 != null) {
                    canvas.save();
                    canvas.translate(dfaVar.s0.getLeft(), dfaVar.s0.getTranslationY() + dfaVar.s0.getTop());
                    dfaVar.s0.draw(canvas);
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
        switch (this.i3) {
            case 1:
                LinearLayout linearLayout = ((mea) this.j3).f;
                if (linearLayout != null && linearLayout.getAlpha() > 0.5f) {
                    return false;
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
        switch (this.i3) {
            case 6:
                bob bobVar = (bob) this.j3;
                dr drVar = bobVar.e2;
                if ((view instanceof fmb) && bobVar.K1) {
                    int b = bobVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) drVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) drVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) drVar.f;
                    if (!arrayList3.isEmpty()) {
                        f = ((Float) arrayList3.get(b - ((b / 6) * 6))).floatValue();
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
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        krd krdVar = this.r2;
        Object obj = this.j3;
        switch (b) {
            case 4:
                boolean h = h13.e().h(motionEvent, ((p2b) obj).k1, null, krdVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                bob bobVar = (bob) obj;
                if (bobVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = h13.e().h(motionEvent, bobVar.l1, bobVar.f2, krdVar);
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
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((yda) obj).a();
                return;
            case 5:
                ((iab) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 4:
                if (!((p2b) obj).p1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 5:
            default:
                super.requestLayout();
                return;
            case 6:
                if (!((bob) obj).Z1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 8:
                super.setAlpha(f);
                ((epe) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.i3) {
            case 7:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public tda(KeyEvent.Callback callback, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.i3 = b;
        this.j3 = callback;
    }
}
