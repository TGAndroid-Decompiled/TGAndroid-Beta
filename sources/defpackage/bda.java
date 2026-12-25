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
public final class bda extends un9 {
    public final byte i3;
    public final Object j3;

    public bda(byte b, Context context, Object obj) {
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
                if (!((n4d) this.j3).n) {
                    return true;
                }
                int M = cn.M(6.0f);
                RectF rectF = ((l4d) view).c;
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
                if (getAdapter() != null && ((jwc) this.j3).A1 && getAdapter().b() <= 2) {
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
                if (((n4d) this.j3).c0) {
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
                z6c z6cVar = this.r2;
                if (i == i2) {
                    return Integer.valueOf(d7c.q1(0.1f, d7c.u0(d7c.j7, z6cVar)));
                }
                return Integer.valueOf(d7c.u0(d7c.c6, z6cVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 2:
                lp3 lp3Var = (lp3) this.j3;
                bi6 bi6Var = lp3Var.i0;
                rh3 rh3Var = lp3Var.g0;
                lea leaVar = lp3Var.h0;
                if (leaVar != null && rh3Var != null && bi6Var != null && leaVar.q0) {
                    canvas.save();
                    invalidate();
                    int b = leaVar.b() - 1;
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
                if (leaVar != null && rh3Var != null && bi6Var != null && leaVar.q0) {
                    canvas.restore();
                }
                if (leaVar != null && leaVar.s0 != null) {
                    canvas.save();
                    canvas.translate(leaVar.s0.getLeft(), leaVar.s0.getTranslationY() + leaVar.s0.getTop());
                    leaVar.s0.draw(canvas);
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
                LinearLayout linearLayout = ((uda) this.j3).f;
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
                jnb jnbVar = (jnb) this.j3;
                fr frVar = jnbVar.e2;
                if ((view instanceof nlb) && jnbVar.K1) {
                    int b = jnbVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) frVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) frVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) frVar.f;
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
        z6c z6cVar = this.r2;
        Object obj = this.j3;
        switch (b) {
            case 4:
                boolean h = n13.e().h(motionEvent, ((x1b) obj).k1, null, z6cVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                jnb jnbVar = (jnb) obj;
                if (jnbVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = n13.e().h(motionEvent, jnbVar.l1, jnbVar.f2, z6cVar);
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
                ((gda) obj).a();
                return;
            case 5:
                ((q9b) obj).z0();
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
                if (!((x1b) obj).p1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 5:
            default:
                super.requestLayout();
                return;
            case 6:
                if (!((jnb) obj).Z1) {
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
                ((n4d) this.j3).invalidate();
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

    public bda(KeyEvent.Callback callback, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.i3 = b;
        this.j3 = callback;
    }
}
