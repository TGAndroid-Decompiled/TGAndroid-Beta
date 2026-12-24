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
public final class r6a extends bi9 {
    public final byte f3;
    public final Object g3;

    public r6a(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        switch (this.f3) {
            case 5:
                return true;
            case 8:
                if (!((nwc) this.g3).n) {
                    return true;
                }
                int M = bm.M(6.0f);
                RectF rectF = ((lwc) view).c;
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
        switch (this.f3) {
            case 7:
                if (getAdapter() != null && ((jpc) this.g3).x1 && getAdapter().b() <= 2) {
                    return true;
                }
                return false;
            default:
                return super.Z0();
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.f3) {
            case 8:
                super.addView(view, i, layoutParams);
                if (((nwc) this.g3).W) {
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
        switch (this.f3) {
            case 1:
                return 0;
            case 2:
            default:
                return super.d1(i);
            case 3:
                i2 = ((SessionsActivity) this.g3).terminateAllSessionsRow;
                k0c k0cVar = this.o2;
                if (i == i2) {
                    return Integer.valueOf(p0c.p1(0.1f, p0c.u0(p0c.j7, k0cVar)));
                }
                return Integer.valueOf(p0c.u0(p0c.c6, k0cVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f3) {
            case 2:
                ul3 ul3Var = (ul3) this.g3;
                cc6 cc6Var = ul3Var.f0;
                qe3 qe3Var = ul3Var.d0;
                b8a b8aVar = ul3Var.e0;
                if (b8aVar != null && qe3Var != null && cc6Var != null && b8aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = b8aVar.b() - 1;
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
                if (b8aVar != null && qe3Var != null && cc6Var != null && b8aVar.n0) {
                    canvas.restore();
                }
                if (b8aVar != null && b8aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(b8aVar.p0.getLeft(), b8aVar.p0.getTranslationY() + b8aVar.p0.getTop());
                    b8aVar.p0.draw(canvas);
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
            case 1:
                LinearLayout linearLayout = ((k7a) this.g3).f;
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
            case 6:
                ngb ngbVar = (ngb) this.g3;
                eq eqVar = ngbVar.b2;
                if ((view instanceof reb) && ngbVar.H1) {
                    int b = ngbVar.i1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) eqVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) eqVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) eqVar.f;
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
        k0c k0cVar = this.o2;
        Object obj = this.g3;
        switch (b) {
            case 4:
                boolean h = fz2.e().h(motionEvent, ((hva) obj).h1, null, k0cVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                ngb ngbVar = (ngb) obj;
                if (ngbVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = fz2.e().h(motionEvent, ngbVar.i1, ngbVar.c2, k0cVar);
                if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((w6a) obj).a();
                return;
            case 5:
                ((u2b) obj).z0();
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
            case 4:
                if (!((hva) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 5:
            default:
                super.requestLayout();
                return;
            case 6:
                if (!((ngb) obj).W1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.f3) {
            case 8:
                super.setAlpha(f);
                ((nwc) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.f3) {
            case 7:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public r6a(KeyEvent.Callback callback, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = callback;
    }
}
