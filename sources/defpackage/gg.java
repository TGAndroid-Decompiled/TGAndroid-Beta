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
public final class gg implements wd, yj6, uy5, jb7, mb7, qr7, kx2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public gg(int i, long j, ug7 ug7Var) {
        this.a = (byte) 8;
        this.c = i;
        this.d = ug7Var;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((m0b) this.d).K0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        zwb zwbVar = (zwb) this.d;
        n83 n83Var = (n83) obj;
        zwbVar.h.getClass();
        byte[] s = en2.s(n83Var.a, n83Var.c);
        jd8 jd8Var = zwbVar.c;
        jd8Var.L(s.length, s);
        zwbVar.a.e(s.length, jd8Var);
        long j = n83Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        ew4 ew4Var = zwbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (ew4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
        } else {
            long j3 = ew4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        zwbVar.a.a(j2, this.c | 1, s.length, 0, null);
    }

    public final void b(String str) {
        ug7 ug7Var = (ug7) this.d;
        long j = this.b;
        if (d0d.a(ug7Var, j)) {
            String str2 = j + "|" + ep7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(ug7Var.k.videoSpeechLanguage)) {
                return;
            }
            ug7Var.k.videoSpeechLanguage = str2;
            sr7.a0(this.c).c2(ug7.B0(ug7Var.k), ug7Var.k);
        }
    }

    @Override
    public final void g(cw8 cw8Var, v87 v87Var) {
        cw8Var.p(((pb7) this.d).f(v87Var, cw8Var, this.c), this.b);
    }

    @Override
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        long j;
        try {
            uz5 a = f51.a((IBinder) this.d);
            sz5 p = uz5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(g57.a(v87Var.c, bundle));
            }
            hp9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                w97Var.t();
                i3 = w97Var.t.l0();
                w97Var.t();
                j = w97Var.t.k();
            } else {
                j = this.b;
            }
            return w97Var.o(v87Var, g, i3, j);
        } catch (RuntimeException e) {
            v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return l9f.b(e);
        }
    }

    @Override
    public final void invoke(Object obj) {
        qk qkVar = (qk) obj;
        qkVar.m((pk) this.d, this.c, this.b);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = ep7.s1(i2).Y1(ztc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str2 = Y1.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            cm.w1(editText);
                            eeVar.dismiss();
                            return;
                        }
                        Y1.about = trim;
                        v18.f(i2).k(70, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    v18.e().k(298, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new hi2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ep7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            cm.w1(editText);
                            eeVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        v18 f = v18.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    v18.e().k(298, 2, Long.valueOf(j));
                    ep7 s1 = ep7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new sh5(s1, N0, obj2, (byte) 23), 64);
                }
                eeVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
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
    public final void u(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg.u(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public gg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public gg(pk pkVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = pkVar;
        this.c = i;
        this.b = j;
    }

    public gg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public gg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }
}
