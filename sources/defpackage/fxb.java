package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class fxb extends ce9 {
    public boolean g3;
    public float h3;
    public final jyb i3;

    public fxb(jyb jybVar, Context context) {
        super(context, null);
        this.i3 = jybVar;
    }

    @Override
    public final boolean K0(View view) {
        ef9 U;
        fxb fxbVar = this.i3.w0;
        View G = fxbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = fxbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ef9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            qd2Var.getMessageObject();
            ImageReceiver avatarImage = qd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean I2 = qd2Var.I2();
                jyb jybVar = this.i3;
                if (I2 && (U = jybVar.w0.U(view)) != null) {
                    if (jybVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -ul.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = qd2Var.getTranslationX();
                int layoutHeight = qd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = jybVar.w0.getMeasuredHeight() - jybVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (qd2Var.J2() && (r11 = jybVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        ef9 U2 = jybVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - ul.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof qd2) && ((qd2) view2).J2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - ul.M(48.0f) < top) {
                    layoutHeight = ul.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - ul.M(44.0f);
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
        this.i3.X0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        jyb jybVar = this.i3;
        if (action == 1) {
            if (!jybVar.t0 && (jybVar.D1 instanceof k4d) && jybVar.N0[0].getVisibility() == 0) {
                jybVar.k1(0, false, true);
            }
            jybVar.t0 = false;
        }
        if (jybVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.h3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.g3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.g3 && Math.abs(this.h3 - motionEvent.getX()) > ul.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.g3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.g3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            jybVar.U1.a(motionEvent);
        }
        if (!this.g3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof qd2) && !((qd2) view).C2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        jyb jybVar = this.i3;
        int i = 0;
        if (jybVar.L0 != null) {
            int i2 = 0;
            while (true) {
                o3d[] o3dVarArr = jybVar.L0;
                if (i2 >= o3dVarArr.length) {
                    break;
                }
                o3dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (jybVar.M0 != null) {
            while (true) {
                o3d[] o3dVarArr2 = jybVar.M0;
                if (i >= o3dVarArr2.length) {
                    break;
                }
                o3dVarArr2[i].invalidate();
                i++;
            }
        }
        ixb ixbVar = jybVar.F0;
        if (ixbVar != null) {
            ixbVar.invalidate();
        }
        ixb ixbVar2 = jybVar.G0;
        if (ixbVar2 != null) {
            ixbVar2.invalidate();
        }
    }
}
