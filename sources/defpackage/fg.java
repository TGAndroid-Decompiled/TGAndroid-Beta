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
public final class fg implements vd, ud6, bt5, e57, h57, kl7, uv2 {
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
        ((kra) this.d).J0(this.c, str, this.b);
    }

    @Override
    public final void a0(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg.a0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        gnb gnbVar = (gnb) this.d;
        y63 y63Var = (y63) obj;
        gnbVar.h.getClass();
        byte[] k3 = egf.k3(y63Var.a, y63Var.c);
        z58 z58Var = gnbVar.c;
        z58Var.L(k3.length, k3);
        gnbVar.a.e(k3.length, z58Var);
        long j = y63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        ur4 ur4Var = gnbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (ur4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
        } else {
            long j3 = ur4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        gnbVar.a.a(j2, this.c | 1, k3.length, 0, null);
    }

    @Override
    public final void f(po8 po8Var, p27 p27Var) {
        po8Var.p(((k57) this.d).f(p27Var, po8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        pkVar.n((ok) this.d, this.c, this.b);
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = xi7.s1(i2).Y1(njc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str2 = Y1.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            return;
                        }
                        Y1.about = trim;
                        dv7.f(i2).k(70, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    dv7.e().k(298, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new wg2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = xi7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        dv7 f = dv7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    dv7.e().k(298, 2, Long.valueOf(j));
                    xi7 s1 = xi7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zb5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = xi7.s1(njc.t0).Z3.edit();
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
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        long j;
        try {
            cu5 a = o41.a((IBinder) this.d);
            zt5 p = cu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(yy6.a(p27Var.c, bundle));
            }
            mh9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                q37Var.t();
                i3 = q37Var.t.l0();
                q37Var.t();
                j = q37Var.t.k();
            } else {
                j = this.b;
            }
            return q37Var.o(p27Var, f, i3, j);
        } catch (RuntimeException e) {
            ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return rwe.b(e);
        }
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
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
