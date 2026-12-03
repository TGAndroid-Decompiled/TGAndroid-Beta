package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ivb extends lc9 {
    public boolean f3;
    public float g3;
    public final mwb h3;

    public ivb(mwb mwbVar, Context context) {
        super(context, null);
        this.h3 = mwbVar;
    }

    @Override
    public final boolean J0(View view) {
        od9 U;
        ivb ivbVar = this.h3.w0;
        View G = ivbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = ivbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        od9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.getMessageObject();
            ImageReceiver avatarImage = ld2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = ld2Var.K2();
                mwb mwbVar = this.h3;
                if (K2 && (U = mwbVar.w0.U(view)) != null) {
                    if (mwbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -ol.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = ld2Var.getTranslationX();
                int layoutHeight = ld2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = mwbVar.w0.getMeasuredHeight() - mwbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (ld2Var.L2() && (r11 = mwbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        od9 U2 = mwbVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - ol.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof ld2) && ((ld2) view2).L2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - ol.M(48.0f) < top) {
                    layoutHeight = ol.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - ol.M(44.0f);
                avatarImage.h(canvas, null);
                if (i2 != 0) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.X0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        mwb mwbVar = this.h3;
        if (action == 1) {
            if (!mwbVar.t0 && (mwbVar.D1 instanceof n2d) && mwbVar.N0[0].getVisibility() == 0) {
                mwbVar.k1(0, false, true);
            }
            mwbVar.t0 = false;
        }
        if (mwbVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > ol.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.f3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.f3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            mwbVar.U1.a(motionEvent);
        }
        if (!this.f3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof ld2) && !((ld2) view).E2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        mwb mwbVar = this.h3;
        int i = 0;
        if (mwbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                q1d[] q1dVarArr = mwbVar.L0;
                if (i2 >= q1dVarArr.length) {
                    break;
                }
                q1dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (mwbVar.M0 != null) {
            while (true) {
                q1d[] q1dVarArr2 = mwbVar.M0;
                if (i >= q1dVarArr2.length) {
                    break;
                }
                q1dVarArr2[i].invalidate();
                i++;
            }
        }
        lvb lvbVar = mwbVar.F0;
        if (lvbVar != null) {
            lvbVar.invalidate();
        }
        lvb lvbVar2 = mwbVar.G0;
        if (lvbVar2 != null) {
            lvbVar2.invalidate();
        }
    }
}
