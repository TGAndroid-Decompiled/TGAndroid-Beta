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
public final class t3a extends hf9 {
    public final byte g3;
    public final Object h3;

    public t3a(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }

    @Override
    public final boolean M0(View view, float f, float f2) {
        switch (this.g3) {
            case 5:
                return true;
            case 8:
                if (!((lrc) this.h3).n) {
                    return true;
                }
                int M = bm.M(6.0f);
                RectF rectF = ((jrc) view).c;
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
            case 7:
                if (getAdapter() != null && ((nkc) this.h3).x1 && getAdapter().b() <= 2) {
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
            case 8:
                super.addView(view, i, layoutParams);
                if (((lrc) this.h3).W) {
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
            case 1:
                return 0;
            case 2:
            default:
                return super.b1(i);
            case 3:
                i2 = ((SessionsActivity) this.h3).terminateAllSessionsRow;
                iwb iwbVar = this.o2;
                if (i == i2) {
                    return Integer.valueOf(nwb.r1(0.1f, nwb.w0(nwb.p7, iwbVar)));
                }
                return Integer.valueOf(nwb.w0(nwb.i6, iwbVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 2:
                il3 il3Var = (il3) this.h3;
                ra6 ra6Var = il3Var.f0;
                je3 je3Var = il3Var.d0;
                d5a d5aVar = il3Var.e0;
                if (d5aVar != null && je3Var != null && ra6Var != null && d5aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = d5aVar.b() - 1;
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
                if (d5aVar != null && je3Var != null && ra6Var != null && d5aVar.n0) {
                    canvas.restore();
                }
                if (d5aVar != null && d5aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(d5aVar.p0.getLeft(), d5aVar.p0.getTranslationY() + d5aVar.p0.getTop());
                    d5aVar.p0.draw(canvas);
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
            case 1:
                LinearLayout linearLayout = ((m4a) this.h3).f;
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
            case 6:
                fdb fdbVar = (fdb) this.h3;
                dq dqVar = fdbVar.b2;
                if ((view instanceof ibb) && fdbVar.H1) {
                    int b = fdbVar.i1.U(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) dqVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) dqVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) dqVar.f;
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
        iwb iwbVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 4:
                boolean h = yy2.e().h(motionEvent, ((jsa) obj).h1, null, iwbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                fdb fdbVar = (fdb) obj;
                if (fdbVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = yy2.e().h(motionEvent, fdbVar.i1, fdbVar.c2, iwbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((y3a) obj).a();
                return;
            case 5:
                ((qza) obj).y0();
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
            case 4:
                if (!((jsa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 5:
            default:
                super.requestLayout();
                return;
            case 6:
                if (!((fdb) obj).W1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 8:
                super.setAlpha(f);
                ((lrc) this.h3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.g3) {
            case 7:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public t3a(KeyEvent.Callback callback, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
