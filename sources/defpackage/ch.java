package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ch implements re, af6, fu5, z67, c77, an7, ov2 {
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
        ((nsa) this.d).M0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        gpb gpbVar = (gpb) this.d;
        n63 n63Var = (n63) obj;
        gpbVar.h.getClass();
        byte[] g = lo7.g(n63Var.a, n63Var.c);
        r88 r88Var = gpbVar.c;
        r88Var.L(g.length, g);
        gpbVar.a.e(g.length, r88Var);
        long j = n63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        et4 et4Var = gpbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (et4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
        } else {
            long j3 = et4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        gpbVar.a.a(j2, this.c | 1, g.length, 0, null);
    }

    @Override
    public final void d(sq8 sq8Var, j47 j47Var) {
        sq8Var.p(((f77) this.d).f(j47Var, sq8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        blVar.d((al) this.d, this.c, this.b);
    }

    @Override
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        long j;
        try {
            fv5 a = x41.a((IBinder) this.d);
            dv5 p = fv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(u07.a(j47Var.c, bundle));
            }
            gj9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                l57Var.t();
                i3 = l57Var.t.l0();
                l57Var.t();
                j = l57Var.t.k();
            } else {
                j = this.b;
            }
            return l57Var.o(j47Var, g, i3, j);
        } catch (RuntimeException e) {
            tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return uph.b(e);
        }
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
                    l2d c2 = mk7.w1(i2).c2(t9f.h(i2).e());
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
                        ex7.f(i2).k(70, Long.valueOf(j), c2);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.about = trim;
                    ex7.e().k(302, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new bg1((byte) 2), 2);
                } else {
                    long j2 = -j;
                    dxb P0 = mk7.w1(i2).P0(j2);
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
                        ex7 f = ex7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, P0, 0, bool, bool);
                    }
                    ex7.e().k(302, 2, Long.valueOf(j));
                    mk7 w1 = mk7.w1(i2);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = w1.n1(-j2);
                    tLMethod2.about = obj2;
                    w1.getConnectionsManager().sendRequest(tLMethod2, new oe5(w1, P0, obj2, (byte) 23), 64);
                }
                zeVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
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
