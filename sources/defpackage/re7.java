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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class re7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public re7(bw1 bw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = bw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re7.a():void");
    }

    private final void b() {
        int i;
        int i2;
        TLObject tLObject = (TLObject) this.d;
        bw1 bw1Var = ((lv1) this.c).a;
        bw1Var.yc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (z) {
            i2 = ((e) bw1Var).currentAccount;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            sw6.d0(i2).M1(tL_messages_stickerSet, false);
            if (bw1Var.getParentActivity() != null && bw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (z2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(tL_inputStickerSetID);
                    p04 p04Var = new p04(bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
                    boolean X7 = bw1Var.X7();
                    p04Var.g0 = X7;
                    p04Var.h = X7;
                    bw1Var.showDialog(p04Var);
                    return;
                }
                zbb zbbVar = new zbb(bw1Var.getParentActivity(), bw1Var, tL_inputStickerSetID, null, bw1Var.a0, bw1Var.Da);
                boolean X72 = bw1Var.X7();
                zbbVar.g0 = X72;
                zbbVar.h = X72;
                bw1Var.showDialog(zbbVar);
                return;
            }
            return;
        }
        c41 b0 = c41.b0(bw1Var);
        if (z2) {
            i = 2131754428;
        } else {
            i = 2131754378;
        }
        b0.Q(2131624012, 36, ag6.M0(i, null)).k(true);
    }

    private final void c() {
        yb2 yb2Var = (yb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        cc2 cc2Var = yb2Var.y.d;
        cc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            cc2Var.Q = true;
            cc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new wb2(yb2Var, (byte) 1), new xb2(yb2Var, chat, (byte) 3));
        }
    }

    private final void d() {
        ((ap2) this.c).T0((fkc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        rl3 rl3Var = ((il3) this.c).b;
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
                qv7 notificationsController = rl3Var.getNotificationsController();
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
        b31 b31Var = new b31(rl3Var.getParentActivity(), null);
        TextView textView = b31Var.b;
        if (z) {
            G = ag6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = ag6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            b31Var.h(2131624054, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            b31Var.h(2131624060, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        u31.g(rl3Var, b31Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re7.f():void");
    }

    private final void g() {
        qg4 qg4Var;
        ze4 ze4Var = (ze4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            qg4Var = (qg4) ze4Var.h.get(str);
        } else {
            qg4Var = (qg4) ze4Var.n.get(str);
        }
        ze4Var.y.remove(str);
        if (qg4Var != null) {
            ze4Var.n.remove(str);
            ze4Var.e.remove(qg4Var);
            ze4Var.f.remove(qg4Var);
            if (qg4Var.m != 3) {
                qg4Var.m = (byte) 2;
                Utilities.d.b(new mg4(qg4Var, (byte) 1));
                String str2 = qg4Var.l;
                if (str2 == null) {
                    Set set = r70.a;
                } else {
                    r70.a.remove(str2);
                }
                qg4Var.o.a();
                qg4Var.b();
            }
        }
    }

    private final void h() {
        ((nh4) this.c).c0((oq4) this.d, !this.b);
    }

    private final void i() {
        ((rq4) this.c).U0((oq4) this.d, !this.b);
    }

    private final void j() {
        bx4 bx4Var = (bx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = bx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            bx4Var.h = messages_botresults.next_offset;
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
            bx4Var.d = false;
            bx4Var.F(false);
            bx4Var.f();
        }
    }

    private final void k() {
        r75 r75Var = (r75) this.c;
        h12 h12Var = (h12) this.d;
        boolean z = this.b;
        if (!r75Var.b) {
            try {
                if (h12Var.b == ((m75) h12Var.c).l()) {
                    owe.b = r75Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        r75Var.e = launchActivity;
                        try {
                            if (z) {
                                r75Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                r75Var.d();
                            } else {
                                r75Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            r75Var.a();
                            return;
                        }
                    }
                    r75Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                r75Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                ef4.g(e2, true);
                r75Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        ne5 ne5Var = (ne5) this.c;
        ne5 ne5Var2 = (ne5) this.d;
        if (this.b) {
            ne5Var.y.removeView(ne5Var2);
        }
        ne5Var2.setVisibility(8);
        ne5Var.A0 = null;
    }

    private final void m() {
        kr5 kr5Var = (kr5) this.c;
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
                            HashMap hashMap = kr5Var.l;
                            SparseArray sparseArray = kr5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                ir5 ir5Var = (ir5) hashMap.get(str);
                                if (ir5Var != null) {
                                    ArrayList arrayList = ir5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        ir5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        yq5 yq5Var = (yq5) kr5Var.k.get(A);
                        if (yq5Var != null) {
                            yq5Var.b(imageReceiver);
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
        ((qd) this.d).dismiss();
        if (!this.b) {
            pl.f3(new q36(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void p() {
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
                if (this.b || ki0Var2 == null || (tla.R(ki0Var.b, ki0Var2.b) && ki0Var.a > ki0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new yhc(launchActivity, ki0Var).show();
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                }
            }
        }
    }

    private final void q() {
        pq6 pq6Var = (pq6) this.c;
        pq6Var.getMessagesController().O1().r0(pq6Var.e, (ArrayList) this.d, this.b, null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re7.run():void");
    }

    public re7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public re7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
