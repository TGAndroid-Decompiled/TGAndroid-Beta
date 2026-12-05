package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class v0b {
    public final w0b a;
    public qza d;
    public int f;
    public byte g;
    public float j;
    public float k;
    public final ArrayList b = new ArrayList();
    public int c = 0;
    public boolean e = false;
    public final float[] h = new float[16];
    public float[] i = new float[16];
    public boolean l = false;

    public v0b(w0b w0bVar) {
        this.a = w0bVar;
    }

    public final void a(int i) {
        this.b.add(new u0b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        qza qzaVar;
        boolean z = this.e;
        w0b w0bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                u0b u0bVar = (u0b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = u0bVar.a;
                int i3 = u0bVar.e;
                float f = u0bVar.b;
                byte b = u0bVar.d;
                int F = xq8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        w0bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                a1b a1bVar = u0bVar.g;
                                int i4 = w0b.K;
                                ValueAnimator valueAnimator = w0bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    w0bVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = a1bVar.getX() - w0bVar.getX();
                                rectF.top = a1bVar.getY() - w0bVar.getY();
                                rectF.right = rectF.left + a1bVar.getWidth();
                                rectF.bottom = rectF.top + a1bVar.getHeight();
                                pl.D2(a1bVar);
                                int childCount = w0bVar.getChildCount();
                                w0bVar.addView(a1bVar, j0f.e(64, 64, 17));
                                w0bVar.w.add(Integer.valueOf(i3));
                                w0bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                w0bVar.y.put(Integer.valueOf(childCount), rectF);
                                w0bVar.G = childCount;
                                w0bVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                w0bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new saa(w0bVar, (byte) 12));
                                w0bVar.H.addListener(new x49(w0bVar, (byte) 24));
                                w0bVar.H.setDuration(b << 4);
                                w0bVar.H.setInterpolator(j63.h);
                                w0bVar.H.start();
                                return;
                            }
                            System.arraycopy(w0bVar.c, 0, this.h, 0, 16);
                            float f2 = u0bVar.f;
                            float[] fArr = new float[16];
                            Matrix.setIdentityM(fArr, 0);
                            if (f2 != 0.0f) {
                                Matrix.rotateM(fArr, 0, -f2, 0.0f, 0.0f, 1.0f);
                            }
                            if (i3 != 0) {
                                if (i3 != 1) {
                                    if (i3 != 2) {
                                        if (i3 != 3) {
                                            if (i3 == 4) {
                                                Matrix.rotateM(fArr, 0, 180.0f, 0.0f, 1.0f, 0.0f);
                                            }
                                        } else {
                                            Matrix.rotateM(fArr, 0, -90.0f, 1.0f, 0.0f, 0.0f);
                                        }
                                    } else {
                                        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
                                    }
                                } else {
                                    Matrix.rotateM(fArr, 0, -90.0f, 0.0f, 1.0f, 0.0f);
                                }
                            } else {
                                Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 1.0f, 0.0f);
                            }
                            this.i = fArr;
                            this.g = b;
                            this.f = b;
                            this.j = w0bVar.d;
                            this.k = w0bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    w0bVar.d = (u0bVar.c * 0.01f) + w0bVar.d;
                    w0bVar.e = (f * 0.01f) + w0bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                a69 a69Var = u0bVar.h;
                if (a69Var != null) {
                    a69Var.run();
                }
                b();
                return;
            }
        }
        w0bVar.I = null;
        if (!this.e && (qzaVar = this.d) != null) {
            qzaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new u0b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new u0b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(a1b a1bVar, int i, float f) {
        this.b.add(new u0b(5, 0.0f, 0.0f, 32, i, f, a1bVar, null));
    }
}
