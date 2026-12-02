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
public final class sf implements md, zb6, ir5, j37, m37, nj7, kv2 {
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
        ((uoa) this.d).F0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        pkb pkbVar = (pkb) this.d;
        o63 o63Var = (o63) obj;
        pkbVar.h.getClass();
        byte[] l3 = rdf.l3(o63Var.a, o63Var.c);
        d38 d38Var = pkbVar.c;
        d38Var.L(l3.length, l3);
        pkbVar.a.e(l3.length, d38Var);
        long j = o63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        dr4 dr4Var = pkbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (dr4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
        } else {
            long j3 = dr4Var.y;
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
        ul8Var.p(((p37) this.d).f(u07Var, ul8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        ckVar.n((bk) this.d, this.c, this.b);
    }

    @Override
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        long j;
        try {
            js5 a = d41.a((IBinder) this.d);
            gs5 p = js5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(cx6.a(u07Var.c, bundle));
            }
            te9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                v17Var.t();
                i3 = v17Var.t.l0();
                v17Var.t();
                j = v17Var.t.k();
            } else {
                j = this.b;
            }
            return v17Var.o(u07Var, f, i3, j);
        } catch (RuntimeException e) {
            bmd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return eue.b(e);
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
                    TLRPC.UserFull Y1 = zg7.s1(i2).Y1(ygc.h(i2).e());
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
                        es7.f(i2).k(68, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    es7.e().k(296, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = zg7.s1(i2).N0(j2);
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
                        es7 f = es7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(31, N0, 0, bool, bool);
                    }
                    es7.e().k(296, 2, Long.valueOf(j));
                    zg7 s1 = zg7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new fa5(s1, N0, obj2, (byte) 20), 64);
                }
                pdVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = zg7.s1(ygc.t0).X3.edit();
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
