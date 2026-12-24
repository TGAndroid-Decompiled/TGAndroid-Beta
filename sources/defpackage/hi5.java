package defpackage;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
public final class hi5 implements kp9 {
    public final uo9 a;
    public final gi5 b;
    public final float c;
    public float h;
    public float i;
    public int l;
    public int m;
    public byte e = 0;
    public int f = -1;
    public int g = -1;
    public final long[] j = new long[6];
    public final float[] k = new float[6];
    public final float d = cn.M(48.0f);

    public hi5(uo9 uo9Var, gi5 gi5Var) {
        this.a = uo9Var;
        this.b = gi5Var;
        this.c = ViewConfiguration.get(uo9Var.getContext()).getScaledTouchSlop();
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        ViewParent parent;
        gi5 gi5Var = this.b;
        fi5 fi5Var = gi5Var.b;
        byte b = this.e;
        if ((b == 1 || b == 2) && (parent = this.a.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        if (pointerId == this.f || pointerId == this.g) {
                            e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                byte b2 = this.e;
                if (b2 == 1 || b2 == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f);
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.g);
                    if (findPointerIndex >= 0 && findPointerIndex2 >= 0) {
                        float hypot = (float) Math.hypot(motionEvent.getX(findPointerIndex) - motionEvent.getX(findPointerIndex2), motionEvent.getY(findPointerIndex) - motionEvent.getY(findPointerIndex2));
                        float x = (motionEvent.getX(findPointerIndex2) + motionEvent.getX(findPointerIndex)) / 2.0f;
                        float y = (motionEvent.getY(findPointerIndex2) + motionEvent.getY(findPointerIndex)) / 2.0f;
                        byte b3 = this.e;
                        float f = this.d;
                        if (b3 == 1) {
                            if (Math.abs(hypot - this.h) > Math.max(this.c, this.h * 0.04f)) {
                                if (gi5Var.e == 0 && fi5Var.x(y) && gi5Var.b(x, y)) {
                                    this.e = (byte) 2;
                                    this.i = Math.max(hypot, f);
                                    this.l = 0;
                                    this.m = 0;
                                    d(0.0f);
                                    return;
                                }
                                this.e = (byte) 3;
                                return;
                            }
                            return;
                        }
                        float max = Math.max(hypot, f) / this.i;
                        d((float) Math.log(max));
                        if (gi5Var.e == 1) {
                            ii5 ii5Var = gi5Var.c;
                            ii5Var.r = x;
                            ii5Var.s = y;
                            gi5Var.o(true, gi5Var.i * max);
                            return;
                        }
                        return;
                    }
                    e();
                    return;
                }
                return;
            }
        }
        e();
        if (gi5Var.e == 0) {
            fi5Var.r();
        }
    }

    @Override
    public final boolean b(androidx.recyclerview.widget.RecyclerView r7, android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    public final void d(float f) {
        this.j[this.m] = System.nanoTime();
        int i = this.m;
        this.k[i] = f;
        this.m = (i + 1) % 6;
        this.l = Math.min(6, this.l + 1);
    }

    public final void e() {
        ii5 ii5Var;
        byte b = this.e;
        if (b == 1) {
            this.e = (byte) 3;
        } else if (b == 2) {
            this.e = (byte) 3;
            this.g = -1;
            this.f = -1;
            float f = 0.0f;
            if (this.l >= 2) {
                int i = (this.m + 5) % 6;
                long[] jArr = this.j;
                long j = jArr[i];
                int i2 = i;
                int i3 = 1;
                while (i3 < this.l) {
                    int i4 = ((i - i3) + 6) % 6;
                    if (j - jArr[i4] > 100000000) {
                        break;
                    }
                    i3++;
                    i2 = i4;
                }
                long j2 = j - jArr[i2];
                if (j2 >= 8000000 && System.nanoTime() - j <= 100000000) {
                    float[] fArr = this.k;
                    f = (fArr[i] - fArr[i2]) / (((float) j2) / 1.0E9f);
                }
            }
            gi5 gi5Var = this.b;
            if (gi5Var.e != 1) {
                return;
            }
            float max = Math.max(-0.4f, Math.min(0.4f, f * 0.12f));
            gi5Var.l(gi5Var.c.j((float) (Math.exp(max) * ii5Var.B)));
        }
    }

    @Override
    public final void c(boolean z) {
    }
}
