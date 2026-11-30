package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class eb1 extends Drawable {
    public static final cb1 H = new cb1((byte) 0);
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
    public final db1 q;
    public final db1 r;
    public float s;
    public long t;
    public boolean u;
    public float v;
    public float w;
    public float x;
    public final float a = gl.M(18.0f);
    public final float b = gl.M(22.0f);
    public final float c = 2.4f;
    public final float d = gl.M(12.0f);
    public final float e = gl.M(1.5f);
    public final float f = 3600.0f;
    public final float g = 0.25f;
    private final Path y = new Path();
    public final float[] z = new float[4];
    public int A = -1;
    public float E = 1.0f;
    public final fv0 F = new fv0(this, (byte) 17);
    public int G = 255;

    public eb1() {
        db1 db1Var = new db1();
        this.q = db1Var;
        db1Var.a = 1.0f;
        db1Var.b = 0.0f;
        db1Var.c = gl.M(0.5f);
        db1Var.d = gl.M(8.5f);
        db1Var.e = 1.0f;
        db1Var.f = 1.0f;
        db1Var.g = (short) 61;
        db1 db1Var2 = new db1();
        this.r = db1Var2;
        db1Var2.a = 0.82f;
        db1Var2.b = 0.6f;
        db1Var2.c = gl.M(0.0f);
        db1Var2.d = gl.M(4.25f);
        db1Var2.e = 0.55f;
        db1Var2.f = 0.55f;
        db1Var2.g = (short) 128;
        g(0, false);
    }

    public static int e(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return pqb.w0(null, pqb.Sh, false);
                }
                return en2.f(0.5f, en2.f(0.5f, pqb.w0(null, pqb.Zh, false), pqb.w0(null, pqb.ai, false)), pqb.w0(null, pqb.bi, false));
            }
            return en2.f(0.5f, pqb.w0(null, pqb.Qh, false), pqb.w0(null, pqb.Rh, false));
        }
        return en2.f(0.5f, pqb.w0(null, pqb.Oh, false), pqb.w0(null, pqb.Ph, false));
    }

    public final void a(int i) {
        this.B = i;
        db1 db1Var = this.q;
        db1Var.h = i;
        db1 db1Var2 = this.r;
        db1Var2.h = i;
        db1Var.a();
        db1Var2.a();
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

    public final void c(Canvas canvas, db1 db1Var, float f, float f2, float f3) {
        int i;
        int i2;
        char c;
        int i3;
        int i4 = db1Var.x;
        if (i4 == 0) {
            return;
        }
        float f4 = db1Var.c;
        float f5 = this.v;
        float f6 = ((db1Var.d - f4) * f5) + f4;
        float f7 = 1.0f;
        float f8 = 0.0f;
        float z = mqb.z(f5, 1.0f, 0.0f, this.d * db1Var.e);
        float[] fArr = db1Var.u;
        float[] fArr2 = db1Var.v;
        float[] fArr3 = db1Var.w;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            float interpolation = H.getInterpolation(db1Var.o[i6]);
            float f9 = 1.0f - interpolation;
            fArr[i6] = (db1Var.l[i6] * interpolation) + (db1Var.k[i6] * f9);
            fArr3[i6] = (db1Var.n[i6] * interpolation) + (db1Var.m[i6] * f9);
        }
        float f10 = this.g;
        char c2 = 2;
        if (f10 > 0.0f) {
            int i7 = 0;
            while (i7 < 2) {
                int i8 = 0;
                while (i8 < i4) {
                    int i9 = i8 == 0 ? i4 - 1 : i8 - 1;
                    float f11 = f7;
                    int i10 = i8 + 1;
                    if (i10 == i4) {
                        i3 = 0;
                    } else {
                        i3 = i10;
                    }
                    float f12 = f8;
                    float f13 = fArr[i8];
                    fArr2[i8] = me4.A((fArr[i9] + fArr[i3]) * 0.5f, f13, f10, f13);
                    i8 = i10;
                    f7 = f11;
                    f8 = f12;
                }
                float f14 = f7;
                i7++;
                float[] fArr4 = fArr2;
                fArr2 = fArr;
                fArr = fArr4;
                f7 = f14;
            }
        }
        float f15 = f7;
        float f16 = f8;
        int i11 = 0;
        while (i11 < i4) {
            float f17 = (i11 / i4) + fArr3[i11];
            float floor = (f17 - ((float) Math.floor(f17))) * this.p;
            float f18 = this.m;
            int i12 = (floor > f18 ? 1 : (floor == f18 ? 0 : -1));
            float[] fArr5 = this.z;
            if (i12 < 0) {
                fArr5[i5] = (-this.k) + floor;
                fArr5[1] = -this.i;
                fArr5[c2] = f15;
                fArr5[3] = f16;
                i2 = i5;
                c = c2;
            } else {
                float f19 = floor - f18;
                float f20 = this.o;
                int i13 = (f19 > f20 ? 1 : (f19 == f20 ? 0 : -1));
                i2 = i5;
                float f21 = this.c;
                if (i13 < 0) {
                    c = c2;
                    b(this.k, -this.l, (f19 / (f21 * this.j)) - 1.5707964f, fArr5);
                } else {
                    c = c2;
                    float f22 = f19 - f20;
                    float f23 = this.n;
                    if (f22 < f23) {
                        fArr5[i2] = this.h;
                        fArr5[1] = (-this.l) + f22;
                        fArr5[c] = f16;
                        fArr5[3] = f15;
                    } else {
                        float f24 = f22 - f23;
                        if (f24 < f20) {
                            b(this.k, this.l, f24 / (f21 * this.j), fArr5);
                        } else {
                            float f25 = f24 - f20;
                            if (f25 < f18) {
                                fArr5[i2] = this.k - f25;
                                fArr5[1] = this.i;
                                fArr5[c] = -1.0f;
                                fArr5[3] = f16;
                            } else {
                                float f26 = f25 - f18;
                                if (f26 < f20) {
                                    b(-this.k, this.l, (f26 / (f21 * this.j)) + 1.5707964f, fArr5);
                                } else {
                                    float f27 = f26 - f20;
                                    if (f27 < f23) {
                                        fArr5[i2] = -this.h;
                                        fArr5[1] = this.l - f27;
                                        fArr5[c] = f16;
                                        fArr5[3] = -1.0f;
                                    } else {
                                        b(-this.k, -this.l, ((f27 - f23) / (f21 * this.j)) + 3.1415927f, fArr5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f28 = fArr5[3];
            float f29 = (fArr[i11] * z) + f6 + f3;
            db1Var.q[i11] = (f28 * f29) + f + fArr5[i2];
            db1Var.r[i11] = ((-fArr5[c]) * f29) + f2 + fArr5[1];
            db1Var.s[i11] = fArr5[c];
            db1Var.t[i11] = fArr5[3];
            i11++;
            c2 = c;
            i5 = i2;
        }
        int i14 = i5;
        this.y.rewind();
        this.y.moveTo(db1Var.q[i14], db1Var.r[i14]);
        int i15 = i14;
        while (i15 < i4) {
            int i16 = i15 + 1;
            if (i16 < i4) {
                i = i16;
            } else {
                i = i14;
            }
            float[] fArr6 = db1Var.q;
            float f30 = fArr6[i] - fArr6[i15];
            float[] fArr7 = db1Var.r;
            float f31 = fArr7[i] - fArr7[i15];
            float sqrt = ((float) Math.sqrt((f31 * f31) + (f30 * f30))) / 3.0f;
            Path path = this.y;
            float[] fArr8 = db1Var.q;
            float f32 = fArr8[i15];
            float[] fArr9 = db1Var.s;
            float f33 = (fArr9[i15] * sqrt) + f32;
            float[] fArr10 = db1Var.r;
            float f34 = fArr10[i15];
            float[] fArr11 = db1Var.t;
            float f35 = (fArr11[i15] * sqrt) + f34;
            float f36 = fArr8[i];
            float f37 = f36 - (fArr9[i] * sqrt);
            float f38 = fArr10[i];
            path.cubicTo(f33, f35, f37, f38 - (fArr11[i] * sqrt), f36, f38);
            i15 = i16;
        }
        this.y.close();
        canvas.drawPath(this.y, db1Var.i);
    }

    public final float d() {
        db1 db1Var = this.q;
        float f = db1Var.d;
        float f2 = db1Var.f;
        float f3 = this.e;
        float f4 = (f2 * f3) + f;
        float f5 = db1Var.e;
        float f6 = this.d;
        float f7 = (f5 * f6) + f4;
        db1 db1Var2 = this.r;
        float f8 = db1Var2.d;
        return Math.max(f7, (f6 * db1Var2.e) + (f3 * db1Var2.f) + f8);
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
            boolean e = l96.e(512);
            db1 db1Var = this.r;
            db1 db1Var2 = this.q;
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
                this.s = b00.B((float) min, this.f, 6.2831855f, this.s);
                db1Var2.d(f);
                db1Var.d(this.v);
            }
            float f5 = this.E;
            if (f5 < 1.0f && min > 0) {
                float f6 = (((float) min) / 250.0f) + f5;
                this.E = f6;
                if (f6 > 1.0f) {
                    this.E = 1.0f;
                    f6 = 1.0f;
                }
                a(en2.f(f6, this.C, this.D));
            }
            float exactCenterX = bounds.exactCenterX();
            float exactCenterY = bounds.exactCenterY();
            float f7 = 1.0f - (this.v * 0.7f);
            float f8 = db1Var2.f;
            float f9 = this.e;
            float z = mqb.z((float) Math.sin(this.s), 0.5f, 0.5f, f8 * f9 * f7);
            float z2 = mqb.z((float) Math.sin(this.s + db1Var.b), 0.5f, 0.5f, f9 * db1Var.f * f7);
            c(canvas, this.q, exactCenterX, exactCenterY, z);
            c(canvas, this.r, exactCenterX, exactCenterY, z2);
            if (this.E < 1.0f) {
                invalidateSelf();
            }
        }
    }

    public final void f(float f) {
        float f2;
        this.w = f;
        if (!l96.e(512)) {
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
        if (z && this.B != 0 && l96.e(512)) {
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
        dd2 dd2Var = sharedInstance.groupCall;
        if (dd2Var != null) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dd2Var.d.f(sharedInstance.getSelfId());
            if ((groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !fd2.w(14, sharedInstance.getChat())) || sharedInstance.groupCall.b.rtmp_stream) {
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
            float d = d() + gl.M(1.0f);
            float min = (Math.min(bounds.width(), bounds.height()) / 2.0f) - gl.M(2.0f);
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
                db1 db1Var = this.q;
                if (max != db1Var.x) {
                    db1Var.c(max);
                    this.r.c(max);
                }
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        if (this.G != i) {
            this.G = i;
            db1 db1Var = this.q;
            db1Var.y = i;
            db1Var.a();
            db1 db1Var2 = this.r;
            db1Var2.y = i;
            db1Var2.a();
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
