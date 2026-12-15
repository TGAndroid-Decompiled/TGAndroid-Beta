package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class m3b {
    public final n3b a;
    public d2b d;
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

    public m3b(n3b n3bVar) {
        this.a = n3bVar;
    }

    public final void a(int i) {
        this.b.add(new l3b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        d2b d2bVar;
        boolean z = this.e;
        n3b n3bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                l3b l3bVar = (l3b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = l3bVar.a;
                int i3 = l3bVar.e;
                float f = l3bVar.b;
                byte b = l3bVar.d;
                int F = ft8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        n3bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                r3b r3bVar = l3bVar.g;
                                int i4 = n3b.K;
                                ValueAnimator valueAnimator = n3bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    n3bVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = r3bVar.getX() - n3bVar.getX();
                                rectF.top = r3bVar.getY() - n3bVar.getY();
                                rectF.right = rectF.left + r3bVar.getWidth();
                                rectF.bottom = rectF.top + r3bVar.getHeight();
                                bm.E2(r3bVar);
                                int childCount = n3bVar.getChildCount();
                                n3bVar.addView(r3bVar, l3f.e(64, 64, 17));
                                n3bVar.w.add(Integer.valueOf(i3));
                                n3bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                n3bVar.y.put(Integer.valueOf(childCount), rectF);
                                n3bVar.G = childCount;
                                n3bVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                n3bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new gaa(n3bVar, (byte) 15));
                                n3bVar.H.addListener(new c19(n3bVar, (byte) 27));
                                n3bVar.H.setDuration(b << 4);
                                n3bVar.H.setInterpolator(f73.h);
                                n3bVar.H.start();
                                return;
                            }
                            System.arraycopy(n3bVar.c, 0, this.h, 0, 16);
                            float f2 = l3bVar.f;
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
                            this.j = n3bVar.d;
                            this.k = n3bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    n3bVar.d = (l3bVar.c * 0.01f) + n3bVar.d;
                    n3bVar.e = (f * 0.01f) + n3bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                ly8 ly8Var = l3bVar.h;
                if (ly8Var != null) {
                    ly8Var.run();
                }
                b();
                return;
            }
        }
        n3bVar.I = null;
        if (!this.e && (d2bVar = this.d) != null) {
            d2bVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new l3b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new l3b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(r3b r3bVar, int i, float f) {
        this.b.add(new l3b(5, 0.0f, 0.0f, 32, i, f, r3bVar, null));
    }
}
