package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class vr1 extends c6 {
    public final Context a;
    public final yv1 b;

    public vr1(yv1 yv1Var, Context context) {
        this.b = yv1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        qzc qzcVar;
        vub vubVar;
        qzc b2;
        boolean z3;
        boolean z4;
        int i2;
        wie wieVar;
        int i3;
        int i4;
        boolean z5;
        long j;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        boolean z6;
        qzc qzcVar2;
        a aVar;
        nve nveVar;
        yv1 yv1Var = this.b;
        SparseArray[] sparseArrayArr = yv1Var.v6;
        SparseArray[] sparseArrayArr2 = yv1Var.u6;
        SparseArray[] sparseArrayArr3 = yv1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (nveVar = yv1Var.r0) != null && nveVar.y > 0.0f) {
            nveVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!yv1Var.Nd.f) {
                aVar = ((e) yv1Var).actionBar;
                if (aVar.D()) {
                    yv1Var.S5(false);
                    return;
                } else if (yv1Var.k4 == 5 && (yv1Var.R6.isEmpty() || yv1Var.w4 == 0)) {
                    yv1Var.Ic();
                    return;
                } else if (yv1Var.k4 == 6 && yv1Var.e0.C()) {
                    yv1Var.mc(new Runnable(this) {
                        public final vr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            vr1 vr1Var = this.b;
                            switch (b) {
                                case 0:
                                    vr1Var.b.finishFragment();
                                    return;
                                default:
                                    yv1 yv1Var2 = vr1Var.b;
                                    Intent intent = new Intent(yv1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", yv1Var2.i4.link);
                                    yv1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!yv1Var.q5(true, true)) {
                    yv1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            yv1Var.Ua();
        } else if (i == 59) {
            if (yv1Var.getUserConfig().e() == yv1Var.q6) {
                yv1Var.getMessagesController().i5(true);
                yv1Var.t1.e(false, true);
                return;
            }
            tte tteVar = yv1Var.getMessagesController().m4;
            tteVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.channel = tteVar.getMessagesController().j1(-yv1Var.q6);
            tLMethod.enabled = false;
            tteVar.getConnectionsManager().sendRequest(tLMethod, new kpa(tteVar, (byte) 13));
            uue.U0(yv1Var);
        } else {
            String str = null;
            xa7 xa7Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (yv1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        xa7 xa7Var2 = (xa7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((qzcVar2 = yv1Var.f) == null || !qzcVar2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) yv1.i7(j3, xa7Var2, z6));
                        j3 = xa7Var2.d1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    nm.g(spannableStringBuilder);
                    yv1Var.o6();
                    yv1Var.R3.j(58, 0L, null);
                }
                yv1Var.S5(false);
            } else if (i == 12) {
                if (yv1Var.getParentActivity() != null) {
                    yv1Var.a6(null, null, false);
                }
            } else if (i == 11) {
                yv1Var.Ba(true);
            } else if (i == 69) {
                yv1Var.fc();
            } else if (i == 70) {
                tub tubVar = yv1Var.e;
                if (tubVar != null) {
                    yv1Var.presentFragment(yv1.ra(-tubVar.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = yv1Var.q6;
                if (pe2.p0(yv1Var.e)) {
                    i8 = ((e) yv1Var).currentAccount;
                    if (pe2.A(i8, yv1Var.e, 24)) {
                        j4 = yv1Var.w4;
                        j2 = yv1Var.q6;
                        long j5 = j4;
                        i7 = ((e) yv1Var).currentAccount;
                        o5b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) yv1Var).currentAccount;
                o5b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = yv1Var.q6;
                if (pe2.p0(yv1Var.e)) {
                    i6 = ((e) yv1Var).currentAccount;
                    if (pe2.A(i6, yv1Var.e, 24)) {
                        j6 = yv1Var.w4;
                        j = yv1Var.q6;
                        long j7 = j6;
                        i5 = ((e) yv1Var).currentAccount;
                        o5b.v(i5, false).z(j7, j, new po1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) yv1Var).currentAccount;
                o5b.v(i5, false).z(j72, j, new po1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (yv1Var.fc == null) {
                    yv1Var.Mc();
                } else {
                    yv1Var.S7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((xa7) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (yv1Var.C6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                yv1Var.K7();
                yv1Var.zd(0, true);
                yv1Var.Zd(false);
                MediaController.d0(yv1Var.getParentActivity(), yv1Var.getAccountInstance(), arrayList2, new ur1(this, z5, (byte) 0));
            } else if (i == 13) {
                if (yv1Var.getParentActivity() != null) {
                    yv1Var.showDialog(qk.S(yv1Var.getParentActivity(), yv1Var.h, yv1Var.Na).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (yv1Var.f != null && yv1Var.getParentActivity() != null) {
                        TextView textView = yv1Var.e2;
                        if (textView != null && textView.getTag() != null) {
                            yv1Var.gc(((Integer) yv1Var.e2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", yv1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        yv1Var.presentFragment(new bw2(bundle));
                    }
                } else if (i == 18) {
                    yv1Var.Xc(false);
                } else if (i == 24) {
                    try {
                        sy6 mediaDataController = yv1Var.getMediaDataController();
                        long j8 = yv1Var.f.id;
                        Pattern pattern = sy6.X1;
                        mediaDataController.A0(j8, 0, null);
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                } else if (i == 29) {
                    if (pe2.N(yv1Var.e)) {
                        hq0 hq0Var = new hq0(yv1Var.q6);
                        ahd ahdVar = yv1Var.W1;
                        hq0Var.X = ahdVar;
                        if (ahdVar != null) {
                            hq0Var.getMessagesController().I0().b(hq0Var.V, hq0Var.X, new aq0(hq0Var, (byte) 0));
                        }
                        yv1Var.presentFragment(hq0Var);
                        return;
                    }
                    yv1Var.getNotificationCenter().k(yv7.t3, Long.valueOf(yv1Var.q6));
                } else if (i == 21) {
                    int i14 = uj9.u1;
                    int currentAccount = yv1Var.getCurrentAccount();
                    Activity parentActivity = yv1Var.getParentActivity();
                    long a = yv1Var.a();
                    if (parentActivity != null) {
                        uj9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            xa7 xa7Var3 = (xa7) sparseArrayArr[i15].valueAt(i16);
                            yv1Var.getMediaDataController().d(2, xa7Var3, xa7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !yv1Var.w6);
                        }
                    }
                    yv1Var.S5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (xa7Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            xa7Var = (xa7) yv1Var.L6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (xa7Var != null && xa7Var.P4()) {
                        yv1Var.A5 = xa7Var;
                        yv1Var.eb(109);
                    } else {
                        yv1Var.Sc(xa7Var, false);
                    }
                    yv1Var.K7();
                    yv1Var.zd(0, true);
                    yv1Var.Zd(false);
                } else if (i == 64) {
                    i3 = ((e) yv1Var).currentAccount;
                    p99 c = q99.f(i3).c(yv1Var.n7());
                    Activity parentActivity2 = yv1Var.getParentActivity();
                    i4 = ((e) yv1Var).currentAccount;
                    m99.p0(parentActivity2, i4, yv1Var.j4, c, yv1Var.getResourceProvider(), new x0(this, c, (byte) 26));
                } else if (i == 14) {
                    a8 a8Var = new a8(0, yv1Var.getResourceProvider(), this.a, true, true);
                    a8Var.k(ki6.M0(2131753906, null), 2131231504, null);
                    a8Var.setOnClickListener(new o81(this, (byte) 10));
                    r7 r7Var = yv1Var.n0;
                    q6 q6Var = yv1Var.k0;
                    q6Var.a();
                    r7Var.U(a8Var, q6Var.m);
                } else if (i == 30) {
                    yv1Var.getSendMessagesHelper().q0(tfa.c("/help", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    yv1Var.getSendMessagesHelper().q0(tfa.c("/settings", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (yv1Var.t8()) {
                        str = "";
                    }
                    yv1Var.Ma(str);
                } else if (i == 62) {
                    yv1Var.getMessagesController().o4.L(yv1Var.a(), false, true);
                    if (!yv1Var.getMessagesController().o4.M(yv1Var.a(), true)) {
                        yv1Var.Sd(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        yv1Var.oc();
                    } else if (i == 60) {
                        if (yv1Var.v4 != null) {
                            tte tteVar2 = yv1Var.getMessagesController().m4;
                            long j9 = yv1Var.e.id;
                            TLRPC.TL_forumTopic tL_forumTopic = yv1Var.v4;
                            int i19 = tL_forumTopic.id;
                            tL_forumTopic.closed = true;
                            tteVar2.A(i19, j9, true);
                            yv1Var.Td();
                            yv1Var.fd(false);
                            yv1Var.Sd(true);
                        }
                    } else if (i == 61) {
                        uue.U0(yv1Var);
                    } else if (i == 65) {
                        nm.g(yv1Var.i4.link);
                        u41.b0(LaunchActivity.R()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final vr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                vr1 vr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        vr1Var.b.finishFragment();
                                        return;
                                    default:
                                        yv1 yv1Var2 = vr1Var.b;
                                        Intent intent = new Intent(yv1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", yv1Var2.i4.link);
                                        yv1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (yv1Var.e0.C()) {
                            yv1Var.mc(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = yv1Var.getParentActivity();
                        i2 = ((e) yv1Var).currentAccount;
                        wrb wrbVar = yv1Var.i4;
                        wieVar = ((e) yv1Var).resourceProvider;
                        e61.p0(parentActivity3, i2, wrbVar, wieVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
                        String M0 = ki6.M0(2131752650, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131752651, null);
                        alertDialog$Builder.j(ki6.M0(2131745885, null), new ld1(this, (byte) 9));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        yv1Var.showDialog(zeVar);
                        TextView textView2 = (TextView) zeVar.d(-1);
                        if (textView2 != null) {
                            cke.X(textView2, aje.k7, yv1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (yv1Var.v8() && yv1Var.K6() != null) {
                            nm.x1(yv1Var.q1);
                            yv1Var.r0.requestLayout();
                            nve nveVar2 = yv1Var.r0;
                            nveVar2.n();
                            nveVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        zse n0 = zse.n0(-yv1Var.q6, 0L);
                        n0.H = yv1Var;
                        yv1Var.presentFragment(n0);
                    } else if (i == 888) {
                        yv1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = l.g1;
                        u41.b0(yv1Var).t("No rich message copied", null).j();
                    }
                } else if (yv1Var.f != null && yv1Var.getParentActivity() != null) {
                    qzc qzcVar3 = yv1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    rzc rzcVar = yv1Var.z8;
                    if (rzcVar != null && rzcVar.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    yhf.m(qzcVar3, z3, z4, yv1Var.getParentActivity(), yv1Var.getMessagesController().c2(yv1Var.f.id), yv1Var.getAccountInstance());
                }
            } else if (yv1Var.getParentActivity() != null) {
                if (i == 15 && pe2.p0(yv1Var.e)) {
                    if (yv1Var.w4 != 0 && (b2 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.w4))) != null) {
                        qk.q(yv1Var, -1, b2, yv1Var.e, true, new y11(this, b2, (byte) 17), yv1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                vub vubVar2 = yv1Var.y8;
                if (vubVar2 != null && vubVar2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (yv1Var.h != null || (((qzcVar = yv1Var.f) == null || n6f.D(qzcVar) || n6f.z(yv1Var.f)) && ((vubVar = yv1Var.y8) == null || !vubVar.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tub tubVar2 = yv1Var.e;
                    boolean z8 = z2;
                    qzc qzcVar4 = yv1Var.f;
                    if (yv1Var.h == null) {
                        z7 = false;
                    }
                    qk.r(yv1Var, z8, tubVar2, qzcVar4, z7, true, false, z, new oi(this, i, z));
                    return;
                }
                boolean z9 = z;
                qk.q(yv1Var, -1, yv1Var.f, yv1Var.e, z9, new e51(this, z9, (byte) 2), yv1Var.getResourceProvider());
            }
        }
    }
}
