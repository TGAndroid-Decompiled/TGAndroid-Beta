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
public class mo4 extends View {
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
        if (apa.o() == 0) {
            b = 50;
        } else {
            b = 60;
        }
        y = b;
        if (apa.o() == 0) {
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

    public mo4(Context context) {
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

    public final lo4 a(boolean z) {
        int i;
        lo4 lo4Var = new lo4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            lo4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                lo4Var.a = (byte) 2;
                lo4Var.b = (byte) secureRandom.nextInt(J.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                lo4Var.a = (byte) 2;
                lo4Var.b = (byte) secureRandom.nextInt(K.length);
            } else {
                lo4Var.b = (byte) secureRandom.nextInt(I.length);
            }
            lo4Var.c = (byte) secureRandom.nextInt(2);
            lo4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = lo4Var.a;
            if (b != 0 && b != 2) {
                lo4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            } else {
                lo4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            }
            if (z) {
                lo4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                lo4Var.g = nm.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - nm.M(10.0f)));
                lo4Var.e = lo4Var.f;
                return lo4Var;
            }
            int M = nm.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (lo4Var.c == 0) {
                lo4Var.g = -M;
            } else {
                lo4Var.g = getWidthForAnimation() + M;
            }
            if (lo4Var.c == 0) {
                i = 1;
            } else {
                i = -1;
            }
            lo4Var.j = ((secureRandom.nextFloat() * nm.M(4.0f)) + nm.M(1.2f)) * i;
            lo4Var.k = -((secureRandom.nextFloat() * nm.M(4.0f)) + nm.M(4.0f));
            lo4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return lo4Var;
        } catch (Exception e) {
            ug4.g(e, true);
            return lo4Var;
        }
    }

    public void c(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo4.c(boolean):void");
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
            lo4 lo4Var = (lo4) arrayList.get(i2);
            mo4 mo4Var = lo4Var.l;
            byte b = lo4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(lo4Var.g, lo4Var.h, nm.M(lo4Var.d), paintArr[lo4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = mo4Var.a;
                    f2 = 16.0f;
                    rectF.set(lo4Var.g - nm.M(lo4Var.d), lo4Var.h - nm.M(2.0f), lo4Var.g + nm.M(lo4Var.d), lo4Var.h + nm.M(2.0f));
                    canvas.save();
                    canvas.rotate(lo4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), paintArr[lo4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        if (drawableArr != null) {
                            drawable = drawableArr[lo4Var.b];
                        } else {
                            drawable = null;
                        }
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[lo4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) lo4Var.g;
                            int i4 = (int) lo4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(lo4Var.i, lo4Var.g, lo4Var.h);
                            float f3 = lo4Var.d / 6.0f;
                            canvas.scale(f3, f3, lo4Var.g, lo4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            mo4 mo4Var2 = lo4Var.l;
            float f4 = i / f2;
            float f5 = lo4Var.g;
            float f6 = lo4Var.j;
            lo4Var.g = (f6 * f4) + f5;
            lo4Var.h = (lo4Var.k * f4) + lo4Var.h;
            if (lo4Var.e != 0) {
                float M = nm.M(1.0f) * 0.5f;
                byte b2 = lo4Var.e;
                float f7 = lo4Var.j;
                if (b2 == 1) {
                    float y2 = h50.y(M, f4, 0.05f, f7);
                    lo4Var.j = y2;
                    if (y2 >= M) {
                        lo4Var.e = (byte) 2;
                    }
                } else {
                    float f8 = oq1.f(M, f4, 0.05f, f7);
                    lo4Var.j = f8;
                    if (f8 <= (-M)) {
                        lo4Var.e = (byte) 1;
                    }
                }
            } else if (lo4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f9 = f6 - (0.05f * f4);
                    lo4Var.j = f9;
                    if (f9 <= 0.0f) {
                        lo4Var.j = 0.0f;
                        lo4Var.e = lo4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f10 = (0.05f * f4) + f6;
                lo4Var.j = f10;
                if (f10 >= 0.0f) {
                    lo4Var.j = 0.0f;
                    lo4Var.e = lo4Var.f;
                }
            }
            float f11 = (-nm.M(1.0f)) / f;
            float f12 = lo4Var.k;
            if (f12 < f11) {
                z = true;
            } else {
                z = false;
            }
            if (f12 > f11) {
                B = ((nm.M(1.0f) / 3.0f) * f4 * mo4Var2.e) + f12;
                lo4Var.k = B;
            } else {
                B = h50.B(nm.M(1.0f), 3.0f, f4, f12);
                lo4Var.k = B;
            }
            if (z && B > f11) {
                mo4Var2.f++;
            }
            byte b3 = lo4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + lo4Var.i);
                lo4Var.i = s2;
                if (s2 > 360) {
                    lo4Var.i = (short) (s2 - 360);
                }
            }
            if (lo4Var.h >= mo4Var2.getHeightForAnimation()) {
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
            float x2 = mob.x(i, 16.0f, 0.15f, this.e);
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
        nm.h3(new al4(this, (byte) 7));
        b();
    }

    public void b() {
    }
}
