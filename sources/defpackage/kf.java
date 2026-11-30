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
public final class kf implements ed, e96, no5, q07, t07, pg7, xt2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public kf(tj tjVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = tjVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((sla) this.d).F0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        jhb jhbVar = (jhb) this.d;
        y43 y43Var = (y43) obj;
        jhbVar.h.getClass();
        byte[] l3 = w9f.l3(y43Var.a, y43Var.c);
        b08 b08Var = jhbVar.c;
        b08Var.L(l3.length, l3);
        jhbVar.a.e(l3.length, b08Var);
        long j = y43Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        ip4 ip4Var = jhbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (ip4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
        } else {
            long j3 = ip4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        jhbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void d(qi8 qi8Var, by6 by6Var) {
        qi8Var.p(((w07) this.d).f(by6Var, qi8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        ujVar.n((tj) this.d, this.c, this.b);
    }

    @Override
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        long j;
        try {
            op5 a = g31.a((IBinder) this.d);
            lp5 p = op5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(ju6.a(by6Var.c, bundle));
            }
            rb9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                cz6Var.t();
                i3 = cz6Var.t.l0();
                cz6Var.t();
                j = cz6Var.t.k();
            } else {
                j = this.b;
            }
            return cz6Var.o(by6Var, f, i3, j);
        } catch (RuntimeException e) {
            bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return cqe.b(e);
        }
    }

    @Override
    public final void v(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf.v(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = ce7.s1(i2).Y1(pdc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str2 = Y1.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            gl.u1(editText);
                            hdVar.dismiss();
                            return;
                        }
                        Y1.about = trim;
                        ep7.f(i2).k(68, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ep7.e().k(296, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new gf2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ce7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            gl.u1(editText);
                            hdVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        ep7 f = ep7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(31, N0, 0, bool, bool);
                    }
                    ep7.e().k(296, 2, Long.valueOf(j));
                    ce7 s1 = ce7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new j75(s1, N0, obj2, (byte) 20), 64);
                }
                hdVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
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

    public kf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public kf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public kf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }
}
