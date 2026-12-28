package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class u1b {
    public final v1b a;
    public k0b d;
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

    public u1b(v1b v1bVar) {
        this.a = v1bVar;
    }

    public final void a(int i) {
        this.b.add(new t1b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        k0b k0bVar;
        boolean z = this.e;
        v1b v1bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                t1b t1bVar = (t1b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = t1bVar.a;
                int i3 = t1bVar.e;
                float f = t1bVar.b;
                byte b = t1bVar.d;
                int F = vs8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        v1bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                z1b z1bVar = t1bVar.g;
                                int i4 = v1b.N;
                                ValueAnimator valueAnimator = v1bVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    v1bVar.K = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = z1bVar.getX() - v1bVar.getX();
                                rectF.top = z1bVar.getY() - v1bVar.getY();
                                rectF.right = rectF.left + z1bVar.getWidth();
                                rectF.bottom = rectF.top + z1bVar.getHeight();
                                nm.F2(z1bVar);
                                int childCount = v1bVar.getChildCount();
                                v1bVar.addView(z1bVar, nqh.e(64, 64, 17));
                                v1bVar.w.add(Integer.valueOf(i3));
                                v1bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                v1bVar.y.put(Integer.valueOf(childCount), rectF);
                                v1bVar.J = childCount;
                                v1bVar.I = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                v1bVar.K = ofFloat;
                                ofFloat.addUpdateListener(new k6a(v1bVar, (byte) 18));
                                v1bVar.K.addListener(new jxa(v1bVar, (byte) 1));
                                v1bVar.K.setDuration(b << 4);
                                v1bVar.K.setInterpolator(h63.h);
                                v1bVar.K.start();
                                return;
                            }
                            System.arraycopy(v1bVar.c, 0, this.h, 0, 16);
                            float f2 = t1bVar.f;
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
                            this.j = v1bVar.d;
                            this.k = v1bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    v1bVar.d = (t1bVar.c * 0.01f) + v1bVar.d;
                    v1bVar.e = (f * 0.01f) + v1bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                wz8 wz8Var = t1bVar.h;
                if (wz8Var != null) {
                    wz8Var.run();
                }
                b();
                return;
            }
        }
        v1bVar.L = null;
        if (!this.e && (k0bVar = this.d) != null) {
            k0bVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new t1b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new t1b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(z1b z1bVar, int i, float f) {
        this.b.add(new t1b(5, 0.0f, 0.0f, 32, i, f, z1bVar, null));
    }
}
