package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public class ns4 extends View {
    public static final byte H;
    public static final int[] I;
    public static final int[] J;
    public static final int[] K;
    public static final Paint[] s;
    public static Drawable[] w;
    public static Drawable[] x;
    public static final byte y;
    public final RectF a;
    public long b;
    public boolean c;
    public boolean d;
    public float e;
    public int f;
    public boolean h;
    public boolean n;
    public final ArrayList r;

    static {
        byte b;
        byte b2;
        if (xwa.o() == 0) {
            b = 50;
        } else {
            b = 60;
        }
        y = b;
        if (xwa.o() == 0) {
            b2 = 20;
        } else {
            b2 = 30;
        }
        H = b2;
        I = new int[]{-13845272, -6421296, -79102, -187561, -14185218, -10897300};
        J = new int[]{-1944197, -10498574, -9623, -2399389, -1870160};
        K = new int[]{-14778113, -15677815, -42601, -26844, -13639175};
        s = new Paint[6];
        int i = 0;
        while (true) {
            Paint[] paintArr = s;
            if (i < paintArr.length) {
                Paint paint = new Paint(1);
                paintArr[i] = paint;
                paint.setColor(I[i]);
                i++;
            } else {
                return;
            }
        }
    }

    public ns4(Context context) {
        super(context);
        this.a = new RectF();
        this.e = 1.0f;
        this.r = new ArrayList(y + H);
    }

    private int getHeightForAnimation() {
        if (getMeasuredHeight() == 0) {
            return ((View) getParent()).getHeight();
        }
        return getMeasuredHeight();
    }

    private int getWidthForAnimation() {
        if (getMeasuredWidth() == 0) {
            return ((View) getParent()).getWidth();
        }
        return getMeasuredWidth();
    }

    public final ms4 a(boolean z) {
        int i;
        ms4 ms4Var = new ms4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            ms4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                ms4Var.a = (byte) 2;
                ms4Var.b = (byte) secureRandom.nextInt(J.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                ms4Var.a = (byte) 2;
                ms4Var.b = (byte) secureRandom.nextInt(K.length);
            } else {
                ms4Var.b = (byte) secureRandom.nextInt(I.length);
            }
            ms4Var.c = (byte) secureRandom.nextInt(2);
            ms4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = ms4Var.a;
            if (b != 0 && b != 2) {
                ms4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            } else {
                ms4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            }
            if (z) {
                ms4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                ms4Var.g = cn.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - cn.M(10.0f)));
                ms4Var.e = ms4Var.f;
                return ms4Var;
            }
            int M = cn.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (ms4Var.c == 0) {
                ms4Var.g = -M;
            } else {
                ms4Var.g = getWidthForAnimation() + M;
            }
            if (ms4Var.c == 0) {
                i = 1;
            } else {
                i = -1;
            }
            ms4Var.j = ((secureRandom.nextFloat() * cn.M(4.0f)) + cn.M(1.2f)) * i;
            ms4Var.k = -((secureRandom.nextFloat() * cn.M(4.0f)) + cn.M(4.0f));
            ms4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return ms4Var;
        } catch (Exception e) {
            rk4.g(e, true);
            return ms4Var;
        }
    }

    public void c(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns4.c(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Drawable drawable;
        boolean z;
        float B;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = (int) (elapsedRealtime - this.b);
        this.b = elapsedRealtime;
        if (i > 18) {
            i = 16;
        }
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            ms4 ms4Var = (ms4) arrayList.get(i2);
            ns4 ns4Var = ms4Var.l;
            byte b = ms4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(ms4Var.g, ms4Var.h, cn.M(ms4Var.d), paintArr[ms4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = ns4Var.a;
                    f2 = 16.0f;
                    rectF.set(ms4Var.g - cn.M(ms4Var.d), ms4Var.h - cn.M(2.0f), ms4Var.g + cn.M(ms4Var.d), ms4Var.h + cn.M(2.0f));
                    canvas.save();
                    canvas.rotate(ms4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), paintArr[ms4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        if (drawableArr != null) {
                            drawable = drawableArr[ms4Var.b];
                        } else {
                            drawable = null;
                        }
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[ms4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) ms4Var.g;
                            int i4 = (int) ms4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(ms4Var.i, ms4Var.g, ms4Var.h);
                            float f3 = ms4Var.d / 6.0f;
                            canvas.scale(f3, f3, ms4Var.g, ms4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            ns4 ns4Var2 = ms4Var.l;
            float f4 = i / f2;
            float f5 = ms4Var.g;
            float f6 = ms4Var.j;
            ms4Var.g = (f6 * f4) + f5;
            ms4Var.h = (ms4Var.k * f4) + ms4Var.h;
            if (ms4Var.e != 0) {
                float M = cn.M(1.0f) * 0.5f;
                byte b2 = ms4Var.e;
                float f7 = ms4Var.j;
                if (b2 == 1) {
                    float y2 = y50.y(M, f4, 0.05f, f7);
                    ms4Var.j = y2;
                    if (y2 >= M) {
                        ms4Var.e = (byte) 2;
                    }
                } else {
                    float f8 = bs1.f(M, f4, 0.05f, f7);
                    ms4Var.j = f8;
                    if (f8 <= (-M)) {
                        ms4Var.e = (byte) 1;
                    }
                }
            } else if (ms4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f9 = f6 - (0.05f * f4);
                    ms4Var.j = f9;
                    if (f9 <= 0.0f) {
                        ms4Var.j = 0.0f;
                        ms4Var.e = ms4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f10 = (0.05f * f4) + f6;
                ms4Var.j = f10;
                if (f10 >= 0.0f) {
                    ms4Var.j = 0.0f;
                    ms4Var.e = ms4Var.f;
                }
            }
            float f11 = (-cn.M(1.0f)) / f;
            float f12 = ms4Var.k;
            if (f12 < f11) {
                z = true;
            } else {
                z = false;
            }
            if (f12 > f11) {
                B = ((cn.M(1.0f) / 3.0f) * f4 * ns4Var2.e) + f12;
                ms4Var.k = B;
            } else {
                B = y50.B(cn.M(1.0f), 3.0f, f4, f12);
                ms4Var.k = B;
            }
            if (z && B > f11) {
                ns4Var2.f++;
            }
            byte b3 = ms4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + ms4Var.i);
                ms4Var.i = s2;
                if (s2 > 360) {
                    ms4Var.i = (short) (s2 - 360);
                }
            }
            if (ms4Var.h >= ns4Var2.getHeightForAnimation()) {
                arrayList.remove(i2);
                i2--;
                size--;
            }
            i2++;
        }
        if (this.f >= y / 2 && this.e > 0.2f) {
            if (!this.d) {
                this.d = true;
                for (int i5 = 0; i5 < H; i5++) {
                    arrayList.add(a(true));
                }
            }
            float x2 = bxb.x(i, 16.0f, 0.15f, this.e);
            this.e = x2;
            if (x2 < 0.2f) {
                this.e = 0.2f;
            }
        }
        if (!arrayList.isEmpty()) {
            invalidate();
            return;
        }
        this.c = false;
        cn.g3(new yo4(this, (byte) 7));
        b();
    }

    public void b() {
    }
}
