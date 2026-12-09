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
public final class bg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public bg7(kw1 kw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = kw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg7.a():void");
    }

    private final void b() {
        int i;
        TLObject tLObject = (TLObject) this.d;
        kw1 kw1Var = ((uv1) this.c).a;
        kw1Var.yc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            dy6.d0(kw1.z2(kw1Var)).M1(tL_messages_stickerSet, false);
            if (kw1Var.getParentActivity() != null && kw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (z2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(tL_inputStickerSetID);
                    y04 y04Var = new y04(kw1Var, kw1Var.getParentActivity(), kw1Var.Da, arrayList);
                    boolean X7 = kw1Var.X7();
                    y04Var.g0 = X7;
                    y04Var.h = X7;
                    kw1Var.showDialog(y04Var);
                    return;
                }
                fdb fdbVar = new fdb(kw1Var.getParentActivity(), kw1Var, tL_inputStickerSetID, null, kw1Var.a0, kw1Var.Da);
                boolean X72 = kw1Var.X7();
                fdbVar.g0 = X72;
                fdbVar.h = X72;
                kw1Var.showDialog(fdbVar);
                return;
            }
            return;
        }
        m41 b0 = m41.b0(kw1Var);
        if (z2) {
            i = 2131754428;
        } else {
            i = 2131754378;
        }
        b0.Q(2131624012, 36, kh6.M0(i, null)).k(true);
    }

    private final void c() {
        ic2 ic2Var = (ic2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        mc2 mc2Var = ic2Var.y.d;
        mc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            mc2Var.Q = true;
            mc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new hc2(ic2Var, (byte) 1), new dc2(ic2Var, chat, (byte) 4));
        }
    }

    private final void d() {
        ((jp2) this.c).T0((glc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        bm3 bm3Var = ((sl3) this.c).b;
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
                cx7 notificationsController = bm3Var.getNotificationsController();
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
        l31 l31Var = new l31(bm3Var.getParentActivity(), null);
        TextView textView = l31Var.b;
        if (z) {
            G = kh6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = kh6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            l31Var.h(2131624055, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            l31Var.h(2131624061, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        e41.g(bm3Var, l31Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg7.f():void");
    }

    private final void g() {
        yg4 yg4Var;
        hf4 hf4Var = (hf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            yg4Var = (yg4) hf4Var.h.get(str);
        } else {
            yg4Var = (yg4) hf4Var.n.get(str);
        }
        hf4Var.y.remove(str);
        if (yg4Var != null) {
            hf4Var.n.remove(str);
            hf4Var.e.remove(yg4Var);
            hf4Var.f.remove(yg4Var);
            if (yg4Var.m != 3) {
                yg4Var.m = (byte) 2;
                Utilities.d.b(new ug4(yg4Var, (byte) 1));
                String str2 = yg4Var.l;
                if (str2 == null) {
                    Set set = b80.a;
                } else {
                    b80.a.remove(str2);
                }
                yg4Var.o.a();
                yg4Var.b();
            }
        }
    }

    private final void h() {
        ((vh4) this.c).c0((wq4) this.d, !this.b);
    }

    private final void i() {
        ((zq4) this.c).U0((wq4) this.d, !this.b);
    }

    private final void j() {
        lx4 lx4Var = (lx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = lx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            lx4Var.h = messages_botresults.next_offset;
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
            lx4Var.d = false;
            lx4Var.F(false);
            lx4Var.f();
        }
    }

    private final void k() {
        c95 c95Var = (c95) this.c;
        q12 q12Var = (q12) this.d;
        boolean z = this.b;
        if (!c95Var.b) {
            try {
                if (q12Var.b == ((x85) q12Var.c).l()) {
                    mxe.b = c95Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.t().P()) {
                        c95Var.e = launchActivity;
                        try {
                            if (z) {
                                c95Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                c95Var.d();
                            } else {
                                c95Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            c95Var.a();
                            return;
                        }
                    }
                    c95Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                c95Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                mf4.g(e2, true);
                c95Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        yf5 yf5Var = (yf5) this.c;
        yf5 yf5Var2 = (yf5) this.d;
        if (this.b) {
            yf5Var.y.removeView(yf5Var2);
        }
        yf5Var2.setVisibility(8);
        yf5Var.A0 = null;
    }

    private final void m() {
        vs5 vs5Var = (vs5) this.c;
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
                            HashMap hashMap = vs5Var.l;
                            SparseArray sparseArray = vs5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                ts5 ts5Var = (ts5) hashMap.get(str);
                                if (ts5Var != null) {
                                    ArrayList arrayList = ts5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        ts5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        js5 js5Var = (js5) vs5Var.k.get(A);
                        if (js5Var != null) {
                            js5Var.b(imageReceiver);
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
        ((de) this.d).dismiss();
        if (!this.b) {
            bm.g3(new b56(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void p() {
        ui0 ui0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ui0 ui0Var2 = (ui0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        xi0 e = xi0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            ui0Var = new ui0(str2, i, e.c);
        } else {
            ui0Var = null;
        }
        if (ui0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!xi0.e().j) {
                if (this.b || ui0Var2 == null || (bna.Q(ui0Var.b, ui0Var2.b) && ui0Var.a > ui0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new zic(launchActivity, ui0Var).show();
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
            }
        }
    }

    private final void q() {
        as6 as6Var = (as6) this.c;
        as6Var.getMessagesController().O1().r0(as6Var.e, (ArrayList) this.d, this.b, null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg7.run():void");
    }

    public bg7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public bg7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
