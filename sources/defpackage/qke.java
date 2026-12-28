package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class qke extends kf9 {
    public boolean i3;
    public float j3;
    public final ple k3;

    public qke(ple pleVar, Context context) {
        super(context, null);
        this.k3 = pleVar;
    }

    @Override
    public final boolean M0(View view) {
        kg9 W;
        qke qkeVar = this.k3.z0;
        View I = qkeVar.I(view);
        if (I == null) {
            W = null;
        } else {
            W = qkeVar.W(I);
        }
        if (W != null) {
            int i = W.f;
            ub2 ub2Var = ub2.a;
            if (i == 10) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kg9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            od2Var.getMessageObject();
            ImageReceiver avatarImage = od2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean V2 = od2Var.V2();
                ple pleVar = this.k3;
                if (V2 && (W = pleVar.z0.W(view)) != null) {
                    if (pleVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -nm.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = od2Var.getTranslationX();
                int layoutHeight = od2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = pleVar.z0.getMeasuredHeight() - pleVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (od2Var.W2() && (r10 = pleVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        kg9 W2 = pleVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - nm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof od2) && ((od2) view2).W2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - nm.M(48.0f) < top) {
                    layoutHeight = nm.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.P0 = layoutHeight - nm.M(44.0f);
                avatarImage.g(canvas);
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
        this.k3.f1();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ple pleVar = this.k3;
        if (action == 1) {
            if (!pleVar.w0 && (pleVar.G1 instanceof qtf) && pleVar.Q0[0].getVisibility() == 0) {
                pleVar.s1(0, false, true);
            }
            pleVar.w0 = false;
        }
        if (pleVar.f2) {
            if (motionEvent.getAction() == 0) {
                this.j3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.i3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.i3 && Math.abs(this.j3 - motionEvent.getX()) > nm.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.i3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.i3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            pleVar.X1.a(motionEvent);
        }
        if (!this.i3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof od2) && !((od2) view).O2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ple pleVar = this.k3;
        int i = 0;
        if (pleVar.O0 != null) {
            int i2 = 0;
            while (true) {
                vsf[] vsfVarArr = pleVar.O0;
                if (i2 >= vsfVarArr.length) {
                    break;
                }
                vsfVarArr[i2].invalidate();
                i2++;
            }
        }
        if (pleVar.P0 != null) {
            while (true) {
                vsf[] vsfVarArr2 = pleVar.P0;
                if (i >= vsfVarArr2.length) {
                    break;
                }
                vsfVarArr2[i].invalidate();
                i++;
            }
        }
        uke ukeVar = pleVar.I0;
        if (ukeVar != null) {
            ukeVar.invalidate();
        }
        uke ukeVar2 = pleVar.J0;
        if (ukeVar2 != null) {
            ukeVar2.invalidate();
        }
    }
}
