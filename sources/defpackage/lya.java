package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class lya {
    public final mya a;
    public dxa d;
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

    public lya(mya myaVar) {
        this.a = myaVar;
    }

    public final void a(int i) {
        this.b.add(new kya(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        dxa dxaVar;
        boolean z = this.e;
        mya myaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                kya kyaVar = (kya) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = kyaVar.a;
                int i3 = kyaVar.e;
                float f = kyaVar.b;
                byte b = kyaVar.d;
                int F = vo8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        myaVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                qya qyaVar = kyaVar.g;
                                int i4 = mya.K;
                                ValueAnimator valueAnimator = myaVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    myaVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = qyaVar.getX() - myaVar.getX();
                                rectF.top = qyaVar.getY() - myaVar.getY();
                                rectF.right = rectF.left + qyaVar.getWidth();
                                rectF.bottom = rectF.top + qyaVar.getHeight();
                                gl.C2(qyaVar);
                                int childCount = myaVar.getChildCount();
                                myaVar.addView(qyaVar, rxe.e(64, 64, 17));
                                myaVar.w.add(Integer.valueOf(i3));
                                myaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                myaVar.y.put(Integer.valueOf(childCount), rectF);
                                myaVar.G = childCount;
                                myaVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                myaVar.H = ofFloat;
                                ofFloat.addUpdateListener(new jia(myaVar, (byte) 8));
                                myaVar.H.addListener(new va9(myaVar, (byte) 20));
                                myaVar.H.setDuration(b << 4);
                                myaVar.H.setInterpolator(q53.h);
                                myaVar.H.start();
                                return;
                            }
                            System.arraycopy(myaVar.c, 0, this.h, 0, 16);
                            float f2 = kyaVar.f;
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
                            this.j = myaVar.d;
                            this.k = myaVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    myaVar.d = (kyaVar.c * 0.01f) + myaVar.d;
                    myaVar.e = (f * 0.01f) + myaVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                n79 n79Var = kyaVar.h;
                if (n79Var != null) {
                    n79Var.run();
                }
                b();
                return;
            }
        }
        myaVar.I = null;
        if (!this.e && (dxaVar = this.d) != null) {
            dxaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new kya(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new kya(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(qya qyaVar, int i, float f) {
        this.b.add(new kya(5, 0.0f, 0.0f, 32, i, f, qyaVar, null));
    }
}
