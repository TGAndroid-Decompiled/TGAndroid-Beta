package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class j3b {
    public final k3b a;
    public a2b d;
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

    public j3b(k3b k3bVar) {
        this.a = k3bVar;
    }

    public final void a(int i) {
        this.b.add(new i3b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        a2b a2bVar;
        boolean z = this.e;
        k3b k3bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                i3b i3bVar = (i3b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = i3bVar.a;
                int i3 = i3bVar.e;
                float f = i3bVar.b;
                byte b = i3bVar.d;
                int F = ct8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        k3bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                o3b o3bVar = i3bVar.g;
                                int i4 = k3b.K;
                                ValueAnimator valueAnimator = k3bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    k3bVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = o3bVar.getX() - k3bVar.getX();
                                rectF.top = o3bVar.getY() - k3bVar.getY();
                                rectF.right = rectF.left + o3bVar.getWidth();
                                rectF.bottom = rectF.top + o3bVar.getHeight();
                                bm.E2(o3bVar);
                                int childCount = k3bVar.getChildCount();
                                k3bVar.addView(o3bVar, h3f.e(64, 64, 17));
                                k3bVar.w.add(Integer.valueOf(i3));
                                k3bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                k3bVar.y.put(Integer.valueOf(childCount), rectF);
                                k3bVar.G = childCount;
                                k3bVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                k3bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new daa(k3bVar, (byte) 15));
                                k3bVar.H.addListener(new z09(k3bVar, (byte) 27));
                                k3bVar.H.setDuration(b << 4);
                                k3bVar.H.setInterpolator(f73.h);
                                k3bVar.H.start();
                                return;
                            }
                            System.arraycopy(k3bVar.c, 0, this.h, 0, 16);
                            float f2 = i3bVar.f;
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
                            this.j = k3bVar.d;
                            this.k = k3bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    k3bVar.d = (i3bVar.c * 0.01f) + k3bVar.d;
                    k3bVar.e = (f * 0.01f) + k3bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                iy8 iy8Var = i3bVar.h;
                if (iy8Var != null) {
                    iy8Var.run();
                }
                b();
                return;
            }
        }
        k3bVar.I = null;
        if (!this.e && (a2bVar = this.d) != null) {
            a2bVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new i3b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new i3b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(o3b o3bVar, int i, float f) {
        this.b.add(new i3b(5, 0.0f, 0.0f, 32, i, f, o3bVar, null));
    }
}
