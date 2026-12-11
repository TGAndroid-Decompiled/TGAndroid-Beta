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
public final class eg implements ud, td6, at5, s47, v47, xk7, sv2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public eg(nk nkVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = nkVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((era) this.d).J0(this.c, str, this.b);
    }

    @Override
    public final void a0(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg.a0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        cnb cnbVar = (cnb) this.d;
        w63 w63Var = (w63) obj;
        cnbVar.h.getClass();
        byte[] l3 = wff.l3(w63Var.a, w63Var.c);
        o58 o58Var = cnbVar.c;
        o58Var.L(l3.length, l3);
        cnbVar.a.e(l3.length, o58Var);
        long j = w63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        sr4 sr4Var = cnbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (sr4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
        } else {
            long j3 = sr4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        cnbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void f(fo8 fo8Var, d27 d27Var) {
        fo8Var.p(((y47) this.d).f(d27Var, fo8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        ok okVar = (ok) obj;
        okVar.n((nk) this.d, this.c, this.b);
    }

    @Override
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        long j;
        try {
            bu5 a = o41.a((IBinder) this.d);
            yt5 p = bu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(my6.a(d27Var.c, bundle));
            }
            dh9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                e37Var.t();
                i3 = e37Var.t.l0();
                e37Var.t();
                j = e37Var.t.k();
            } else {
                j = this.b;
            }
            return e37Var.o(d27Var, f, i3, j);
        } catch (RuntimeException e) {
            hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return jwe.b(e);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = li7.s1(i2).Y1(djc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str2 = Y1.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            am.w1(editText);
                            ceVar.dismiss();
                            return;
                        }
                        Y1.about = trim;
                        ru7.f(i2).k(70, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ru7.e().k(298, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new vg2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = li7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            am.w1(editText);
                            ceVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        ru7 f = ru7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    ru7.e().k(298, 2, Long.valueOf(j));
                    li7 s1 = li7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zb5(s1, N0, obj2, (byte) 20), 64);
                }
                ceVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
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

    public eg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public eg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public eg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
