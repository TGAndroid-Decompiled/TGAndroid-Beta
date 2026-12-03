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
public final class tf implements nd, ac6, jr5, k37, n37, nj7, lv2 {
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
    public final void E(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.E(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void a(String str) {
        ((uoa) this.d).J0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        pkb pkbVar = (pkb) this.d;
        p63 p63Var = (p63) obj;
        pkbVar.h.getClass();
        byte[] l3 = qdf.l3(p63Var.a, p63Var.c);
        d38 d38Var = pkbVar.c;
        d38Var.L(l3.length, l3);
        pkbVar.a.e(l3.length, d38Var);
        long j = p63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        er4 er4Var = pkbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (er4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        } else {
            long j3 = er4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        pkbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void e(ul8 ul8Var, u07 u07Var) {
        ul8Var.p(((q37) this.d).f(u07Var, ul8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        dk dkVar = (dk) obj;
        dkVar.n((ck) this.d, this.c, this.b);
    }

    @Override
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        long j;
        try {
            ks5 a = e41.a((IBinder) this.d);
            hs5 p = ks5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(dx6.a(u07Var.c, bundle));
            }
            te9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                w17Var.t();
                i3 = w17Var.t.l0();
                w17Var.t();
                j = w17Var.t.k();
            } else {
                j = this.b;
            }
            return w17Var.o(u07Var, f, i3, j);
        } catch (RuntimeException e) {
            amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return due.b(e);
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
                    TLRPC.UserFull Y1 = ah7.s1(i2).Y1(ygc.h(i2).e());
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
                        es7.f(i2).k(68, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    es7.e().k(296, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new og2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ah7.s1(i2).N0(j2);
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
                        es7 f = es7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(31, N0, 0, bool, bool);
                    }
                    es7.e().k(296, 2, Long.valueOf(j));
                    ah7 s1 = ah7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ga5(s1, N0, obj2, (byte) 20), 64);
                }
                qdVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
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
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
