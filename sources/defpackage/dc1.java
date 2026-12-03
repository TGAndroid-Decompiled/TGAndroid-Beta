package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class dc1 extends Drawable {
    public static final bc1 H = new bc1((byte) 0);
    public int B;
    public int C;
    public int D;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public final cc1 q;
    public final cc1 r;
    public float s;
    public long t;
    public boolean u;
    public float v;
    public float w;
    public float x;
    public final float a = pl.M(18.0f);
    public final float b = pl.M(22.0f);
    public final float c = 2.4f;
    public final float d = pl.M(12.0f);
    public final float e = pl.M(1.5f);
    public final float f = 3600.0f;
    public final float g = 0.25f;
    private final Path y = new Path();
    public final float[] z = new float[4];
    public int A = -1;
    public float E = 1.0f;
    public final ts0 F = new ts0(this, (byte) 19);
    public int G = 255;

    public dc1() {
        cc1 cc1Var = new cc1();
        this.q = cc1Var;
        cc1Var.a = 1.0f;
        cc1Var.b = 0.0f;
        cc1Var.c = pl.M(0.5f);
        cc1Var.d = pl.M(8.5f);
        cc1Var.e = 1.0f;
        cc1Var.f = 1.0f;
        cc1Var.g = (short) 61;
        cc1 cc1Var2 = new cc1();
        this.r = cc1Var2;
        cc1Var2.a = 0.82f;
        cc1Var2.b = 0.6f;
        cc1Var2.c = pl.M(0.0f);
        cc1Var2.d = pl.M(4.25f);
        cc1Var2.e = 0.55f;
        cc1Var2.f = 0.55f;
        cc1Var2.g = (short) 128;
        g(0, false);
    }

    public static int e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return wtb.w0(null, wtb.Sh, false);
                }
                return mo2.f(0.5f, mo2.f(0.5f, wtb.w0(null, wtb.Zh, false), wtb.w0(null, wtb.ai, false)), wtb.w0(null, wtb.bi, false));
            }
            return mo2.f(0.5f, wtb.w0(null, wtb.Qh, false), wtb.w0(null, wtb.Rh, false));
        }
        return mo2.f(0.5f, wtb.w0(null, wtb.Oh, false), wtb.w0(null, wtb.Ph, false));
    }

    public final void a(int i) {
        this.B = i;
        cc1 cc1Var = this.q;
        cc1Var.h = i;
        cc1 cc1Var2 = this.r;
        cc1Var2.h = i;
        cc1Var.a();
        cc1Var2.a();
    }

    public final void b(float f, float f2, float f3, float[] fArr) {
        double d = f3;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f4 = this.j;
        fArr[0] = (f4 * cos) + f;
        fArr[1] = (f4 * sin) + f2;
        fArr[2] = -sin;
        fArr[3] = cos;
    }

    public final void c(Canvas canvas, cc1 cc1Var, float f, float f2, float f3) {
        int i;
        int i2;
        char c;
        int i3;
        int i4 = cc1Var.x;
        if (i4 == 0) {
            return;
        }
        float f4 = cc1Var.c;
        float f5 = this.v;
        float f6 = ((cc1Var.d - f4) * f5) + f4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        float f9 = zzb.f(f5, 1.0f, 0.0f, this.d * cc1Var.e);
        float[] fArr = cc1Var.u;
        float[] fArr2 = cc1Var.v;
        float[] fArr3 = cc1Var.w;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            float interpolation = H.getInterpolation(cc1Var.o[i6]);
            float f10 = 1.0f - interpolation;
            fArr[i6] = (cc1Var.l[i6] * interpolation) + (cc1Var.k[i6] * f10);
            fArr3[i6] = (cc1Var.n[i6] * interpolation) + (cc1Var.m[i6] * f10);
        }
        float f11 = this.g;
        char c2 = 2;
        if (f11 > 0.0f) {
            int i7 = 0;
            while (i7 < 2) {
                int i8 = 0;
                while (i8 < i4) {
                    int i9 = i8 == 0 ? i4 - 1 : i8 - 1;
                    float f12 = f7;
                    int i10 = i8 + 1;
                    if (i10 == i4) {
                        i3 = 0;
                    } else {
                        i3 = i10;
                    }
                    float f13 = f8;
                    float f14 = fArr[i8];
                    fArr2[i8] = en4.z((fArr[i9] + fArr[i3]) * 0.5f, f14, f11, f14);
                    i8 = i10;
                    f7 = f12;
                    f8 = f13;
                }
                float f15 = f7;
                i7++;
                float[] fArr4 = fArr2;
                fArr2 = fArr;
                fArr = fArr4;
                f7 = f15;
            }
        }
        float f16 = f7;
        float f17 = f8;
        int i11 = 0;
        while (i11 < i4) {
            float f18 = (i11 / i4) + fArr3[i11];
            float floor = (f18 - ((float) Math.floor(f18))) * this.p;
            float f19 = this.m;
            int i12 = (floor > f19 ? 1 : (floor == f19 ? 0 : -1));
            float[] fArr5 = this.z;
            if (i12 < 0) {
                fArr5[i5] = (-this.k) + floor;
                fArr5[1] = -this.i;
                fArr5[c2] = f16;
                fArr5[3] = f17;
                i2 = i5;
                c = c2;
            } else {
                float f20 = floor - f19;
                float f21 = this.o;
                int i13 = (f20 > f21 ? 1 : (f20 == f21 ? 0 : -1));
                i2 = i5;
                float f22 = this.c;
                if (i13 < 0) {
                    c = c2;
                    b(this.k, -this.l, (f20 / (f22 * this.j)) - 1.5707964f, fArr5);
                } else {
                    c = c2;
                    float f23 = f20 - f21;
                    float f24 = this.n;
                    if (f23 < f24) {
                        fArr5[i2] = this.h;
                        fArr5[1] = (-this.l) + f23;
                        fArr5[c] = f17;
                        fArr5[3] = f16;
                    } else {
                        float f25 = f23 - f24;
                        if (f25 < f21) {
                            b(this.k, this.l, f25 / (f22 * this.j), fArr5);
                        } else {
                            float f26 = f25 - f21;
                            if (f26 < f19) {
                                fArr5[i2] = this.k - f26;
                                fArr5[1] = this.i;
                                fArr5[c] = -1.0f;
                                fArr5[3] = f17;
                            } else {
                                float f27 = f26 - f19;
                                if (f27 < f21) {
                                    b(-this.k, this.l, (f27 / (f22 * this.j)) + 1.5707964f, fArr5);
                                } else {
                                    float f28 = f27 - f21;
                                    if (f28 < f24) {
                                        fArr5[i2] = -this.h;
                                        fArr5[1] = this.l - f28;
                                        fArr5[c] = f17;
                                        fArr5[3] = -1.0f;
                                    } else {
                                        b(-this.k, -this.l, ((f28 - f24) / (f22 * this.j)) + 3.1415927f, fArr5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f29 = fArr5[3];
            float f30 = (fArr[i11] * f9) + f6 + f3;
            cc1Var.q[i11] = (f29 * f30) + f + fArr5[i2];
            cc1Var.r[i11] = ((-fArr5[c]) * f30) + f2 + fArr5[1];
            cc1Var.s[i11] = fArr5[c];
            cc1Var.t[i11] = fArr5[3];
            i11++;
            c2 = c;
            i5 = i2;
        }
        int i14 = i5;
        this.y.rewind();
        this.y.moveTo(cc1Var.q[i14], cc1Var.r[i14]);
        int i15 = i14;
        while (i15 < i4) {
            int i16 = i15 + 1;
            if (i16 < i4) {
                i = i16;
            } else {
                i = i14;
            }
            float[] fArr6 = cc1Var.q;
            float f31 = fArr6[i] - fArr6[i15];
            float[] fArr7 = cc1Var.r;
            float f32 = fArr7[i] - fArr7[i15];
            float sqrt = ((float) Math.sqrt((f32 * f32) + (f31 * f31))) / 3.0f;
            Path path = this.y;
            float[] fArr8 = cc1Var.q;
            float f33 = fArr8[i15];
            float[] fArr9 = cc1Var.s;
            float f34 = (fArr9[i15] * sqrt) + f33;
            float[] fArr10 = cc1Var.r;
            float f35 = fArr10[i15];
            float[] fArr11 = cc1Var.t;
            float f36 = (fArr11[i15] * sqrt) + f35;
            float f37 = fArr8[i];
            float f38 = f37 - (fArr9[i] * sqrt);
            float f39 = fArr10[i];
            path.cubicTo(f34, f36, f38, f39 - (fArr11[i] * sqrt), f37, f39);
            i15 = i16;
        }
        this.y.close();
        canvas.drawPath(this.y, cc1Var.i);
    }

    public final float d() {
        cc1 cc1Var = this.q;
        float f = cc1Var.d;
        float f2 = cc1Var.f;
        float f3 = this.e;
        float f4 = (f2 * f3) + f;
        float f5 = cc1Var.e;
        float f6 = this.d;
        float f7 = (f5 * f6) + f4;
        cc1 cc1Var2 = this.r;
        float f8 = cc1Var2.d;
        return Math.max(f7, (f6 * cc1Var2.e) + (f3 * cc1Var2.f) + f8);
    }

    @Override
    public final void draw(Canvas canvas) {
        long min;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && this.h >= 1.0f) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!this.u && this.E >= 1.0f) {
                min = 0;
            } else {
                min = Math.min(40L, Math.max(0L, elapsedRealtime - this.t));
            }
            this.t = elapsedRealtime;
            boolean e = hc6.e(512);
            cc1 cc1Var = this.r;
            cc1 cc1Var2 = this.q;
            if (e && min > 0) {
                float f = this.w;
                float f2 = this.v;
                if (f != f2) {
                    float f3 = this.x;
                    float f4 = (((float) min) * f3) + f2;
                    this.v = f4;
                    if (f3 > 0.0f) {
                        if (f4 > f) {
                            this.v = f;
                        }
                        f = f4;
                    } else {
                        if (f4 < f) {
                            this.v = f;
                        }
                        f = f4;
                    }
                } else {
                    f = f2;
                }
                this.s = a10.B((float) min, this.f, 6.2831855f, this.s);
                cc1Var2.d(f);
                cc1Var.d(this.v);
            }
            float f5 = this.E;
            if (f5 < 1.0f && min > 0) {
                float f6 = (((float) min) / 250.0f) + f5;
                this.E = f6;
                if (f6 > 1.0f) {
                    this.E = 1.0f;
                    f6 = 1.0f;
                }
                a(mo2.f(f6, this.C, this.D));
            }
            float exactCenterX = bounds.exactCenterX();
            float exactCenterY = bounds.exactCenterY();
            float f7 = 1.0f - (this.v * 0.7f);
            float f8 = cc1Var2.f;
            float f9 = this.e;
            float f10 = zzb.f((float) Math.sin(this.s), 0.5f, 0.5f, f8 * f9 * f7);
            float f11 = zzb.f((float) Math.sin(this.s + cc1Var.b), 0.5f, 0.5f, f9 * cc1Var.f * f7);
            c(canvas, this.q, exactCenterX, exactCenterY, f10);
            c(canvas, this.r, exactCenterX, exactCenterY, f11);
            if (this.E < 1.0f) {
                invalidateSelf();
            }
        }
    }

    public final void f(float f) {
        float f2;
        this.w = f;
        if (!hc6.e(512)) {
            return;
        }
        float f3 = this.w - this.v;
        if (f3 > 0.0f) {
            f2 = 400.0f;
        } else {
            f2 = 500.0f;
        }
        this.x = f3 / ((f2 * 0.55f) + 100.0f);
    }

    public final void g(int i, boolean z) {
        if (i == this.A && this.E >= 1.0f) {
            return;
        }
        this.A = i;
        int e = e(i);
        if (z && this.B != 0 && hc6.e(512)) {
            this.C = this.B;
            this.D = e;
            this.E = 0.0f;
        } else {
            this.E = 1.0f;
            a(e);
        }
        invalidateSelf();
    }

    @Override
    public final int getAlpha() {
        return this.G;
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    public final void h(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        int callState = sharedInstance.getCallState();
        if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
            g(2, z);
            return;
        }
        me2 me2Var = sharedInstance.groupCall;
        if (me2Var != null) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(sharedInstance.getSelfId());
            if ((groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !oe2.w(14, sharedInstance.getChat())) || sharedInstance.groupCall.b.rtmp_stream) {
                sharedInstance.setMicMute(true, false, false);
                g(3, z);
                return;
            }
            g(sharedInstance.isMicMute() ? 1 : 0, z);
            return;
        }
        g(sharedInstance.isMicMute() ? 1 : 0, z);
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float d = d() + pl.M(1.0f);
            float min = (Math.min(bounds.width(), bounds.height()) / 2.0f) - pl.M(2.0f);
            if (d > min) {
                d = Math.max(0.0f, min);
            }
            this.h = (bounds.width() / 2.0f) - d;
            float height = (bounds.height() / 2.0f) - d;
            this.i = height;
            float f = this.h;
            if (f >= 1.0f && height >= 1.0f) {
                float min2 = Math.min(this.a, Math.min(f, height));
                this.j = min2;
                float f2 = this.h - min2;
                this.k = f2;
                float f3 = this.i - min2;
                this.l = f3;
                float f4 = f2 * 2.0f;
                this.m = f4;
                float f5 = f3 * 2.0f;
                this.n = f5;
                float f6 = this.c * 1.5707964f * min2;
                this.o = f6;
                float f7 = (f5 * 2.0f) + (f4 * 2.0f);
                this.p = (f6 * 4.0f) + f7;
                int max = Math.max(12, Math.min(80, Math.round(((min2 * 6.2831855f) + f7) / this.b)));
                cc1 cc1Var = this.q;
                if (max != cc1Var.x) {
                    cc1Var.c(max);
                    this.r.c(max);
                }
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        if (this.G != i) {
            this.G = i;
            cc1 cc1Var = this.q;
            cc1Var.y = i;
            cc1Var.a();
            cc1 cc1Var2 = this.r;
            cc1Var2.y = i;
            cc1Var2.a();
            invalidateSelf();
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q.i.setColorFilter(colorFilter);
        this.r.i.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
