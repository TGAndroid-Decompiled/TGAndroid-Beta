package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class etd extends oo9 {
    public boolean i3;
    public float j3;
    public final jud k3;

    public etd(jud judVar, Context context) {
        super(context, null);
        this.k3 = judVar;
    }

    @Override
    public final boolean M0(View view) {
        pp9 W;
        etd etdVar = this.k3.z0;
        View I = etdVar.I(view);
        if (I == null) {
            W = null;
        } else {
            W = etdVar.W(I);
        }
        if (W != null) {
            int i = W.f;
            xd2 xd2Var = xd2.a;
            if (i == 10) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pp9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            wf2Var.getMessageObject();
            ImageReceiver avatarImage = wf2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean V2 = wf2Var.V2();
                jud judVar = this.k3;
                if (V2 && (W = judVar.z0.W(view)) != null) {
                    if (judVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -an.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = wf2Var.getTranslationX();
                int layoutHeight = wf2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = judVar.z0.getMeasuredHeight() - judVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (wf2Var.W2() && (r10 = judVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        pp9 W2 = judVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - an.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof wf2) && ((wf2) view2).W2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - an.M(48.0f) < top) {
                    layoutHeight = an.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.P0 = layoutHeight - an.M(44.0f);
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
        jud judVar = this.k3;
        if (action == 1) {
            if (!judVar.w0 && (judVar.G1 instanceof g3f) && judVar.Q0[0].getVisibility() == 0) {
                judVar.s1(0, false, true);
            }
            judVar.w0 = false;
        }
        if (judVar.f2) {
            if (motionEvent.getAction() == 0) {
                this.j3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.i3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.i3 && Math.abs(this.j3 - motionEvent.getX()) > an.e) {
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
            judVar.X1.a(motionEvent);
        }
        if (!this.i3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof wf2) && !((wf2) view).O2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        jud judVar = this.k3;
        int i = 0;
        if (judVar.O0 != null) {
            int i2 = 0;
            while (true) {
                k2f[] k2fVarArr = judVar.O0;
                if (i2 >= k2fVarArr.length) {
                    break;
                }
                k2fVarArr[i2].invalidate();
                i2++;
            }
        }
        if (judVar.P0 != null) {
            while (true) {
                k2f[] k2fVarArr2 = judVar.P0;
                if (i >= k2fVarArr2.length) {
                    break;
                }
                k2fVarArr2[i].invalidate();
                i++;
            }
        }
        itd itdVar = judVar.I0;
        if (itdVar != null) {
            itdVar.invalidate();
        }
        itd itdVar2 = judVar.J0;
        if (itdVar2 != null) {
            itdVar2.invalidate();
        }
    }
}
