package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class e1b {
    public final f1b a;
    public zza d;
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

    public e1b(f1b f1bVar) {
        this.a = f1bVar;
    }

    public final void a(int i) {
        this.b.add(new d1b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        zza zzaVar;
        boolean z = this.e;
        f1b f1bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                d1b d1bVar = (d1b) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = d1bVar.a;
                int i3 = d1bVar.e;
                float f = d1bVar.b;
                byte b = d1bVar.d;
                int F = er8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        f1bVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                j1b j1bVar = d1bVar.g;
                                int i4 = f1b.K;
                                ValueAnimator valueAnimator = f1bVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    f1bVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = j1bVar.getX() - f1bVar.getX();
                                rectF.top = j1bVar.getY() - f1bVar.getY();
                                rectF.right = rectF.left + j1bVar.getWidth();
                                rectF.bottom = rectF.top + j1bVar.getHeight();
                                ul.D2(j1bVar);
                                int childCount = f1bVar.getChildCount();
                                f1bVar.addView(j1bVar, n0f.e(64, 64, 17));
                                f1bVar.w.add(Integer.valueOf(i3));
                                f1bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                f1bVar.y.put(Integer.valueOf(childCount), rectF);
                                f1bVar.G = childCount;
                                f1bVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                f1bVar.H = ofFloat;
                                ofFloat.addUpdateListener(new dba(f1bVar, (byte) 12));
                                f1bVar.H.addListener(new g59(f1bVar, (byte) 24));
                                f1bVar.H.setDuration(b << 4);
                                f1bVar.H.setInterpolator(n63.h);
                                f1bVar.H.start();
                                return;
                            }
                            System.arraycopy(f1bVar.c, 0, this.h, 0, 16);
                            float f2 = d1bVar.f;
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
                            this.j = f1bVar.d;
                            this.k = f1bVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    f1bVar.d = (d1bVar.c * 0.01f) + f1bVar.d;
                    f1bVar.e = (f * 0.01f) + f1bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                j69 j69Var = d1bVar.h;
                if (j69Var != null) {
                    j69Var.run();
                }
                b();
                return;
            }
        }
        f1bVar.I = null;
        if (!this.e && (zzaVar = this.d) != null) {
            zzaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new d1b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new d1b(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(j1b j1bVar, int i, float f) {
        this.b.add(new d1b(5, 0.0f, 0.0f, 32, i, f, j1bVar, null));
    }
}
