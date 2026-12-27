package defpackage;

import android.os.SystemClock;
import android.view.animation.AnimationUtils;
import java.util.Arrays;
import org.telegram.ui.Components.s;
public final class d36 implements Runnable {
    public final byte a;
    public final s b;

    public d36(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override
    public final void run() {
        float[] fArr;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        float f5;
        float f6;
        float f7 = 0.016666668f;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                s sVar = this.b;
                sVar.W1 = false;
                if (sVar.V != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    long j = sVar.a2;
                    if (j != 0) {
                        f7 = Math.min(0.033f, ((float) (uptimeMillis - j)) / 1000.0f);
                    }
                    sVar.a2 = uptimeMillis;
                    float[] fArr2 = b7a.c[sVar.T1];
                    float[] fArr3 = new float[sVar.U1.length];
                    int i = 0;
                    boolean z3 = false;
                    while (true) {
                        float[] fArr4 = sVar.U1;
                        if (i < fArr4.length) {
                            float[] fArr5 = sVar.V1;
                            float f8 = fArr5[i];
                            float f9 = ((((fArr2[i] - fArr4[i]) * 186.57097f) - (27.318197f * f8)) * f7) + f8;
                            fArr5[i] = f9;
                            float f10 = (f9 * f7) + fArr4[i];
                            fArr4[i] = f10;
                            if (Math.abs(fArr2[i] - f10) > 0.0015f || Math.abs(sVar.V1[i]) > 0.01f) {
                                z3 = true;
                            }
                            fArr3[i] = Math.min(1.0f, sVar.U1[i]);
                            i++;
                        } else if (z3) {
                            sVar.setShapeMorphByView(sVar.N());
                            w4a w4aVar = sVar.V.l;
                            w4aVar.t1 = fArr3;
                            m5a m5aVar = w4aVar.v;
                            if (m5aVar != null) {
                                m5aVar.j0 = fArr3;
                            }
                            sVar.setShownShape(fArr3);
                            sVar.W1 = true;
                            sVar.postOnAnimation(this);
                            return;
                        } else {
                            System.arraycopy(fArr2, 0, fArr4, 0, fArr4.length);
                            Arrays.fill(sVar.V1, 0.0f);
                            if (sVar.T1 == 0) {
                                fArr = null;
                            } else {
                                fArr = (float[]) fArr2.clone();
                            }
                            w4a w4aVar2 = sVar.V.l;
                            w4aVar2.t1 = fArr;
                            m5a m5aVar2 = w4aVar2.v;
                            if (m5aVar2 != null) {
                                m5aVar2.j0 = fArr;
                            }
                            sVar.setShownShape(fArr);
                            if (fArr != null && sVar.N()) {
                                z2 = true;
                            }
                            sVar.setShapeMorphByView(z2);
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            default:
                s sVar2 = this.b;
                sVar2.r1 = false;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                long j2 = sVar2.p1;
                if (j2 != 0) {
                    f7 = Math.min(0.033f, ((float) (uptimeMillis2 - j2)) / 1000.0f);
                }
                float f11 = f7;
                sVar2.p1 = uptimeMillis2;
                float f12 = sVar2.c1;
                float f13 = sVar2.d1;
                if (sVar2.Z0) {
                    f = 0.24f;
                    f2 = 0.8f;
                    f3 = 1.0f;
                } else {
                    f = 0.18f;
                    f2 = 1.0f;
                    f3 = 0.0f;
                }
                float[] P = s.P(f12, f13, f3, f, f2, f11);
                float f14 = P[0];
                sVar2.c1 = f14;
                sVar2.d1 = P[1];
                if (sVar2.Z0) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                if (Math.abs(f14 - f4) <= 0.002f && Math.abs(sVar2.d1) <= 0.01f) {
                    if (sVar2.Z0) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    sVar2.c1 = f6;
                    z = false;
                } else {
                    z = true;
                }
                if (!sVar2.j1) {
                    float b = v5h.b(0.44f, sVar2.b1);
                    float c = v5h.c(0.44f, sVar2.b1);
                    float[] P2 = s.P(sVar2.e1, sVar2.g1, b, 0.42f, 0.86f, f11);
                    sVar2.e1 = P2[0];
                    sVar2.g1 = P2[1];
                    float[] P3 = s.P(sVar2.f1, sVar2.h1, c, 0.42f, 0.86f, f11);
                    sVar2.f1 = P3[0];
                    sVar2.h1 = P3[1];
                    sVar2.e1 = Math.max(0.19800001f, Math.min(0.802f, sVar2.e1));
                    sVar2.f1 = Math.max(0.1872f, Math.min(0.7912f, sVar2.f1));
                    if (Math.abs(sVar2.f1 - c) + Math.abs(sVar2.e1 - b) <= 0.001f) {
                        if (Math.abs(sVar2.h1) + Math.abs(sVar2.g1) <= 0.01f) {
                            sVar2.e1 = b;
                            sVar2.f1 = c;
                        }
                    }
                    z = true;
                }
                if (sVar2.a1) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                if (sVar2.t1 != 0) {
                    float min = Math.min(1.0f, ((float) (AnimationUtils.currentAnimationTimeMillis() - sVar2.t1)) / 460.0f);
                    float f15 = sVar2.u1;
                    sVar2.i1 = (g7a.d(min, 0.3f, 0.0f, 0.2f) * (f5 - f15)) + f15;
                    if (min >= 1.0f) {
                        sVar2.i1 = f5;
                        sVar2.t1 = 0L;
                    } else {
                        z = true;
                    }
                } else if (sVar2.i1 != f5) {
                    sVar2.i1 = f5;
                }
                sVar2.I();
                sVar2.W();
                sVar2.V();
                if (z || sVar2.j1) {
                    sVar2.r1 = true;
                    sVar2.postOnAnimation(this);
                    return;
                }
                return;
        }
    }
}
