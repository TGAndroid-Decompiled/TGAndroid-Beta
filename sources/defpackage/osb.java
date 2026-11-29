package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class osb extends u99 {
    public boolean f3;
    public float g3;
    public final stb h3;

    public osb(stb stbVar, Context context) {
        super(context, null);
        this.h3 = stbVar;
    }

    @Override
    public final boolean H0(View view) {
        xa9 U;
        osb osbVar = this.h3.w0;
        View G = osbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = osbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xa9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            bd2Var.getMessageObject();
            ImageReceiver avatarImage = bd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = bd2Var.K2();
                stb stbVar = this.h3;
                if (K2 && (U = stbVar.w0.U(view)) != null) {
                    if (stbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -hm.L(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = bd2Var.getTranslationX();
                int layoutHeight = bd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = stbVar.w0.getMeasuredHeight() - stbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (bd2Var.L2() && (r11 = stbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        xa9 U2 = stbVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - hm.L(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof bd2) && ((bd2) view2).L2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - hm.L(48.0f) < top) {
                    layoutHeight = hm.L(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - hm.L(44.0f);
                avatarImage.h(canvas, null);
                if (i2 != 0) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override
    public final void m1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof bd2) && !((bd2) view).E2(f)) {
            return;
        }
        super.m1(view, f, f2, z);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.X0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        stb stbVar = this.h3;
        if (action == 1) {
            if (!stbVar.t0 && (stbVar.D1 instanceof ezc) && stbVar.N0[0].getVisibility() == 0) {
                stbVar.k1(0, false, true);
            }
            stbVar.t0 = false;
        }
        if (stbVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > hm.e) {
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
            stbVar.U1.a(motionEvent);
        }
        if (!this.f3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        stb stbVar = this.h3;
        int i = 0;
        if (stbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                kyc[] kycVarArr = stbVar.L0;
                if (i2 >= kycVarArr.length) {
                    break;
                }
                kycVarArr[i2].invalidate();
                i2++;
            }
        }
        if (stbVar.M0 != null) {
            while (true) {
                kyc[] kycVarArr2 = stbVar.M0;
                if (i >= kycVarArr2.length) {
                    break;
                }
                kycVarArr2[i].invalidate();
                i++;
            }
        }
        rsb rsbVar = stbVar.F0;
        if (rsbVar != null) {
            rsbVar.invalidate();
        }
        rsb rsbVar2 = stbVar.G0;
        if (rsbVar2 != null) {
            rsbVar2.invalidate();
        }
    }
}
