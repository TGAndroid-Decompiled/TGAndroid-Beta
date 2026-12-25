package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class fcb {
    public final gcb a;
    public bab d;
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

    public fcb(gcb gcbVar) {
        this.a = gcbVar;
    }

    public final void a(int i) {
        this.b.add(new ecb(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        bab babVar;
        boolean z = this.e;
        gcb gcbVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ecb ecbVar = (ecb) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = ecbVar.a;
                int i3 = ecbVar.e;
                float f = ecbVar.b;
                byte b = ecbVar.d;
                int F = k09.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        gcbVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                kcb kcbVar = ecbVar.g;
                                int i4 = gcb.N;
                                ValueAnimator valueAnimator = gcbVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    gcbVar.K = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = kcbVar.getX() - gcbVar.getX();
                                rectF.top = kcbVar.getY() - gcbVar.getY();
                                rectF.right = rectF.left + kcbVar.getWidth();
                                rectF.bottom = rectF.top + kcbVar.getHeight();
                                cn.F2(kcbVar);
                                int childCount = gcbVar.getChildCount();
                                gcbVar.addView(kcbVar, eff.e(64, 64, 17));
                                gcbVar.w.add(Integer.valueOf(i3));
                                gcbVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                gcbVar.y.put(Integer.valueOf(childCount), rectF);
                                gcbVar.J = childCount;
                                gcbVar.I = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                gcbVar.K = ofFloat;
                                ofFloat.addUpdateListener(new nfa(gcbVar, (byte) 18));
                                gcbVar.K.addListener(new k49(gcbVar, (byte) 29));
                                gcbVar.K.setDuration(b << 4);
                                gcbVar.K.setInterpolator(k93.h);
                                gcbVar.K.start();
                                return;
                            }
                            System.arraycopy(gcbVar.c, 0, this.h, 0, 16);
                            float f2 = ecbVar.f;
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
                            this.j = gcbVar.d;
                            this.k = gcbVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    gcbVar.d = (ecbVar.c * 0.01f) + gcbVar.d;
                    gcbVar.e = (f * 0.01f) + gcbVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                v79 v79Var = ecbVar.h;
                if (v79Var != null) {
                    v79Var.run();
                }
                b();
                return;
            }
        }
        gcbVar.L = null;
        if (!this.e && (babVar = this.d) != null) {
            babVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new ecb(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new ecb(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(kcb kcbVar, int i, float f) {
        this.b.add(new ecb(5, 0.0f, 0.0f, 32, i, f, kcbVar, null));
    }
}
