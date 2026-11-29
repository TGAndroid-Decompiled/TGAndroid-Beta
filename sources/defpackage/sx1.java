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
public final class sx1 extends FrameLayout {
    public final byte a;
    public final ChatActivityEnterView b;

    public sx1(ChatActivityEnterView chatActivityEnterView, Context context, byte b) {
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
        jm0 jm0Var;
        bm0 bm0Var;
        jm0 jm0Var2;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.J1) {
                    float f4 = chatActivityEnterView.O1;
                    float f5 = 0.0f;
                    if (f4 > 0.0f) {
                        Paint paint = chatActivityEnterView.N1;
                        int[] iArr = chatActivityEnterView.R1;
                        int[] iArr2 = chatActivityEnterView.Q1;
                        float f6 = 1.0f;
                        float i = Utilities.i(f4 * 1.25f, 1.0f, 0.0f);
                        float i2 = Utilities.i((f4 - 0.18f) * 1.25f, 1.0f, 0.0f);
                        float height = getHeight();
                        float min = Math.min(height - hm.L(44.0f), chatActivityEnterView.g1(this));
                        float width = getWidth() - hm.L(2.5f);
                        cy1 cy1Var = chatActivityEnterView.K0;
                        int i3 = 0;
                        if (cy1Var != null && cy1Var.getVisibility() == 0) {
                            f = 44.0f;
                            RectF rectF2 = hm.P;
                            cy1Var.e(rectF2);
                            cy1Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f7 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f7 > hm.L(120.0f)) {
                                width = f7 - hm.L(6.0f);
                            }
                        } else {
                            f = 44.0f;
                        }
                        float f8 = 22.0f;
                        if (chatActivityEnterView.L1 == null && chatActivityEnterView.K1 != null) {
                            db2 G0 = chatActivityEnterView.G0();
                            if (G0 != null && (jm0Var2 = G0.r) != null) {
                                bm0Var = jm0Var2.w;
                            } else {
                                bm0Var = null;
                            }
                            if (bm0Var != null) {
                                jm0 c = chatActivityEnterView.K1.c(this, bm0Var, false);
                                chatActivityEnterView.L1 = c;
                                c.s(hm.L(22.0f));
                                jm0 c2 = chatActivityEnterView.K1.c(this, bm0Var, false);
                                chatActivityEnterView.M1 = c2;
                                c2.s(hm.L(22.0f));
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
                                    rectF = hm.P;
                                    f3 = f8;
                                    rectF.set(f5, height - hm.L(f), hm.L(f), height);
                                } else {
                                    f3 = f8;
                                    rectF = hm.P;
                                    rectF.set(hm.L(48.0f), min, width, height);
                                }
                                float R1 = hm.R1(0.92f, f6, f2);
                                canvas.save();
                                canvas.scale(R1, R1, rectF.centerX(), height - (hm.L(f) / 2.0f));
                                if (i3 == 0) {
                                    jm0Var = chatActivityEnterView.L1;
                                } else {
                                    jm0Var = chatActivityEnterView.M1;
                                }
                                if (jm0Var != null) {
                                    jm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    jm0Var.setAlpha((int) (f2 * 255.0f));
                                    jm0Var.draw(canvas);
                                } else {
                                    paint.setColor(brb.p1(f2, chatActivityEnterView.J0(brb.Je)));
                                    canvas.drawRoundRect(rectF, hm.L(f3), hm.L(f3), paint);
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
        cy1 cy1Var;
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
                            if (childAt == this.b.K0) {
                                x = x3 - cy1Var.l();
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
                dw1 dw1Var = chatActivityEnterView.l0;
                if (dw1Var != null && dw1Var.getVisibility() == 0) {
                    return chatActivityEnterView.l0.dispatchTouchEvent(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (chatActivityEnterView.K && chatActivityEnterView.d8 != 2) {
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
                if (view != null && view == chatActivityEnterView.F0) {
                    return chatActivityEnterView.y0(canvas, new jfc() {
                        @Override
                        public final Object run() {
                            return sx1.this.a(canvas, view, j);
                        }
                    });
                }
                if (chatActivityEnterView.j6 && view == chatActivityEnterView.f1) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == chatActivityEnterView.K0 && chatActivityEnterView.i0) {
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
                if (!this.b.J1 && super.hasOverlappingRendering()) {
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
                HashMap hashMap = chatActivityEnterView.C0;
                if (chatActivityEnterView.S0()) {
                    qrb qrbVar = chatActivityEnterView.e2;
                    int width = chatActivityEnterView.n2.getWidth();
                    wx1 wx1Var = chatActivityEnterView.g2;
                    if (chatActivityEnterView.a1(wx1Var)) {
                        width = Math.min(width, wx1Var.getLeft());
                    }
                    if (chatActivityEnterView.a1(chatActivityEnterView.y2)) {
                        width = Math.min(width, chatActivityEnterView.y2.getLeft());
                    }
                    if (chatActivityEnterView.a1(qrbVar)) {
                        for (int i5 = 0; i5 < qrbVar.getChildCount(); i5++) {
                            View childAt = qrbVar.getChildAt(i5);
                            if (chatActivityEnterView.a1(childAt) && childAt.getWidth() > 0) {
                                width = Math.min(width, childAt.getLeft() + qrbVar.getLeft());
                            }
                        }
                    }
                    uc ucVar = chatActivityEnterView.j7;
                    ucVar.setChipMaxWidth((width - ucVar.getLeft()) - hm.L(4.0f));
                }
                if (!hashMap.isEmpty()) {
                    for (int i6 = 0; i6 < getChildCount(); i6++) {
                        View childAt2 = getChildAt(i6);
                        Float f = (Float) hashMap.get(childAt2);
                        if (f != null) {
                            childAt2.setTranslationX(f.floatValue() - childAt2.getLeft());
                            childAt2.animate().translationX(0.0f).setDuration(150L).setInterpolator(r53.f).start();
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
        r53 r53Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(hm.L(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                w94 w94Var = chatActivityEnterView.S7;
                float f = w94Var.f;
                if (f > 0.0f) {
                    if (w94Var.h) {
                        f = w94Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        w94Var.d = chatActivityEnterView.H0();
                        w94Var.e = (byte) 0;
                        r53 r53Var2 = fc2.V;
                        if (chatActivityEnterView.F1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.F1 && (r53Var = chatActivityEnterView.G1) != null) {
                            r53Var2 = r53Var;
                        }
                        w94Var.c = r53Var2;
                    }
                    w94Var.a(f2);
                } else {
                    w94Var.c(max);
                }
                chatActivityEnterView.S();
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
                setPivotX(i - hm.L(22.0f));
                setPivotY(i2 - hm.L(22.0f));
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
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.K && chatActivityEnterView.d8 != 2) {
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
                this.b.M2(true);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
