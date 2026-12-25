package defpackage;

import android.content.Context;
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
public final class jn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public jn7(wx1 wx1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = wx1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn7.b():void");
    }

    private final void c() {
        ud2 ud2Var = (ud2) this.c;
        wd2 wd2Var = ud2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wd2Var.r2, wd2Var.getContext());
        String M0 = uo6.M0(2131743121, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131743122, null);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new wi(ud2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void d() {
        oe2 oe2Var = (oe2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        se2 se2Var = oe2Var.y.d;
        se2Var.S = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            se2Var.T = true;
            se2Var.getMessagesController().w5(chat.id, 0L, false, false, false, new ne2(oe2Var, (byte) 1), new je2(oe2Var, chat, (byte) 4));
        }
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        eq3 eq3Var = ((vp3) this.c).b;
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
                t48 notificationsController = eq3Var.getNotificationsController();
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
        b51 b51Var = new b51(eq3Var.getParentActivity(), null);
        TextView textView = b51Var.b;
        if (z) {
            G = uo6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = uo6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            b51Var.h(2131624070, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            b51Var.h(2131624076, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        u51.g(eq3Var, b51Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn7.f():void");
    }

    private final void g() {
        fm4 fm4Var;
        mk4 mk4Var = (mk4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            fm4Var = (fm4) mk4Var.h.get(str);
        } else {
            fm4Var = (fm4) mk4Var.n.get(str);
        }
        mk4Var.y.remove(str);
        if (fm4Var != null) {
            mk4Var.n.remove(str);
            mk4Var.e.remove(fm4Var);
            mk4Var.f.remove(fm4Var);
            if (fm4Var.m != 3) {
                fm4Var.m = (byte) 2;
                Utilities.d.b(new bm4(fm4Var, (byte) 1));
                String str2 = fm4Var.l;
                if (str2 == null) {
                    Set set = n90.a;
                } else {
                    n90.a.remove(str2);
                }
                fm4Var.o.a();
                fm4Var.b();
            }
        }
    }

    private final void h() {
        ((lw4) this.c).V0((iw4) this.d, !this.b);
    }

    private final void i() {
        f35 f35Var = (f35) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = f35Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            f35Var.h = messages_botresults.next_offset;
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
            f35Var.d = false;
            f35Var.F(false);
            f35Var.f();
        }
    }

    private final void j() {
        qf5 qf5Var = (qf5) this.c;
        j32 j32Var = (j32) this.d;
        boolean z = this.b;
        if (!qf5Var.b) {
            try {
                if (j32Var.b == ((lf5) j32Var.c).l()) {
                    kbf.b = qf5Var;
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.s().P()) {
                        qf5Var.e = launchActivity;
                        try {
                            if (z) {
                                qf5Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                qf5Var.d();
                            } else {
                                qf5Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            qf5Var.a();
                            return;
                        }
                    }
                    qf5Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                qf5Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                rk4.g(e2, true);
                qf5Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void k() {
        um5 um5Var = (um5) this.c;
        um5 um5Var2 = (um5) this.d;
        if (this.b) {
            um5Var.y.removeView(um5Var2);
        }
        um5Var2.setVisibility(8);
        um5Var.D0 = null;
    }

    private final void l() {
        sz5 sz5Var = (sz5) this.c;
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
                            HashMap hashMap = sz5Var.l;
                            SparseArray sparseArray = sz5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                qz5 qz5Var = (qz5) hashMap.get(str);
                                if (qz5Var != null) {
                                    ArrayList arrayList = qz5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        qz5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        gz5 gz5Var = (gz5) sz5Var.k.get(z);
                        if (gz5Var != null) {
                            gz5Var.b(imageReceiver);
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

    private final void m() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        languageSelectActivity.getClass();
        ((ef) this.d).dismiss();
        if (!this.b) {
            cn.h3(new jc6(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void n() {
        String str = LaunchActivity.I1;
        ((LaunchActivity) this.c).v0((e) this.d, this.b, false);
    }

    private final void o() {
        hk0 hk0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hk0 hk0Var2 = (hk0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        kk0 e = kk0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            hk0Var = new hk0(str2, i, e.c);
        } else {
            hk0Var = null;
        }
        if (hk0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!kk0.e().j) {
                if (this.b || hk0Var2 == null || (xwa.S(hk0Var.b, hk0Var2.b) && hk0Var.a > hk0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new kuc(launchActivity, hk0Var).show();
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn7.run():void");
    }

    public jn7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public jn7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public jn7(boolean z, z63 z63Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = z63Var;
        this.d = context;
    }
}
