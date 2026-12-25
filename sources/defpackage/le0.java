package defpackage;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class le0 extends Drawable {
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
    public gd5 f;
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
    public final z6c z;

    public le0(z6c z6cVar) {
        this.p = 1.0f;
        this.q = new StringBuilder(5);
        this.r = -1;
        this.w = true;
        this.x = false;
        this.y = 255;
        this.z = z6cVar;
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(18.0f));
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
        return d7c.v0(null, d7c.j8[d(j)], false);
    }

    public static int d(long j) {
        return (int) Math.abs(j % d7c.j8.length);
    }

    public static int e(int i) {
        float[] P0 = d7c.P0(5);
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
        ArrayList j = s24.j(str, null);
        if (!j.isEmpty() && ((q24) j.get(0)).a == 0) {
            return str.substring(0, ((q24) j.get(0)).b);
        }
        return str.substring(0, str.offsetByCodePoints(0, Math.min(str.codePointCount(0, str.length()), 1)));
    }

    public final int b() {
        boolean z = this.g;
        int i = this.d;
        if (z) {
            int i2 = 0;
            b7c i3 = d7c.I.i(false);
            c7c c7cVar = d7c.I;
            if (i3 != null) {
                i2 = i3.c;
            }
            return d7c.y(c7cVar, i2, i);
        }
        return i;
    }

    @Override
    public final void draw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le0.draw(android.graphics.Canvas):void");
    }

    public final void f(int i) {
        boolean z;
        this.n = i;
        boolean z2 = false;
        this.x = false;
        this.c = false;
        this.b = false;
        if (i == 13) {
            int v0 = d7c.v0(null, d7c.J9, false);
            this.e = v0;
            this.d = v0;
        } else {
            z6c z6cVar = this.z;
            if (i == 2) {
                int u0 = d7c.u0(d7c.H7, z6cVar);
                this.e = u0;
                this.d = u0;
            } else if (i != 27 && i != 12 && i != 1 && i != 14) {
                if (i == 20) {
                    this.x = true;
                    this.b = true;
                    this.d = d7c.u0(d7c.Qk, z6cVar);
                    this.e = d7c.u0(d7c.Rk, z6cVar);
                } else if (i == 3) {
                    this.b = true;
                    this.d = d7c.u0(d7c.j8[d(5L)], z6cVar);
                    this.e = d7c.u0(d7c.k8[d(5L)], z6cVar);
                } else if (i == 25) {
                    this.b = true;
                    this.d = d7c.u0(d7c.j8[d(2L)], z6cVar);
                    this.e = d7c.u0(d7c.k8[d(2L)], z6cVar);
                } else if (i == 26) {
                    this.b = true;
                    this.d = d7c.u0(d7c.j8[d(1L)], z6cVar);
                    this.e = d7c.u0(d7c.k8[d(1L)], z6cVar);
                } else if (i == 4) {
                    this.b = true;
                    this.d = d7c.u0(d7c.j8[d(5L)], z6cVar);
                    this.e = d7c.u0(d7c.k8[d(5L)], z6cVar);
                } else if (i == 5) {
                    this.b = true;
                    this.d = d7c.u0(d7c.j8[d(4L)], z6cVar);
                    this.e = d7c.u0(d7c.k8[d(4L)], z6cVar);
                } else if (i != 6 && i != 23) {
                    if (i != 7 && i != 24) {
                        if (i == 8) {
                            this.b = true;
                            this.d = d7c.u0(d7c.j8[d(0L)], z6cVar);
                            this.e = d7c.u0(d7c.k8[d(0L)], z6cVar);
                        } else if (i == 9) {
                            this.b = true;
                            this.d = d7c.u0(d7c.j8[d(6L)], z6cVar);
                            this.e = d7c.u0(d7c.k8[d(6L)], z6cVar);
                        } else if (i == 10) {
                            this.b = true;
                            this.d = d7c.u0(d7c.j8[d(5L)], z6cVar);
                            this.e = d7c.u0(d7c.k8[d(5L)], z6cVar);
                        } else if (i == 17) {
                            this.b = true;
                            this.d = d7c.u0(d7c.j8[d(5L)], z6cVar);
                            this.e = d7c.u0(d7c.k8[d(5L)], z6cVar);
                        } else if (i == 21) {
                            this.c = true;
                            gd5 gd5Var = this.f;
                            if (gd5Var == null) {
                                gd5Var = new gd5();
                                this.f = gd5Var;
                            }
                            gd5Var.d(-8160001, -5217281, -36183, -1938945);
                        } else if (i == 22) {
                            this.c = true;
                            gd5 gd5Var2 = this.f;
                            if (gd5Var2 == null) {
                                gd5Var2 = new gd5();
                                this.f = gd5Var2;
                            }
                            gd5Var2.d(-11694593, -13910017, -14622003, -15801871);
                        } else {
                            this.b = true;
                            this.d = d7c.u0(d7c.j8[d(4L)], z6cVar);
                            this.e = d7c.u0(d7c.k8[d(4L)], z6cVar);
                        }
                    } else {
                        this.b = true;
                        this.d = d7c.u0(d7c.j8[d(1L)], z6cVar);
                        this.e = d7c.u0(d7c.k8[d(1L)], z6cVar);
                    }
                } else {
                    this.b = true;
                    this.d = d7c.u0(d7c.j8[d(3L)], z6cVar);
                    this.e = d7c.u0(d7c.k8[d(3L)], z6cVar);
                }
            } else {
                this.b = true;
                this.d = d7c.u0(d7c.E7, z6cVar);
                this.e = d7c.u0(d7c.F7, z6cVar);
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
        this.J = f8c.b;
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
            int i = d7c.j8[d(j)];
            z6c z6cVar = this.z;
            this.d = d7c.u0(i, z6cVar);
            this.e = d7c.u0(d7c.k8[d(j)], z6cVar);
            this.C = d(j);
            this.D = this.d;
            this.E = this.e;
            this.B = true;
            this.F = f8c.b;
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

    public final void k(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            q((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            p((TLRPC.Chat) tLObject);
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            m((TLRPC.ChatInvite) tLObject);
        }
    }

    public final void l(TLRPC.Chat chat) {
        p(chat);
    }

    public final void m(TLRPC.ChatInvite chatInvite) {
        Integer num;
        String str = chatInvite.title;
        TLRPC.Chat chat = chatInvite.chat;
        if (chat != null && chat.color != null) {
            num = Integer.valueOf(fh2.F(chat));
        } else {
            num = null;
        }
        j(0L, str, null, num);
    }

    public final void n(TLRPC.User user) {
        q(user);
    }

    public final void o(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            q((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            p((TLRPC.Chat) tLObject);
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            m((TLRPC.ChatInvite) tLObject);
        }
    }

    public final void p(TLRPC.Chat chat) {
        Integer num;
        if (chat != null) {
            long j = chat.id;
            String str = chat.title;
            if (chat.color != null) {
                num = Integer.valueOf(fh2.F(chat));
            } else {
                num = null;
            }
            j(j, str, null, num);
        }
    }

    public final void q(TLRPC.User user) {
        Integer num;
        if (user != null) {
            long j = user.id;
            String str = user.first_name;
            String str2 = user.last_name;
            if (user.color != null) {
                num = Integer.valueOf(lvc.f(user));
            } else {
                num = null;
            }
            j(j, str, str2, num);
            this.m = lvc.z(user);
        }
    }

    public final void r(int i) {
        gd5 gd5Var = this.f;
        if (gd5Var != null) {
            this.b = false;
            this.c = true;
        } else {
            this.b = true;
            this.c = false;
        }
        int[][] iArr = L;
        z6c z6cVar = this.z;
        if (i >= 14) {
            cq7 w1 = cq7.w1(yuc.w0);
            tp7 tp7Var = w1.K3;
            if (tp7Var != null && tp7Var.d(i) != null) {
                int f = w1.K3.d(i).f();
                if (this.f != null) {
                    int[] iArr2 = iArr[e(f)];
                    this.f.d(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                    return;
                }
                this.d = d7c.u0(d7c.j8[e(f)], z6cVar);
                this.e = d7c.u0(d7c.k8[e(f)], z6cVar);
            } else if (this.f != null) {
                int[] iArr3 = iArr[d(i)];
                this.f.d(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
            } else {
                long j = i;
                this.d = d7c.u0(d7c.j8[d(j)], z6cVar);
                this.e = d7c.u0(d7c.k8[d(j)], z6cVar);
            }
        } else if (gd5Var != null) {
            int[] iArr4 = iArr[d(i)];
            this.f.d(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
        } else {
            long j2 = i;
            this.d = d7c.u0(d7c.j8[d(j2)], z6cVar);
            this.e = d7c.u0(d7c.k8[d(j2)], z6cVar);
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

    public le0(int i, TLRPC.User user) {
        this((z6c) null);
        this.l = false;
        if (user != null) {
            j(user.id, user.first_name, user.last_name, null);
            this.m = lvc.z(user);
        }
    }

    public le0(TLRPC.Chat chat) {
        this((z6c) null);
        this.l = false;
        p(chat);
    }

    public le0() {
        this((z6c) null);
    }
}
