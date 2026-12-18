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
public final class hm7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public hm7(zw1 zw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = zw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm7.b():void");
    }

    private final void c() {
        uc2 uc2Var = (uc2) this.c;
        wc2 wc2Var = uc2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wc2Var.r2, wc2Var.getContext());
        String M0 = on6.M0(2131743194, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131743195, null);
        alertDialog$Builder.j(on6.M0(2131747437, null), new wh(uc2Var, (TLRPC.TL_username) this.d, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void d() {
        od2 od2Var = (od2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        sd2 sd2Var = od2Var.y.d;
        sd2Var.S = false;
        if (!this.b && chat.join_request) {
            chat.join_request = false;
            sd2Var.T = true;
            sd2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new md2(od2Var, (byte) 1), new nd2(od2Var, chat, (byte) 3));
        }
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        bp3 bp3Var = ((so3) this.c).b;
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
                t38 notificationsController = bp3Var.getNotificationsController();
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
        d41 d41Var = new d41(bp3Var.getParentActivity(), null);
        TextView textView = d41Var.b;
        if (z) {
            G = on6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = on6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            d41Var.h(2131624069, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            d41Var.h(2131624075, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w41.g(bp3Var, d41Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm7.f():void");
    }

    private final void g() {
        dl4 dl4Var;
        kj4 kj4Var = (kj4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            dl4Var = (dl4) kj4Var.h.get(str);
        } else {
            dl4Var = (dl4) kj4Var.n.get(str);
        }
        kj4Var.y.remove(str);
        if (dl4Var != null) {
            kj4Var.n.remove(str);
            kj4Var.e.remove(dl4Var);
            kj4Var.f.remove(dl4Var);
            if (dl4Var.m != 3) {
                dl4Var.m = (byte) 2;
                Utilities.d.b(new zk4(dl4Var, (byte) 1));
                String str2 = dl4Var.l;
                if (str2 == null) {
                    Set set = n80.a;
                } else {
                    n80.a.remove(str2);
                }
                dl4Var.o.a();
                dl4Var.b();
            }
        }
    }

    private final void h() {
        ((jv4) this.c).U0((gv4) this.d, !this.b);
    }

    private final void i() {
        d25 d25Var = (d25) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = d25Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            d25Var.h = messages_botresults.next_offset;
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
            d25Var.d = false;
            d25Var.F(false);
            d25Var.f();
        }
    }

    private final void j() {
        le5 le5Var = (le5) this.c;
        o22 o22Var = (o22) this.d;
        boolean z = this.b;
        if (!le5Var.b) {
            try {
                if (o22Var.b == ((ge5) o22Var.c).l()) {
                    faf.b = le5Var;
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.s().P()) {
                        le5Var.e = launchActivity;
                        try {
                            if (z) {
                                le5Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                le5Var.d();
                            } else {
                                le5Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            le5Var.a();
                            return;
                        }
                    }
                    le5Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                le5Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                pj4.g(e2, true);
                le5Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void k() {
        rl5 rl5Var = (rl5) this.c;
        rl5 rl5Var2 = (rl5) this.d;
        if (this.b) {
            rl5Var.y.removeView(rl5Var2);
        }
        rl5Var2.setVisibility(8);
        rl5Var.D0 = null;
    }

    private final void l() {
        py5 py5Var = (py5) this.c;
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
                            HashMap hashMap = py5Var.l;
                            SparseArray sparseArray = py5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                ny5 ny5Var = (ny5) hashMap.get(str);
                                if (ny5Var != null) {
                                    ArrayList arrayList = ny5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        ny5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        dy5 dy5Var = (dy5) py5Var.k.get(z);
                        if (dy5Var != null) {
                            dy5Var.b(imageReceiver);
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
        ((ee) this.d).dismiss();
        if (!this.b) {
            cm.g3(new eb6(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void n() {
        hj0 hj0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hj0 hj0Var2 = (hj0) this.d;
        String str = LaunchActivity.G1;
        ((ApplicationLoaderImpl) a.a).getClass();
        kj0 e = kj0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            hj0Var = new hj0(str2, i, e.c);
        } else {
            hj0Var = null;
        }
        if (hj0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!kj0.e().j) {
                if (this.b || hj0Var2 == null || (hwa.Q(hj0Var.b, hj0Var2.b) && hj0Var.a > hj0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new ltc(launchActivity, hj0Var).show();
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
            }
        }
    }

    private final void o() {
        String str = LaunchActivity.G1;
        ((LaunchActivity) this.c).u0((e) this.d, this.b, false);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm7.run():void");
    }

    public hm7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public hm7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public hm7(boolean z, re3 re3Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = re3Var;
        this.d = context;
    }
}
