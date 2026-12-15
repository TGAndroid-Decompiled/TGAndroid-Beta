package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class sg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public sg7(gw1 gw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = gw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        de deVar = (de) this.c;
        View view = (View) this.d;
        if (view instanceof fxb) {
            fxb fxbVar = (fxb) view;
            if (fxbVar.a) {
                fxbVar.a = false;
                fxbVar.invalidate();
            }
        }
        if (this.b) {
            deVar.dismiss();
        }
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.b():void");
    }

    private final void c() {
        ((CameraController) this.c).lambda$initCamera$4(this.b, (Runnable) this.d);
    }

    private final void d() {
        ((gw1) this.c).cb(this.b ? 1 : 0, (ArrayList) this.d, false, false);
    }

    private final void e() {
        ((gw1) this.c).ad((db7) this.d, this.b);
    }

    private final void f() {
        int i;
        int i2;
        TLObject tLObject = (TLObject) this.d;
        gw1 gw1Var = ((qv1) this.c).a;
        gw1Var.Bc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (z) {
            i2 = ((e) gw1Var).currentAccount;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            sy6.d0(i2).M1(tL_messages_stickerSet, false);
            if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (z2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(tL_inputStickerSetID);
                    m14 m14Var = new m14(gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, arrayList);
                    boolean U7 = gw1Var.U7();
                    m14Var.g0 = U7;
                    m14Var.h = U7;
                    gw1Var.showDialog(m14Var);
                    return;
                }
                seb sebVar = new seb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Ga);
                boolean U72 = gw1Var.U7();
                sebVar.g0 = U72;
                sebVar.h = U72;
                gw1Var.showDialog(sebVar);
                return;
            }
            return;
        }
        m41 b0 = m41.b0(gw1Var);
        if (z2) {
            i = 2131754428;
        } else {
            i = 2131754378;
        }
        b0.Q(2131624012, 36, ki6.M0(i, null)).k(true);
    }

    private final void g() {
        ((b32) this.c).e0((EditTextBoldCursor) this.d, this.b, 10);
    }

    private final void h() {
        ((vmc) this.c).a((Bitmap) this.d, Boolean.valueOf(this.b));
    }

    private final void i() {
        rb2 rb2Var = (rb2) this.c;
        tb2 tb2Var = rb2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.o2, tb2Var.getContext());
        String M0 = ki6.M0(2131743230, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131743231, null);
        alertDialog$Builder.j(ki6.M0(2131747473, null), new vh(rb2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void j() {
        lc2 lc2Var = (lc2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        pc2 pc2Var = lc2Var.y.d;
        pc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            pc2Var.Q = true;
            pc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new jc2(lc2Var, (byte) 1), new kc2(lc2Var, chat, (byte) 2));
        }
    }

    private final void k() {
        ((vp2) this.c).T0((cnc) this.d, this.b, false);
    }

    private final void l() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        om3 om3Var = ((fm3) this.c).b;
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
                sx7 notificationsController = om3Var.getNotificationsController();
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
        l31 l31Var = new l31(om3Var.getParentActivity(), null);
        TextView textView = l31Var.b;
        if (z) {
            G = ki6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = ki6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            l31Var.h(2131624055, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            l31Var.h(2131624061, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        e41.g(om3Var, l31Var, 1500).j();
    }

    private final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.m():void");
    }

    private final void n() {
        oh4 oh4Var;
        xf4 xf4Var = (xf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            oh4Var = (oh4) xf4Var.h.get(str);
        } else {
            oh4Var = (oh4) xf4Var.n.get(str);
        }
        xf4Var.y.remove(str);
        if (oh4Var != null) {
            xf4Var.n.remove(str);
            xf4Var.e.remove(oh4Var);
            xf4Var.f.remove(oh4Var);
            if (oh4Var.m != 3) {
                oh4Var.m = (byte) 2;
                Utilities.d.b(new kh4(oh4Var, (byte) 1));
                String str2 = oh4Var.l;
                if (str2 == null) {
                    Set set = c80.a;
                } else {
                    c80.a.remove(str2);
                }
                oh4Var.o.a();
                oh4Var.b();
            }
        }
    }

    private final void o() {
        ((ki4) this.c).d0((kr4) this.d, !this.b);
    }

    private final void p() {
        ((nr4) this.c).U0((kr4) this.d, !this.b);
    }

    private final void q() {
        cy4 cy4Var = (cy4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = cy4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            cy4Var.h = messages_botresults.next_offset;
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
            cy4Var.d = false;
            cy4Var.F(false);
            cy4Var.f();
        }
    }

    private final void r() {
        x95 x95Var = (x95) this.c;
        m12 m12Var = (m12) this.d;
        boolean z = this.b;
        if (!x95Var.b) {
            try {
                if (m12Var.b == ((s95) m12Var.c).l()) {
                    mze.b = x95Var;
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.t().P()) {
                        x95Var.e = launchActivity;
                        try {
                            if (z) {
                                x95Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                x95Var.d();
                            } else {
                                x95Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            x95Var.a();
                            return;
                        }
                    }
                    x95Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                x95Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                cg4.g(e2, true);
                x95Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void s() {
        yg5 yg5Var = (yg5) this.c;
        yg5 yg5Var2 = (yg5) this.d;
        if (this.b) {
            yg5Var.y.removeView(yg5Var2);
        }
        yg5Var2.setVisibility(8);
        yg5Var.A0 = null;
    }

    private final void t() {
        ut5 ut5Var = (ut5) this.c;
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
                            HashMap hashMap = ut5Var.l;
                            SparseArray sparseArray = ut5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                st5 st5Var = (st5) hashMap.get(str);
                                if (st5Var != null) {
                                    ArrayList arrayList = st5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        st5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        it5 it5Var = (it5) ut5Var.k.get(A);
                        if (it5Var != null) {
                            it5Var.b(imageReceiver);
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

    private final void u() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        languageSelectActivity.getClass();
        ((de) this.d).dismiss();
        if (!this.b) {
            bm.g3(new z56(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void v() {
        vi0 vi0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        vi0 vi0Var2 = (vi0) this.d;
        String str = LaunchActivity.D1;
        ((ApplicationLoaderImpl) a.a).getClass();
        yi0 e = yi0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            vi0Var = new vi0(str2, i, e.c);
        } else {
            vi0Var = null;
        }
        if (vi0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!yi0.e().j) {
                if (this.b || vi0Var2 == null || (joa.Q(vi0Var.b, vi0Var2.b) && vi0Var.a > vi0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new tkc(launchActivity, vi0Var).show();
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                }
            }
        }
    }

    private final void w() {
        String str = LaunchActivity.D1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void x() {
        zs6 zs6Var = (zs6) this.c;
        zs6Var.getMessagesController().O1().r0(zs6Var.e, (ArrayList) this.d, this.b, null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.run():void");
    }

    public sg7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public sg7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
