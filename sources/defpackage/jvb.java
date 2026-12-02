package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class jvb extends mc9 {
    public boolean f3;
    public float g3;
    public final nwb h3;

    public jvb(nwb nwbVar, Context context) {
        super(context, null);
        this.h3 = nwbVar;
    }

    @Override
    public final boolean J0(View view) {
        pd9 U;
        jvb jvbVar = this.h3.w0;
        View G = jvbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = jvbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pd9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.getMessageObject();
            ImageReceiver avatarImage = ld2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = ld2Var.K2();
                nwb nwbVar = this.h3;
                if (K2 && (U = nwbVar.w0.U(view)) != null) {
                    if (nwbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -ol.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = ld2Var.getTranslationX();
                int layoutHeight = ld2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = nwbVar.w0.getMeasuredHeight() - nwbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (ld2Var.L2() && (r11 = nwbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        pd9 U2 = nwbVar.w0.L(U2.b() + 1);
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
        nwb nwbVar = this.h3;
        if (action == 1) {
            if (!nwbVar.t0 && (nwbVar.D1 instanceof o2d) && nwbVar.N0[0].getVisibility() == 0) {
                nwbVar.k1(0, false, true);
            }
            nwbVar.t0 = false;
        }
        if (nwbVar.c2) {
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
            nwbVar.U1.a(motionEvent);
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
        nwb nwbVar = this.h3;
        int i = 0;
        if (nwbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                r1d[] r1dVarArr = nwbVar.L0;
                if (i2 >= r1dVarArr.length) {
                    break;
                }
                r1dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (nwbVar.M0 != null) {
            while (true) {
                r1d[] r1dVarArr2 = nwbVar.M0;
                if (i >= r1dVarArr2.length) {
                    break;
                }
                r1dVarArr2[i].invalidate();
                i++;
            }
        }
        mvb mvbVar = nwbVar.F0;
        if (mvbVar != null) {
            mvbVar.invalidate();
        }
        mvb mvbVar2 = nwbVar.G0;
        if (mvbVar2 != null) {
            mvbVar2.invalidate();
        }
    }
}
