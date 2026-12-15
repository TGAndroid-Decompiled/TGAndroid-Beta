package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
public final class hc5 implements ug9 {
    public final x20 a;
    public final gc5 b;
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
    public final float d = bm.M(48.0f);

    public hc5(x20 x20Var, gc5 gc5Var) {
        this.a = x20Var;
        this.b = gc5Var;
        this.c = ViewConfiguration.get(x20Var.getContext()).getScaledTouchSlop();
    }

    @Override
    public final void a(androidx.recyclerview.widget.RecyclerView r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.a(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):void");
    }

    @Override
    public final boolean b(androidx.recyclerview.widget.RecyclerView r7, android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    public final void d(float f) {
        this.j[this.m] = System.nanoTime();
        int i = this.m;
        this.k[i] = f;
        this.m = (i + 1) % 6;
        this.l = Math.min(6, this.l + 1);
    }

    public final void e() {
        float abs;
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
            gc5 gc5Var = this.b;
            ic5 ic5Var = gc5Var.c;
            if (gc5Var.e != 1) {
                return;
            }
            int h = ic5Var.h((float) (Math.exp(Math.max(-0.4f, Math.min(0.4f, f * 0.12f))) * ic5Var.w));
            gc5Var.e = (byte) 2;
            gc5Var.j = h;
            float log = (float) Math.log(ic5Var.w);
            float log2 = (float) Math.log(ic5Var.a[h]);
            if (Math.abs(log2 - log) < 0.002f) {
                gc5Var.d();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            gc5Var.k = ofFloat;
            ofFloat.setDuration(Math.min(280.0f, (abs * 300.0f) + 160.0f));
            gc5Var.k.setInterpolator(new DecelerateInterpolator(1.5f));
            gc5Var.k.addUpdateListener(new nz1(gc5Var, log, log2, (byte) 5));
            gc5Var.k.addListener(new qx4(gc5Var, (byte) 4));
            gc5Var.k.start();
        }
    }

    @Override
    public final void c(boolean z) {
    }
}
