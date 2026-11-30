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
public final class jc7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public jc7(cv1 cv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = cv1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc7.a():void");
    }

    private final void b() {
        z92 z92Var = (z92) this.c;
        ba2 ba2Var = z92Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ba2Var.o2, ba2Var.getContext());
        String M0 = xd6.M0(2131743319, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131743320, null);
        alertDialog$Builder.j(xd6.M0(2131747550, null), new bh(z92Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        ra2 ra2Var = (ra2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        va2 va2Var = ra2Var.y.d;
        va2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            va2Var.Q = true;
            va2Var.getMessagesController().q5(chat.id, 0L, false, false, false, new qa2(ra2Var, (byte) 1), new ma2(ra2Var, chat, (byte) 4));
        }
    }

    private final void d() {
        ((un2) this.c).Z0((ngc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        gk3 gk3Var = ((wj3) this.c).b;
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
                ls7 notificationsController = gk3Var.getNotificationsController();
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
        d21 d21Var = new d21(gk3Var.getParentActivity(), null);
        TextView textView = d21Var.b;
        if (z) {
            G = xd6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = xd6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            d21Var.h(2131624054, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            d21Var.h(2131624060, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w21.g(gk3Var, d21Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc7.f():void");
    }

    private final void g() {
        pe4 pe4Var;
        zc4 zc4Var = (zc4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            pe4Var = (pe4) zc4Var.h.get(str);
        } else {
            pe4Var = (pe4) zc4Var.n.get(str);
        }
        zc4Var.y.remove(str);
        if (pe4Var != null) {
            zc4Var.n.remove(str);
            zc4Var.e.remove(pe4Var);
            zc4Var.f.remove(pe4Var);
            if (pe4Var.m != 3) {
                pe4Var.m = (byte) 2;
                Utilities.d.c(new le4(pe4Var, (byte) 1));
                String str2 = pe4Var.l;
                if (str2 == null) {
                    Set set = t60.a;
                } else {
                    t60.a.remove(str2);
                }
                pe4Var.o.a();
                pe4Var.b();
            }
        }
    }

    private final void h() {
        ((mf4) this.c).b0((po4) this.d, !this.b);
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
        q55 q55Var = (q55) this.c;
        l02 l02Var = (l02) this.d;
        boolean z = this.b;
        if (!q55Var.b) {
            try {
                if (l02Var.b == ((l55) l02Var.c).l()) {
                    qse.b = q55Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        q55Var.e = launchActivity;
                        try {
                            if (z) {
                                q55Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                q55Var.d();
                            } else {
                                q55Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            q55Var.a();
                            return;
                        }
                    }
                    q55Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                q55Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                ed4.g(e2, true);
                q55Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        mc5 mc5Var = (mc5) this.c;
        mc5 mc5Var2 = (mc5) this.d;
        if (this.b) {
            mc5Var.y.removeView(mc5Var2);
        }
        mc5Var2.setVisibility(8);
        mc5Var.A0 = null;
    }

    private final void m() {
        lp5 lp5Var = (lp5) this.c;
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
                            HashMap hashMap = lp5Var.l;
                            SparseArray sparseArray = lp5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                jp5 jp5Var = (jp5) hashMap.get(str);
                                if (jp5Var != null) {
                                    ArrayList arrayList = jp5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        jp5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        zo5 zo5Var = (zo5) lp5Var.k.get(A);
                        if (zo5Var != null) {
                            zo5Var.b(imageReceiver);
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
        ((id) this.d).dismiss();
        if (!this.b) {
            hl.e3(new o16(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void p() {
        mh0 mh0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        mh0 mh0Var2 = (mh0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        ph0 e = ph0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            mh0Var = new mh0(str2, i, e.c);
        } else {
            mh0Var = null;
        }
        if (mh0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!ph0.e().j) {
                if (this.b || mh0Var2 == null || (qia.R(mh0Var.b, mh0Var2.b) && mh0Var.a > mh0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new hec(launchActivity, mh0Var).show();
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc7.run():void");
    }

    public jc7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public jc7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
