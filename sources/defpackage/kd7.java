package defpackage;

import android.os.Build;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class kd7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public kd7(ov1 ov1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = ov1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.a():void");
    }

    private final void b() {
        ta2 ta2Var = (ta2) this.c;
        va2 va2Var = ta2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, va2Var.o2, va2Var.getContext());
        String M0 = ue6.M0(2131743319, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131743320, null);
        alertDialog$Builder.j(ue6.M0(2131747550, null), new ah(ta2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        lb2 lb2Var = (lb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        pb2 pb2Var = lb2Var.y.d;
        pb2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            pb2Var.Q = true;
            pb2Var.getMessagesController().q5(chat.id, 0L, false, false, false, new jb2(lb2Var, (byte) 1), new kb2(lb2Var, chat, (byte) 3));
        }
    }

    private final void d() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        yk3 yk3Var = ((pk3) this.c).b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i2 >= size) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null) {
                lt7 notificationsController = yk3Var.getNotificationsController();
                long j = dialog.id;
                if (z) {
                    i = 3;
                } else {
                    i = 4;
                }
                notificationsController.T(j, i, 0L);
                i3++;
            }
            i2++;
        }
        o21 o21Var = new o21(yk3Var.getParentActivity(), null);
        TextView textView = o21Var.b;
        if (z) {
            G = ue6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = ue6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            o21Var.h(2131624054, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            o21Var.h(2131624060, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        h31.g(yk3Var, o21Var, 1500).j();
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.e():void");
    }

    private final void f() {
        kf4 kf4Var;
        ud4 ud4Var = (ud4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            kf4Var = (kf4) ud4Var.h.get(str);
        } else {
            kf4Var = (kf4) ud4Var.n.get(str);
        }
        ud4Var.y.remove(str);
        if (kf4Var != null) {
            ud4Var.n.remove(str);
            ud4Var.e.remove(kf4Var);
            ud4Var.f.remove(kf4Var);
            if (kf4Var.m != 3) {
                kf4Var.m = (byte) 2;
                Utilities.d.c(new gf4(kf4Var, (byte) 1));
                String str2 = kf4Var.l;
                if (str2 == null) {
                    Set set = d70.a;
                } else {
                    d70.a.remove(str2);
                }
                kf4Var.o.a();
                kf4Var.b();
            }
        }
    }

    private final void g() {
        ((op4) this.c).U0((lp4) this.d, !this.b);
    }

    private final void h() {
        xv4 xv4Var = (xv4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = xv4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            xv4Var.h = messages_botresults.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < messages_botresults.results.size(); i++) {
                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i);
                TLRPC.Document document = botInlineResult.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = botInlineResult.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (botInlineResult.content != null) {
                        arrayList.add(botInlineResult);
                    }
                }
            }
            xv4Var.d = false;
            xv4Var.F(false);
            xv4Var.f();
        }
    }

    private final void i() {
        n65 n65Var = (n65) this.c;
        u02 u02Var = (u02) this.d;
        boolean z = this.b;
        if (!n65Var.b) {
            try {
                if (u02Var.b == ((i65) u02Var.c).l()) {
                    wte.b = n65Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        n65Var.e = launchActivity;
                        try {
                            if (z) {
                                n65Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                n65Var.d();
                            } else {
                                n65Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            n65Var.a();
                            return;
                        }
                    }
                    n65Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                n65Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                zd4.g(e2, true);
                n65Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void j() {
        kd5 kd5Var = (kd5) this.c;
        kd5 kd5Var2 = (kd5) this.d;
        if (this.b) {
            kd5Var.y.removeView(kd5Var2);
        }
        kd5Var2.setVisibility(8);
        kd5Var.A0 = null;
    }

    private final void k() {
        hq5 hq5Var = (hq5) this.c;
        ImageReceiver imageReceiver = (ImageReceiver) this.d;
        int i = 0;
        while (true) {
            int i2 = 3;
            if (i < 3) {
                if (i <= 0 || this.b) {
                    if (i == 0) {
                        i2 = 1;
                    } else if (i == 1) {
                        i2 = 0;
                    }
                    int A = imageReceiver.A(i2);
                    if (A != 0) {
                        if (i == 0) {
                            HashMap hashMap = hq5Var.l;
                            SparseArray sparseArray = hq5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                fq5 fq5Var = (fq5) hashMap.get(str);
                                if (fq5Var != null) {
                                    ArrayList arrayList = fq5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        fq5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        vp5 vp5Var = (vp5) hq5Var.k.get(A);
                        if (vp5Var != null) {
                            vp5Var.b(imageReceiver);
                        }
                    }
                    i++;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void l() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        languageSelectActivity.getClass();
        ((hd) this.d).dismiss();
        if (!this.b) {
            gl.e3(new l26(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void m() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void n() {
        wh0 wh0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        wh0 wh0Var2 = (wh0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        zh0 e = zh0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            wh0Var = new wh0(str2, i, e.c);
        } else {
            wh0Var = null;
        }
        if (wh0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!zh0.e().j) {
                if (this.b || wh0Var2 == null || (sja.R(wh0Var.b, wh0Var2.b) && wh0Var.a > wh0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new jfc(launchActivity, wh0Var).show();
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.run():void");
    }

    public kd7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public kd7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
