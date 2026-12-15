package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class k3b {
    public final l3b a;
    public b2b d;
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

    public k3b(l3b l3bVar) {
        this.a = l3bVar;
    }

    public final void a(int i) {
        this.b.add(new j3b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        b2b b2bVar;
        boolean z = this.e;
        l3b l3bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                j3b j3bVar = (j3b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = j3bVar.a;
                int i3 = j3bVar.e;
                float f = j3bVar.b;
                byte b = j3bVar.d;
                int F = dt8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        l3bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                p3b p3bVar = j3bVar.g;
                                int i4 = l3b.K;
                                ValueAnimator valueAnimator = l3bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    l3bVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = p3bVar.getX() - l3bVar.getX();
                                rectF.top = p3bVar.getY() - l3bVar.getY();
                                rectF.right = rectF.left + p3bVar.getWidth();
                                rectF.bottom = rectF.top + p3bVar.getHeight();
                                bm.E2(p3bVar);
                                int childCount = l3bVar.getChildCount();
                                l3bVar.addView(p3bVar, j3f.e(64, 64, 17));
                                l3bVar.w.add(Integer.valueOf(i3));
                                l3bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                l3bVar.y.put(Integer.valueOf(childCount), rectF);
                                l3bVar.G = childCount;
                                l3bVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                l3bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new eaa(l3bVar, (byte) 15));
                                l3bVar.H.addListener(new a19(l3bVar, (byte) 27));
                                l3bVar.H.setDuration(b << 4);
                                l3bVar.H.setInterpolator(f73.h);
                                l3bVar.H.start();
                                return;
                            }
                            System.arraycopy(l3bVar.c, 0, this.h, 0, 16);
                            float f2 = j3bVar.f;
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
                            this.j = l3bVar.d;
                            this.k = l3bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    l3bVar.d = (j3bVar.c * 0.01f) + l3bVar.d;
                    l3bVar.e = (f * 0.01f) + l3bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                jy8 jy8Var = j3bVar.h;
                if (jy8Var != null) {
                    jy8Var.run();
                }
                b();
                return;
            }
        }
        l3bVar.I = null;
        if (!this.e && (b2bVar = this.d) != null) {
            b2bVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new j3b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new j3b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(p3b p3bVar, int i, float f) {
        this.b.add(new j3b(5, 0.0f, 0.0f, 32, i, f, p3bVar, null));
    }
}
