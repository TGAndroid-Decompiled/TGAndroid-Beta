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
public final class rz1 extends FrameLayout {
    public final byte a;
    public final ChatActivityEnterView b;

    public rz1(ChatActivityEnterView chatActivityEnterView, Context context, byte b) {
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
        ho0 ho0Var;
        zn0 zn0Var;
        ho0 ho0Var2;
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
                        float min = Math.min(height - cn.M(44.0f), chatActivityEnterView.k1(this));
                        float width = getWidth() - cn.M(2.5f);
                        c02 c02Var = chatActivityEnterView.N0;
                        int i3 = 0;
                        if (c02Var != null && c02Var.getVisibility() == 0) {
                            f = 44.0f;
                            RectF rectF2 = cn.P;
                            c02Var.d(rectF2);
                            c02Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f7 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f7 > cn.M(120.0f)) {
                                width = f7 - cn.M(6.0f);
                            }
                        } else {
                            f = 44.0f;
                        }
                        float f8 = 22.0f;
                        if (chatActivityEnterView.O1 == null && chatActivityEnterView.N1 != null) {
                            de2 I0 = chatActivityEnterView.I0();
                            if (I0 != null && (ho0Var2 = I0.r) != null) {
                                zn0Var = ho0Var2.w;
                            } else {
                                zn0Var = null;
                            }
                            if (zn0Var != null) {
                                ho0 c = chatActivityEnterView.N1.c(this, zn0Var, false);
                                chatActivityEnterView.O1 = c;
                                c.s(cn.M(22.0f));
                                ho0 c2 = chatActivityEnterView.N1.c(this, zn0Var, false);
                                chatActivityEnterView.P1 = c2;
                                c2.s(cn.M(22.0f));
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
                                    rectF = cn.P;
                                    f3 = f8;
                                    rectF.set(f5, height - cn.M(f), cn.M(f), height);
                                } else {
                                    f3 = f8;
                                    rectF = cn.P;
                                    rectF.set(cn.M(48.0f), min, width, height);
                                }
                                float V1 = cn.V1(0.92f, f6, f2);
                                canvas.save();
                                canvas.scale(V1, V1, rectF.centerX(), height - (cn.M(f) / 2.0f));
                                if (i3 == 0) {
                                    ho0Var = chatActivityEnterView.O1;
                                } else {
                                    ho0Var = chatActivityEnterView.P1;
                                }
                                if (ho0Var != null) {
                                    ho0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    ho0Var.setAlpha((int) (f2 * 255.0f));
                                    ho0Var.draw(canvas);
                                } else {
                                    paint.setColor(d7c.q1(f2, chatActivityEnterView.M0(d7c.De)));
                                    canvas.drawRoundRect(rectF, cn.M(f3), cn.M(f3), paint);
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
        c02 c02Var;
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
                                x = x3 - c02Var.l();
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
                by1 by1Var = chatActivityEnterView.o0;
                if (by1Var != null && by1Var.getVisibility() == 0) {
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
                    return chatActivityEnterView.z0(canvas, new uwc() {
                        @Override
                        public final Object run() {
                            return rz1.this.a(canvas, view, j);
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
                if (chatActivityEnterView.W0()) {
                    r7c r7cVar = chatActivityEnterView.h2;
                    int width = chatActivityEnterView.q2.getWidth();
                    vz1 vz1Var = chatActivityEnterView.j2;
                    if (chatActivityEnterView.e1(vz1Var)) {
                        width = Math.min(width, vz1Var.getLeft());
                    }
                    if (chatActivityEnterView.e1(chatActivityEnterView.B2)) {
                        width = Math.min(width, chatActivityEnterView.B2.getLeft());
                    }
                    if (chatActivityEnterView.e1(r7cVar)) {
                        for (int i5 = 0; i5 < r7cVar.getChildCount(); i5++) {
                            View childAt = r7cVar.getChildAt(i5);
                            if (chatActivityEnterView.e1(childAt) && childAt.getWidth() > 0) {
                                width = Math.min(width, childAt.getLeft() + r7cVar.getLeft());
                            }
                        }
                    }
                    yc ycVar = chatActivityEnterView.j7;
                    ycVar.setChipMaxWidth((width - ycVar.getLeft()) - cn.M(4.0f));
                }
                if (!hashMap.isEmpty()) {
                    for (int i6 = 0; i6 < getChildCount(); i6++) {
                        View childAt2 = getChildAt(i6);
                        Float f2 = (Float) hashMap.get(childAt2);
                        if (f2 != null) {
                            childAt2.setTranslationX(f2.floatValue() - childAt2.getLeft());
                            childAt2.animate().translationX(0.0f).setDuration(150L).setInterpolator(k93.f).start();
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
        k93 k93Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(cn.M(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                gg4 gg4Var = chatActivityEnterView.f9;
                float f = gg4Var.f;
                if (f > 0.0f) {
                    if (gg4Var.h) {
                        f = gg4Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        gg4Var.d = chatActivityEnterView.J0();
                        gg4Var.e = (byte) 0;
                        k93 k93Var2 = ff2.V;
                        if (chatActivityEnterView.I1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.I1 && (k93Var = chatActivityEnterView.J1) != null) {
                            k93Var2 = k93Var;
                        }
                        gg4Var.c = k93Var2;
                    }
                    gg4Var.a(f2);
                } else {
                    gg4Var.c(max);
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
                setPivotX(i - cn.M(22.0f));
                setPivotY(i2 - cn.M(22.0f));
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
                this.b.P2(true);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
