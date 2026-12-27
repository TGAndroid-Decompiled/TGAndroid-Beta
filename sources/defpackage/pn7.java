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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class pn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public pn7(rx1 rx1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = rx1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn7.b():void");
    }

    private final void c() {
        he2 he2Var = (he2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        le2 le2Var = he2Var.y.d;
        le2Var.S = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            le2Var.T = true;
            le2Var.getMessagesController().x5(chat.id, 0L, false, false, false, new ge2(he2Var, (byte) 1), new ce2(he2Var, chat, (byte) 4));
        }
    }

    private final void d() {
        ((ur2) this.c).U0((qhe) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        zp3 zp3Var = ((qp3) this.c).b;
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
                c58 notificationsController = zp3Var.getNotificationsController();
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
        x41 x41Var = new x41(zp3Var.getParentActivity(), null);
        TextView textView = x41Var.b;
        if (z) {
            G = qo6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = qo6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            x41Var.h(2131624070, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            x41Var.h(2131624076, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        q51.g(zp3Var, x41Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn7.f():void");
    }

    private final void g() {
        am4 am4Var;
        hk4 hk4Var = (hk4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            am4Var = (am4) hk4Var.h.get(str);
        } else {
            am4Var = (am4) hk4Var.n.get(str);
        }
        hk4Var.y.remove(str);
        if (am4Var != null) {
            hk4Var.n.remove(str);
            hk4Var.e.remove(am4Var);
            hk4Var.f.remove(am4Var);
            if (am4Var.m != 3) {
                am4Var.m = (byte) 2;
                Utilities.d.b(new wl4(am4Var, (byte) 1));
                String str2 = am4Var.l;
                if (str2 == null) {
                    Set set = l90.a;
                } else {
                    l90.a.remove(str2);
                }
                am4Var.o.a();
                am4Var.b();
            }
        }
    }

    private final void h() {
        ((wm4) this.c).k0((ew4) this.d, !this.b);
    }

    private final void i() {
        ((hw4) this.c).V0((ew4) this.d, !this.b);
    }

    private final void j() {
        b35 b35Var = (b35) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = b35Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            b35Var.h = messages_botresults.next_offset;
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
            b35Var.d = false;
            b35Var.F(false);
            b35Var.f();
        }
    }

    private final void k() {
        mf5 mf5Var = (mf5) this.c;
        e32 e32Var = (e32) this.d;
        boolean z = this.b;
        if (!mf5Var.b) {
            try {
                if (e32Var.b == ((hf5) e32Var.c).l()) {
                    zvg.b = mf5Var;
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.t().P()) {
                        mf5Var.e = launchActivity;
                        try {
                            if (z) {
                                mf5Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                mf5Var.d();
                            } else {
                                mf5Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            mf5Var.a();
                            return;
                        }
                    }
                    mf5Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                mf5Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                mk4.g(e2, true);
                mf5Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        pm5 pm5Var = (pm5) this.c;
        pm5 pm5Var2 = (pm5) this.d;
        if (this.b) {
            pm5Var.y.removeView(pm5Var2);
        }
        pm5Var2.setVisibility(8);
        pm5Var.D0 = null;
    }

    private final void m() {
        nz5 nz5Var = (nz5) this.c;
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
                            HashMap hashMap = nz5Var.l;
                            SparseArray sparseArray = nz5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                lz5 lz5Var = (lz5) hashMap.get(str);
                                if (lz5Var != null) {
                                    ArrayList arrayList = lz5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        lz5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        bz5 bz5Var = (bz5) nz5Var.k.get(z);
                        if (bz5Var != null) {
                            bz5Var.b(imageReceiver);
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
        ((df) this.d).dismiss();
        if (!this.b) {
            an.i3(new ec6(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.I1;
        ((LaunchActivity) this.c).v0((e) this.d, this.b, false);
    }

    private final void p() {
        ek0 ek0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ek0 ek0Var2 = (ek0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        hk0 e = hk0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            ek0Var = new ek0(str2, i, e.c);
        } else {
            ek0Var = null;
        }
        if (ek0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!hk0.e().j) {
                if (this.b || ek0Var2 == null || (pxa.S(ek0Var.b, ek0Var2.b) && ek0Var.a > ek0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new yee(launchActivity, ek0Var).show();
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn7.run():void");
    }

    public pn7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public pn7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public pn7(boolean z, t63 t63Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = t63Var;
        this.d = context;
    }
}
