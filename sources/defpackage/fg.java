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
public final class fg implements vd, ue6, au5, t57, w57, am7, ew2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public fg(int i, long j, db7 db7Var) {
        this.a = (byte) 8;
        this.c = i;
        this.d = db7Var;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((tsa) this.d).J0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        zob zobVar = (zob) this.d;
        k73 k73Var = (k73) obj;
        zobVar.h.getClass();
        byte[] l3 = cif.l3(k73Var.a, k73Var.c);
        v68 v68Var = zobVar.c;
        v68Var.L(l3.length, l3);
        zobVar.a.e(l3.length, v68Var);
        long j = k73Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        is4 is4Var = zobVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (is4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
        } else {
            long j3 = is4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        zobVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    public final void b(String str) {
        db7 db7Var = (db7) this.d;
        long j = this.b;
        if (zpc.a(db7Var, j)) {
            String str2 = j + "|" + oj7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(db7Var.k.videoSpeechLanguage)) {
                return;
            }
            db7Var.k.videoSpeechLanguage = str2;
            cm7.a0(this.c).c2(db7.B0(db7Var.k), db7Var.k);
        }
    }

    @Override
    public final void f(lp8 lp8Var, d37 d37Var) {
        lp8Var.p(((z57) this.d).f(d37Var, lp8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        pkVar.n((ok) this.d, this.c, this.b);
    }

    @Override
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        long j;
        try {
            bv5 a = o41.a((IBinder) this.d);
            yu5 p = bv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(nz6.a(d37Var.c, bundle));
            }
            li9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                g47Var.t();
                i3 = g47Var.t.l0();
                g47Var.t();
                j = g47Var.t.n();
            } else {
                j = this.b;
            }
            return g47Var.o(d37Var, f, i3, j);
        } catch (RuntimeException e) {
            nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return rye.b(e);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = oj7.s1(i2).Y1(ilc.h(i2).e());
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
                        uv7.f(i2).k(70, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    uv7.e().k(298, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = oj7.s1(i2).N0(j2);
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
                        uv7 f = uv7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    uv7.e().k(298, 2, Long.valueOf(j));
                    oj7 s1 = oj7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zc5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = oj7.s1(ilc.t0).Z3.edit();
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
    public final void t(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg.t(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public fg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public fg(ok okVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = okVar;
        this.c = i;
        this.b = j;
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
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
