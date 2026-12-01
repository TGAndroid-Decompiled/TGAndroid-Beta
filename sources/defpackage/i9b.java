package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i9b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final q9b e;

    public i9b(q9b q9bVar, Context context) {
        super(context);
        this.e = q9bVar;
        this.b = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        Paint paint;
        boolean z;
        boolean z2;
        int min;
        q9b q9bVar = this.e;
        int M = gl.M(6.0f) + (q9bVar.U1 - q9bVar.r0);
        int M2 = (q9bVar.U1 - q9bVar.r0) - gl.M(13.0f);
        int i2 = gl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = q9bVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / gl.m);
            } else {
                f = 1.0f;
            }
            int i7 = q9bVar.r0;
            int i8 = i3 + i7;
            int i9 = gl.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        q9bVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        q9bVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            zsb.s0.setColor(zsb.v0(zsb.h5, q9bVar.H0));
            rectF.set(q9bVar.s0, q9bVar.r0 + i3, getMeasuredWidth() - q9bVar.s0, gl.M(24.0f) + q9bVar.r0 + i3);
            canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, zsb.s0);
        }
        int M3 = gl.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, gl.M(4.0f) + i4);
        zsb.s0.setColor(zsb.v0(zsb.zj, q9bVar.H0));
        zsb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - gl.m) / gl.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), zsb.s0);
        if (i > gl.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (gl.B(zsb.v0(zsb.h5, q9bVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (gl.B(zsb.v(zsb.v0(zsb.s8, q9bVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(q9bVar.getWindow(), z2);
        }
        if (i > 0) {
            zsb.s0.setColor(zsb.v0(zsb.h5, q9bVar.H0));
            canvas.drawRect(q9bVar.s0, gl.m - i, getMeasuredWidth() - q9bVar.s0, gl.m, zsb.s0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            q9b q9bVar = this.e;
            if (q9bVar.U1 != 0 && motionEvent.getY() < q9bVar.U1) {
                q9bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        q9b q9bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            m9b m9bVar = q9bVar.j1;
            if (m9bVar != null && q9bVar.M1 != null) {
                m9bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        q9bVar.P0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3;
        int max;
        int i4;
        int i5;
        int i6;
        float f;
        int size = View.MeasureSpec.getSize(i2);
        q9b q9bVar = this.e;
        ArrayList arrayList = q9bVar.N1;
        boolean z = true;
        q9bVar.W1 = true;
        int i7 = q9bVar.s0;
        setPadding(i7, gl.m, i7, 0);
        q9bVar.W1 = false;
        if (q9bVar.F0()) {
            int measuredWidth = q9bVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            m9b m9bVar = q9bVar.j1;
            if (gl.P1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            m9bVar.d = Math.max(1, measuredWidth / gl.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - gl.M(36.0f)) / q9bVar.j1.d;
            q9bVar.E1 = size2;
            q9bVar.F1 = size2;
        } else {
            q9bVar.j1.d = 5;
            q9bVar.E1 = (View.MeasureSpec.getSize(i) - gl.M(36.0f)) / q9bVar.j1.d;
            q9bVar.F1 = gl.M(82.0f);
        }
        float f2 = q9bVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q9bVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * q9bVar.F1) + gl.M(48.0f) + marginLayoutParams.bottomMargin + q9bVar.r0 + gl.m;
        } else {
            if (q9bVar.M1 != null) {
                i4 = (q9bVar.j1.n * q9bVar.F1) + (q9bVar.M1.size() * gl.M(60.0f)) + gl.M(8.0f) + marginLayoutParams.bottomMargin + q9bVar.r0;
                max = gl.M(24.0f);
            } else {
                int M = gl.M(48.0f) + marginLayoutParams.bottomMargin;
                if (q9bVar.F0()) {
                    i8 = 2;
                }
                if (q9bVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * q9bVar.F1) + M + q9bVar.r0;
                i4 = gl.m;
            }
            i5 = i4 + max;
        }
        if (q9bVar.F0()) {
            i5 = (int) ((q9bVar.F1 * 0.15f) + i5);
        }
        float f3 = size / 5.0f;
        if (i5 < f3 * 3.2d) {
            i6 = 0;
        } else {
            i6 = (int) (f3 * 2.0f);
        }
        if (i6 != 0 && i5 < size) {
            i6 -= size - i5;
        }
        if (i6 == 0) {
            i6 = q9bVar.r0;
        }
        if (q9bVar.M1 != null) {
            i6 += gl.M(8.0f);
        }
        if (q9bVar.i1.getPaddingTop() != i6) {
            q9bVar.W1 = true;
            q9bVar.i1.setPadding(gl.M(10.0f), i6, gl.M(10.0f), gl.M(8.0f));
            q9bVar.A1.setPadding(0, i6, 0, 0);
            q9bVar.W1 = false;
        }
        if (i5 < size) {
            z = false;
        }
        this.c = z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.e.W1) {
            return;
        }
        super.requestLayout();
    }
}
