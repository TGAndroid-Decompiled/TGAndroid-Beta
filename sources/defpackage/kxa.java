package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class kxa {
    public final lxa a;
    public cwa d;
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

    public kxa(lxa lxaVar) {
        this.a = lxaVar;
    }

    public final void a(int i) {
        this.b.add(new jxa(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        cwa cwaVar;
        boolean z = this.e;
        lxa lxaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                jxa jxaVar = (jxa) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = jxaVar.a;
                int i3 = jxaVar.e;
                float f = jxaVar.b;
                byte b = jxaVar.d;
                int F = tn8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        lxaVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                pxa pxaVar = jxaVar.g;
                                int i4 = lxa.K;
                                ValueAnimator valueAnimator = lxaVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    lxaVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = pxaVar.getX() - lxaVar.getX();
                                rectF.top = pxaVar.getY() - lxaVar.getY();
                                rectF.right = rectF.left + pxaVar.getWidth();
                                rectF.bottom = rectF.top + pxaVar.getHeight();
                                hl.C2(pxaVar);
                                int childCount = lxaVar.getChildCount();
                                lxaVar.addView(pxaVar, rwe.e(64, 64, 17));
                                lxaVar.w.add(Integer.valueOf(i3));
                                lxaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                lxaVar.y.put(Integer.valueOf(childCount), rectF);
                                lxaVar.G = childCount;
                                lxaVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                lxaVar.H = ofFloat;
                                ofFloat.addUpdateListener(new opa(lxaVar, (byte) 4));
                                lxaVar.H.addListener(new gs9(lxaVar, (byte) 18));
                                lxaVar.H.setDuration(b << 4);
                                lxaVar.H.setInterpolator(v43.h);
                                lxaVar.H.start();
                                return;
                            }
                            System.arraycopy(lxaVar.c, 0, this.h, 0, 16);
                            float f2 = jxaVar.f;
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
                            this.j = lxaVar.d;
                            this.k = lxaVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    lxaVar.d = (jxaVar.c * 0.01f) + lxaVar.d;
                    lxaVar.e = (f * 0.01f) + lxaVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                o69 o69Var = jxaVar.h;
                if (o69Var != null) {
                    o69Var.run();
                }
                b();
                return;
            }
        }
        lxaVar.I = null;
        if (!this.e && (cwaVar = this.d) != null) {
            cwaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new jxa(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new jxa(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(pxa pxaVar, int i, float f) {
        this.b.add(new jxa(5, 0.0f, 0.0f, 32, i, f, pxaVar, null));
    }
}
