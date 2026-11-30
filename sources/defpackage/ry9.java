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
public final class ry9 extends l99 {
    public final byte f3;
    public final Object g3;

    public ry9(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }

    @Override
    public final boolean K0(View view, float f, float f2) {
        switch (this.f3) {
            case 4:
                return true;
            case 7:
                if (!((llc) this.g3).n) {
                    return true;
                }
                int M = gl.M(6.0f);
                RectF rectF = ((jlc) view).c;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return true;
                }
                return false;
            default:
                return super.K0(view, f, f2);
        }
    }

    @Override
    public final boolean V0() {
        switch (this.f3) {
            case 6:
                if (getAdapter() != null && ((oec) this.g3).B1 && getAdapter().b() <= 2) {
                    return true;
                }
                return false;
            default:
                return super.V0();
        }
    }

    @Override
    public final Integer Z0(int i) {
        int i2;
        switch (this.f3) {
            case 0:
                return 0;
            case 1:
            default:
                return super.Z0(i);
            case 2:
                i2 = ((SessionsActivity) this.g3).terminateAllSessionsRow;
                kqb kqbVar = this.o2;
                if (i == i2) {
                    return Integer.valueOf(pqb.p1(0.1f, pqb.v0(pqb.p7, kqbVar)));
                }
                return Integer.valueOf(pqb.v0(pqb.i6, kqbVar));
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.f3) {
            case 7:
                super.addView(view, i, layoutParams);
                if (((llc) this.g3).W) {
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
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f3) {
            case 1:
                kj3 kj3Var = (kj3) this.g3;
                a66 a66Var = kj3Var.f0;
                ic3 ic3Var = kj3Var.d0;
                sz9 sz9Var = kj3Var.e0;
                if (sz9Var != null && ic3Var != null && a66Var != null && sz9Var.n0) {
                    canvas.save();
                    invalidate();
                    int b = sz9Var.b() - 1;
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
                if (sz9Var != null && ic3Var != null && a66Var != null && sz9Var.n0) {
                    canvas.restore();
                }
                if (sz9Var != null && sz9Var.p0 != null) {
                    canvas.save();
                    canvas.translate(sz9Var.p0.getLeft(), sz9Var.p0.getTranslationY() + sz9Var.p0.getTop());
                    sz9Var.p0.draw(canvas);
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
        switch (this.f3) {
            case 0:
                LinearLayout linearLayout = ((zy9) this.g3).f;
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
        switch (this.f3) {
            case 5:
                i7b i7bVar = (i7b) this.g3;
                ep epVar = i7bVar.f2;
                if ((view instanceof m5b) && i7bVar.L1) {
                    int b = i7bVar.m1.U(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) epVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) epVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) epVar.f;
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
        byte b = this.f3;
        kqb kqbVar = this.o2;
        Object obj = this.g3;
        switch (b) {
            case 3:
                boolean h = ax2.e().h(motionEvent, ((pma) obj).l1, null, kqbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 4:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 5:
                i7b i7bVar = (i7b) obj;
                if (i7bVar.L1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = ax2.e().h(motionEvent, i7bVar.m1, i7bVar.g2, kqbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 4:
                ((sta) this.g3).E0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (!((pma) obj).q1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
            default:
                super.requestLayout();
                return;
            case 5:
                if (!((i7b) obj).a2) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.f3) {
            case 7:
                super.setAlpha(f);
                ((llc) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.f3) {
            case 6:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public ry9(KeyEvent.Callback callback, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.f3 = b;
        this.g3 = callback;
    }
}
