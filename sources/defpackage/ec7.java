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
public final class ec7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ec7(zv1 zv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = zv1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec7.a():void");
    }

    private final void b() {
        va2 va2Var = (va2) this.c;
        xa2 xa2Var = va2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xa2Var.o2, xa2Var.getContext());
        String M0 = nd6.M0(2131743295, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131743296, null);
        alertDialog$Builder.j(nd6.M0(2131747526, null), new bi(va2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        nb2 nb2Var = (nb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        rb2 rb2Var = nb2Var.y.d;
        rb2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            rb2Var.Q = true;
            rb2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new mb2(nb2Var, (byte) 1), new hb2(nb2Var, chat, (byte) 5));
        }
    }

    private final void d() {
        ((qo2) this.c).Z0((rfc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        bl3 bl3Var = ((rk3) this.c).b;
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
                nr7 notificationsController = bl3Var.getNotificationsController();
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
        c31 c31Var = new c31(bl3Var.getParentActivity(), null);
        TextView textView = c31Var.b;
        if (z) {
            G = nd6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = nd6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            c31Var.h(2131624054, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            c31Var.h(2131624060, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        v31.g(bl3Var, c31Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec7.f():void");
    }

    private final void g() {
        qe4 qe4Var;
        ad4 ad4Var = (ad4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            qe4Var = (qe4) ad4Var.h.get(str);
        } else {
            qe4Var = (qe4) ad4Var.n.get(str);
        }
        ad4Var.y.remove(str);
        if (qe4Var != null) {
            ad4Var.n.remove(str);
            ad4Var.e.remove(qe4Var);
            ad4Var.f.remove(qe4Var);
            if (qe4Var.m != 3) {
                qe4Var.m = (byte) 2;
                Utilities.d.c(new me4(qe4Var, (byte) 1));
                String str2 = qe4Var.l;
                if (str2 == null) {
                    Set set = t70.a;
                } else {
                    t70.a.remove(str2);
                }
                qe4Var.o.a();
                qe4Var.b();
            }
        }
    }

    private final void h() {
        ((nf4) this.c).c0((po4) this.d, !this.b);
    }

    private final void i() {
        ((so4) this.c).a1((po4) this.d, !this.b);
    }

    private final void j() {
        bv4 bv4Var = (bv4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = bv4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            bv4Var.h = messages_botresults.next_offset;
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
            bv4Var.d = false;
            bv4Var.F(false);
            bv4Var.f();
        }
    }

    private final void k() {
        i55 i55Var = (i55) this.c;
        h12 h12Var = (h12) this.d;
        boolean z = this.b;
        if (!i55Var.b) {
            try {
                if (h12Var.b == ((d55) h12Var.c).l()) {
                    hre.b = i55Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        i55Var.e = launchActivity;
                        try {
                            if (z) {
                                i55Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                i55Var.d();
                            } else {
                                i55Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            i55Var.a();
                            return;
                        }
                    }
                    i55Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                i55Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                fd4.g(e2, true);
                i55Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        ec5 ec5Var = (ec5) this.c;
        ec5 ec5Var2 = (ec5) this.d;
        if (this.b) {
            ec5Var.y.removeView(ec5Var2);
        }
        ec5Var2.setVisibility(8);
        ec5Var.A0 = null;
    }

    private final void m() {
        dp5 dp5Var = (dp5) this.c;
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
                            HashMap hashMap = dp5Var.l;
                            SparseArray sparseArray = dp5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                bp5 bp5Var = (bp5) hashMap.get(str);
                                if (bp5Var != null) {
                                    ArrayList arrayList = bp5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        bp5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        ro5 ro5Var = (ro5) dp5Var.k.get(A);
                        if (ro5Var != null) {
                            ro5Var.b(imageReceiver);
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

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        languageSelectActivity.getClass();
        ((ie) this.d).dismiss();
        if (!this.b) {
            hm.d3(new g16(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void p() {
        mi0 mi0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        mi0 mi0Var2 = (mi0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        pi0 e = pi0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            mi0Var = new mi0(str2, i, e.c);
        } else {
            mi0Var = null;
        }
        if (mi0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!pi0.e().j) {
                if (this.b || mi0Var2 == null || (rha.R(mi0Var.b, mi0Var2.b) && mi0Var.a > mi0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new ldc(launchActivity, mi0Var).show();
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec7.run():void");
    }

    public ec7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public ec7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
