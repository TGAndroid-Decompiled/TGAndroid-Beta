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
public final class ie7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ie7(cw1 cw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = cw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie7.a():void");
    }

    private final void b() {
        hb2 hb2Var = (hb2) this.c;
        jb2 jb2Var = hb2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.o2, jb2Var.getContext());
        String M0 = qf6.M0(2131743311, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131743312, null);
        alertDialog$Builder.j(qf6.M0(2131747545, null), new jh(hb2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        zb2 zb2Var = (zb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        dc2 dc2Var = zb2Var.y.d;
        dc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            dc2Var.Q = true;
            dc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new xb2(zb2Var, (byte) 1), new yb2(zb2Var, chat, (byte) 3));
        }
    }

    private final void d() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        sl3 sl3Var = ((jl3) this.c).b;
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
                fu7 notificationsController = sl3Var.getNotificationsController();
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
        b31 b31Var = new b31(sl3Var.getParentActivity(), null);
        TextView textView = b31Var.b;
        if (z) {
            G = qf6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = qf6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            b31Var.h(2131624054, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            b31Var.h(2131624060, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        u31.g(sl3Var, b31Var, 1500).j();
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie7.e():void");
    }

    private final void f() {
        hg4 hg4Var;
        qe4 qe4Var = (qe4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            hg4Var = (hg4) qe4Var.h.get(str);
        } else {
            hg4Var = (hg4) qe4Var.n.get(str);
        }
        qe4Var.y.remove(str);
        if (hg4Var != null) {
            qe4Var.n.remove(str);
            qe4Var.e.remove(hg4Var);
            qe4Var.f.remove(hg4Var);
            if (hg4Var.m != 3) {
                hg4Var.m = (byte) 2;
                Utilities.d.b(new dg4(hg4Var, (byte) 1));
                String str2 = hg4Var.l;
                if (str2 == null) {
                    Set set = r70.a;
                } else {
                    r70.a.remove(str2);
                }
                hg4Var.o.a();
                hg4Var.b();
            }
        }
    }

    private final void g() {
        ((jq4) this.c).U0((gq4) this.d, !this.b);
    }

    private final void h() {
        sw4 sw4Var = (sw4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = sw4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            sw4Var.h = messages_botresults.next_offset;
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
            sw4Var.d = false;
            sw4Var.F(false);
            sw4Var.f();
        }
    }

    private final void i() {
        j75 j75Var = (j75) this.c;
        i12 i12Var = (i12) this.d;
        boolean z = this.b;
        if (!j75Var.b) {
            try {
                if (i12Var.b == ((e75) i12Var.c).l()) {
                    xue.b = j75Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        j75Var.e = launchActivity;
                        try {
                            if (z) {
                                j75Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                j75Var.d();
                            } else {
                                j75Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            j75Var.a();
                            return;
                        }
                    }
                    j75Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                j75Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                ve4.g(e2, true);
                j75Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void j() {
        ge5 ge5Var = (ge5) this.c;
        ge5 ge5Var2 = (ge5) this.d;
        if (this.b) {
            ge5Var.y.removeView(ge5Var2);
        }
        ge5Var2.setVisibility(8);
        ge5Var.A0 = null;
    }

    private final void k() {
        dr5 dr5Var = (dr5) this.c;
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
                            HashMap hashMap = dr5Var.l;
                            SparseArray sparseArray = dr5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                br5 br5Var = (br5) hashMap.get(str);
                                if (br5Var != null) {
                                    ArrayList arrayList = br5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        br5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        rq5 rq5Var = (rq5) dr5Var.k.get(A);
                        if (rq5Var != null) {
                            rq5Var.b(imageReceiver);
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
        ((qd) this.d).dismiss();
        if (!this.b) {
            pl.f3(new h36(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void m() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void n() {
        ki0 ki0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ki0 ki0Var2 = (ki0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        ni0 e = ni0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            ki0Var = new ki0(str2, i, e.c);
        } else {
            ki0Var = null;
        }
        if (ki0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!ni0.e().j) {
                if (this.b || ki0Var2 == null || (mka.R(ki0Var.b, ki0Var2.b) && ki0Var.a > ki0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new jgc(launchActivity, ki0Var).show();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie7.run():void");
    }

    public ie7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public ie7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
