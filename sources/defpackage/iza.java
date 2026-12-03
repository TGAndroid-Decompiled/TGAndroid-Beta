package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class iza {
    public final jza a;
    public aya d;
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

    public iza(jza jzaVar) {
        this.a = jzaVar;
    }

    public final void a(int i) {
        this.b.add(new hza(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        aya ayaVar;
        boolean z = this.e;
        jza jzaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                hza hzaVar = (hza) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = hzaVar.a;
                int i3 = hzaVar.e;
                float f = hzaVar.b;
                byte b = hzaVar.d;
                int F = op8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        jzaVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                nza nzaVar = hzaVar.g;
                                int i4 = jza.K;
                                ValueAnimator valueAnimator = jzaVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    jzaVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = nzaVar.getX() - jzaVar.getX();
                                rectF.top = nzaVar.getY() - jzaVar.getY();
                                rectF.right = rectF.left + nzaVar.getWidth();
                                rectF.bottom = rectF.top + nzaVar.getHeight();
                                pl.D2(nzaVar);
                                int childCount = jzaVar.getChildCount();
                                jzaVar.addView(nzaVar, sye.e(64, 64, 17));
                                jzaVar.w.add(Integer.valueOf(i3));
                                jzaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                jzaVar.y.put(Integer.valueOf(childCount), rectF);
                                jzaVar.G = childCount;
                                jzaVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                jzaVar.H = ofFloat;
                                ofFloat.addUpdateListener(new dja(jzaVar, (byte) 8));
                                jzaVar.H.addListener(new rb9(jzaVar, (byte) 20));
                                jzaVar.H.setDuration(b << 4);
                                jzaVar.H.setInterpolator(k63.h);
                                jzaVar.H.start();
                                return;
                            }
                            System.arraycopy(jzaVar.c, 0, this.h, 0, 16);
                            float f2 = hzaVar.f;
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
                            this.j = jzaVar.d;
                            this.k = jzaVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    jzaVar.d = (hzaVar.c * 0.01f) + jzaVar.d;
                    jzaVar.e = (f * 0.01f) + jzaVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                q49 q49Var = hzaVar.h;
                if (q49Var != null) {
                    q49Var.run();
                }
                b();
                return;
            }
        }
        jzaVar.I = null;
        if (!this.e && (ayaVar = this.d) != null) {
            ayaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new hza(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new hza(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(nza nzaVar, int i, float f) {
        this.b.add(new hza(5, 0.0f, 0.0f, 32, i, f, nzaVar, null));
    }
}
