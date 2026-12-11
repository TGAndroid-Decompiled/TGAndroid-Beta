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
public final class pf7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public pf7(hw1 hw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = hw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        ce ceVar = (ce) this.c;
        View view = (View) this.d;
        if (view instanceof hvb) {
            hvb hvbVar = (hvb) view;
            if (hvbVar.a) {
                hvbVar.a = false;
                hvbVar.invalidate();
            }
        }
        if (this.b) {
            ceVar.dismiss();
        }
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf7.b():void");
    }

    private final void c() {
        CameraController.j((CameraController) this.c, this.b, (Runnable) this.d);
    }

    private final void d() {
        ((hw1) this.c).gb(this.b ? 1 : 0, (ArrayList) this.d, false, false);
    }

    private final void e() {
        ((hw1) this.c).cd((ca7) this.d, this.b);
    }

    private final void f() {
        int i;
        int i2;
        TLObject tLObject = (TLObject) this.d;
        hw1 hw1Var = ((rv1) this.c).a;
        hw1Var.Cc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (z) {
            i2 = ((e) hw1Var).currentAccount;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            rx6.d0(i2).M1(tL_messages_stickerSet, false);
            if (hw1Var.getParentActivity() != null && hw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (z2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(tL_inputStickerSetID);
                    w04 w04Var = new w04(hw1Var, hw1Var.getParentActivity(), hw1Var.Ha, arrayList);
                    boolean Y7 = hw1Var.Y7();
                    w04Var.g0 = Y7;
                    w04Var.h = Y7;
                    hw1Var.showDialog(w04Var);
                    return;
                }
                adb adbVar = new adb(hw1Var.getParentActivity(), hw1Var, tL_inputStickerSetID, null, hw1Var.a0, hw1Var.Ha);
                boolean Y72 = hw1Var.Y7();
                adbVar.g0 = Y72;
                adbVar.h = Y72;
                hw1Var.showDialog(adbVar);
                return;
            }
            return;
        }
        m41 b0 = m41.b0(hw1Var);
        if (z2) {
            i = 2131754428;
        } else {
            i = 2131754378;
        }
        b0.Q(2131624012, 36, jh6.M0(i, null)).k(true);
    }

    private final void g() {
        ((b32) this.c).e0((EditTextBoldCursor) this.d, this.b, 10);
    }

    private final void h() {
        ((qkc) this.c).a((Bitmap) this.d, Boolean.valueOf(this.b));
    }

    private final void i() {
        ob2 ob2Var = (ob2) this.c;
        qb2 qb2Var = ob2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qb2Var.o2, qb2Var.getContext());
        String M0 = jh6.M0(2131743246, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131743247, null);
        alertDialog$Builder.j(jh6.M0(2131747489, null), new uh(ob2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void j() {
        gc2 gc2Var = (gc2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        kc2 kc2Var = gc2Var.y.d;
        kc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            kc2Var.Q = true;
            kc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new fc2(gc2Var, (byte) 1), new bc2(gc2Var, chat, (byte) 4));
        }
    }

    private final void k() {
        ((jp2) this.c).T0((xkc) this.d, this.b, false);
    }

    private final void l() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        am3 am3Var = ((rl3) this.c).b;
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
                pw7 notificationsController = am3Var.getNotificationsController();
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
        l31 l31Var = new l31(am3Var.getParentActivity(), null);
        TextView textView = l31Var.b;
        if (z) {
            G = jh6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = jh6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            l31Var.h(2131624055, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            l31Var.h(2131624061, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        e41.g(am3Var, l31Var, 1500).j();
    }

    private final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf7.m():void");
    }

    private final void n() {
        xg4 xg4Var;
        gf4 gf4Var = (gf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            xg4Var = (xg4) gf4Var.h.get(str);
        } else {
            xg4Var = (xg4) gf4Var.n.get(str);
        }
        gf4Var.y.remove(str);
        if (xg4Var != null) {
            gf4Var.n.remove(str);
            gf4Var.e.remove(xg4Var);
            gf4Var.f.remove(xg4Var);
            if (xg4Var.m != 3) {
                xg4Var.m = (byte) 2;
                Utilities.d.b(new tg4(xg4Var, (byte) 1));
                String str2 = xg4Var.l;
                if (str2 == null) {
                    Set set = b80.a;
                } else {
                    b80.a.remove(str2);
                }
                xg4Var.o.a();
                xg4Var.b();
            }
        }
    }

    private final void o() {
        ((uh4) this.c).d0((uq4) this.d, !this.b);
    }

    private final void p() {
        ((xq4) this.c).U0((uq4) this.d, !this.b);
    }

    private final void q() {
        jx4 jx4Var = (jx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = jx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            jx4Var.h = messages_botresults.next_offset;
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
            jx4Var.d = false;
            jx4Var.F(false);
            jx4Var.f();
        }
    }

    private final void r() {
        b95 b95Var = (b95) this.c;
        m12 m12Var = (m12) this.d;
        boolean z = this.b;
        if (!b95Var.b) {
            try {
                if (m12Var.b == ((w85) m12Var.c).l()) {
                    exe.b = b95Var;
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.s().P()) {
                        b95Var.e = launchActivity;
                        try {
                            if (z) {
                                b95Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                b95Var.d();
                            } else {
                                b95Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            b95Var.a();
                            return;
                        }
                    }
                    b95Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                b95Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                lf4.g(e2, true);
                b95Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void s() {
        yf5 yf5Var = (yf5) this.c;
        yf5 yf5Var2 = (yf5) this.d;
        if (this.b) {
            yf5Var.y.removeView(yf5Var2);
        }
        yf5Var2.setVisibility(8);
        yf5Var.A0 = null;
    }

    private final void t() {
        us5 us5Var = (us5) this.c;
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
                            HashMap hashMap = us5Var.l;
                            SparseArray sparseArray = us5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                ss5 ss5Var = (ss5) hashMap.get(str);
                                if (ss5Var != null) {
                                    ArrayList arrayList = ss5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        ss5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        is5 is5Var = (is5) us5Var.k.get(A);
                        if (is5Var != null) {
                            is5Var.b(imageReceiver);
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
        ((ce) this.d).dismiss();
        if (!this.b) {
            am.g3(new y46(languageSelectActivity, (byte) 2), 10L);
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
                if (this.b || vi0Var2 == null || (uma.Q(vi0Var.b, vi0Var2.b) && vi0Var.a > vi0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new pic(launchActivity, vi0Var).show();
                    } catch (Exception e2) {
                        lf4.g(e2, true);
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
        zr6 zr6Var = (zr6) this.c;
        zr6Var.getMessagesController().O1().r0(zr6Var.e, (ArrayList) this.d, this.b, null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf7.run():void");
    }

    public pf7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public pf7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
