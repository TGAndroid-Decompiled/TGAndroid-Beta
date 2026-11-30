package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class bsb extends l99 {
    public boolean f3;
    public float g3;
    public final ftb h3;

    public bsb(ftb ftbVar, Context context) {
        super(context, null);
        this.h3 = ftbVar;
    }

    @Override
    public final boolean I0(View view) {
        na9 U;
        bsb bsbVar = this.h3.w0;
        View G = bsbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = bsbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        na9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            ec2Var.getMessageObject();
            ImageReceiver avatarImage = ec2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = ec2Var.K2();
                ftb ftbVar = this.h3;
                if (K2 && (U = ftbVar.w0.U(view)) != null) {
                    if (ftbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -gl.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = ec2Var.getTranslationX();
                int layoutHeight = ec2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = ftbVar.w0.getMeasuredHeight() - ftbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (ec2Var.L2() && (r11 = ftbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        na9 U2 = ftbVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - gl.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof ec2) && ((ec2) view2).L2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - gl.M(48.0f) < top) {
                    layoutHeight = gl.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - gl.M(44.0f);
                avatarImage.h(canvas, null);
                if (i2 != 0) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override
    public final void n1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof ec2) && !((ec2) view).E2(f)) {
            return;
        }
        super.n1(view, f, f2, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.W0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ftb ftbVar = this.h3;
        if (action == 1) {
            if (!ftbVar.t0 && (ftbVar.D1 instanceof uyc) && ftbVar.N0[0].getVisibility() == 0) {
                ftbVar.j1(0, false, true);
            }
            ftbVar.t0 = false;
        }
        if (ftbVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > gl.e) {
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
            ftbVar.U1.a(motionEvent);
        }
        if (!this.f3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ftb ftbVar = this.h3;
        int i = 0;
        if (ftbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                ayc[] aycVarArr = ftbVar.L0;
                if (i2 >= aycVarArr.length) {
                    break;
                }
                aycVarArr[i2].invalidate();
                i2++;
            }
        }
        if (ftbVar.M0 != null) {
            while (true) {
                ayc[] aycVarArr2 = ftbVar.M0;
                if (i >= aycVarArr2.length) {
                    break;
                }
                aycVarArr2[i].invalidate();
                i++;
            }
        }
        esb esbVar = ftbVar.F0;
        if (esbVar != null) {
            esbVar.invalidate();
        }
        esb esbVar2 = ftbVar.G0;
        if (esbVar2 != null) {
            esbVar2.invalidate();
        }
    }
}
