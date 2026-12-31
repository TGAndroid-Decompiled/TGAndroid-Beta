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
public final class kd7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public kd7(wu1 wu1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = wu1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.b():void");
    }

    private final void c() {
        ea2 ea2Var = (ea2) this.c;
        iqb iqbVar = (iqb) this.d;
        wa2 wa2Var = (wa2) ((st) ea2Var.H).e;
        wa2Var.S = false;
        if (!this.b && iqbVar.join_request) {
            iqbVar.join_request = false;
            wa2Var.T = true;
            wa2Var.getMessagesController().v5(iqbVar.id, 0L, false, false, false, new ua2(ea2Var, (byte) 1), new sa2(ea2Var, iqbVar, (byte) 4));
        }
    }

    private final void d() {
        ((sn2) this.c).U0((yjf) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        String G;
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        jl3 jl3Var = (jl3) ((uh2) this.c).c;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i2 >= size) {
                break;
            }
            qub qubVar = (qub) arrayList.get(i2);
            if (qubVar != null) {
                vu7 notificationsController = jl3Var.getNotificationsController();
                long j = qubVar.id;
                if (z) {
                    i = 3;
                } else {
                    i = 4;
                }
                notificationsController.W(j, i, 0L);
                i3++;
            }
            i2++;
        }
        j31 j31Var = new j31(jl3Var.getParentActivity(), null);
        TextView textView = j31Var.b;
        if (z) {
            G = rf6.G(i3, "NotificationsMutedHintChats", new Object[0]);
        } else {
            G = rf6.G(i3, "NotificationsUnmutedHintChats", new Object[0]);
        }
        textView.setText(G);
        if (z) {
            j31Var.h(2131624070, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            j31Var.h(2131624076, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        c41.g(jl3Var, j31Var, 1500).j();
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.f():void");
    }

    private final void g() {
        eg4 eg4Var;
        le4 le4Var = (le4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        if (!z) {
            eg4Var = (eg4) le4Var.h.get(str);
        } else {
            eg4Var = (eg4) le4Var.n.get(str);
        }
        le4Var.y.remove(str);
        if (eg4Var != null) {
            le4Var.n.remove(str);
            le4Var.e.remove(eg4Var);
            le4Var.f.remove(eg4Var);
            if (eg4Var.m != 3) {
                eg4Var.m = (byte) 2;
                Utilities.d.b(new ag4(eg4Var, (byte) 1));
                String str2 = eg4Var.l;
                if (str2 == null) {
                    Set set = q80.a;
                } else {
                    q80.a.remove(str2);
                }
                eg4Var.o.i();
                eg4Var.b();
            }
        }
    }

    private final void h() {
        ((zg4) this.c).j0((sp4) this.d, !this.b);
    }

    private final void i() {
        ((vp4) this.c).V0((sp4) this.d, !this.b);
    }

    private final void j() {
        mw4 mw4Var = (mw4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = mw4Var.c;
        if (tLObject instanceof kld) {
            kld kldVar = (kld) tLObject;
            mw4Var.h = kldVar.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < kldVar.results.size(); i++) {
                pmb pmbVar = kldVar.results.get(i);
                TLRPC.Document document = pmbVar.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = pmbVar.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (pmbVar.content != null) {
                        arrayList.add(pmbVar);
                    }
                }
            }
            mw4Var.d = false;
            mw4Var.F(false);
            mw4Var.f();
        }
    }

    private final void k() {
        q85 q85Var = (q85) this.c;
        g02 g02Var = (g02) this.d;
        boolean z = this.b;
        if (!q85Var.b) {
            try {
                if (g02Var.b == ((l85) g02Var.c).l()) {
                    syh.b = q85Var;
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null && !launchActivity.isFinishing() && !launchActivity.isDestroyed() && !launchActivity.s().P()) {
                        q85Var.e = launchActivity;
                        try {
                            if (z) {
                                q85Var.a();
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                q85Var.d();
                            } else {
                                q85Var.b();
                            }
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            q85Var.a();
                            return;
                        }
                    }
                    q85Var.c("AUTH_UNAVAILABLE");
                    return;
                }
                q85Var.c("STORAGE_CANCELED");
            } catch (Exception e2) {
                qe4.g(e2, true);
                q85Var.c("AUTH_UNAVAILABLE");
            }
        }
    }

    private final void l() {
        qe5 qe5Var = (qe5) this.c;
        qe5 qe5Var2 = (qe5) this.d;
        if (this.b) {
            qe5Var.y.removeView(qe5Var2);
        }
        qe5Var2.setVisibility(8);
        qe5Var.D0 = null;
    }

    private final void m() {
        sq5 sq5Var = (sq5) this.c;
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
                            HashMap hashMap = sq5Var.l;
                            SparseArray sparseArray = sq5Var.m;
                            String str = (String) sparseArray.get(z);
                            if (str != null) {
                                qq5 qq5Var = (qq5) hashMap.get(str);
                                if (qq5Var != null) {
                                    ArrayList arrayList = qq5Var.c;
                                    int indexOf = arrayList.indexOf(imageReceiver);
                                    if (indexOf >= 0) {
                                        arrayList.remove(indexOf);
                                        qq5Var.d.remove(indexOf);
                                    }
                                    if (arrayList.isEmpty()) {
                                        hashMap.remove(str);
                                    }
                                }
                                sparseArray.remove(z);
                            }
                        }
                        gq5 gq5Var = (gq5) sq5Var.k.get(z);
                        if (gq5Var != null) {
                            gq5Var.b(imageReceiver);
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
        ((bf) this.d).dismiss();
        if (!this.b) {
            pm.i3(new y26(languageSelectActivity, (byte) 2), 10L);
        }
    }

    private final void o() {
        String str = LaunchActivity.I1;
        ((LaunchActivity) this.c).v0((e) this.d, this.b, false);
    }

    private final void p() {
        fj0 fj0Var;
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        fj0 fj0Var2 = (fj0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        ij0 e = ij0.e();
        String str2 = e.a;
        if (str2 != null && (i = e.b) != 0) {
            fj0Var = new fj0(str2, i, e.c);
        } else {
            fj0Var = null;
        }
        if (fj0Var != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (!ij0.e().j) {
                if (this.b || fj0Var2 == null || (oia.S(fj0Var.b, fj0Var2.b) && fj0Var.a > fj0Var2.a)) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    try {
                        new khf(launchActivity, fj0Var).show();
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.run():void");
    }

    public kd7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public kd7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public kd7(boolean z, oh2 oh2Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = oh2Var;
        this.d = context;
    }
}
