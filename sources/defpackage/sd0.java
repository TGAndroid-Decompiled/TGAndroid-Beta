package defpackage;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public class sd0 extends Drawable {
    public static final int[][] L = {new int[]{-636796, -1090751, -612560, -35006}, new int[]{-693938, -690388, -11246, -22717}, new int[]{-8160001, -5217281, -36183, -1938945}, new int[]{-16133536, -10560448, -4070106, -8331477}, new int[]{-10569989, -14692629, -12191817, -14683687}, new int[]{-11694593, -13910017, -14622003, -15801871}, new int[]{-439392, -304000, -19910, -98718}};
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public Drawable K;
    public final TextPaint a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public b95 f;
    public boolean g;
    public StaticLayout h;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public boolean m;
    public byte n;
    public float o;
    public float p;
    public final StringBuilder q;
    public int r;
    public int s;
    public int t;
    public int u;
    public LinearGradient v;
    public boolean w;
    public boolean x;
    public int y;
    public final ule z;

    public sd0(ule uleVar) {
        this.p = 1.0f;
        this.q = new StringBuilder(5);
        this.r = -1;
        this.w = true;
        this.x = false;
        this.y = 255;
        this.z = uleVar;
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(18.0f));
    }

    public static void a(String str, String str2, String str3, StringBuilder sb) {
        sb.setLength(0);
        if (str3 != null) {
            sb.append(str3);
            return;
        }
        if (str != null && str.length() > 0) {
            sb.append(t(str));
        }
        if (str2 != null && str2.length() > 0) {
            int lastIndexOf = str2.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str2 = str2.substring(lastIndexOf + 1);
            }
            sb.append("\u200c");
            sb.append(t(str2));
        } else if (str != null && str.length() > 0) {
            for (int length = str.length() - 1; length >= 0; length--) {
                if (str.charAt(length) == ' ' && length != str.length() - 1 && str.charAt(length + 1) != ' ') {
                    int length2 = sb.length();
                    sb.append("\u200c");
                    sb.append(t(str.substring(length2)));
                    return;
                }
            }
        }
    }

    public static int c(long j) {
        return yle.v0(null, yle.j8[d(j)], false);
    }

    public static int d(long j) {
        return (int) Math.abs(j % yle.j8.length);
    }

    public static int e(int i) {
        float[] P0 = yle.P0(5);
        Color.colorToHSV(i, P0);
        int i2 = (int) P0[0];
        if (i2 >= 345 || i2 < 29) {
            return 0;
        }
        if (i2 < 67) {
            return 1;
        }
        if (i2 < 140) {
            return 3;
        }
        if (i2 < 199) {
            return 4;
        }
        if (i2 < 234) {
            return 5;
        }
        if (i2 < 301) {
            return 2;
        }
        return 6;
    }

    public static String t(String str) {
        ArrayList j = oz3.j(str, null);
        if (!j.isEmpty() && ((mz3) j.get(0)).a == 0) {
            return str.substring(0, ((mz3) j.get(0)).b);
        }
        return str.substring(0, str.offsetByCodePoints(0, Math.min(str.codePointCount(0, str.length()), 1)));
    }

    public final int b() {
        boolean z = this.g;
        int i = this.d;
        if (z) {
            int i2 = 0;
            wle i3 = yle.I.i(false);
            xle xleVar = yle.I;
            if (i3 != null) {
                i2 = i3.c;
            }
            return yle.y(xleVar, i2, i);
        }
        return i;
    }

    @Override
    public final void draw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd0.draw(android.graphics.Canvas):void");
    }

    public final void f(int i) {
        boolean z;
        this.n = i;
        boolean z2 = false;
        this.x = false;
        this.c = false;
        this.b = false;
        if (i == 13) {
            int v0 = yle.v0(null, yle.J9, false);
            this.e = v0;
            this.d = v0;
        } else {
            ule uleVar = this.z;
            if (i == 2) {
                int u0 = yle.u0(yle.H7, uleVar);
                this.e = u0;
                this.d = u0;
            } else if (i != 27 && i != 12 && i != 1 && i != 14) {
                if (i == 20) {
                    this.x = true;
                    this.b = true;
                    this.d = yle.u0(yle.Qk, uleVar);
                    this.e = yle.u0(yle.Rk, uleVar);
                } else if (i == 3) {
                    this.b = true;
                    this.d = yle.u0(yle.j8[d(5L)], uleVar);
                    this.e = yle.u0(yle.k8[d(5L)], uleVar);
                } else if (i == 25) {
                    this.b = true;
                    this.d = yle.u0(yle.j8[d(2L)], uleVar);
                    this.e = yle.u0(yle.k8[d(2L)], uleVar);
                } else if (i == 26) {
                    this.b = true;
                    this.d = yle.u0(yle.j8[d(1L)], uleVar);
                    this.e = yle.u0(yle.k8[d(1L)], uleVar);
                } else if (i == 4) {
                    this.b = true;
                    this.d = yle.u0(yle.j8[d(5L)], uleVar);
                    this.e = yle.u0(yle.k8[d(5L)], uleVar);
                } else if (i == 5) {
                    this.b = true;
                    this.d = yle.u0(yle.j8[d(4L)], uleVar);
                    this.e = yle.u0(yle.k8[d(4L)], uleVar);
                } else if (i != 6 && i != 23) {
                    if (i != 7 && i != 24) {
                        if (i == 8) {
                            this.b = true;
                            this.d = yle.u0(yle.j8[d(0L)], uleVar);
                            this.e = yle.u0(yle.k8[d(0L)], uleVar);
                        } else if (i == 9) {
                            this.b = true;
                            this.d = yle.u0(yle.j8[d(6L)], uleVar);
                            this.e = yle.u0(yle.k8[d(6L)], uleVar);
                        } else if (i == 10) {
                            this.b = true;
                            this.d = yle.u0(yle.j8[d(5L)], uleVar);
                            this.e = yle.u0(yle.k8[d(5L)], uleVar);
                        } else if (i == 17) {
                            this.b = true;
                            this.d = yle.u0(yle.j8[d(5L)], uleVar);
                            this.e = yle.u0(yle.k8[d(5L)], uleVar);
                        } else if (i == 21) {
                            this.c = true;
                            b95 b95Var = this.f;
                            if (b95Var == null) {
                                b95Var = new b95();
                                this.f = b95Var;
                            }
                            b95Var.d(-8160001, -5217281, -36183, -1938945);
                        } else if (i == 22) {
                            this.c = true;
                            b95 b95Var2 = this.f;
                            if (b95Var2 == null) {
                                b95Var2 = new b95();
                                this.f = b95Var2;
                            }
                            b95Var2.d(-11694593, -13910017, -14622003, -15801871);
                        } else {
                            this.b = true;
                            this.d = yle.u0(yle.j8[d(4L)], uleVar);
                            this.e = yle.u0(yle.k8[d(4L)], uleVar);
                        }
                    } else {
                        this.b = true;
                        this.d = yle.u0(yle.j8[d(1L)], uleVar);
                        this.e = yle.u0(yle.k8[d(1L)], uleVar);
                    }
                } else {
                    this.b = true;
                    this.d = yle.u0(yle.j8[d(3L)], uleVar);
                    this.e = yle.u0(yle.k8[d(3L)], uleVar);
                }
            } else {
                this.b = true;
                this.d = yle.u0(yle.E7, uleVar);
                this.e = yle.u0(yle.F7, uleVar);
            }
        }
        byte b = this.n;
        if (b != 2 && b != 1 && b != 20 && b != 21 && b != 27 && b != 12 && b != 14) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        if (b == 13 || b == 2 || b == 27 || b == 12 || b == 1 || b == 14 || b == 20) {
            z2 = true;
        }
        this.G = z2;
        this.H = this.d;
        this.I = this.e;
        this.J = ane.b;
    }

    public final void g(int i) {
        this.b = false;
        this.c = false;
        this.e = i;
        this.d = i;
        this.g = false;
    }

    @Override
    public final int getIntrinsicHeight() {
        return 0;
    }

    @Override
    public final int getIntrinsicWidth() {
        return 0;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final void h(int i, int i2) {
        this.b = true;
        this.c = false;
        this.d = i;
        this.e = i2;
        this.g = false;
    }

    public final void i(long j, String str, String str2) {
        j(j, str, str2, null);
    }

    public final void j(long j, String str, String str2, Integer num) {
        boolean z = true;
        this.A = true;
        this.b = true;
        this.c = false;
        if (num != null) {
            r(num.intValue());
        } else {
            int i = yle.j8[d(j)];
            ule uleVar = this.z;
            this.d = yle.u0(i, uleVar);
            this.e = yle.u0(yle.k8[d(j)], uleVar);
            this.C = d(j);
            this.D = this.d;
            this.E = this.e;
            this.B = true;
            this.F = ane.b;
        }
        if (j != 5) {
            z = false;
        }
        this.g = z;
        this.n = (byte) 0;
        this.m = false;
        if (str == null || str.length() == 0) {
            str = str2;
            str2 = null;
        }
        a(str, str2, null, this.q);
    }

    public final void k(bxb bxbVar) {
        o(bxbVar);
    }

    public final void l(lyb lybVar) {
        Integer num;
        String str = lybVar.title;
        bxb bxbVar = lybVar.chat;
        if (bxbVar != null && bxbVar.color != null) {
            num = Integer.valueOf(qe2.F(bxbVar));
        } else {
            num = null;
        }
        j(0L, str, null, num);
    }

    public final void m(k2d k2dVar) {
        p(k2dVar);
    }

    public final void n(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            p((k2d) tLObject);
        } else if (tLObject instanceof bxb) {
            o((bxb) tLObject);
        } else if (tLObject instanceof lyb) {
            l((lyb) tLObject);
        }
    }

    public final void o(bxb bxbVar) {
        Integer num;
        if (bxbVar != null) {
            long j = bxbVar.id;
            String str = bxbVar.title;
            if (bxbVar.color != null) {
                num = Integer.valueOf(qe2.F(bxbVar));
            } else {
                num = null;
            }
            j(j, str, null, num);
        }
    }

    public final void p(k2d k2dVar) {
        Integer num;
        if (k2dVar != null) {
            long j = k2dVar.id;
            String str = k2dVar.first_name;
            String str2 = k2dVar.last_name;
            if (k2dVar.color != null) {
                num = Integer.valueOf(faf.f(k2dVar));
            } else {
                num = null;
            }
            j(j, str, str2, num);
            this.m = faf.z(k2dVar);
        }
    }

    public final void q(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            p((k2d) tLObject);
        } else if (tLObject instanceof bxb) {
            o((bxb) tLObject);
        } else if (tLObject instanceof lyb) {
            l((lyb) tLObject);
        }
    }

    public final void r(int i) {
        b95 b95Var = this.f;
        if (b95Var != null) {
            this.b = false;
            this.c = true;
        } else {
            this.b = true;
            this.c = false;
        }
        int[][] iArr = L;
        ule uleVar = this.z;
        if (i >= 14) {
            mk7 w1 = mk7.w1(t9f.w0);
            l01 l01Var = w1.K3;
            if (l01Var != null && l01Var.g(i) != null) {
                int f = w1.K3.g(i).f();
                if (this.f != null) {
                    int[] iArr2 = iArr[e(f)];
                    this.f.d(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                    return;
                }
                this.d = yle.u0(yle.j8[e(f)], uleVar);
                this.e = yle.u0(yle.k8[e(f)], uleVar);
            } else if (this.f != null) {
                int[] iArr3 = iArr[d(i)];
                this.f.d(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
            } else {
                long j = i;
                this.d = yle.u0(yle.j8[d(j)], uleVar);
                this.e = yle.u0(yle.k8[d(j)], uleVar);
            }
        } else if (b95Var != null) {
            int[] iArr4 = iArr[d(i)];
            this.f.d(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
        } else {
            long j2 = i;
            this.d = yle.u0(yle.j8[d(j2)], uleVar);
            this.e = yle.u0(yle.k8[d(j2)], uleVar);
        }
    }

    public final void s(int i) {
        this.a.setTextSize(i);
    }

    @Override
    public final void setAlpha(int i) {
        this.y = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public sd0(int i, k2d k2dVar) {
        this((ule) null);
        this.l = false;
        if (k2dVar != null) {
            j(k2dVar.id, k2dVar.first_name, k2dVar.last_name, null);
            this.m = faf.z(k2dVar);
        }
    }

    public sd0(bxb bxbVar) {
        this((ule) null);
        this.l = false;
        o(bxbVar);
    }

    public sd0() {
        this((ule) null);
    }
}
