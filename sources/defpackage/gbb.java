package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class gbb {
    public final hbb a;
    public r9b d;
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

    public gbb(hbb hbbVar) {
        this.a = hbbVar;
    }

    public final void a(int i) {
        this.b.add(new fbb(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        r9b r9bVar;
        boolean z = this.e;
        hbb hbbVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                fbb fbbVar = (fbb) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = fbbVar.a;
                int i3 = fbbVar.e;
                float f = fbbVar.b;
                byte b = fbbVar.d;
                int F = wz8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        hbbVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                mbb mbbVar = fbbVar.g;
                                int i4 = hbb.N;
                                ValueAnimator valueAnimator = hbbVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    hbbVar.K = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = mbbVar.getX() - hbbVar.getX();
                                rectF.top = mbbVar.getY() - hbbVar.getY();
                                rectF.right = rectF.left + mbbVar.getWidth();
                                rectF.bottom = rectF.top + mbbVar.getHeight();
                                cm.E2(mbbVar);
                                int childCount = hbbVar.getChildCount();
                                hbbVar.addView(mbbVar, zdf.e(64, 64, 17));
                                hbbVar.w.add(Integer.valueOf(i3));
                                hbbVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                hbbVar.y.put(Integer.valueOf(childCount), rectF);
                                hbbVar.J = childCount;
                                hbbVar.I = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                hbbVar.K = ofFloat;
                                ofFloat.addUpdateListener(new vha(hbbVar, (byte) 16));
                                hbbVar.K.addListener(new t79(hbbVar, (byte) 27));
                                hbbVar.K.setDuration(b << 4);
                                hbbVar.K.setInterpolator(i83.h);
                                hbbVar.K.start();
                                return;
                            }
                            System.arraycopy(hbbVar.c, 0, this.h, 0, 16);
                            float f2 = fbbVar.f;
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
                            this.j = hbbVar.d;
                            this.k = hbbVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    hbbVar.d = (fbbVar.c * 0.01f) + hbbVar.d;
                    hbbVar.e = (f * 0.01f) + hbbVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                e59 e59Var = fbbVar.h;
                if (e59Var != null) {
                    e59Var.run();
                }
                b();
                return;
            }
        }
        hbbVar.L = null;
        if (!this.e && (r9bVar = this.d) != null) {
            r9bVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new fbb(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new fbb(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(mbb mbbVar, int i, float f) {
        this.b.add(new fbb(5, 0.0f, 0.0f, 32, i, f, mbbVar, null));
    }
}
