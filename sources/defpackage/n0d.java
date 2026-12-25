package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;
import org.telegram.ui.Components.s;
public final class n0d extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public ho0 d;
    public m0d e;
    public int f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public int w;
    public int x;
    public final ulc y;

    public n0d(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Path();
        this.w = -12566464;
        this.x = -13853712;
        this.y = new ulc(this, (byte) 19);
        bs1.r(paint, Paint.Style.STROKE, 1.6f);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public int getSelectedShape() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float min;
        float f;
        boolean z;
        float f2;
        int i;
        float f3;
        float f4;
        float max;
        boolean z2;
        float f5;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.s;
        if (j == 0) {
            min = 0.016666668f;
        } else {
            min = Math.min(0.033f, ((float) (uptimeMillis - j)) / 1000.0f);
        }
        this.s = uptimeMillis;
        if (this.h) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f6 = this.r;
        float f7 = this.n;
        float f8 = ((((f - f7) * 273.39624f) - (26.455519f * f6)) * min) + f6;
        this.r = f8;
        float f9 = (f8 * min) + f7;
        this.n = f9;
        int i2 = 1;
        if (Math.abs(f9 - f) <= 0.001f && Math.abs(this.r) <= 0.01f) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.n = f;
            this.r = 0.0f;
        }
        float M = cn.M(44.0f);
        float f10 = 3.0f;
        float M2 = ((cn.M(160.0f) - cn.M(44.0f)) * this.n) + cn.M(44.0f);
        float width = getWidth() - cn.M(3.0f);
        float f11 = width - M2;
        float height = (getHeight() - M) / 2.0f;
        ho0 ho0Var = this.d;
        if (ho0Var != null) {
            ho0Var.s(M / 2.0f);
            f2 = 2.0f;
            this.d.setBounds((int) f11, (int) height, (int) width, (int) (height + M));
            this.d.draw(canvas);
        } else {
            f2 = 2.0f;
        }
        float f12 = M / f2;
        float f13 = height + f12;
        float M3 = cn.M(34.0f);
        float M4 = cn.M(5.0f);
        float O = cn.O(8.7f);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = 0;
            while (i4 < 4) {
                if (i4 == this.f) {
                    i = i2;
                } else {
                    i = 0;
                }
                if (i3 != i2) {
                    i2 = 0;
                }
                if (i2 != i) {
                    f3 = M2;
                } else {
                    f3 = M2;
                    int i5 = i;
                    float B = y50.B(i4, f10, (M2 - (M4 * f2)) - M3, (M3 / f2) + f11 + M4);
                    float f14 = width - f12;
                    float f15 = this.n;
                    float f16 = ((B - f14) * f15) + f14;
                    if (i5 != 0) {
                        f4 = 0.0f;
                        max = 1.0f;
                    } else {
                        f4 = 0.0f;
                        max = Math.max(0.0f, Math.min(1.0f, (f15 * 1.4f) - 0.2f));
                    }
                    if (max > f4) {
                        Path path = this.c;
                        float[] fArr = i6a.c[i4];
                        z2 = z;
                        if (i4 == 2) {
                            f5 = 0.9f * O;
                        } else {
                            f5 = O;
                        }
                        i6a.c(path, fArr, f16, f13, f5);
                        if (i5 != 0 && this.n > 0.02f) {
                            int i6 = this.x;
                            Paint paint = this.b;
                            paint.setColor(i6);
                            paint.setAlpha((int) (this.n * 255.0f));
                            canvas.drawPath(this.c, paint);
                        }
                        int i7 = this.w;
                        if (i5 != 0) {
                            i7 = mr2.f(this.n, i7, this.x);
                        }
                        Paint paint2 = this.a;
                        paint2.setColor(i7);
                        paint2.setAlpha((int) (max * 255.0f));
                        canvas.drawPath(this.c, paint2);
                        i4++;
                        M2 = f3;
                        z = z2;
                        i2 = 1;
                        f10 = 3.0f;
                    }
                }
                z2 = z;
                i4++;
                M2 = f3;
                z = z2;
                i2 = 1;
                f10 = 3.0f;
            }
            i3++;
            i2 = 1;
            f10 = 3.0f;
        }
        if (z) {
            invalidate();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Typeface typeface = cn.a;
        float width = getWidth() - cn.M(3.0f);
        float M = ((cn.M(160.0f) - cn.M(44.0f)) * this.n) + cn.M(44.0f);
        if (motionEvent.getActionMasked() == 0) {
            if (motionEvent.getX() < (width - M) - cn.M(4.0f)) {
                return false;
            }
        } else if (motionEvent.getActionMasked() == 1) {
            if (!this.h) {
                setOpen(true);
            } else {
                float M2 = cn.M(5.0f);
                int max = Math.max(0, Math.min(3, Math.round(((motionEvent.getX() - ((width - M) + M2)) / Math.max(1.0f, M - (M2 * 2.0f))) * 3.0f)));
                if (max != this.f) {
                    this.f = max;
                    m0d m0dVar = this.e;
                    if (m0dVar != null) {
                        ci3 ci3Var = (ci3) m0dVar;
                        s sVar = (s) ci3Var.a;
                        sVar.T1 = max;
                        f6a f6aVar = sVar.V;
                        if (f6aVar != null) {
                            f6aVar.m.a = max;
                        }
                        cq7.g1().edit().putInt("vm_last_shape", max).apply();
                        s sVar2 = (s) ci3Var.a;
                        if (!sVar2.X1) {
                            Arrays.fill(sVar2.U1, 1.0f);
                            sVar2.X1 = true;
                        }
                        sVar2.a2 = 0L;
                        if (!sVar2.W1) {
                            sVar2.W1 = true;
                            sVar2.postOnAnimation(sVar2.b2);
                        }
                    }
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    removeCallbacks(this.y);
                    postDelayed(this.y, 2800L);
                } else {
                    setOpen(false);
                }
            }
            invalidate();
        }
        return true;
    }

    public void setGlass(ho0 ho0Var) {
        this.d = ho0Var;
        invalidate();
    }

    public void setListener(m0d m0dVar) {
        this.e = m0dVar;
    }

    public void setOpen(boolean z) {
        float f;
        if (this.h != z) {
            this.h = z;
            ulc ulcVar = this.y;
            removeCallbacks(ulcVar);
            if (z) {
                postDelayed(ulcVar, 4000L);
            }
            this.s = 0L;
            invalidate();
            m0d m0dVar = this.e;
            if (m0dVar != null) {
                float M = cn.M(160.0f);
                s sVar = (s) ((ci3) m0dVar).a;
                r7c r7cVar = sVar.K;
                if (z) {
                    f = -(M - cn.M(44.0f));
                } else {
                    f = 0.0f;
                }
                r7cVar.animate().translationXBy(0.0f).cancel();
                r7cVar.animate().translationX(sVar.S1 + f).setDuration(380L).setInterpolator(k93.k).start();
            }
        }
    }

    public void setSelected(int i) {
        this.f = i;
        invalidate();
    }
}
