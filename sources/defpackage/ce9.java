package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class ce9 extends FrameLayout {
    public final mn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final he9 e;

    public ce9(he9 he9Var, Context context) {
        super(context);
        this.e = he9Var;
        this.a = new mn(250L, this, r53.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        ncc nccVar;
        View[] viewArr;
        ebc G;
        he9 he9Var = this.e;
        View[] viewPages = he9Var.l1.getViewPages();
        float f2 = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ge9 ge9Var = (ge9) view;
                FrameLayout frameLayout = ge9Var.e;
                scc sccVar = ge9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ge9Var.getTranslationX() / ge9Var.getMeasuredWidth()), 1.0f, f2);
                float f3 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = sccVar.getChildCount();
                    nccVar = sccVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = sccVar.getChildAt(i3);
                    sccVar.f3.getClass();
                    int G2 = ia9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < nccVar.E.size() && (G = nccVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f3;
                if (ge9Var.getVisibility() == 0) {
                    jp0 jp0Var = ge9Var.h;
                    float f4 = -jp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= sccVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = sccVar.getChildAt(i4);
                        sccVar.f3.getClass();
                        if (nccVar.G(ia9.G(childAt2)).a == 28) {
                            f4 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    jp0Var.setTranslationY(Math.max(hm.m, f4));
                }
            }
            i++;
            viewPages = viewArr;
            f2 = 0.0f;
        }
        if (this.b <= hm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float f5 = hm.m;
        float f6 = f5 * e;
        float max = Math.max(f5, this.b) - (hm.m * e);
        this.b = max;
        RectF rectF = hm.P;
        rectF.set(he9Var.u0, max, getWidth() - he9Var.u0, hm.L(8.0f) + getHeight());
        float U1 = hm.U1(e, hm.L(14.0f), 0);
        canvas.drawRoundRect(rectF, U1, U1, he9Var.m1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (f6 > hm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (hm.B(brb.v0(brb.h5, he9Var.J0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (hm.B(brb.v(brb.v0(brb.s8, he9Var.J0), 855638016)) > 0.721f) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        hm.n3(he9Var.getWindow(), z2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.b) {
            this.e.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
