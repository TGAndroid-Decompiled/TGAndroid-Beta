package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class eh implements te, mb6, xq5, c37, f37, ui7, zt2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public eh(cl clVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = clVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void T(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh.T(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void a(String str) {
        ((tla) this.d).M0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        vhb vhbVar = (vhb) this.d;
        y43 y43Var = (y43) obj;
        vhbVar.h.getClass();
        byte[] T = fk7.T(y43Var.a, y43Var.c);
        h48 h48Var = vhbVar.c;
        h48Var.L(T.length, T);
        vhbVar.a.e(T.length, h48Var);
        long j = y43Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        qq4 qq4Var = vhbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (qq4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
        } else {
            long j3 = qq4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        vhbVar.a.a(j2, this.c | 1, T.length, 0, null);
    }

    @Override
    public final void g(yl8 yl8Var, l07 l07Var) {
        yl8Var.p(((i37) this.d).f(l07Var, yl8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        dl dlVar = (dl) obj;
        dlVar.c((cl) this.d, this.c, this.b);
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        long j;
        try {
            vr5 a = l41.a((IBinder) this.d);
            tr5 p = vr5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(ww6.a(l07Var.c, bundle));
            }
            wd9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                n17Var.t();
                i3 = n17Var.t.l0();
                n17Var.t();
                j = n17Var.t.k();
            } else {
                j = this.b;
            }
            return n17Var.o(l07Var, g, i3, j);
        } catch (RuntimeException e) {
            log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return hyh.b(e);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    t8d c2 = gg7.w1(i2).c2(zhf.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str2 = c2.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            pm.x1(editText);
                            bfVar.dismiss();
                            return;
                        }
                        c2.about = trim;
                        ws7.f(i2).k(70, Long.valueOf(j), c2);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.about = trim;
                    ws7.e().k(302, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new mf1((byte) 2), 2);
                } else {
                    long j2 = -j;
                    lqb P0 = gg7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str3 = P0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            pm.x1(editText);
                            bfVar.dismiss();
                            return;
                        }
                        P0.about = obj2;
                        ws7 f = ws7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, P0, 0, bool, bool);
                    }
                    ws7.e().k(302, 2, Long.valueOf(j));
                    gg7 w1 = gg7.w1(i2);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = w1.n1(-j2);
                    tLMethod2.about = obj2;
                    w1.getConnectionsManager().sendRequest(tLMethod2, new ub5(w1, P0, obj2, (byte) 23), 64);
                }
                bfVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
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

    public eh(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public eh(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public eh(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
