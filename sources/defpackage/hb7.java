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
public final class hb7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public hb7(cv1 cv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = cv1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb7.a():void");
    }

    private final void b() {
        y92 y92Var = (y92) this.c;
        aa2 aa2Var = y92Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aa2Var.o2, aa2Var.getContext());
        String M0 = sc6.M0(2131743319, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131743320, null);
        alertDialog$Builder.j(sc6.M0(2131747550, null), new ah(y92Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        qa2 qa2Var = (qa2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        ua2 ua2Var = qa2Var.y.d;
        ua2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            ua2Var.Q = true;
            ua2Var.getMessagesController().q5(chat.id, 0L, false, false, false, new pa2(qa2Var, (byte) 1), new la2(qa2Var, chat, (byte) 4));
        }
    }

    private final void d() {
        ((tn2) this.c).Z0((gfc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        dk3 dk3Var = ((uj3) this.c).b;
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
                dr7 notificationsController = dk3Var.getNotificationsController();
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
        d21 d21Var = new d21(dk3Var.getParentActivity(), null);
        TextView textView = d21Var.b;
        if (z) {
            G = sc6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = sc6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            d21Var.h(2131624054, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            d21Var.h(2131624060, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w21.g(dk3Var, d21Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb7.f():void");
    }

    private final void g() {
        je4 je4Var;
        tc4 tc4Var = (tc4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            je4Var = (je4) tc4Var.h.get(str);
        } else {
            je4Var = (je4) tc4Var.n.get(str);
        }
        tc4Var.y.remove(str);
        if (je4Var != null) {
            tc4Var.n.remove(str);
            tc4Var.e.remove(je4Var);
            tc4Var.f.remove(je4Var);
            if (je4Var.m != 3) {
                je4Var.m = (byte) 2;
                Utilities.d.c(new fe4(je4Var, (byte) 1));
                String str2 = je4Var.l;
                if (str2 == null) {
                    Set set = t60.a;
                } else {
                    t60.a.remove(str2);
                }
                je4Var.o.a();
                je4Var.b();
            }
        }
    }

    private final void h() {
        ((gf4) this.c).a0((ko4) this.d, !this.b);
    }

    private final void i() {
        ((no4) this.c).a1((ko4) this.d, !this.b);
    }

    private final void j() {
        su4 su4Var = (su4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = su4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            su4Var.h = messages_botresults.next_offset;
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
            su4Var.d = false;
            su4Var.F(false);
            su4Var.f();
        }
    }

    private final void k() {
        m45 m45Var = (m45) this.c;
        l02 l02Var = (l02) this.d;
        boolean z = this.b;
        if (!m45Var.b) {
            try {
                if (l02Var.b == ((h45) l02Var.c).l()) {
                    qqe.b = m45Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        m45Var.e = launchActivity;
                        try {
                            if (z) {
                                m45Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                m45Var.d();
                            } else {
                                m45Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            m45Var.a();
                            return;
                        }
                    }
                    m45Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                m45Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                yc4.g(e2, true);
                m45Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        hb5 hb5Var = (hb5) this.c;
        hb5 hb5Var2 = (hb5) this.d;
        if (this.b) {
            hb5Var.y.removeView(hb5Var2);
        }
        hb5Var2.setVisibility(8);
        hb5Var.A0 = null;
    }

    private final void m() {
        ho5 ho5Var = (ho5) this.c;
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
                            HashMap hashMap = ho5Var.l;
                            SparseArray sparseArray = ho5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                fo5 fo5Var = (fo5) hashMap.get(str);
                                if (fo5Var != null) {
                                    ArrayList arrayList = fo5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        fo5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        vn5 vn5Var = (vn5) ho5Var.k.get(A);
                        if (vn5Var != null) {
                            vn5Var.b(imageReceiver);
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
        ((hd) this.d).dismiss();
        if (!this.b) {
            gl.e3(new l06(languageSelectActivity, (byte) 2), 10L);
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
                if (this.b || mh0Var2 == null || (kha.R(mh0Var.b, mh0Var2.b) && mh0Var.a > mh0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new adc(launchActivity, mh0Var).show();
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb7.run():void");
    }

    public hb7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public hb7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
