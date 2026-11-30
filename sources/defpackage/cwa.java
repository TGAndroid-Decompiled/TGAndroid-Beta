package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class cwa {
    public final dwa a;
    public uua d;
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

    public cwa(dwa dwaVar) {
        this.a = dwaVar;
    }

    public final void a(int i) {
        this.b.add(new bwa(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        uua uuaVar;
        boolean z = this.e;
        dwa dwaVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                bwa bwaVar = (bwa) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = bwaVar.a;
                int i3 = bwaVar.e;
                float f = bwaVar.b;
                byte b = bwaVar.d;
                int F = km8.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        dwaVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                hwa hwaVar = bwaVar.g;
                                int i4 = dwa.K;
                                ValueAnimator valueAnimator = dwaVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    dwaVar.H = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = hwaVar.getX() - dwaVar.getX();
                                rectF.top = hwaVar.getY() - dwaVar.getY();
                                rectF.right = rectF.left + hwaVar.getWidth();
                                rectF.bottom = rectF.top + hwaVar.getHeight();
                                gl.C2(hwaVar);
                                int childCount = dwaVar.getChildCount();
                                dwaVar.addView(hwaVar, que.e(64, 64, 17));
                                dwaVar.w.add(Integer.valueOf(i3));
                                dwaVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                dwaVar.y.put(Integer.valueOf(childCount), rectF);
                                dwaVar.G = childCount;
                                dwaVar.F = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                dwaVar.H = ofFloat;
                                ofFloat.addUpdateListener(new hoa(dwaVar, (byte) 4));
                                dwaVar.H.addListener(new zq9(dwaVar, (byte) 18));
                                dwaVar.H.setDuration(b << 4);
                                dwaVar.H.setInterpolator(t43.h);
                                dwaVar.H.start();
                                return;
                            }
                            System.arraycopy(dwaVar.c, 0, this.h, 0, 16);
                            float f2 = bwaVar.f;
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
                            this.j = dwaVar.d;
                            this.k = dwaVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    dwaVar.d = (bwaVar.c * 0.01f) + dwaVar.d;
                    dwaVar.e = (f * 0.01f) + dwaVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                i59 i59Var = bwaVar.h;
                if (i59Var != null) {
                    i59Var.run();
                }
                b();
                return;
            }
        }
        dwaVar.I = null;
        if (!this.e && (uuaVar = this.d) != null) {
            uuaVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new bwa(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new bwa(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(hwa hwaVar, int i, float f) {
        this.b.add(new bwa(5, 0.0f, 0.0f, 32, i, f, hwaVar, null));
    }
}
