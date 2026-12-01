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
public final class kf implements ed, fb6, oq5, q27, t27, ti7, ru2 {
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
        ((eoa) this.d).F0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        vjb vjbVar = (vjb) this.d;
        v53 v53Var = (v53) obj;
        vjbVar.h.getClass();
        byte[] l3 = qcf.l3(v53Var.a, v53Var.c);
        m28 m28Var = vjbVar.c;
        m28Var.L(l3.length, l3);
        vjbVar.a.e(l3.length, m28Var);
        long j = v53Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        kq4 kq4Var = vjbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (kq4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
        } else {
            long j3 = kq4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        vjbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void b0(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf.b0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    @Override
    public final void f(cl8 cl8Var, b07 b07Var) {
        cl8Var.p(((w27) this.d).f(b07Var, cl8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        ujVar.n((tj) this.d, this.c, this.b);
    }

    @Override
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        long j;
        try {
            pr5 a = r31.a((IBinder) this.d);
            mr5 p = pr5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(jw6.a(b07Var.c, bundle));
            }
            ce9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                c17Var.t();
                i3 = c17Var.t.l0();
                c17Var.t();
                j = c17Var.t.k();
            } else {
                j = this.b;
            }
            return c17Var.o(b07Var, f, i3, j);
        } catch (RuntimeException e) {
            ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return ete.b(e);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = fg7.s1(i2).Y1(bgc.h(i2).e());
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
                        nr7.f(i2).k(68, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    nr7.e().k(296, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ag2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = fg7.s1(i2).N0(j2);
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
                        nr7 f = nr7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(31, N0, 0, bool, bool);
                    }
                    nr7.e().k(296, 2, Long.valueOf(j));
                    fg7 s1 = fg7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new l95(s1, N0, obj2, (byte) 20), 64);
                }
                hdVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = fg7.s1(bgc.t0).X3.edit();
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
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
