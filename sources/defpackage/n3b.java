package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class n3b {
    public final o3b a;
    public p1b d;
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

    public n3b(o3b o3bVar) {
        this.a = o3bVar;
    }

    public final void a(int i) {
        this.b.add(new m3b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        p1b p1bVar;
        boolean z = this.e;
        o3b o3bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                m3b m3bVar = (m3b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = m3bVar.a;
                int i3 = m3bVar.e;
                float f = m3bVar.b;
                byte b = m3bVar.d;
                int F = nu8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        o3bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                s3b s3bVar = m3bVar.g;
                                int i4 = o3b.N;
                                ValueAnimator valueAnimator = o3bVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    o3bVar.K = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = s3bVar.getX() - o3bVar.getX();
                                rectF.top = s3bVar.getY() - o3bVar.getY();
                                rectF.right = rectF.left + s3bVar.getWidth();
                                rectF.bottom = rectF.top + s3bVar.getHeight();
                                nm.F2(s3bVar);
                                int childCount = o3bVar.getChildCount();
                                o3bVar.addView(s3bVar, euh.e(64, 64, 17));
                                o3bVar.w.add(Integer.valueOf(i3));
                                o3bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                o3bVar.y.put(Integer.valueOf(childCount), rectF);
                                o3bVar.J = childCount;
                                o3bVar.I = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                o3bVar.K = ofFloat;
                                ofFloat.addUpdateListener(new f8a(o3bVar, (byte) 18));
                                o3bVar.K.addListener(new eza(o3bVar, (byte) 1));
                                o3bVar.K.setDuration(b << 4);
                                o3bVar.K.setInterpolator(i63.h);
                                o3bVar.K.start();
                                return;
                            }
                            System.arraycopy(o3bVar.c, 0, this.h, 0, 16);
                            float f2 = m3bVar.f;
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
                            this.j = o3bVar.d;
                            this.k = o3bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    o3bVar.d = (m3bVar.c * 0.01f) + o3bVar.d;
                    o3bVar.e = (f * 0.01f) + o3bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                n19 n19Var = m3bVar.h;
                if (n19Var != null) {
                    n19Var.run();
                }
                b();
                return;
            }
        }
        o3bVar.L = null;
        if (!this.e && (p1bVar = this.d) != null) {
            p1bVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new m3b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new m3b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(s3b s3bVar, int i, float f) {
        this.b.add(new m3b(5, 0.0f, 0.0f, 32, i, f, s3bVar, null));
    }
}
