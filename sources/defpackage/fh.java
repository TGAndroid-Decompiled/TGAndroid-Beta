package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class fh implements ve, bl6, tz5, oc7, rc7, ys7, fy2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public fh(nl nlVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = nlVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((s1b) this.d).L0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        vyb vybVar = (vyb) this.d;
        i93 i93Var = (i93) obj;
        vybVar.h.getClass();
        byte[] t = zn2.t(i93Var.a, i93Var.c);
        te8 te8Var = vybVar.c;
        te8Var.L(t.length, t);
        vybVar.a.e(t.length, te8Var);
        long j = i93Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        cx4 cx4Var = vybVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (cx4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
        } else {
            long j3 = cx4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        vybVar.a.a(j2, this.c | 1, t.length, 0, null);
    }

    @Override
    public final void g(kx8 kx8Var, z97 z97Var) {
        kx8Var.p(((uc7) this.d).f(z97Var, kx8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        ol olVar = (ol) obj;
        olVar.j((nl) this.d, this.c, this.b);
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        long j;
        try {
            t06 a = z51.a((IBinder) this.d);
            r06 p = t06.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(l67.a(z97Var.c, bundle));
            }
            tq9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                ab7Var.t();
                i3 = ab7Var.t.l0();
                ab7Var.t();
                j = ab7Var.t.j();
            } else {
                j = this.b;
            }
            return ab7Var.o(z97Var, g, i3, j);
        } catch (RuntimeException e) {
            rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return kvg.b(e);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull c2 = kq7.w1(i2).c2(mfe.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str2 = c2.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            an.x1(editText);
                            dfVar.dismiss();
                            return;
                        }
                        c2.about = trim;
                        e38.f(i2).k(70, Long.valueOf(j), c2);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.about = trim;
                    e38.e().k(302, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new cj2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull P0 = kq7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str3 = P0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            an.x1(editText);
                            dfVar.dismiss();
                            return;
                        }
                        P0.about = obj2;
                        e38 f = e38.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, P0, 0, bool, bool);
                    }
                    e38.e().k(302, 2, Long.valueOf(j));
                    kq7 w1 = kq7.w1(i2);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = w1.n1(-j2);
                    tLMethod2.about = obj2;
                    w1.getConnectionsManager().sendRequest(tLMethod2, new qi5(w1, P0, obj2, (byte) 23), 64);
                }
                dfVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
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

    @Override
    public final void y(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh.y(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public fh(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public fh(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public fh(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
