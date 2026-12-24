package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class edb {
    public final fdb a;
    public bbb d;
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

    public edb(fdb fdbVar) {
        this.a = fdbVar;
    }

    public final void a(int i) {
        this.b.add(new ddb(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        bbb bbbVar;
        boolean z = this.e;
        fdb fdbVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ddb ddbVar = (ddb) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = ddbVar.a;
                int i3 = ddbVar.e;
                float f = ddbVar.b;
                byte b = ddbVar.d;
                int F = j19.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        fdbVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                jdb jdbVar = ddbVar.g;
                                int i4 = fdb.N;
                                ValueAnimator valueAnimator = fdbVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    fdbVar.K = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = jdbVar.getX() - fdbVar.getX();
                                rectF.top = jdbVar.getY() - fdbVar.getY();
                                rectF.right = rectF.left + jdbVar.getWidth();
                                rectF.bottom = rectF.top + jdbVar.getHeight();
                                cn.F2(jdbVar);
                                int childCount = fdbVar.getChildCount();
                                fdbVar.addView(jdbVar, mgf.e(64, 64, 17));
                                fdbVar.w.add(Integer.valueOf(i3));
                                fdbVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                fdbVar.y.put(Integer.valueOf(childCount), rectF);
                                fdbVar.J = childCount;
                                fdbVar.I = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                fdbVar.K = ofFloat;
                                ofFloat.addUpdateListener(new mia(fdbVar, (byte) 17));
                                fdbVar.K.addListener(new j59(fdbVar, (byte) 29));
                                fdbVar.K.setDuration(b << 4);
                                fdbVar.K.setInterpolator(m93.h);
                                fdbVar.K.start();
                                return;
                            }
                            System.arraycopy(fdbVar.c, 0, this.h, 0, 16);
                            float f2 = ddbVar.f;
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
                            this.j = fdbVar.d;
                            this.k = fdbVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    fdbVar.d = (ddbVar.c * 0.01f) + fdbVar.d;
                    fdbVar.e = (f * 0.01f) + fdbVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                s89 s89Var = ddbVar.h;
                if (s89Var != null) {
                    s89Var.run();
                }
                b();
                return;
            }
        }
        fdbVar.L = null;
        if (!this.e && (bbbVar = this.d) != null) {
            bbbVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new ddb(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new ddb(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(jdb jdbVar, int i, float f) {
        this.b.add(new ddb(5, 0.0f, 0.0f, 32, i, f, jdbVar, null));
    }
}
