package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class ame {
    public static Paint Q;
    public static Paint R;
    public static int S;
    public static float[] T;
    private static Path U;
    public int A;
    public final go D;
    public float E;
    public ArrayList F;
    public CharSequence G;
    public long H;
    public StaticLayout[] K;
    public TextPaint L;
    public int N;
    public long O;
    public float a;
    public int h;
    public int i;
    public qs8 j;
    public int k;
    public int l;
    public int m;
    public int n;
    public float p;
    public boolean q;
    public float s;
    public float t;
    public long u;
    public final View v;
    public float y;
    public int z;
    public int b = 0;
    public float c = 0.0f;
    public int d = 0;
    public int e = 0;
    public boolean f = false;
    public boolean g = false;
    public final RectF o = new RectF();
    public float r = 1.0f;
    public final int w = an.M(4.0f);
    public final int x = an.M(2.0f);
    public int B = 0;
    public float C = 1.0f;
    public float I = 0.0f;
    public int J = -1;
    public float M = 1.0f;
    public float P = -1.0f;

    public ame(View view) {
        if (Q == null) {
            Q = new Paint(1);
            Paint paint = new Paint(1);
            R = paint;
            paint.setStyle(Paint.Style.STROKE);
            R.setColor(-16777216);
            R.setStrokeWidth(1.0f);
        }
        this.v = view;
        S = an.M(24.0f);
        this.t = an.M(6.0f);
        this.D = new go(0.0f, view, 0L, 300L, d93.h);
    }

    public static void g(float f, int i) {
        if (f < 1.0f) {
            i = gr2.p(i, (int) (Color.alpha(i) * f));
        }
        Q.setColor(i);
    }

    public final void a(Canvas canvas, View view) {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        int i2;
        float f5;
        float f6;
        int i3;
        float f7;
        float f8;
        float f9;
        char c;
        int i4;
        float f10;
        int i5;
        int i6;
        int i7;
        int i8;
        float V1 = an.V1(S / 2.0f, 0.0f, this.y) + this.z;
        RectF rectF = this.o;
        rectF.left = V1;
        int i9 = this.i;
        int i10 = this.w;
        rectF.top = an.V1((i9 - i10) / 2.0f, (i9 - an.M(3.0f)) - this.x, this.y);
        int i11 = this.i;
        rectF.bottom = an.V1((i11 + i10) / 2.0f, i11 - an.M(3.0f), this.y);
        float f11 = this.b;
        float min = Math.min(this.c, f11);
        this.c = min;
        float V12 = an.V1(min, f11, 0.5f);
        this.c = V12;
        int i12 = (Math.abs(f11 - V12) > 0.005f ? 1 : (Math.abs(f11 - V12) == 0.005f ? 0 : -1));
        View view2 = this.v;
        if (i12 > 0) {
            view2.invalidate();
        }
        float f12 = this.c;
        float f13 = this.C;
        if (f13 != 1.0f) {
            float f14 = f13 + 0.07272727f;
            this.C = f14;
            if (f14 >= 1.0f) {
                this.C = 1.0f;
            } else {
                view.invalidate();
                float interpolation = d93.f.getInterpolation(this.C);
                f12 = (f12 * interpolation) + ((1.0f - interpolation) * this.B);
            }
        }
        float f15 = this.D.f(false, 0.0f);
        if (this.f) {
            f15 = 0.0f;
        }
        rectF.right = an.V1(this.h - (S / 2.0f), view2.getWidth() - (this.z * 2.0f), this.y) + this.z;
        g(1.0f - this.y, this.k);
        b(canvas, rectF, Q);
        float f16 = this.r;
        if (f16 != 1.0f) {
            float f17 = f16 + 0.16f;
            this.r = f17;
            if (f17 > 1.0f) {
                this.r = 1.0f;
            } else {
                view2.invalidate();
            }
        }
        boolean z = this.q;
        float f18 = this.p;
        if (z) {
            if (f18 > 0.0f) {
                f = 2.0f;
                rectF.right = an.V1((f18 * (this.h - i8)) + (S / 2.0f), view2.getWidth() - (this.z * 2.0f), this.y) + this.z;
                g((1.0f - this.r) * (1.0f - this.y), this.l);
                b(canvas, rectF, Q);
            } else {
                f = 2.0f;
            }
            float f19 = this.s;
            if (f19 > 0.0f) {
                rectF.right = an.V1((f19 * (this.h - i7)) + (S / f), view2.getWidth() - (this.z * f), this.y) + this.z;
                g(1.0f - this.y, this.l);
                b(canvas, rectF, Q);
            }
        } else {
            f = 2.0f;
            float f20 = this.r;
            float f21 = (this.s * f20) + ((1.0f - f20) * f18);
            if (f21 > 0.0f) {
                rectF.right = an.V1((f21 * (this.h - i)) + (S / 2.0f), view2.getWidth() - (this.z * 2.0f), this.y) + this.z;
                g(1.0f - this.y, this.l);
                b(canvas, rectF, Q);
            }
        }
        if (this.f) {
            f2 = 8.0f;
        } else {
            f2 = 6.0f;
        }
        float M = an.M(f2);
        if (this.t != M) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            f3 = 3.0f;
            f4 = f15;
            long j = elapsedRealtime - this.u;
            this.u = elapsedRealtime;
            if (j > 18) {
                j = 16;
            }
            float f22 = this.t;
            i2 = 0;
            if (f22 < M) {
                float B = w50.B((float) j, 60.0f, an.M(1.0f), f22);
                this.t = B;
                if (B > M) {
                    this.t = M;
                }
            } else {
                float x = ayb.x((float) j, 60.0f, an.M(1.0f), f22);
                this.t = x;
                if (x < M) {
                    this.t = M;
                }
            }
            view2.invalidate();
        } else {
            f3 = 3.0f;
            f4 = f15;
            i2 = 0;
        }
        float V13 = an.V1(this.t, 0.0f, this.y);
        if (f4 > 0.0f) {
            float f23 = rectF.left;
            f5 = 0.2f;
            f6 = 8.0f;
            float V14 = an.V1((S / f) + (this.h - i5), view2.getWidth() - (this.z * f), this.y) + this.z;
            rectF.right = V14;
            rectF.left = an.V1(f23, V14, 1.0f - f4);
            if (this.y > 0.0f && rectF.width() > 0.0f) {
                R.setAlpha((int) (this.y * 255.0f * 0.2f));
                b(canvas, rectF, R);
            }
            g(1.0f, gr2.f(this.y, this.n, this.A));
            b(canvas, rectF, Q);
            rectF.left = f23;
            int i13 = this.m;
            if (c() == 0.0f) {
                i6 = i2;
            } else {
                i6 = this.A;
            }
            g(1.0f - this.y, gr2.f(this.y, i13, i6));
            canvas.drawCircle(an.V1((S / f) + this.E, (this.E / (this.h - S)) * (view2.getWidth() - (this.z * f)), this.y) + this.z, rectF.centerY(), V13 * f4, Q);
        } else {
            f5 = 0.2f;
            f6 = 8.0f;
        }
        float f24 = this.z;
        float f25 = S / f;
        if (this.f) {
            f12 = this.d;
        }
        rectF.right = an.V1(f25 + f12, c() * (view2.getWidth() - (this.z * f)), this.y) + f24;
        if (this.y > 0.0f && rectF.width() > 0.0f) {
            R.setAlpha((int) (this.y * 255.0f * f5));
            b(canvas, rectF, R);
        }
        g(1.0f, gr2.f(this.y, this.n, this.A));
        b(canvas, rectF, Q);
        int i14 = this.m;
        if (c() == 0.0f) {
            i3 = i2;
        } else {
            i3 = this.A;
        }
        g(1.0f - this.y, gr2.f(this.y, i14, i3));
        canvas.drawCircle(rectF.right, rectF.centerY(), (1.0f - f4) * V13, Q);
        ArrayList arrayList = this.F;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (!this.f && !this.g) {
                f7 = this.c;
            } else {
                f7 = this.d;
            }
            float f26 = f7 / (this.h - S);
            int size = this.F.size() - 1;
            while (true) {
                if (size >= 0) {
                    if (((Float) ((Pair) this.F.get(size)).first).floatValue() - 0.001f <= f26) {
                        break;
                    }
                    size--;
                } else {
                    size = -1;
                    break;
                }
            }
            if (this.K == null) {
                this.K = new StaticLayout[2];
            }
            float V15 = an.V1(S / f, 0.0f, this.y) + this.z;
            float V16 = an.V1(this.h - (S / f), view2.getWidth() - (this.z * f), this.y) + this.z;
            float f27 = (this.h - (S / f)) + this.z;
            float abs = Math.abs(V15 - f27) - an.M(16.0f);
            float f28 = this.P;
            if (f28 > 0.0f && Math.abs(f28 - abs) > 0.01f) {
                StaticLayout[] staticLayoutArr = this.K;
                StaticLayout staticLayout = staticLayoutArr[i2];
                if (staticLayout != null) {
                    f9 = f3;
                    CharSequence text = staticLayout.getText();
                    f8 = 255.0f;
                    staticLayoutArr[i2] = d((int) abs, text);
                } else {
                    f8 = 255.0f;
                    f9 = f3;
                }
                StaticLayout[] staticLayoutArr2 = this.K;
                StaticLayout staticLayout2 = staticLayoutArr2[1];
                if (staticLayout2 != null) {
                    staticLayoutArr2[1] = d((int) abs, staticLayout2.getText());
                }
            } else {
                f8 = 255.0f;
                f9 = f3;
            }
            this.P = abs;
            if (size != this.J) {
                StaticLayout[] staticLayoutArr3 = this.K;
                staticLayoutArr3[1] = staticLayoutArr3[i2];
                if (this.f) {
                    an.c4(view2);
                }
                if (size >= 0 && size < this.F.size()) {
                    CharSequence charSequence = (CharSequence) ((Pair) this.F.get(size)).second;
                    StaticLayout[] staticLayoutArr4 = this.K;
                    if (charSequence == null) {
                        staticLayoutArr4[i2] = null;
                    } else {
                        staticLayoutArr4[i2] = d((int) abs, charSequence);
                    }
                } else {
                    this.K[i2] = null;
                }
                this.M = 0.0f;
                if (size == -1) {
                    this.N = -1;
                } else {
                    int i15 = this.J;
                    if (i15 == -1) {
                        this.N = 1;
                    } else if (size < i15) {
                        this.N = -1;
                    } else if (size > i15) {
                        this.N = 1;
                    }
                }
                this.J = size;
            }
            if (this.M < 1.0f) {
                c = 1;
                i4 = i10;
                long min2 = Math.min(17L, Math.abs(SystemClock.elapsedRealtime() - this.O));
                if (this.F.size() > 8) {
                    f10 = 160.0f;
                } else {
                    f10 = 220.0f;
                }
                this.M = Math.min((((float) min2) / f10) + this.M, 1.0f);
                view2.invalidate();
                this.O = SystemClock.elapsedRealtime();
            } else {
                c = 1;
                i4 = i10;
            }
            if (this.I < 1.0f) {
                this.I = Math.min((((float) Math.min(17L, Math.abs(SystemClock.elapsedRealtime() - this.O))) / 200.0f) + this.I, 1.0f);
                view2.invalidate();
                SystemClock.elapsedRealtime();
            }
            float interpolation2 = d93.f.getInterpolation(this.M);
            canvas.save();
            int i16 = this.i;
            canvas.translate(((V16 - f27) * this.y) + V15, an.V1((i16 + i4) / f, i16 - an.M(f9), this.y) + an.M(12.0f));
            if (this.K[c] != null) {
                canvas.save();
                if (this.N != 0) {
                    canvas.translate((an.M(16.0f) * (-this.N) * interpolation2) + an.M(f6), 0.0f);
                }
                canvas.translate(0.0f, (-this.K[c].getHeight()) / f);
                this.L.setAlpha((int) ((1.0f - interpolation2) * (1.0f - this.y) * f8 * this.I));
                this.K[c].draw(canvas);
                canvas.restore();
            }
            if (this.K[i2] != null) {
                canvas.save();
                if (this.N != 0) {
                    canvas.translate(kl4.z(1.0f, interpolation2, an.M(16.0f) * this.N, an.M(f6)), 0.0f);
                }
                canvas.translate(0.0f, (-this.K[i2].getHeight()) / f);
                this.L.setAlpha((int) (kl4.h(1.0f, this.y, f8, interpolation2) * this.I));
                this.K[i2].draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, RectF rectF, Paint paint) {
        int i;
        char c;
        float floatValue;
        float floatValue2;
        float f;
        float f2;
        char c2;
        char c3 = 2;
        char c4 = 1;
        float M = an.M(an.Y1(this.y, 2, 1));
        ArrayList arrayList = this.F;
        if (arrayList != null && !arrayList.isEmpty()) {
            float f3 = 0.0f;
            float V1 = an.V1(S / 2.0f, 0.0f, this.y) + this.z;
            float V12 = an.V1(this.h - (S / 2.0f), this.v.getWidth() - (this.z * 2.0f), this.y) + this.z;
            an.P.set(rectF);
            float f4 = 1.0f;
            float M2 = an.M(this.I * 1.0f) / 2.0f;
            Path path = U;
            if (path == null) {
                path = new Path();
                U = path;
            }
            path.reset();
            float M3 = an.M(4.0f) / (V12 - V1);
            int i2 = 0;
            while (true) {
                i = -1;
                if (i2 < this.F.size()) {
                    if (((Float) ((Pair) this.F.get(i2)).first).floatValue() >= M3) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 < 0) {
                i2 = 0;
            }
            int size = this.F.size() - 1;
            while (true) {
                c = c3;
                if (size < 0) {
                    break;
                } else if (1.0f - ((Float) ((Pair) this.F.get(size)).first).floatValue() >= M3) {
                    i = size + 1;
                    break;
                } else {
                    size--;
                    c3 = c;
                }
            }
            if (i < 0) {
                i = this.F.size();
            }
            int i3 = i;
            int i4 = i2;
            while (i4 <= i3) {
                char c5 = c4;
                if (i4 == i2) {
                    floatValue = f3;
                } else {
                    floatValue = ((Float) ((Pair) this.F.get(i4 - 1)).first).floatValue();
                }
                if (i4 == i3) {
                    floatValue2 = f4;
                } else {
                    floatValue2 = ((Float) ((Pair) this.F.get(i4)).first).floatValue();
                }
                while (i4 != i3 && i4 != 0 && i4 < this.F.size() - 1 && ((Float) ((Pair) this.F.get(i4)).first).floatValue() - floatValue <= M3) {
                    i4++;
                    floatValue2 = ((Float) ((Pair) this.F.get(i4)).first).floatValue();
                }
                RectF rectF2 = an.P;
                float V13 = an.V1(V1, V12, floatValue);
                if (i4 > 0) {
                    f = M2;
                } else {
                    f = 0.0f;
                }
                rectF2.left = V13 + f;
                float V14 = an.V1(V1, V12, floatValue2);
                if (i4 < i3) {
                    f2 = M2;
                } else {
                    f2 = 0.0f;
                }
                float f5 = V14 - f2;
                rectF2.right = f5;
                float f6 = rectF.right;
                if (f5 > f6) {
                    c2 = c5;
                } else {
                    c2 = 0;
                }
                if (c2 != 0) {
                    rectF2.right = f6;
                    f5 = f6;
                }
                float f7 = rectF.left;
                if (f5 >= f7) {
                    float f8 = rectF2.left;
                    if (f8 < f7) {
                        rectF2.left = f7;
                    } else {
                        f7 = f8;
                    }
                    float[] fArr = T;
                    if (fArr == null) {
                        fArr = new float[8];
                        T = fArr;
                    }
                    if (i4 != i2 && (c2 == 0 || f7 < rectF.left)) {
                        float f9 = 0.7f * M * this.I;
                        if (i4 >= i3) {
                            fArr[7] = f9;
                            fArr[6] = f9;
                            fArr[c5] = f9;
                            fArr[0] = f9;
                            fArr[5] = M;
                            fArr[4] = M;
                            fArr[3] = M;
                            fArr[c] = M;
                        } else {
                            fArr[5] = f9;
                            fArr[4] = f9;
                            fArr[3] = f9;
                            fArr[c] = f9;
                            fArr[7] = f9;
                            fArr[6] = f9;
                            fArr[c5] = f9;
                            fArr[0] = f9;
                        }
                    } else {
                        fArr[7] = M;
                        fArr[6] = M;
                        fArr[c5] = M;
                        fArr[0] = M;
                        float f10 = 0.7f * M * this.I;
                        fArr[5] = f10;
                        fArr[4] = f10;
                        fArr[3] = f10;
                        fArr[c] = f10;
                    }
                    U.addRoundRect(rectF2, fArr, Path.Direction.CW);
                    if (c2 != 0) {
                        break;
                    }
                }
                i4++;
                c4 = c5;
                f3 = 0.0f;
                f4 = 1.0f;
            }
            canvas.drawPath(U, paint);
            return;
        }
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final float c() {
        return this.b / (this.h - S);
    }

    public final StaticLayout d(int i, CharSequence charSequence) {
        if (this.L == null) {
            TextPaint textPaint = new TextPaint(1);
            this.L = textPaint;
            textPaint.setTextSize(an.M(12.0f));
            this.L.setColor(-1);
        }
        if (charSequence == null) {
            charSequence = "";
        }
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.L, i).setMaxLines(1).setAlignment(Layout.Alignment.ALIGN_CENTER).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(Math.min(an.M(400.0f), i)).build();
    }

    public final boolean e(float f, float f2, int i) {
        qs8 qs8Var;
        ts8 ts8Var;
        ts8 ts8Var2;
        String h0;
        long U2;
        int i2 = 0;
        if (i == 0) {
            if (this.y <= 0.0f) {
                int i3 = this.i;
                int i4 = S;
                int i5 = (i3 - i4) / 2;
                if (f >= (-i5)) {
                    int i6 = this.h;
                    if (f <= i6 + i5 && f2 >= 0.0f && f2 <= i3) {
                        int i7 = this.b;
                        if (i7 - i5 > f || f > i7 + i4 + i5) {
                            int i8 = ((int) f) - (i4 / 2);
                            this.b = i8;
                            if (i8 < 0) {
                                this.b = 0;
                            } else if (i8 > i6 - i4) {
                                i2 = i4 - i6;
                                this.b = i2;
                            } else {
                                i2 = i8;
                            }
                            this.c = i2;
                            i7 = i2;
                        }
                        this.g = true;
                        this.f = true;
                        this.d = i7;
                        this.e = (int) (f - i7);
                        return true;
                    }
                }
            }
        } else if (i != 1 && i != 3) {
            if (i == 2 && this.f) {
                int i9 = (int) (f - this.e);
                this.d = i9;
                if (i9 < 0) {
                    this.d = 0;
                    i9 = 0;
                } else {
                    int i10 = this.h - S;
                    if (i9 > i10) {
                        this.d = i10;
                        i9 = i10;
                    }
                }
                qs8 qs8Var2 = this.j;
                if (qs8Var2 != null) {
                    float f3 = i9 / (this.h - S);
                    switch (qs8Var2.a) {
                        case 0:
                            PhotoViewer photoViewer = (PhotoViewer) qs8Var2.b;
                            ht8 ht8Var = photoViewer.j0;
                            if (ht8Var != null && ht8Var.y && (ts8Var2 = photoViewer.v3) != null) {
                                int i11 = photoViewer.t3.h - S;
                                ts8Var2.R = ht8Var;
                                if (ts8Var2.d0 != 0) {
                                    ts8Var2.d0 = 0L;
                                    ts8Var2.j0 = null;
                                    ts8Var2.i0 = null;
                                    ts8Var2.h0 = null;
                                    ts8Var2.b(-1);
                                }
                                if (i11 != 0) {
                                    ts8Var2.r = i11;
                                    int i12 = ((int) (i11 * f3)) / 5;
                                    if (ts8Var2.n != i12) {
                                        ts8Var2.n = i12;
                                    }
                                }
                                ts8Var2.H = an.h0((int) ((ht8Var.getVideoDuration() * f3) / 1000), false, false);
                                ts8Var2.I = (int) Math.ceil(ts8Var2.J.measureText(h0));
                                ts8Var2.invalidate();
                                if (ts8Var2.f != null) {
                                    Utilities.e.a(ts8Var2.f);
                                }
                                double videoDuration = (f3 * ht8Var.getVideoDuration()) / 1000.0d;
                                ts8Var2.S = videoDuration;
                                String b = ht8Var.b((int) videoDuration);
                                if (b != null) {
                                    ts8Var2.U.d0(b, null, null, null, 0L);
                                }
                            } else if (photoViewer.J2 != null && (ts8Var = photoViewer.v3) != null) {
                                ts8Var.e(photoViewer.V4, f3, photoViewer.t3.h - S);
                            }
                            ((PhotoViewer) qs8Var2.b).m2(true);
                            ((PhotoViewer) qs8Var2.b).S2();
                            break;
                        default:
                            SecretMediaViewer secretMediaViewer = (SecretMediaViewer) qs8Var2.b;
                            us8 us8Var = secretMediaViewer.H;
                            if (us8Var != null) {
                                us8Var.f0();
                                if (secretMediaViewer.H.U() != -9223372036854775807L) {
                                    secretMediaViewer.H.p0(f3 * ((float) U2), false);
                                    break;
                                }
                            }
                            break;
                    }
                }
                return true;
            }
        } else if (this.f) {
            int i13 = this.d;
            this.b = i13;
            float f4 = i13;
            this.c = f4;
            if (i == 1 && (qs8Var = this.j) != null) {
                qs8Var.n1(f4 / (this.h - S));
            }
            this.f = false;
            an.i3(new g8e(this, (byte) 20), 50L);
            return true;
        }
        return false;
    }

    public final void f(float f) {
        boolean z;
        float f2 = this.s;
        if (f != f2) {
            this.p = f2;
            if (f < f2) {
                z = true;
            } else {
                z = false;
            }
            this.q = z;
            this.s = f;
            this.r = 0.0f;
        }
    }

    public final void h(boolean z, float f) {
        if (Math.abs(this.a - 1.0f) < 0.04f && Math.abs(f) < 0.04f) {
            this.D.f(true, 1.0f);
            this.E = this.b;
        }
        this.a = f;
        int ceil = (int) Math.ceil((this.h - S) * f);
        if (z) {
            if (Math.abs(ceil - this.b) > an.M(10.0f)) {
                float interpolation = d93.f.getInterpolation(this.C);
                this.B = (int) kl4.z(1.0f, interpolation, this.B, this.b * interpolation);
                this.C = 0.0f;
            } else if (this.C == 1.0f) {
                this.C = 0.0f;
                this.B = this.b;
            }
        }
        this.b = ceil;
        if (ceil < 0) {
            ceil = 0;
            this.b = 0;
        } else {
            int i = this.h - S;
            if (ceil > i) {
                this.b = i;
                ceil = i;
            }
        }
        if (Math.abs(this.c - ceil) > an.M(8.0f)) {
            this.c = this.b;
        }
    }
}
