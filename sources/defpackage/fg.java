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
public final class fg implements vd, gf6, ku5, w67, z67, cn7, cw2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public fg(ok okVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = okVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((kua) this.d).L0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        grb grbVar = (grb) this.d;
        f73 f73Var = (f73) obj;
        grbVar.h.getClass();
        byte[] l3 = llf.l3(f73Var.a, f73Var.c);
        m88 m88Var = grbVar.c;
        m88Var.L(l3.length, l3);
        grbVar.a.e(l3.length, m88Var);
        long j = f73Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        is4 is4Var = grbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (is4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            vaf.p(z);
        } else {
            long j3 = is4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        grbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void g(br8 br8Var, g47 g47Var) {
        br8Var.p(((c77) this.d).f(g47Var, br8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        pkVar.n((ok) this.d, this.c, this.b);
    }

    @Override
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        long j;
        try {
            lv5 a = l41.a((IBinder) this.d);
            iv5 p = lv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(p07.a(g47Var.c, bundle));
            }
            gk9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                i57Var.t();
                i3 = i57Var.t.l0();
                i57Var.t();
                j = i57Var.t.k();
            } else {
                j = this.b;
            }
            return i57Var.o(g47Var, f, i3, j);
        } catch (RuntimeException e) {
            rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return v1f.b(e);
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull a2 = pk7.u1(i2).a2(znc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (a2 != null) {
                        String str2 = a2.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            bm.x1(editText);
                            deVar.dismiss();
                            return;
                        }
                        a2.about = trim;
                        xw7.f(i2).k(70, Long.valueOf(j), a2);
                    }
                    TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                    tLMethod_account_updateProfile.about = trim;
                    xw7.e().k(301, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new eh2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = pk7.u1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            bm.x1(editText);
                            deVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        xw7 f = xw7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    xw7.e().k(301, 2, Long.valueOf(j));
                    pk7 u1 = pk7.u1(i2);
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = u1.l1(-j2);
                    tLMethod_messages_editChatAbout.about = obj2;
                    u1.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new jd5(u1, N0, obj2, (byte) 23), 64);
                }
                deVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = pk7.u1(znc.t0).Z3.edit();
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
    public final void w(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg.w(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public fg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public fg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public fg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
