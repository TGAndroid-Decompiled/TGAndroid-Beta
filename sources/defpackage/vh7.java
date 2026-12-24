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
public final class vh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public vh7(zv1 zv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = zv1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        de deVar = (de) this.c;
        View view = (View) this.d;
        if (view instanceof mzb) {
            mzb mzbVar = (mzb) view;
            if (mzbVar.a) {
                mzbVar.a = false;
                mzbVar.invalidate();
            }
        }
        if (this.b) {
            deVar.dismiss();
        }
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.b():void");
    }

    private final void c() {
        ((CameraController) this.c).lambda$initCamera$4(this.b, (Runnable) this.d);
    }

    private final void d() {
        ((zv1) this.c).eb(this.b ? 1 : 0, (ArrayList) this.d, false, false);
    }

    private final void e() {
        ((zv1) this.c).ed((fc7) this.d, this.b);
    }

    private final void f() {
        int i;
        int i2;
        TLObject tLObject = (TLObject) this.d;
        zv1 zv1Var = ((jv1) this.c).a;
        zv1Var.Ec.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (z) {
            i2 = ((e) zv1Var).currentAccount;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            uz6.e0(i2).N1(tL_messages_stickerSet, false);
            if (zv1Var.getParentActivity() != null && zv1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (z2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(tL_inputStickerSetID);
                    l14 l14Var = new l14(zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, arrayList);
                    boolean V7 = zv1Var.V7();
                    l14Var.g0 = V7;
                    l14Var.h = V7;
                    zv1Var.showDialog(l14Var);
                    return;
                }
                ngb ngbVar = new ngb(zv1Var.getParentActivity(), zv1Var, tL_inputStickerSetID, null, zv1Var.b0, zv1Var.Ia);
                boolean V72 = zv1Var.V7();
                ngbVar.g0 = V72;
                ngbVar.h = V72;
                zv1Var.showDialog(ngbVar);
                return;
            }
            return;
        }
        j41 b0 = j41.b0(zv1Var);
        if (z2) {
            i = 2131754428;
        } else {
            i = 2131754378;
        }
        b0.Q(2131624012, 36, wi6.M0(i, null)).k(true);
    }

    private final void g() {
        ((u22) this.c).d0((EditTextBoldCursor) this.d, this.b, 10);
    }

    private final void h() {
        ((vpc) this.c).a((Bitmap) this.d, Boolean.valueOf(this.b));
    }

    private final void i() {
        qb2 qb2Var = (qb2) this.c;
        sb2 sb2Var = qb2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sb2Var.o2, sb2Var.getContext());
        String M0 = wi6.M0(2131743149, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131743150, null);
        alertDialog$Builder.j(wi6.M0(2131747424, null), new vh(qb2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void j() {
        kc2 kc2Var = (kc2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        oc2 oc2Var = kc2Var.y.d;
        oc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            oc2Var.Q = true;
            oc2Var.getMessagesController().t5(chat.id, 0L, false, false, false, new ic2(kc2Var, (byte) 1), new jc2(kc2Var, chat, (byte) 2));
        }
    }

    private final void k() {
        ((tp2) this.c).U0((cqc) this.d, this.b, false);
    }

    private final void l() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        om3 om3Var = ((em3) this.c).b;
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
                vy7 notificationsController = om3Var.getNotificationsController();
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
        i31 i31Var = new i31(om3Var.getParentActivity(), null);
        TextView textView = i31Var.b;
        if (z) {
            G = wi6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = wi6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            i31Var.h(2131624056, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            i31Var.h(2131624062, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        b41.g(om3Var, i31Var, 1500).j();
    }

    private final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.m():void");
    }

    private final void n() {
        lh4 lh4Var;
        uf4 uf4Var = (uf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            lh4Var = (lh4) uf4Var.h.get(str);
        } else {
            lh4Var = (lh4) uf4Var.n.get(str);
        }
        uf4Var.y.remove(str);
        if (lh4Var != null) {
            uf4Var.n.remove(str);
            uf4Var.e.remove(lh4Var);
            uf4Var.f.remove(lh4Var);
            if (lh4Var.m != 3) {
                lh4Var.m = (byte) 2;
                Utilities.d.b(new hh4(lh4Var, (byte) 1));
                String str2 = lh4Var.l;
                if (str2 == null) {
                    Set set = c80.a;
                } else {
                    c80.a.remove(str2);
                }
                lh4Var.o.a();
                lh4Var.b();
            }
        }
    }

    private final void o() {
        ((hi4) this.c).c0((jr4) this.d, !this.b);
    }

    private final void p() {
        ((mr4) this.c).V0((jr4) this.d, !this.b);
    }

    private final void q() {
        gy4 gy4Var = (gy4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = gy4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            gy4Var.h = messages_botresults.next_offset;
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
            gy4Var.d = false;
            gy4Var.F(false);
            gy4Var.f();
        }
    }

    private final void r() {
        da5 da5Var = (da5) this.c;
        f12 f12Var = (f12) this.d;
        boolean z = this.b;
        if (!da5Var.b) {
            try {
                if (f12Var.b == ((y95) f12Var.c).l()) {
                    s2f.b = da5Var;
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        da5Var.e = launchActivity;
                        try {
                            if (z) {
                                da5Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                da5Var.d();
                            } else {
                                da5Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            da5Var.a();
                            return;
                        }
                    }
                    da5Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                da5Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                zf4.g(e2, true);
                da5Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void s() {
        jh5 jh5Var = (jh5) this.c;
        jh5 jh5Var2 = (jh5) this.d;
        if (this.b) {
            jh5Var.y.removeView(jh5Var2);
        }
        jh5Var2.setVisibility(8);
        jh5Var.A0 = null;
    }

    private final void t() {
        fu5 fu5Var = (fu5) this.c;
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
                    int z = imageReceiver.z(i2);
                    if (z != 0) {
                        if (i == 0) {
                            HashMap hashMap = fu5Var.l;
                            SparseArray sparseArray = fu5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                du5 du5Var = (du5) hashMap.get(str);
                                if (du5Var != null) {
                                    ArrayList arrayList = du5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        du5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        tt5 tt5Var = (tt5) fu5Var.k.get(z);
                        if (tt5Var != null) {
                            tt5Var.b(imageReceiver);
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
            bm.h3(new l66(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void v() {
        vi0 vi0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        vi0 vi0Var2 = (vi0) this.d;
        String str = LaunchActivity.G1;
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
                if (this.b || vi0Var2 == null || (hqa.S(vi0Var.b, vi0Var2.b) && vi0Var.a > vi0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new lnc(launchActivity, vi0Var).show();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
            }
        }
    }

    private final void w() {
        String str = LaunchActivity.G1;
        ((LaunchActivity) this.c).v0((e) this.d, this.b, false);
    }

    private final void x() {
        bu6 bu6Var = (bu6) this.c;
        bu6Var.getMessagesController().Q1().r0(bu6Var.e, (ArrayList) this.d, this.b, null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.run():void");
    }

    public vh7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public vh7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
