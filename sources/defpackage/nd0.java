package defpackage;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public class nd0 extends Drawable {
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
    public g65 f;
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
    public final wue z;

    public nd0(wue wueVar) {
        this.p = 1.0f;
        this.q = new StringBuilder(5);
        this.r = -1;
        this.w = true;
        this.x = false;
        this.y = 255;
        this.z = wueVar;
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(18.0f));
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
        return ave.v0(null, ave.j8[d(j)], false);
    }

    public static int d(long j) {
        return (int) Math.abs(j % ave.j8.length);
    }

    public static int e(int i) {
        float[] P0 = ave.P0(5);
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
        ArrayList j = wx3.j(str, null);
        if (!j.isEmpty() && ((ux3) j.get(0)).a == 0) {
            return str.substring(0, ((ux3) j.get(0)).b);
        }
        return str.substring(0, str.offsetByCodePoints(0, Math.min(str.codePointCount(0, str.length()), 1)));
    }

    public final int b() {
        boolean z = this.g;
        int i = this.d;
        if (z) {
            int i2 = 0;
            yue i3 = ave.I.i(false);
            zue zueVar = ave.I;
            if (i3 != null) {
                i2 = i3.c;
            }
            return ave.y(zueVar, i2, i);
        }
        return i;
    }

    @Override
    public final void draw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd0.draw(android.graphics.Canvas):void");
    }

    public final void f(int i) {
        boolean z;
        this.n = i;
        boolean z2 = false;
        this.x = false;
        this.c = false;
        this.b = false;
        if (i == 13) {
            int v0 = ave.v0(null, ave.J9, false);
            this.e = v0;
            this.d = v0;
        } else {
            wue wueVar = this.z;
            if (i == 2) {
                int u0 = ave.u0(ave.H7, wueVar);
                this.e = u0;
                this.d = u0;
            } else if (i != 27 && i != 12 && i != 1 && i != 14) {
                if (i == 20) {
                    this.x = true;
                    this.b = true;
                    this.d = ave.u0(ave.Qk, wueVar);
                    this.e = ave.u0(ave.Rk, wueVar);
                } else if (i == 3) {
                    this.b = true;
                    this.d = ave.u0(ave.j8[d(5L)], wueVar);
                    this.e = ave.u0(ave.k8[d(5L)], wueVar);
                } else if (i == 25) {
                    this.b = true;
                    this.d = ave.u0(ave.j8[d(2L)], wueVar);
                    this.e = ave.u0(ave.k8[d(2L)], wueVar);
                } else if (i == 26) {
                    this.b = true;
                    this.d = ave.u0(ave.j8[d(1L)], wueVar);
                    this.e = ave.u0(ave.k8[d(1L)], wueVar);
                } else if (i == 4) {
                    this.b = true;
                    this.d = ave.u0(ave.j8[d(5L)], wueVar);
                    this.e = ave.u0(ave.k8[d(5L)], wueVar);
                } else if (i == 5) {
                    this.b = true;
                    this.d = ave.u0(ave.j8[d(4L)], wueVar);
                    this.e = ave.u0(ave.k8[d(4L)], wueVar);
                } else if (i != 6 && i != 23) {
                    if (i != 7 && i != 24) {
                        if (i == 8) {
                            this.b = true;
                            this.d = ave.u0(ave.j8[d(0L)], wueVar);
                            this.e = ave.u0(ave.k8[d(0L)], wueVar);
                        } else if (i == 9) {
                            this.b = true;
                            this.d = ave.u0(ave.j8[d(6L)], wueVar);
                            this.e = ave.u0(ave.k8[d(6L)], wueVar);
                        } else if (i == 10) {
                            this.b = true;
                            this.d = ave.u0(ave.j8[d(5L)], wueVar);
                            this.e = ave.u0(ave.k8[d(5L)], wueVar);
                        } else if (i == 17) {
                            this.b = true;
                            this.d = ave.u0(ave.j8[d(5L)], wueVar);
                            this.e = ave.u0(ave.k8[d(5L)], wueVar);
                        } else if (i == 21) {
                            this.c = true;
                            g65 g65Var = this.f;
                            if (g65Var == null) {
                                g65Var = new g65();
                                this.f = g65Var;
                            }
                            g65Var.d(-8160001, -5217281, -36183, -1938945);
                        } else if (i == 22) {
                            this.c = true;
                            g65 g65Var2 = this.f;
                            if (g65Var2 == null) {
                                g65Var2 = new g65();
                                this.f = g65Var2;
                            }
                            g65Var2.d(-11694593, -13910017, -14622003, -15801871);
                        } else {
                            this.b = true;
                            this.d = ave.u0(ave.j8[d(4L)], wueVar);
                            this.e = ave.u0(ave.k8[d(4L)], wueVar);
                        }
                    } else {
                        this.b = true;
                        this.d = ave.u0(ave.j8[d(1L)], wueVar);
                        this.e = ave.u0(ave.k8[d(1L)], wueVar);
                    }
                } else {
                    this.b = true;
                    this.d = ave.u0(ave.j8[d(3L)], wueVar);
                    this.e = ave.u0(ave.k8[d(3L)], wueVar);
                }
            } else {
                this.b = true;
                this.d = ave.u0(ave.E7, wueVar);
                this.e = ave.u0(ave.F7, wueVar);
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
        this.J = bwe.b;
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
            int i = ave.j8[d(j)];
            wue wueVar = this.z;
            this.d = ave.u0(i, wueVar);
            this.e = ave.u0(ave.k8[d(j)], wueVar);
            this.C = d(j);
            this.D = this.d;
            this.E = this.e;
            this.B = true;
            this.F = bwe.b;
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

    public final void k(iqb iqbVar) {
        o(iqbVar);
    }

    public final void l(bsb bsbVar) {
        Integer num;
        String str = bsbVar.title;
        iqb iqbVar = bsbVar.chat;
        if (iqbVar != null && iqbVar.color != null) {
            num = Integer.valueOf(gd2.F(iqbVar));
        } else {
            num = null;
        }
        j(0L, str, null, num);
    }

    public final void m(s8d s8dVar) {
        p(s8dVar);
    }

    public final void n(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            p((s8d) tLObject);
        } else if (tLObject instanceof iqb) {
            o((iqb) tLObject);
        } else if (tLObject instanceof bsb) {
            l((bsb) tLObject);
        }
    }

    public final void o(iqb iqbVar) {
        Integer num;
        if (iqbVar != null) {
            long j = iqbVar.id;
            String str = iqbVar.title;
            if (iqbVar.color != null) {
                num = Integer.valueOf(gd2.F(iqbVar));
            } else {
                num = null;
            }
            j(j, str, null, num);
        }
    }

    public final void p(s8d s8dVar) {
        Integer num;
        if (s8dVar != null) {
            long j = s8dVar.id;
            String str = s8dVar.first_name;
            String str2 = s8dVar.last_name;
            if (s8dVar.color != null) {
                num = Integer.valueOf(iif.f(s8dVar));
            } else {
                num = null;
            }
            j(j, str, str2, num);
            this.m = iif.z(s8dVar);
        }
    }

    public final void q(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            p((s8d) tLObject);
        } else if (tLObject instanceof iqb) {
            o((iqb) tLObject);
        } else if (tLObject instanceof bsb) {
            l((bsb) tLObject);
        }
    }

    public final void r(int i) {
        g65 g65Var = this.f;
        if (g65Var != null) {
            this.b = false;
            this.c = true;
        } else {
            this.b = true;
            this.c = false;
        }
        int[][] iArr = L;
        wue wueVar = this.z;
        if (i >= 14) {
            gg7 w1 = gg7.w1(zhf.w0);
            a01 a01Var = w1.K3;
            if (a01Var != null && a01Var.g(i) != null) {
                int f = w1.K3.g(i).f();
                if (this.f != null) {
                    int[] iArr2 = iArr[e(f)];
                    this.f.d(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                    return;
                }
                this.d = ave.u0(ave.j8[e(f)], wueVar);
                this.e = ave.u0(ave.k8[e(f)], wueVar);
            } else if (this.f != null) {
                int[] iArr3 = iArr[d(i)];
                this.f.d(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
            } else {
                long j = i;
                this.d = ave.u0(ave.j8[d(j)], wueVar);
                this.e = ave.u0(ave.k8[d(j)], wueVar);
            }
        } else if (g65Var != null) {
            int[] iArr4 = iArr[d(i)];
            this.f.d(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
        } else {
            long j2 = i;
            this.d = ave.u0(ave.j8[d(j2)], wueVar);
            this.e = ave.u0(ave.k8[d(j2)], wueVar);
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

    public nd0(int i, s8d s8dVar) {
        this((wue) null);
        this.l = false;
        if (s8dVar != null) {
            j(s8dVar.id, s8dVar.first_name, s8dVar.last_name, null);
            this.m = iif.z(s8dVar);
        }
    }

    public nd0(iqb iqbVar) {
        this((wue) null);
        this.l = false;
        o(iqbVar);
    }

    public nd0() {
        this((wue) null);
    }
}
