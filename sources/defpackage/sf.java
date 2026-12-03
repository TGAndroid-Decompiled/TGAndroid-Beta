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
public final class sf implements md, yb6, hr5, i37, l37, mj7, kv2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public sf(bk bkVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = bkVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void E(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf.E(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void a(String str) {
        ((toa) this.d).F0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        okb okbVar = (okb) this.d;
        o63 o63Var = (o63) obj;
        okbVar.h.getClass();
        byte[] l3 = qdf.l3(o63Var.a, o63Var.c);
        c38 c38Var = okbVar.c;
        c38Var.L(l3.length, l3);
        okbVar.a.e(l3.length, c38Var);
        long j = o63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        cr4 cr4Var = okbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (cr4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        } else {
            long j3 = cr4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        okbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void e(tl8 tl8Var, t07 t07Var) {
        tl8Var.p(((o37) this.d).f(t07Var, tl8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        ckVar.n((bk) this.d, this.c, this.b);
    }

    @Override
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        long j;
        try {
            is5 a = d41.a((IBinder) this.d);
            fs5 p = is5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(bx6.a(t07Var.c, bundle));
            }
            se9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                u17Var.t();
                i3 = u17Var.t.l0();
                u17Var.t();
                j = u17Var.t.k();
            } else {
                j = this.b;
            }
            return u17Var.o(t07Var, f, i3, j);
        } catch (RuntimeException e) {
            amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return due.b(e);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = yg7.s1(i2).Y1(xgc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str2 = Y1.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            ol.u1(editText);
                            pdVar.dismiss();
                            return;
                        }
                        Y1.about = trim;
                        ds7.f(i2).k(68, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ds7.e().k(296, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = yg7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            ol.u1(editText);
                            pdVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        ds7 f = ds7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(31, N0, 0, bool, bool);
                    }
                    ds7.e().k(296, 2, Long.valueOf(j));
                    yg7 s1 = yg7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ea5(s1, N0, obj2, (byte) 20), 64);
                }
                pdVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = yg7.s1(xgc.t0).X3.edit();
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

    public sf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public sf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public sf(Object obj, long j, int i, byte b) {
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
