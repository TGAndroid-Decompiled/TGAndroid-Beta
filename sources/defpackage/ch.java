package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ch implements re, we6, du5, r57, u57, vl7, nv2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public ch(al alVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = alVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void A(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch.A(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void a(String str) {
        ((uqa) this.d).M0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        ymb ymbVar = (ymb) this.d;
        m63 m63Var = (m63) obj;
        ymbVar.h.getClass();
        byte[] g = gn7.g(m63Var.a, m63Var.c);
        z68 z68Var = ymbVar.c;
        z68Var.L(g.length, g);
        ymbVar.a.e(g.length, z68Var);
        long j = m63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        dt4 dt4Var = ymbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (dt4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
        } else {
            long j3 = dt4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        ymbVar.a.a(j2, this.c | 1, g.length, 0, null);
    }

    @Override
    public final void d(ap8 ap8Var, c37 c37Var) {
        ap8Var.p(((x57) this.d).f(c37Var, ap8Var, this.c), this.b);
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        long j;
        try {
            dv5 a = w41.a((IBinder) this.d);
            bv5 p = dv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(nz6.a(c37Var.c, bundle));
            }
            oh9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                d47Var.t();
                i3 = d47Var.t.l0();
                d47Var.t();
                j = d47Var.t.k();
            } else {
                j = this.b;
            }
            return d47Var.o(c37Var, g, i3, j);
        } catch (RuntimeException e) {
            cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return bmh.b(e);
        }
    }

    @Override
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        blVar.d((al) this.d, this.c, this.b);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    rzc c2 = gj7.w1(i2).c2(b6f.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str2 = c2.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            nm.x1(editText);
                            zeVar.dismiss();
                            return;
                        }
                        c2.about = trim;
                        yv7.f(i2).k(70, Long.valueOf(j), c2);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.about = trim;
                    yv7.e().k(302, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ag1((byte) 2), 2);
                } else {
                    long j2 = -j;
                    vub P0 = gj7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str3 = P0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            nm.x1(editText);
                            zeVar.dismiss();
                            return;
                        }
                        P0.about = obj2;
                        yv7 f = yv7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, P0, 0, bool, bool);
                    }
                    yv7.e().k(302, 2, Long.valueOf(j));
                    gj7 w1 = gj7.w1(i2);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = w1.n1(-j2);
                    tLMethod2.about = obj2;
                    w1.getConnectionsManager().sendRequest(tLMethod2, new me5(w1, P0, obj2, (byte) 20), 64);
                }
                zeVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = gj7.w1(b6f.w0).c4.edit();
                if (j != 0) {
                    edit.putInt("color_" + j, 0);
                } else if (i2 == 1) {
                    edit.putInt("MessagesLed", 0);
                } else if (i2 == 0) {
                    edit.putInt("GroupLed", 0);
                } else if (i2 == 3) {
                    edit.putInt("StoriesLed", 0);
                } else if (i2 != 5 && i2 != 4) {
                    edit.putInt("ChannelLed", 0);
                } else {
                    edit.putInt("ReactionsLed", 0);
                }
                edit.commit();
                runnable.run();
                return;
        }
    }

    public ch(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public ch(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public ch(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
