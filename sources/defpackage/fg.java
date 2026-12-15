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
public final class fg implements vd, pe6, vt5, n57, q57, ul7, ew2 {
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
        ((nsa) this.d).J0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        nob nobVar = (nob) this.d;
        k73 k73Var = (k73) obj;
        nobVar.h.getClass();
        byte[] l3 = ohf.l3(k73Var.a, k73Var.c);
        p68 p68Var = nobVar.c;
        p68Var.L(l3.length, l3);
        nobVar.a.e(l3.length, p68Var);
        long j = k73Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        fs4 fs4Var = nobVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (fs4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            a7f.p(z);
        } else {
            long j3 = fs4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        nobVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override
    public final void f(fp8 fp8Var, x27 x27Var) {
        fp8Var.p(((t57) this.d).f(x27Var, fp8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        pkVar.n((ok) this.d, this.c, this.b);
    }

    @Override
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        long j;
        try {
            wu5 a = o41.a((IBinder) this.d);
            tu5 p = wu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(hz6.a(x27Var.c, bundle));
            }
            fi9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                a47Var.t();
                i3 = a47Var.t.l0();
                a47Var.t();
                j = a47Var.t.n();
            } else {
                j = this.b;
            }
            return a47Var.o(x27Var, f, i3, j);
        } catch (RuntimeException e) {
            zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return dye.b(e);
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
                    TLRPC.UserFull Y1 = ij7.s1(i2).Y1(wkc.h(i2).e());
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
                        ov7.f(i2).k(70, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ov7.e().k(298, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ij7.s1(i2).N0(j2);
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
                        ov7 f = ov7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    ov7.e().k(298, 2, Long.valueOf(j));
                    ij7 s1 = ij7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new uc5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ij7.s1(wkc.t0).Z3.edit();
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
