package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class tf implements nd, kc6, qr5, u37, x37, yj7, kv2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public tf(ck ckVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = ckVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((bqa) this.d).J0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        cmb cmbVar = (cmb) this.d;
        o63 o63Var = (o63) obj;
        cmbVar.h.getClass();
        byte[] l3 = fff.l3(o63Var.a, o63Var.c);
        l48 l48Var = cmbVar.c;
        l48Var.L(l3.length, l3);
        cmbVar.a.e(l3.length, l48Var);
        long j = o63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        mr4 mr4Var = cmbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (mr4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
        } else {
            long j3 = mr4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        cmbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void b0(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.b0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void d(bn8 bn8Var, f17 f17Var) {
        bn8Var.p(((a47) this.d).f(f17Var, bn8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        dk dkVar = (dk) obj;
        dkVar.n((ck) this.d, this.c, this.b);
    }

    @Override
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        long j;
        try {
            rs5 a = e41.a((IBinder) this.d);
            os5 p = rs5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(nx6.a(f17Var.c, bundle));
            }
            yf9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                g27Var.t();
                i3 = g27Var.t.l0();
                g27Var.t();
                j = g27Var.t.k();
            } else {
                j = this.b;
            }
            return g27Var.o(f17Var, f, i3, j);
        } catch (RuntimeException e) {
            qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return tve.b(e);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = kh7.s1(i2).Y1(nic.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str2 = Y1.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            pl.v1(editText);
                            qdVar.dismiss();
                            return;
                        }
                        Y1.about = trim;
                        rt7.f(i2).k(70, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    rt7.e().k(298, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = kh7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            pl.v1(editText);
                            qdVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        rt7 f = rt7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    rt7.e().k(298, 2, Long.valueOf(j));
                    kh7 s1 = kh7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new oa5(s1, N0, obj2, (byte) 20), 64);
                }
                qdVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = kh7.s1(nic.t0).Z3.edit();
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

    public tf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public tf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public tf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
