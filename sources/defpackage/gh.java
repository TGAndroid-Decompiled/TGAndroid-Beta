package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.tlgen.TLMethod_messages_editChatAbout;
public final class gh implements we, fl6, xz5, hc7, kc7, os7, ly2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public gh(pl plVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = plVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((a1b) this.d).L0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        vxb vxbVar = (vxb) this.d;
        p93 p93Var = (p93) obj;
        vxbVar.h.getClass();
        byte[] u = fo2.u(p93Var.a, p93Var.c);
        yd8 yd8Var = vxbVar.c;
        yd8Var.L(u.length, u);
        vxbVar.a.e(u.length, yd8Var);
        long j = p93Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        gx4 gx4Var = vxbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (gx4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
        } else {
            long j3 = gx4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        vxbVar.a.a(j2, this.c | 1, u.length, 0, null);
    }

    @Override
    public final void f(pw8 pw8Var, s97 s97Var) {
        pw8Var.p(((nc7) this.d).f(s97Var, pw8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        ql qlVar = (ql) obj;
        qlVar.k((pl) this.d, this.c, this.b);
    }

    @Override
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        long j;
        try {
            x06 a = d61.a((IBinder) this.d);
            v06 p = x06.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(d67.a(s97Var.c, bundle));
            }
            zp9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                ta7Var.t();
                i3 = ta7Var.t.l0();
                ta7Var.t();
                j = ta7Var.t.k();
            } else {
                j = this.b;
            }
            return ta7Var.o(s97Var, g, i3, j);
        } catch (RuntimeException e) {
            b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return vaf.b(e);
        }
    }

    @Override
    public final void s(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh.s(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull c2 = cq7.w1(i2).c2(yuc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str2 = c2.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            cn.x1(editText);
                            efVar.dismiss();
                            return;
                        }
                        c2.about = trim;
                        v28.f(i2).k(70, Long.valueOf(j), c2);
                    }
                    TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                    tLMethod_account_updateProfile.about = trim;
                    v28.e().k(302, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new jj2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull P0 = cq7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str3 = P0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            cn.x1(editText);
                            efVar.dismiss();
                            return;
                        }
                        P0.about = obj2;
                        v28 f = v28.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, P0, 0, bool, bool);
                    }
                    v28.e().k(302, 2, Long.valueOf(j));
                    cq7 w1 = cq7.w1(i2);
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = w1.n1(-j2);
                    tLMethod_messages_editChatAbout.about = obj2;
                    w1.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new vi5(w1, P0, obj2, (byte) 20), 64);
                }
                efVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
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

    public gh(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public gh(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public gh(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
