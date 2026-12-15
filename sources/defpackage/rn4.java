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
public class rn4 extends View {
    public static final byte E;
    public static final int[] F;
    public static final int[] G;
    public static final int[] H;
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
        if (hoa.o() == 0) {
            b = 50;
        } else {
            b = 60;
        }
        y = b;
        if (hoa.o() == 0) {
            b2 = 20;
        } else {
            b2 = 30;
        }
        E = b2;
        F = new int[]{-13845272, -6421296, -79102, -187561, -14185218, -10897300};
        G = new int[]{-1944197, -10498574, -9623, -2399389, -1870160};
        H = new int[]{-14778113, -15677815, -42601, -26844, -13639175};
        s = new Paint[6];
        int i = 0;
        while (true) {
            Paint[] paintArr = s;
            if (i < paintArr.length) {
                Paint paint = new Paint(1);
                paintArr[i] = paint;
                paint.setColor(F[i]);
                i++;
            } else {
                return;
            }
        }
    }

    public rn4(Context context) {
        super(context);
        this.a = new RectF();
        this.e = 1.0f;
        this.r = new ArrayList(y + E);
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

    public final qn4 a(boolean z) {
        int i;
        qn4 qn4Var = new qn4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            qn4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                qn4Var.a = (byte) 2;
                qn4Var.b = (byte) secureRandom.nextInt(G.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                qn4Var.a = (byte) 2;
                qn4Var.b = (byte) secureRandom.nextInt(H.length);
            } else {
                qn4Var.b = (byte) secureRandom.nextInt(F.length);
            }
            qn4Var.c = (byte) secureRandom.nextInt(2);
            qn4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = qn4Var.a;
            if (b != 0 && b != 2) {
                qn4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            } else {
                qn4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            }
            if (z) {
                qn4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                qn4Var.g = bm.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - bm.M(10.0f)));
                qn4Var.e = qn4Var.f;
                return qn4Var;
            }
            int M = bm.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (qn4Var.c == 0) {
                qn4Var.g = -M;
            } else {
                qn4Var.g = getWidthForAnimation() + M;
            }
            if (qn4Var.c == 0) {
                i = 1;
            } else {
                i = -1;
            }
            qn4Var.j = ((secureRandom.nextFloat() * bm.M(4.0f)) + bm.M(1.2f)) * i;
            qn4Var.k = -((secureRandom.nextFloat() * bm.M(4.0f)) + bm.M(4.0f));
            qn4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return qn4Var;
        } catch (Exception e) {
            cg4.g(e, true);
            return qn4Var;
        }
    }

    public void c(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn4.c(boolean):void");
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
            qn4 qn4Var = (qn4) arrayList.get(i2);
            rn4 rn4Var = qn4Var.l;
            byte b = qn4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(qn4Var.g, qn4Var.h, bm.M(qn4Var.d), paintArr[qn4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = rn4Var.a;
                    f2 = 16.0f;
                    rectF.set(qn4Var.g - bm.M(qn4Var.d), qn4Var.h - bm.M(2.0f), qn4Var.g + bm.M(qn4Var.d), qn4Var.h + bm.M(2.0f));
                    canvas.save();
                    canvas.rotate(qn4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), paintArr[qn4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        if (drawableArr != null) {
                            drawable = drawableArr[qn4Var.b];
                        } else {
                            drawable = null;
                        }
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[qn4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) qn4Var.g;
                            int i4 = (int) qn4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(qn4Var.i, qn4Var.g, qn4Var.h);
                            float f3 = qn4Var.d / 6.0f;
                            canvas.scale(f3, f3, qn4Var.g, qn4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            rn4 rn4Var2 = qn4Var.l;
            float f4 = i / f2;
            float f5 = qn4Var.g;
            float f6 = qn4Var.j;
            qn4Var.g = (f6 * f4) + f5;
            qn4Var.h = (qn4Var.k * f4) + qn4Var.h;
            if (qn4Var.e != 0) {
                float M = bm.M(1.0f) * 0.5f;
                byte b2 = qn4Var.e;
                float f7 = qn4Var.j;
                if (b2 == 1) {
                    float y2 = o40.y(M, f4, 0.05f, f7);
                    qn4Var.j = y2;
                    if (y2 >= M) {
                        qn4Var.e = (byte) 2;
                    }
                } else {
                    float i5 = ds1.i(M, f4, 0.05f, f7);
                    qn4Var.j = i5;
                    if (i5 <= (-M)) {
                        qn4Var.e = (byte) 1;
                    }
                }
            } else if (qn4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f8 = f6 - (0.05f * f4);
                    qn4Var.j = f8;
                    if (f8 <= 0.0f) {
                        qn4Var.j = 0.0f;
                        qn4Var.e = qn4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f9 = (0.05f * f4) + f6;
                qn4Var.j = f9;
                if (f9 >= 0.0f) {
                    qn4Var.j = 0.0f;
                    qn4Var.e = qn4Var.f;
                }
            }
            float f10 = (-bm.M(1.0f)) / f;
            float f11 = qn4Var.k;
            if (f11 < f10) {
                z = true;
            } else {
                z = false;
            }
            if (f11 > f10) {
                B = ((bm.M(1.0f) / 3.0f) * f4 * rn4Var2.e) + f11;
                qn4Var.k = B;
            } else {
                B = o40.B(bm.M(1.0f), 3.0f, f4, f11);
                qn4Var.k = B;
            }
            if (z && B > f10) {
                rn4Var2.f++;
            }
            byte b3 = qn4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + qn4Var.i);
                qn4Var.i = s2;
                if (s2 > 360) {
                    qn4Var.i = (short) (s2 - 360);
                }
            }
            if (qn4Var.h >= rn4Var2.getHeightForAnimation()) {
                arrayList.remove(i2);
                i2--;
                size--;
            }
            i2++;
        }
        if (this.f >= y / 2 && this.e > 0.2f) {
            if (!this.d) {
                this.d = true;
                for (int i6 = 0; i6 < E; i6++) {
                    arrayList.add(a(true));
                }
            }
            float w2 = qs9.w(i, 16.0f, 0.15f, this.e);
            this.e = w2;
            if (w2 < 0.2f) {
                this.e = 0.2f;
            }
        }
        if (!arrayList.isEmpty()) {
            invalidate();
            return;
        }
        this.c = false;
        bm.f3(new ll4(this, (byte) 2));
        b();
    }

    public void b() {
    }
}
