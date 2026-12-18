package defpackage;

import android.os.Handler;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class sk1 extends yg0 {
    public final byte i;
    public final Object j;

    public sk1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override
    public final c40 a(c40 c40Var) {
        switch (this.i) {
            case 0:
                boolean a = aee.a(c40Var);
                int i = c40Var.b;
                if (a) {
                    tk1 tk1Var = (tk1) ((SparseArray) this.j).get(i);
                    if (tk1Var != null) {
                        if (tk1Var.e) {
                            return c40.e;
                        }
                        return new c40(c40Var.a, tk1Var.b, c40Var.c);
                    }
                    throw new f40(nk4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), c40Var);
                }
                throw new f40(c40Var);
            default:
                return c40Var;
        }
    }

    @Override
    public final void b() {
        switch (this.i) {
            case 1:
                m();
                return;
            default:
                return;
        }
    }

    @Override
    public final void f(ByteBuffer byteBuffer) {
        float f;
        float f2;
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                tk1 tk1Var = (tk1) ((SparseArray) obj).get(this.b.b);
                tk1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                aee.c(byteBuffer, this.b, l, this.c, tk1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    h2a h2aVar = (h2a) obj;
                    String str = ovc.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    float[] fArr = (float[]) h2aVar.d;
                    ww4 ww4Var = (ww4) h2aVar.c;
                    ByteBuffer byteBuffer2 = (ByteBuffer) h2aVar.e;
                    b0d b0dVar = (b0d) h2aVar.f;
                    vzc vzcVar = b0dVar.O;
                    Handler handler = b0dVar.f0;
                    if (vzcVar != null) {
                        if (order != g40.a && b0dVar.M) {
                            if (vzcVar.f()) {
                                int limit = order.limit();
                                int i = 0;
                                if (limit > 8192) {
                                    handler.removeCallbacksAndMessages(null);
                                    b0dVar.O.B(false, null);
                                } else {
                                    byteBuffer2.put(order);
                                    int i2 = h2aVar.a + limit;
                                    h2aVar.a = i2;
                                    if (i2 >= 1024) {
                                        byteBuffer2.position(0);
                                        for (int i3 = 0; i3 < 1024; i3++) {
                                            fArr[i3] = byteBuffer2.getShort() / 32768.0f;
                                        }
                                        byteBuffer2.rewind();
                                        h2aVar.a = 0;
                                        float f3 = 0.0f;
                                        if (fArr.length != 1024) {
                                            f = 0.0f;
                                            f2 = 1.0f;
                                        } else {
                                            for (int i4 = 0; i4 < 1024; i4++) {
                                                ww4Var.a[i4] = fArr[ww4Var.f[i4]];
                                                ww4Var.b[i4] = 0.0f;
                                            }
                                            int i5 = 1;
                                            while (i5 < ww4Var.a.length) {
                                                float f4 = ww4Var.h[i5];
                                                float f5 = ww4Var.g[i5];
                                                float f6 = f3;
                                                int i6 = i;
                                                float f7 = 1.0f;
                                                while (i6 < i5) {
                                                    float f8 = f3;
                                                    int i7 = i6;
                                                    while (true) {
                                                        float[] fArr2 = ww4Var.a;
                                                        if (i7 < fArr2.length) {
                                                            int i8 = i7 + i5;
                                                            float f9 = fArr2[i8];
                                                            float[] fArr3 = ww4Var.b;
                                                            float f10 = fArr3[i8];
                                                            float f11 = (f7 * f9) - (f6 * f10);
                                                            float f12 = (f9 * f6) + (f10 * f7);
                                                            fArr2[i8] = fArr2[i7] - f11;
                                                            fArr3[i8] = fArr3[i7] - f12;
                                                            fArr2[i7] = fArr2[i7] + f11;
                                                            fArr3[i7] = fArr3[i7] + f12;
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
                                                float[] fArr4 = ww4Var.c;
                                                if (i9 < fArr4.length) {
                                                    float f13 = ww4Var.a[i9];
                                                    float f14 = ww4Var.b[i9];
                                                    fArr4[i9] = (float) Math.sqrt((f14 * f14) + (f13 * f13));
                                                    i9++;
                                                } else if (ww4Var.e == 1) {
                                                    int length = fArr4.length / ww4Var.d.length;
                                                    for (int i10 = 0; i10 < ww4Var.d.length; i10++) {
                                                        float f15 = f;
                                                        int i11 = 0;
                                                        while (i11 < length) {
                                                            int i12 = (i10 * length) + i11;
                                                            float[] fArr5 = ww4Var.c;
                                                            if (i12 < fArr5.length) {
                                                                f15 += fArr5[i12];
                                                                i11++;
                                                            }
                                                        }
                                                        ww4Var.d[i10] = f15 / (i11 + 1);
                                                    }
                                                }
                                            }
                                        }
                                        float f16 = f;
                                        for (int i13 = 0; i13 < 1024; i13++) {
                                            float f17 = ww4Var.a[i13];
                                            float f18 = ww4Var.b[i13];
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
                                                float f19 = ww4Var.a[i15];
                                                float f20 = ww4Var.b[i15];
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
                                        if (System.currentTimeMillis() - h2aVar.b >= 64) {
                                            h2aVar.b = System.currentTimeMillis();
                                            handler.postDelayed(new gyc(h2aVar, fArr6, (byte) 3), 130L);
                                        }
                                    }
                                }
                            }
                        } else {
                            handler.postDelayed(new noc(h2aVar, (byte) 17), 80L);
                        }
                    }
                    l(remaining2).put(byteBuffer).flip();
                    return;
                }
                return;
        }
    }

    @Override
    public final void j() {
        switch (this.i) {
            case 1:
                m();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k() {
        switch (this.i) {
            case 1:
                m();
                return;
            default:
                return;
        }
    }

    public final void m() {
        if (isActive()) {
            int i = this.b.a;
        }
    }

    public sk1(h2a h2aVar) {
        this.i = (byte) 1;
        this.j = h2aVar;
    }
}
