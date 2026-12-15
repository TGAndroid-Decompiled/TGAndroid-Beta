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
public final class pg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public pg7(gw1 gw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = gw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        de deVar = (de) this.c;
        View view = (View) this.d;
        if (view instanceof bxb) {
            bxb bxbVar = (bxb) view;
            if (bxbVar.a) {
                bxbVar.a = false;
                bxbVar.invalidate();
            }
        }
        if (this.b) {
            deVar.dismiss();
        }
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg7.b():void");
    }

    private final void c() {
        CameraController.j((CameraController) this.c, this.b, (Runnable) this.d);
    }

    private final void d() {
        ((gw1) this.c).cb(this.b ? 1 : 0, (ArrayList) this.d, false, false);
    }

    private final void e() {
        ((gw1) this.c).ad((ab7) this.d, this.b);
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
            py6.d0(i2).M1(tL_messages_stickerSet, false);
            if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (z2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(tL_inputStickerSetID);
                    l14 l14Var = new l14(gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, arrayList);
                    boolean U7 = gw1Var.U7();
                    l14Var.g0 = U7;
                    l14Var.h = U7;
                    gw1Var.showDialog(l14Var);
                    return;
                }
                peb pebVar = new peb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Ga);
                boolean U72 = gw1Var.U7();
                pebVar.g0 = U72;
                pebVar.h = U72;
                gw1Var.showDialog(pebVar);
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
        b0.Q(2131624012, 36, hi6.M0(i, null)).k(true);
    }

    private final void g() {
        ((b32) this.c).e0((EditTextBoldCursor) this.d, this.b, 10);
    }

    private final void h() {
        ((qmc) this.c).a((Bitmap) this.d, Boolean.valueOf(this.b));
    }

    private final void i() {
        rb2 rb2Var = (rb2) this.c;
        tb2 tb2Var = rb2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.o2, tb2Var.getContext());
        String M0 = hi6.M0(2131743230, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131743231, null);
        alertDialog$Builder.j(hi6.M0(2131747473, null), new vh(rb2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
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
        ((vp2) this.c).T0((xmc) this.d, this.b, false);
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
                px7 notificationsController = om3Var.getNotificationsController();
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
            G = hi6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = hi6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg7.m():void");
    }

    private final void n() {
        nh4 nh4Var;
        wf4 wf4Var = (wf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            nh4Var = (nh4) wf4Var.h.get(str);
        } else {
            nh4Var = (nh4) wf4Var.n.get(str);
        }
        wf4Var.y.remove(str);
        if (nh4Var != null) {
            wf4Var.n.remove(str);
            wf4Var.e.remove(nh4Var);
            wf4Var.f.remove(nh4Var);
            if (nh4Var.m != 3) {
                nh4Var.m = (byte) 2;
                Utilities.d.b(new jh4(nh4Var, (byte) 1));
                String str2 = nh4Var.l;
                if (str2 == null) {
                    Set set = c80.a;
                } else {
                    c80.a.remove(str2);
                }
                nh4Var.o.a();
                nh4Var.b();
            }
        }
    }

    private final void o() {
        ((ji4) this.c).d0((jr4) this.d, !this.b);
    }

    private final void p() {
        ((mr4) this.c).U0((jr4) this.d, !this.b);
    }

    private final void q() {
        zx4 zx4Var = (zx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = zx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            zx4Var.h = messages_botresults.next_offset;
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
            zx4Var.d = false;
            zx4Var.F(false);
            zx4Var.f();
        }
    }

    private final void r() {
        u95 u95Var = (u95) this.c;
        m12 m12Var = (m12) this.d;
        boolean z = this.b;
        if (!u95Var.b) {
            try {
                if (m12Var.b == ((p95) m12Var.c).l()) {
                    ize.b = u95Var;
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.t().P()) {
                        u95Var.e = launchActivity;
                        try {
                            if (z) {
                                u95Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                u95Var.d();
                            } else {
                                u95Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            bg4.g(e, true);
                            u95Var.a();
                            return;
                        }
                    }
                    u95Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                u95Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                bg4.g(e2, true);
                u95Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void s() {
        vg5 vg5Var = (vg5) this.c;
        vg5 vg5Var2 = (vg5) this.d;
        if (this.b) {
            vg5Var.y.removeView(vg5Var2);
        }
        vg5Var2.setVisibility(8);
        vg5Var.A0 = null;
    }

    private final void t() {
        rt5 rt5Var = (rt5) this.c;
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
                            HashMap hashMap = rt5Var.l;
                            SparseArray sparseArray = rt5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                pt5 pt5Var = (pt5) hashMap.get(str);
                                if (pt5Var != null) {
                                    ArrayList arrayList = pt5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        pt5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        ft5 ft5Var = (ft5) rt5Var.k.get(A);
                        if (ft5Var != null) {
                            ft5Var.b(imageReceiver);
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
            bm.g3(new w56(languageSelectActivity, (byte) 2), 10L);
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
                if (this.b || vi0Var2 == null || (goa.Q(vi0Var.b, vi0Var2.b) && vi0Var.a > vi0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new pkc(launchActivity, vi0Var).show();
                    } catch (Exception e2) {
                        bg4.g(e2, true);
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
        ws6 ws6Var = (ws6) this.c;
        ws6Var.getMessagesController().O1().r0(ws6Var.e, (ArrayList) this.d, this.b, null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg7.run():void");
    }

    public pg7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public pg7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
