package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rw1 extends FrameLayout {
    public final byte a;
    public final ChatActivityEnterView b;

    public rw1(ChatActivityEnterView chatActivityEnterView, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = chatActivityEnterView;
    }

    public final Boolean a(Canvas canvas, View view, long j) {
        return Boolean.valueOf(super.drawChild(canvas, view, j));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        RectF rectF;
        cn0 cn0Var;
        um0 um0Var;
        cn0 cn0Var2;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.M1) {
                    float f4 = chatActivityEnterView.R1;
                    float f5 = 0.0f;
                    if (f4 > 0.0f) {
                        Paint paint = chatActivityEnterView.Q1;
                        int[] iArr = chatActivityEnterView.U1;
                        int[] iArr2 = chatActivityEnterView.T1;
                        float f6 = 1.0f;
                        float i = Utilities.i(f4 * 1.25f, 1.0f, 0.0f);
                        float i2 = Utilities.i((f4 - 0.18f) * 1.25f, 1.0f, 0.0f);
                        float height = getHeight();
                        float min = Math.min(height - pm.M(44.0f), chatActivityEnterView.l1(this));
                        float width = getWidth() - pm.M(2.5f);
                        cx1 cx1Var = chatActivityEnterView.N0;
                        int i3 = 0;
                        if (cx1Var != null && cx1Var.getVisibility() == 0) {
                            f = 44.0f;
                            RectF rectF2 = pm.P;
                            cx1Var.c(rectF2);
                            cx1Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f7 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f7 > pm.M(120.0f)) {
                                width = f7 - pm.M(6.0f);
                            }
                        } else {
                            f = 44.0f;
                        }
                        float f8 = 22.0f;
                        if (chatActivityEnterView.O1 == null && chatActivityEnterView.N1 != null) {
                            ma2 I0 = chatActivityEnterView.I0();
                            if (I0 != null && (cn0Var2 = I0.r) != null) {
                                um0Var = cn0Var2.w;
                            } else {
                                um0Var = null;
                            }
                            if (um0Var != null) {
                                cn0 c = chatActivityEnterView.N1.c(this, um0Var, false);
                                chatActivityEnterView.O1 = c;
                                c.s(pm.M(22.0f));
                                cn0 c2 = chatActivityEnterView.N1.c(this, um0Var, false);
                                chatActivityEnterView.P1 = c2;
                                c2.s(pm.M(22.0f));
                            }
                        }
                        while (i3 < 2) {
                            if (i3 == 0) {
                                f2 = i;
                            } else {
                                f2 = i2;
                            }
                            if (f2 <= f5) {
                                f3 = f8;
                            } else {
                                if (i3 == 0) {
                                    rectF = pm.P;
                                    f3 = f8;
                                    rectF.set(f5, height - pm.M(f), pm.M(f), height);
                                } else {
                                    f3 = f8;
                                    rectF = pm.P;
                                    rectF.set(pm.M(48.0f), min, width, height);
                                }
                                float V1 = pm.V1(0.92f, f6, f2);
                                canvas.save();
                                canvas.scale(V1, V1, rectF.centerX(), height - (pm.M(f) / 2.0f));
                                if (i3 == 0) {
                                    cn0Var = chatActivityEnterView.O1;
                                } else {
                                    cn0Var = chatActivityEnterView.P1;
                                }
                                if (cn0Var != null) {
                                    cn0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    cn0Var.setAlpha((int) (f2 * 255.0f));
                                    cn0Var.draw(canvas);
                                } else {
                                    paint.setColor(ave.q1(f2, chatActivityEnterView.M0(ave.De)));
                                    canvas.drawRoundRect(rectF, pm.M(f3), pm.M(f3), paint);
                                }
                                canvas.restore();
                            }
                            i3++;
                            f8 = f3;
                            f5 = 0.0f;
                            f6 = 1.0f;
                        }
                    }
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        cx1 cx1Var;
        float x;
        switch (this.a) {
            case 2:
                if (motionEvent.getAction() != 10) {
                    float x2 = motionEvent.getX();
                    float y = motionEvent.getY();
                    for (int i = 0; i < getChildCount(); i++) {
                        View childAt = getChildAt(i);
                        if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f) {
                            float x3 = childAt.getX() + childAt.getWidth();
                            if (childAt == this.b.N0) {
                                x = x3 - cx1Var.l();
                            } else {
                                x = childAt.getX();
                            }
                            if (x2 >= x && x2 < x3 && y >= childAt.getY() && y < childAt.getY() + childAt.getHeight()) {
                            }
                        }
                    }
                    return false;
                }
                return super.dispatchHoverEvent(motionEvent);
            default:
                return super.dispatchHoverEvent(motionEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                bv1 bv1Var = chatActivityEnterView.o0;
                if (bv1Var != null && bv1Var.getVisibility() == 0) {
                    return chatActivityEnterView.o0.dispatchTouchEvent(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                float f = ChatActivityEnterView.s9;
                if (chatActivityEnterView.N && chatActivityEnterView.q9 != 2) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
        }
    }

    @Override
    public final boolean drawChild(final Canvas canvas, final View view, final long j) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 1:
                if (view != null && view == chatActivityEnterView.I0) {
                    return chatActivityEnterView.y0(canvas, new qjf() {
                        @Override
                        public final Object run() {
                            return rw1.this.a(canvas, view, j);
                        }
                    });
                }
                if (chatActivityEnterView.m6 && view == chatActivityEnterView.i1) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == chatActivityEnterView.N0 && chatActivityEnterView.l0) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 3:
                if (!this.b.M1 && super.hasOverlappingRendering()) {
                    return true;
                }
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatActivityEnterView chatActivityEnterView = this.b;
                HashMap hashMap = chatActivityEnterView.F0;
                float f = ChatActivityEnterView.s9;
                if (chatActivityEnterView.X0()) {
                    nve nveVar = chatActivityEnterView.h2;
                    int width = chatActivityEnterView.q2.getWidth();
                    vw1 vw1Var = chatActivityEnterView.j2;
                    if (chatActivityEnterView.f1(vw1Var)) {
                        width = Math.min(width, vw1Var.getLeft());
                    }
                    if (chatActivityEnterView.f1(chatActivityEnterView.B2)) {
                        width = Math.min(width, chatActivityEnterView.B2.getLeft());
                    }
                    if (chatActivityEnterView.f1(nveVar)) {
                        for (int i5 = 0; i5 < nveVar.getChildCount(); i5++) {
                            View childAt = nveVar.getChildAt(i5);
                            if (chatActivityEnterView.f1(childAt) && childAt.getWidth() > 0) {
                                width = Math.min(width, childAt.getLeft() + nveVar.getLeft());
                            }
                        }
                    }
                    wc wcVar = chatActivityEnterView.j7;
                    wcVar.setChipMaxWidth((width - wcVar.getLeft()) - pm.M(4.0f));
                }
                if (!hashMap.isEmpty()) {
                    for (int i6 = 0; i6 < getChildCount(); i6++) {
                        View childAt2 = getChildAt(i6);
                        Float f2 = (Float) hashMap.get(childAt2);
                        if (f2 != null) {
                            childAt2.setTranslationX(f2.floatValue() - childAt2.getLeft());
                            childAt2.animate().translationX(0.0f).setDuration(150L).setInterpolator(t43.f).start();
                        }
                    }
                    hashMap.clear();
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        t43 t43Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(pm.M(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                la4 la4Var = chatActivityEnterView.f9;
                float f = la4Var.f;
                if (f > 0.0f) {
                    if (la4Var.h) {
                        f = la4Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        la4Var.d = chatActivityEnterView.J0();
                        la4Var.e = (byte) 0;
                        t43 t43Var2 = jb2.V;
                        if (chatActivityEnterView.I1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.I1 && (t43Var = chatActivityEnterView.J1) != null) {
                            t43Var2 = t43Var;
                        }
                        la4Var.c = t43Var2;
                    }
                    la4Var.a(f2);
                } else {
                    la4Var.c(max);
                }
                chatActivityEnterView.U();
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                setPivotX(i - pm.M(22.0f));
                setPivotY(i2 - pm.M(22.0f));
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                float f = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.N && chatActivityEnterView.q9 != 2) {
                    return super.onTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                this.b.Q2(true);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
