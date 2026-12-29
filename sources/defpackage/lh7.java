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
public final class lh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public lh7(yv1 yv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = yv1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh7.b():void");
    }

    private final void c() {
        lb2 lb2Var = (lb2) this.c;
        bxb bxbVar = (bxb) this.d;
        ec2 ec2Var = (ec2) ((n82) lb2Var.H).e;
        ec2Var.S = false;
        if (!this.b && bxbVar.join_request) {
            bxbVar.join_request = false;
            ec2Var.T = true;
            ec2Var.getMessagesController().v5(bxbVar.id, 0L, false, false, false, new cc2(lb2Var, (byte) 1), new ac2(lb2Var, bxbVar, (byte) 4));
        }
    }

    private final void d() {
        ((gp2) this.c).U0((ubf) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        an3 an3Var = ((rm3) this.c).b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i2 >= size) {
                break;
            }
            g0c g0cVar = (g0c) arrayList.get(i2);
            if (g0cVar != null) {
                dz7 notificationsController = an3Var.getNotificationsController();
                long j = g0cVar.id;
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
        v31 v31Var = new v31(an3Var.getParentActivity(), null);
        TextView textView = v31Var.b;
        if (z) {
            G = fj6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = fj6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            v31Var.h(2131624070, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            v31Var.h(2131624076, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        o41.g(an3Var, v31Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh7.f():void");
    }

    private final void g() {
        ii4 ii4Var;
        pg4 pg4Var = (pg4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            ii4Var = (ii4) pg4Var.h.get(str);
        } else {
            ii4Var = (ii4) pg4Var.n.get(str);
        }
        pg4Var.y.remove(str);
        if (ii4Var != null) {
            pg4Var.n.remove(str);
            pg4Var.e.remove(ii4Var);
            pg4Var.f.remove(ii4Var);
            if (ii4Var.m != 3) {
                ii4Var.m = (byte) 2;
                Utilities.d.b(new ei4(ii4Var, (byte) 1));
                String str2 = ii4Var.l;
                if (str2 == null) {
                    Set set = v80.a;
                } else {
                    v80.a.remove(str2);
                }
                ii4Var.o.j();
                ii4Var.b();
            }
        }
    }

    private final void h() {
        ((fj4) this.c).k0((gs4) this.d, !this.b);
    }

    private final void i() {
        ((js4) this.c).V0((gs4) this.d, !this.b);
    }

    private final void j() {
        cz4 cz4Var = (cz4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = cz4Var.c;
        if (tLObject instanceof edd) {
            edd eddVar = (edd) tLObject;
            cz4Var.h = eddVar.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < eddVar.results.size(); i++) {
                ntb ntbVar = eddVar.results.get(i);
                TLRPC.Document document = ntbVar.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = ntbVar.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (ntbVar.content != null) {
                        arrayList.add(ntbVar);
                    }
                }
            }
            cz4Var.d = false;
            cz4Var.F(false);
            cz4Var.f();
        }
    }

    private final void k() {
        kb5 kb5Var = (kb5) this.c;
        k12 k12Var = (k12) this.d;
        boolean z = this.b;
        if (!kb5Var.b) {
            try {
                if (k12Var.b == ((fb5) k12Var.c).l()) {
                    oqh.b = kb5Var;
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.s().P()) {
                        kb5Var.e = launchActivity;
                        try {
                            if (z) {
                                kb5Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                kb5Var.d();
                            } else {
                                kb5Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            kb5Var.a();
                            return;
                        }
                    }
                    kb5Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                kb5Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                ug4.g(e2, true);
                kb5Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        nh5 nh5Var = (nh5) this.c;
        nh5 nh5Var2 = (nh5) this.d;
        if (this.b) {
            nh5Var.y.removeView(nh5Var2);
        }
        nh5Var2.setVisibility(8);
        nh5Var.D0 = null;
    }

    private final void m() {
        zt5 zt5Var = (zt5) this.c;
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
                            HashMap hashMap = zt5Var.l;
                            SparseArray sparseArray = zt5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                xt5 xt5Var = (xt5) hashMap.get(str);
                                if (xt5Var != null) {
                                    ArrayList arrayList = xt5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        xt5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        nt5 nt5Var = (nt5) zt5Var.k.get(z);
                        if (nt5Var != null) {
                            nt5Var.b(imageReceiver);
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
        ((ze) this.d).dismiss();
        if (!this.b) {
            nm.i3(new j66(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.I1;
        ((LaunchActivity) this.c).v0((e) this.d, this.b, false);
    }

    private final void p() {
        lj0 lj0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        lj0 lj0Var2 = (lj0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        oj0 e = oj0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            lj0Var = new lj0(str2, i, e.c);
        } else {
            lj0Var = null;
        }
        if (lj0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!oj0.e().j) {
                if (this.b || lj0Var2 == null || (apa.S(lj0Var.b, lj0Var2.b) && lj0Var.a > lj0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new g9f(launchActivity, lj0Var).show();
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh7.run():void");
    }

    public lh7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public lh7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public lh7(boolean z, cl2 cl2Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = cl2Var;
        this.d = context;
    }
}
