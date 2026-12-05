package defpackage;

import android.os.Handler;
import java.nio.ByteBuffer;
public final class krb extends cg0 {
    public final at9 i;

    public krb(at9 at9Var) {
        this.i = at9Var;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        float f;
        float f2;
        float[] fArr;
        int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return;
        }
        String str = wjc.a;
        ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
        at9 at9Var = this.i;
        float[] fArr2 = (float[]) at9Var.d;
        es4 es4Var = (es4) at9Var.c;
        ByteBuffer byteBuffer2 = (ByteBuffer) at9Var.e;
        bnc bncVar = (bnc) at9Var.f;
        vmc vmcVar = bncVar.L;
        Handler handler = bncVar.c0;
        if (vmcVar != null) {
            if (order != n30.a && bncVar.J) {
                if (vmcVar.k()) {
                    int limit = order.limit();
                    int i = 0;
                    if (limit > 8192) {
                        handler.removeCallbacksAndMessages(null);
                        bncVar.L.v(false, null);
                    } else {
                        byteBuffer2.put(order);
                        int i2 = at9Var.a + limit;
                        at9Var.a = i2;
                        if (i2 >= 1024) {
                            byteBuffer2.position(0);
                            for (int i3 = 0; i3 < 1024; i3++) {
                                fArr2[i3] = byteBuffer2.getShort() / 32768.0f;
                            }
                            byteBuffer2.rewind();
                            at9Var.a = 0;
                            float f3 = 0.0f;
                            if (fArr2.length != 1024) {
                                f = 0.0f;
                                f2 = 1.0f;
                            } else {
                                for (int i4 = 0; i4 < 1024; i4++) {
                                    es4Var.a[i4] = fArr2[es4Var.f[i4]];
                                    es4Var.b[i4] = 0.0f;
                                }
                                int i5 = 1;
                                while (i5 < es4Var.a.length) {
                                    float f4 = es4Var.h[i5];
                                    float f5 = es4Var.g[i5];
                                    float f6 = f3;
                                    int i6 = i;
                                    float f7 = 1.0f;
                                    while (i6 < i5) {
                                        float f8 = f3;
                                        int i7 = i6;
                                        while (true) {
                                            float[] fArr3 = es4Var.a;
                                            if (i7 < fArr3.length) {
                                                int i8 = i7 + i5;
                                                float f9 = fArr3[i8];
                                                float[] fArr4 = es4Var.b;
                                                float f10 = fArr4[i8];
                                                float f11 = (f7 * f9) - (f6 * f10);
                                                float f12 = (f9 * f6) + (f10 * f7);
                                                fArr3[i8] = fArr3[i7] - f11;
                                                fArr4[i8] = fArr4[i7] - f12;
                                                fArr3[i7] = fArr3[i7] + f11;
                                                fArr4[i7] = fArr4[i7] + f12;
                                                i7 += i5 << 1;
                                            }
                                        }
                                        f6 = (f6 * f4) + (f7 * f5);
                                        i6++;
                                        f7 = (f7 * f4) - (f6 * f5);
                                        f3 = f8;
                                    }
                                    i5 <<= 1;
                                    i = 0;
                                }
                                f = f3;
                                f2 = 1.0f;
                                int i9 = 0;
                                while (true) {
                                    fArr = es4Var.c;
                                    if (i9 >= fArr.length) {
                                        break;
                                    }
                                    float f13 = es4Var.a[i9];
                                    float f14 = es4Var.b[i9];
                                    fArr[i9] = (float) Math.sqrt((f14 * f14) + (f13 * f13));
                                    i9++;
                                }
                                if (es4Var.e == 1) {
                                    int length = fArr.length / es4Var.d.length;
                                    for (int i10 = 0; i10 < es4Var.d.length; i10++) {
                                        float f15 = f;
                                        int i11 = 0;
                                        while (i11 < length) {
                                            int i12 = (i10 * length) + i11;
                                            float[] fArr5 = es4Var.c;
                                            if (i12 < fArr5.length) {
                                                f15 += fArr5[i12];
                                                i11++;
                                            }
                                        }
                                        es4Var.d[i10] = f15 / (i11 + 1);
                                    }
                                }
                            }
                            float f16 = f;
                            for (int i13 = 0; i13 < 1024; i13++) {
                                float f17 = es4Var.a[i13];
                                float f18 = es4Var.b[i13];
                                float sqrt = ((float) Math.sqrt((f18 * f18) + (f17 * f17))) / 30.0f;
                                if (sqrt > f2) {
                                    sqrt = f2;
                                } else if (sqrt < f) {
                                    sqrt = f;
                                }
                                f16 += sqrt * sqrt;
                            }
                            float sqrt2 = (float) Math.sqrt(f16 / 1024.0f);
                            float[] fArr6 = new float[7];
                            fArr6[6] = sqrt2;
                            int i14 = 0;
                            if (sqrt2 < 0.4f) {
                                while (i14 < 7) {
                                    fArr6[i14] = f;
                                    i14++;
                                }
                            } else {
                                while (i14 < 6) {
                                    int i15 = 170 * i14;
                                    float f19 = es4Var.a[i15];
                                    float f20 = es4Var.b[i15];
                                    float sqrt3 = (float) (Math.sqrt((f20 * f20) + (f19 * f19)) / 30.0d);
                                    fArr6[i14] = sqrt3;
                                    if (sqrt3 > f2) {
                                        fArr6[i14] = f2;
                                    } else if (sqrt3 < f) {
                                        fArr6[i14] = f;
                                    }
                                    i14++;
                                }
                            }
                            if (System.currentTimeMillis() - at9Var.b >= 64) {
                                at9Var.b = System.currentTimeMillis();
                                handler.postDelayed(new umc(at9Var, fArr6, (byte) 1), 130L);
                            }
                        }
                    }
                }
            } else {
                handler.postDelayed(new pub(at9Var, (byte) 28), 80L);
            }
        }
        l(remaining).put(byteBuffer).flip();
    }

    @Override
    public final void i() {
        m();
    }

    @Override
    public final void j() {
        m();
    }

    @Override
    public final void k() {
        m();
    }

    public final void m() {
        if (isActive()) {
            int i = this.b.a;
        }
    }

    @Override
    public final j30 h(j30 j30Var) {
        return j30Var;
    }
}
