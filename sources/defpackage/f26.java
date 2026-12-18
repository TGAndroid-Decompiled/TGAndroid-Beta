package defpackage;

import android.os.SystemClock;
import android.view.animation.AnimationUtils;
import java.util.Arrays;
import org.telegram.ui.Components.s;
public final class f26 implements Runnable {
    public final byte a;
    public final s b;

    public f26(s sVar, byte b) {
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
                sVar.T1 = false;
                if (sVar.V != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    long j = sVar.X1;
                    if (j != 0) {
                        f7 = Math.min(0.033f, ((float) (uptimeMillis - j)) / 1000.0f);
                    }
                    sVar.X1 = uptimeMillis;
                    float[] fArr2 = u5a.c[sVar.Q1];
                    float[] fArr3 = new float[sVar.R1.length];
                    int i = 0;
                    boolean z3 = false;
                    while (true) {
                        float[] fArr4 = sVar.R1;
                        if (i < fArr4.length) {
                            float[] fArr5 = sVar.S1;
                            float f8 = fArr5[i];
                            float f9 = ((((fArr2[i] - fArr4[i]) * 186.57097f) - (27.318197f * f8)) * f7) + f8;
                            fArr5[i] = f9;
                            float f10 = (f9 * f7) + fArr4[i];
                            fArr4[i] = f10;
                            if (Math.abs(fArr2[i] - f10) > 0.0015f || Math.abs(sVar.S1[i]) > 0.01f) {
                                z3 = true;
                            }
                            fArr3[i] = Math.min(1.0f, sVar.R1[i]);
                            i++;
                        } else if (z3) {
                            sVar.setShapeMorphByView(sVar.K());
                            o3a o3aVar = sVar.V.l;
                            o3aVar.s1 = fArr3;
                            g4a g4aVar = o3aVar.v;
                            if (g4aVar != null) {
                                g4aVar.j0 = fArr3;
                            }
                            sVar.setShownShape(fArr3);
                            sVar.T1 = true;
                            sVar.postOnAnimation(this);
                            return;
                        } else {
                            System.arraycopy(fArr2, 0, fArr4, 0, fArr4.length);
                            Arrays.fill(sVar.S1, 0.0f);
                            if (sVar.Q1 == 0) {
                                fArr = null;
                            } else {
                                fArr = (float[]) fArr2.clone();
                            }
                            o3a o3aVar2 = sVar.V.l;
                            o3aVar2.s1 = fArr;
                            g4a g4aVar2 = o3aVar2.v;
                            if (g4aVar2 != null) {
                                g4aVar2.j0 = fArr;
                            }
                            sVar.setShownShape(fArr);
                            if (fArr != null && sVar.K()) {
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
                sVar2.o1 = false;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                long j2 = sVar2.m1;
                if (j2 != 0) {
                    f7 = Math.min(0.033f, ((float) (uptimeMillis2 - j2)) / 1000.0f);
                }
                float f11 = f7;
                sVar2.m1 = uptimeMillis2;
                float f12 = sVar2.Z0;
                float f13 = sVar2.a1;
                if (sVar2.W0) {
                    f = 0.24f;
                    f2 = 0.8f;
                    f3 = 1.0f;
                } else {
                    f = 0.18f;
                    f2 = 1.0f;
                    f3 = 0.0f;
                }
                float[] M = s.M(f12, f13, f3, f, f2, f11);
                float f14 = M[0];
                sVar2.Z0 = f14;
                sVar2.a1 = M[1];
                if (sVar2.W0) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                if (Math.abs(f14 - f4) <= 0.002f && Math.abs(sVar2.a1) <= 0.01f) {
                    if (sVar2.W0) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    sVar2.Z0 = f6;
                    z = false;
                } else {
                    z = true;
                }
                if (!sVar2.g1) {
                    float b = bkf.b(0.44f, sVar2.Y0);
                    float c = bkf.c(0.44f, sVar2.Y0);
                    float[] M2 = s.M(sVar2.b1, sVar2.d1, b, 0.42f, 0.86f, f11);
                    sVar2.b1 = M2[0];
                    sVar2.d1 = M2[1];
                    float[] M3 = s.M(sVar2.c1, sVar2.e1, c, 0.42f, 0.86f, f11);
                    sVar2.c1 = M3[0];
                    sVar2.e1 = M3[1];
                    sVar2.b1 = Math.max(0.19800001f, Math.min(0.802f, sVar2.b1));
                    sVar2.c1 = Math.max(0.1872f, Math.min(0.7912f, sVar2.c1));
                    if (Math.abs(sVar2.c1 - c) + Math.abs(sVar2.b1 - b) <= 0.001f) {
                        if (Math.abs(sVar2.e1) + Math.abs(sVar2.d1) <= 0.01f) {
                            sVar2.b1 = b;
                            sVar2.c1 = c;
                        }
                    }
                    z = true;
                }
                if (sVar2.X0) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                if (sVar2.q1 != 0) {
                    float min = Math.min(1.0f, ((float) (AnimationUtils.currentAnimationTimeMillis() - sVar2.q1)) / 460.0f);
                    float f15 = sVar2.r1;
                    sVar2.f1 = (z5a.d(min, 0.3f, 0.0f, 0.2f) * (f5 - f15)) + f15;
                    if (min >= 1.0f) {
                        sVar2.f1 = f5;
                        sVar2.q1 = 0L;
                    } else {
                        z = true;
                    }
                } else if (sVar2.f1 != f5) {
                    sVar2.f1 = f5;
                }
                sVar2.F();
                sVar2.T();
                sVar2.S();
                if (z || sVar2.g1) {
                    sVar2.o1 = true;
                    sVar2.postOnAnimation(this);
                    return;
                }
                return;
        }
    }
}
