package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class a8c extends bn9 {
    public boolean j3;
    public float k3;
    public final f9c l3;

    public a8c(f9c f9cVar, Context context) {
        super(context, null);
        this.l3 = f9cVar;
    }

    @Override
    public final boolean L0(View view) {
        co9 W;
        a8c a8cVar = this.l3.z0;
        View I = a8cVar.I(view);
        if (I == null) {
            W = null;
        } else {
            W = a8cVar.W(I);
        }
        if (W != null) {
            int i = W.f;
            ed2 ed2Var = ed2.a;
            if (i == 10) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        co9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            bf2Var.getMessageObject();
            ImageReceiver avatarImage = bf2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean M2 = bf2Var.M2();
                f9c f9cVar = this.l3;
                if (M2 && (W = f9cVar.z0.W(view)) != null) {
                    if (f9cVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -cm.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = bf2Var.getTranslationX();
                int layoutHeight = bf2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = f9cVar.z0.getMeasuredHeight() - f9cVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (bf2Var.N2() && (r10 = f9cVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        co9 W2 = f9cVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - cm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof bf2) && ((bf2) view2).N2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - cm.M(48.0f) < top) {
                    layoutHeight = cm.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.P0 = layoutHeight - cm.M(44.0f);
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
        this.l3.f1();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        f9c f9cVar = this.l3;
        if (action == 1) {
            if (!f9cVar.w0 && (f9cVar.G1 instanceof lhd) && f9cVar.Q0[0].getVisibility() == 0) {
                f9cVar.s1(0, false, true);
            }
            f9cVar.w0 = false;
        }
        if (f9cVar.f2) {
            if (motionEvent.getAction() == 0) {
                this.k3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.j3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.j3 && Math.abs(this.k3 - motionEvent.getX()) > cm.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.j3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.j3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            f9cVar.X1.a(motionEvent);
        }
        if (!this.j3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof bf2) && !((bf2) view).F2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        f9c f9cVar = this.l3;
        int i = 0;
        if (f9cVar.O0 != null) {
            int i2 = 0;
            while (true) {
                ogd[] ogdVarArr = f9cVar.O0;
                if (i2 >= ogdVarArr.length) {
                    break;
                }
                ogdVarArr[i2].invalidate();
                i2++;
            }
        }
        if (f9cVar.P0 != null) {
            while (true) {
                ogd[] ogdVarArr2 = f9cVar.P0;
                if (i >= ogdVarArr2.length) {
                    break;
                }
                ogdVarArr2[i].invalidate();
                i++;
            }
        }
        e8c e8cVar = f9cVar.I0;
        if (e8cVar != null) {
            e8cVar.invalidate();
        }
        e8c e8cVar2 = f9cVar.J0;
        if (e8cVar2 != null) {
            e8cVar2.invalidate();
        }
    }
}
