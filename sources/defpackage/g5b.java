package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class g5b {
    public final h5b a;
    public x3b d;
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

    public g5b(h5b h5bVar) {
        this.a = h5bVar;
    }

    public final void a(int i) {
        this.b.add(new f5b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        x3b x3bVar;
        boolean z = this.e;
        h5b h5bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                f5b f5bVar = (f5b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = f5bVar.a;
                int i3 = f5bVar.e;
                float f = f5bVar.b;
                byte b = f5bVar.d;
                int F = vu8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        h5bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                l5b l5bVar = f5bVar.g;
                                int i4 = h5b.K;
                                ValueAnimator valueAnimator = h5bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    h5bVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = l5bVar.getX() - h5bVar.getX();
                                rectF.top = l5bVar.getY() - h5bVar.getY();
                                rectF.right = rectF.left + l5bVar.getWidth();
                                rectF.bottom = rectF.top + l5bVar.getHeight();
                                bm.F2(l5bVar);
                                int childCount = h5bVar.getChildCount();
                                h5bVar.addView(l5bVar, n6f.e(64, 64, 17));
                                h5bVar.w.add(Integer.valueOf(i3));
                                h5bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                h5bVar.y.put(Integer.valueOf(childCount), rectF);
                                h5bVar.G = childCount;
                                h5bVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                h5bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new bca(h5bVar, (byte) 15));
                                h5bVar.H.addListener(new o29(h5bVar, (byte) 27));
                                h5bVar.H.setDuration(b << 4);
                                h5bVar.H.setInterpolator(a73.h);
                                h5bVar.H.start();
                                return;
                            }
                            System.arraycopy(h5bVar.c, 0, this.h, 0, 16);
                            float f2 = f5bVar.f;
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
                            this.j = h5bVar.d;
                            this.k = h5bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    h5bVar.d = (f5bVar.c * 0.01f) + h5bVar.d;
                    h5bVar.e = (f * 0.01f) + h5bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                b29 b29Var = f5bVar.h;
                if (b29Var != null) {
                    b29Var.run();
                }
                b();
                return;
            }
        }
        h5bVar.I = null;
        if (!this.e && (x3bVar = this.d) != null) {
            x3bVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new f5b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new f5b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(l5b l5bVar, int i, float f) {
        this.b.add(new f5b(5, 0.0f, 0.0f, 32, i, f, l5bVar, null));
    }
}
