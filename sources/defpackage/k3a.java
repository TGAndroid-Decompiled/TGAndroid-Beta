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
public final class k3a extends ye9 {
    public final byte g3;
    public final Object h3;

    public k3a(byte b, Context context, Object obj) {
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
                if (!((brc) this.h3).n) {
                    return true;
                }
                int M = am.M(6.0f);
                RectF rectF = ((zqc) view).c;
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
                if (getAdapter() != null && ((ekc) this.h3).x1 && getAdapter().b() <= 2) {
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
                if (((brc) this.h3).W) {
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
                ewb ewbVar = this.o2;
                if (i == i2) {
                    return Integer.valueOf(jwb.r1(0.1f, jwb.w0(jwb.p7, ewbVar)));
                }
                return Integer.valueOf(jwb.w0(jwb.i6, ewbVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 2:
                hl3 hl3Var = (hl3) this.h3;
                pa6 pa6Var = hl3Var.f0;
                he3 he3Var = hl3Var.d0;
                v4a v4aVar = hl3Var.e0;
                if (v4aVar != null && he3Var != null && pa6Var != null && v4aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = v4aVar.b() - 1;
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
                if (v4aVar != null && he3Var != null && pa6Var != null && v4aVar.n0) {
                    canvas.restore();
                }
                if (v4aVar != null && v4aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(v4aVar.p0.getLeft(), v4aVar.p0.getTranslationY() + v4aVar.p0.getTop());
                    v4aVar.p0.draw(canvas);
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
                LinearLayout linearLayout = ((d4a) this.h3).f;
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
                adb adbVar = (adb) this.h3;
                dq dqVar = adbVar.b2;
                if ((view instanceof ebb) && adbVar.H1) {
                    int b = adbVar.i1.U(view).b();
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
        ewb ewbVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 4:
                boolean h = vy2.e().h(motionEvent, ((bsa) obj).h1, null, ewbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                adb adbVar = (adb) obj;
                if (adbVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = vy2.e().h(motionEvent, adbVar.i1, adbVar.c2, ewbVar);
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
                ((p3a) obj).a();
                return;
            case 5:
                ((kza) obj).y0();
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
                if (!((bsa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 5:
            default:
                super.requestLayout();
                return;
            case 6:
                if (!((adb) obj).W1) {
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
                ((brc) this.h3).invalidate();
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

    public k3a(KeyEvent.Callback callback, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
