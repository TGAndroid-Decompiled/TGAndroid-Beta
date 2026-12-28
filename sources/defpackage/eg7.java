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
public final class eg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public eg7(yv1 yv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = yv1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.b():void");
    }

    private final void c() {
        kb2 kb2Var = (kb2) this.c;
        tub tubVar = (tub) this.d;
        dc2 dc2Var = (dc2) ((m82) kb2Var.H).e;
        dc2Var.S = false;
        if (!this.b && tubVar.join_request) {
            tubVar.join_request = false;
            dc2Var.T = true;
            dc2Var.getMessagesController().x5(tubVar.id, 0L, false, false, false, new bc2(kb2Var, (byte) 1), new zb2(kb2Var, tubVar, (byte) 4));
        }
    }

    private final void d() {
        ((fp2) this.c).U0((d8f) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        zm3 zm3Var = ((qm3) this.c).b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i2 >= size) {
                break;
            }
            yxb yxbVar = (yxb) arrayList.get(i2);
            if (yxbVar != null) {
                xx7 notificationsController = zm3Var.getNotificationsController();
                long j = yxbVar.id;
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
        u31 u31Var = new u31(zm3Var.getParentActivity(), null);
        TextView textView = u31Var.b;
        if (z) {
            G = ki6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = ki6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            u31Var.h(2131624070, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            u31Var.h(2131624076, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        n41.g(zm3Var, u31Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.f():void");
    }

    private final void g() {
        hi4 hi4Var;
        og4 og4Var = (og4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            hi4Var = (hi4) og4Var.h.get(str);
        } else {
            hi4Var = (hi4) og4Var.n.get(str);
        }
        og4Var.y.remove(str);
        if (hi4Var != null) {
            og4Var.n.remove(str);
            og4Var.e.remove(hi4Var);
            og4Var.f.remove(hi4Var);
            if (hi4Var.m != 3) {
                hi4Var.m = (byte) 2;
                Utilities.d.b(new di4(hi4Var, (byte) 1));
                String str2 = hi4Var.l;
                if (str2 == null) {
                    Set set = v80.a;
                } else {
                    v80.a.remove(str2);
                }
                hi4Var.o.j();
                hi4Var.b();
            }
        }
    }

    private final void h() {
        ((ej4) this.c).k0((fs4) this.d, !this.b);
    }

    private final void i() {
        ((is4) this.c).V0((fs4) this.d, !this.b);
    }

    private final void j() {
        bz4 bz4Var = (bz4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = bz4Var.c;
        if (tLObject instanceof kad) {
            kad kadVar = (kad) tLObject;
            bz4Var.h = kadVar.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < kadVar.results.size(); i++) {
                frb frbVar = kadVar.results.get(i);
                TLRPC.Document document = frbVar.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = frbVar.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (frbVar.content != null) {
                        arrayList.add(frbVar);
                    }
                }
            }
            bz4Var.d = false;
            bz4Var.F(false);
            bz4Var.f();
        }
    }

    private final void k() {
        ib5 ib5Var = (ib5) this.c;
        j12 j12Var = (j12) this.d;
        boolean z = this.b;
        if (!ib5Var.b) {
            try {
                if (j12Var.b == ((db5) j12Var.c).l()) {
                    zmh.b = ib5Var;
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.s().P()) {
                        ib5Var.e = launchActivity;
                        try {
                            if (z) {
                                ib5Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                ib5Var.d();
                            } else {
                                ib5Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            ib5Var.a();
                            return;
                        }
                    }
                    ib5Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                ib5Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                tg4.g(e2, true);
                ib5Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        lh5 lh5Var = (lh5) this.c;
        lh5 lh5Var2 = (lh5) this.d;
        if (this.b) {
            lh5Var.y.removeView(lh5Var2);
        }
        lh5Var2.setVisibility(8);
        lh5Var.D0 = null;
    }

    private final void m() {
        xt5 xt5Var = (xt5) this.c;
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
                            HashMap hashMap = xt5Var.l;
                            SparseArray sparseArray = xt5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                vt5 vt5Var = (vt5) hashMap.get(str);
                                if (vt5Var != null) {
                                    ArrayList arrayList = vt5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        vt5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        lt5 lt5Var = (lt5) xt5Var.k.get(z);
                        if (lt5Var != null) {
                            lt5Var.b(imageReceiver);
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
            nm.i3(new g66(languageSelectActivity, (byte) 2), 10L);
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
                if (this.b || lj0Var2 == null || (fna.S(lj0Var.b, lj0Var2.b) && lj0Var.a > lj0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new o5f(launchActivity, lj0Var).show();
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.run():void");
    }

    public eg7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public eg7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public eg7(boolean z, bl2 bl2Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = bl2Var;
        this.d = context;
    }
}
