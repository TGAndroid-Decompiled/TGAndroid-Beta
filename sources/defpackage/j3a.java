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
public final class j3a extends ce9 {
    public final byte g3;
    public final Object h3;

    public j3a(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }

    @Override
    public final boolean M0(View view, float f, float f2) {
        switch (this.g3) {
            case 4:
                return true;
            case 7:
                if (!((sqc) this.h3).n) {
                    return true;
                }
                int M = ul.M(6.0f);
                RectF rectF = ((qqc) view).c;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return true;
                }
                return false;
            default:
                return super.M0(view, f, f2);
        }
    }

    @Override
    public final boolean X0() {
        switch (this.g3) {
            case 6:
                if (getAdapter() != null && ((ujc) this.h3).x1 && getAdapter().b() <= 2) {
                    return true;
                }
                return false;
            default:
                return super.X0();
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.g3) {
            case 7:
                super.addView(view, i, layoutParams);
                if (((sqc) this.h3).W) {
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
    public final Integer b1(int i) {
        int i2;
        switch (this.g3) {
            case 0:
                return 0;
            case 1:
            default:
                return super.b1(i);
            case 2:
                i2 = ((SessionsActivity) this.h3).terminateAllSessionsRow;
                nvb nvbVar = this.o2;
                if (i == i2) {
                    return Integer.valueOf(svb.r1(0.1f, svb.w0(svb.p7, nvbVar)));
                }
                return Integer.valueOf(svb.w0(svb.i6, nvbVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 1:
                el3 el3Var = (el3) this.h3;
                l96 l96Var = el3Var.f0;
                ee3 ee3Var = el3Var.d0;
                j4a j4aVar = el3Var.e0;
                if (j4aVar != null && ee3Var != null && l96Var != null && j4aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = j4aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.S(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (j4aVar != null && ee3Var != null && l96Var != null && j4aVar.n0) {
                    canvas.restore();
                }
                if (j4aVar != null && j4aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(j4aVar.p0.getLeft(), j4aVar.p0.getTranslationY() + j4aVar.p0.getTop());
                    j4aVar.p0.draw(canvas);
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
        switch (this.g3) {
            case 0:
                LinearLayout linearLayout = ((r3a) this.h3).f;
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
        switch (this.g3) {
            case 5:
                icb icbVar = (icb) this.h3;
                wp wpVar = icbVar.b2;
                if ((view instanceof nab) && icbVar.H1) {
                    int b = icbVar.i1.U(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) wpVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) wpVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) wpVar.f;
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
        byte b = this.g3;
        nvb nvbVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 3:
                boolean h = ty2.e().h(motionEvent, ((nra) obj).h1, null, nvbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 4:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 5:
                icb icbVar = (icb) obj;
                if (icbVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = ty2.e().h(motionEvent, icbVar.i1, icbVar.c2, nvbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.g3) {
            case 4:
                ((vya) this.h3).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 3:
                if (!((nra) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
            default:
                super.requestLayout();
                return;
            case 5:
                if (!((icb) obj).W1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 7:
                super.setAlpha(f);
                ((sqc) this.h3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.g3) {
            case 6:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public j3a(KeyEvent.Callback callback, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
