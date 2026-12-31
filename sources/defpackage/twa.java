package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class twa {
    public final uwa a;
    public cva d;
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

    public twa(uwa uwaVar) {
        this.a = uwaVar;
    }

    public final void a(int i) {
        this.b.add(new swa(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        cva cvaVar;
        boolean z = this.e;
        uwa uwaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                swa swaVar = (swa) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = swaVar.a;
                int i3 = swaVar.e;
                float f = swaVar.b;
                byte b = swaVar.d;
                int F = qp8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        uwaVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                ywa ywaVar = swaVar.g;
                                int i4 = uwa.N;
                                ValueAnimator valueAnimator = uwaVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    uwaVar.K = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = ywaVar.getX() - uwaVar.getX();
                                rectF.top = ywaVar.getY() - uwaVar.getY();
                                rectF.right = rectF.left + ywaVar.getWidth();
                                rectF.bottom = rectF.top + ywaVar.getHeight();
                                pm.F2(ywaVar);
                                int childCount = uwaVar.getChildCount();
                                uwaVar.addView(ywaVar, g2i.e(64, 64, 17));
                                uwaVar.w.add(Integer.valueOf(i3));
                                uwaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                uwaVar.y.put(Integer.valueOf(childCount), rectF);
                                uwaVar.J = childCount;
                                uwaVar.I = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                uwaVar.K = ofFloat;
                                ofFloat.addUpdateListener(new f2a(uwaVar, (byte) 18));
                                uwaVar.K.addListener(new msa(uwaVar, (byte) 1));
                                uwaVar.K.setDuration(b << 4);
                                uwaVar.K.setInterpolator(t43.h);
                                uwaVar.K.start();
                                return;
                            }
                            System.arraycopy(uwaVar.c, 0, this.h, 0, 16);
                            float f2 = swaVar.f;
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
                            this.j = uwaVar.d;
                            this.k = uwaVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    uwaVar.d = (swaVar.c * 0.01f) + uwaVar.d;
                    uwaVar.e = (f * 0.01f) + uwaVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                lw8 lw8Var = swaVar.h;
                if (lw8Var != null) {
                    lw8Var.run();
                }
                b();
                return;
            }
        }
        uwaVar.L = null;
        if (!this.e && (cvaVar = this.d) != null) {
            cvaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new swa(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new swa(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(ywa ywaVar, int i, float f) {
        this.b.add(new swa(5, 0.0f, 0.0f, 32, i, f, ywaVar, null));
    }
}
