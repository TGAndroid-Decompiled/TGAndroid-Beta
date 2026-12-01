package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class pya {
    public final qya a;
    public hxa d;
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

    public pya(qya qyaVar) {
        this.a = qyaVar;
    }

    public final void a(int i) {
        this.b.add(new oya(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        hxa hxaVar;
        boolean z = this.e;
        qya qyaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                oya oyaVar = (oya) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = oyaVar.a;
                int i3 = oyaVar.e;
                float f = oyaVar.b;
                byte b = oyaVar.d;
                int F = zo8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        qyaVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                uya uyaVar = oyaVar.g;
                                int i4 = qya.K;
                                ValueAnimator valueAnimator = qyaVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    qyaVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = uyaVar.getX() - qyaVar.getX();
                                rectF.top = uyaVar.getY() - qyaVar.getY();
                                rectF.right = rectF.left + uyaVar.getWidth();
                                rectF.bottom = rectF.top + uyaVar.getHeight();
                                gl.C2(uyaVar);
                                int childCount = qyaVar.getChildCount();
                                qyaVar.addView(uyaVar, vxe.e(64, 64, 17));
                                qyaVar.w.add(Integer.valueOf(i3));
                                qyaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                qyaVar.y.put(Integer.valueOf(childCount), rectF);
                                qyaVar.G = childCount;
                                qyaVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                qyaVar.H = ofFloat;
                                ofFloat.addUpdateListener(new nia(qyaVar, (byte) 8));
                                qyaVar.H.addListener(new za9(qyaVar, (byte) 20));
                                qyaVar.H.setDuration(b << 4);
                                qyaVar.H.setInterpolator(q53.h);
                                qyaVar.H.start();
                                return;
                            }
                            System.arraycopy(qyaVar.c, 0, this.h, 0, 16);
                            float f2 = oyaVar.f;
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
                            this.j = qyaVar.d;
                            this.k = qyaVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    qyaVar.d = (oyaVar.c * 0.01f) + qyaVar.d;
                    qyaVar.e = (f * 0.01f) + qyaVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                z39 z39Var = oyaVar.h;
                if (z39Var != null) {
                    z39Var.run();
                }
                b();
                return;
            }
        }
        qyaVar.I = null;
        if (!this.e && (hxaVar = this.d) != null) {
            hxaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new oya(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new oya(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(uya uyaVar, int i, float f) {
        this.b.add(new oya(5, 0.0f, 0.0f, 32, i, f, uyaVar, null));
    }
}
