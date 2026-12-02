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
public final class de7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public de7(bw1 bw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = bw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de7.a():void");
    }

    private final void b() {
        gb2 gb2Var = (gb2) this.c;
        ib2 ib2Var = gb2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ib2Var.o2, ib2Var.getContext());
        String M0 = pf6.M0(2131743313, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131743314, null);
        alertDialog$Builder.j(pf6.M0(2131747545, null), new ih(gb2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        yb2 yb2Var = (yb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        cc2 cc2Var = yb2Var.y.d;
        cc2Var.P = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            cc2Var.Q = true;
            cc2Var.getMessagesController().p5(chat.id, 0L, false, false, false, new wb2(yb2Var, (byte) 1), new xb2(yb2Var, chat, (byte) 3));
        }
    }

    private final void d() {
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
                fu7 notificationsController = rl3Var.getNotificationsController();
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
        a31 a31Var = new a31(rl3Var.getParentActivity(), null);
        TextView textView = a31Var.b;
        if (z) {
            G = pf6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = pf6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            a31Var.h(2131624054, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            a31Var.h(2131624060, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        t31.g(rl3Var, a31Var, 1500).j();
    }

    private final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de7.e():void");
    }

    private final void f() {
        gg4 gg4Var;
        qe4 qe4Var = (qe4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            gg4Var = (gg4) qe4Var.h.get(str);
        } else {
            gg4Var = (gg4) qe4Var.n.get(str);
        }
        qe4Var.y.remove(str);
        if (gg4Var != null) {
            qe4Var.n.remove(str);
            qe4Var.e.remove(gg4Var);
            qe4Var.f.remove(gg4Var);
            if (gg4Var.m != 3) {
                gg4Var.m = (byte) 2;
                Utilities.d.c(new cg4(gg4Var, (byte) 1));
                String str2 = gg4Var.l;
                if (str2 == null) {
                    Set set = q70.a;
                } else {
                    q70.a.remove(str2);
                }
                gg4Var.o.a();
                gg4Var.b();
            }
        }
    }

    private final void g() {
        ((iq4) this.c).U0((fq4) this.d, !this.b);
    }

    private final void h() {
        rw4 rw4Var = (rw4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = rw4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            rw4Var.h = messages_botresults.next_offset;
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
            rw4Var.d = false;
            rw4Var.F(false);
            rw4Var.f();
        }
    }

    private final void i() {
        i75 i75Var = (i75) this.c;
        h12 h12Var = (h12) this.d;
        boolean z = this.b;
        if (!i75Var.b) {
            try {
                if (h12Var.b == ((d75) h12Var.c).l()) {
                    yue.b = i75Var;
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.u().P()) {
                        i75Var.e = launchActivity;
                        try {
                            if (z) {
                                i75Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                i75Var.d();
                            } else {
                                i75Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            i75Var.a();
                            return;
                        }
                    }
                    i75Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                i75Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                ve4.g(e2, true);
                i75Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void j() {
        fe5 fe5Var = (fe5) this.c;
        fe5 fe5Var2 = (fe5) this.d;
        if (this.b) {
            fe5Var.y.removeView(fe5Var2);
        }
        fe5Var2.setVisibility(8);
        fe5Var.A0 = null;
    }

    private final void k() {
        cr5 cr5Var = (cr5) this.c;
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
                            HashMap hashMap = cr5Var.l;
                            SparseArray sparseArray = cr5Var.m;
                            String str = (String) sparseArray.get(A);
                            if (str != null) {
                                ar5 ar5Var = (ar5) hashMap.get(str);
                                if (ar5Var != null) {
                                    ArrayList arrayList = ar5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        ar5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(A);
                            }
                        }
                        qq5 qq5Var = (qq5) cr5Var.k.get(A);
                        if (qq5Var != null) {
                            qq5Var.b(imageReceiver);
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
        ((pd) this.d).dismiss();
        if (!this.b) {
            ol.e3(new g36(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void m() {
        String str = LaunchActivity.C1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    private final void n() {
        ji0 ji0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ji0 ji0Var2 = (ji0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        mi0 e = mi0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            ji0Var = new ji0(str2, i, e.c);
        } else {
            ji0Var = null;
        }
        if (ji0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!mi0.e().j) {
                if (this.b || ji0Var2 == null || (mka.R(ji0Var.b, ji0Var2.b) && ji0Var.a > ji0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new jgc(launchActivity, ji0Var).show();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de7.run():void");
    }

    public de7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public de7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
