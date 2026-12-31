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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class dr1 extends e6 {
    public final Context a;
    public final wu1 b;

    public dr1(wu1 wu1Var, Context context) {
        this.b = wu1Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        boolean z;
        boolean z2;
        s8d s8dVar;
        lqb lqbVar;
        s8d b2;
        boolean z3;
        boolean z4;
        int i2;
        wue wueVar;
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
        s8d s8dVar2;
        a aVar;
        b7f b7fVar;
        wu1 wu1Var = this.b;
        SparseArray[] sparseArrayArr = wu1Var.v6;
        SparseArray[] sparseArrayArr2 = wu1Var.u6;
        SparseArray[] sparseArrayArr3 = wu1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (b7fVar = wu1Var.r0) != null && b7fVar.y > 0.0f) {
            b7fVar.d();
        }
        boolean z7 = true;
        if (i == -1) {
            if (!wu1Var.Nd.f) {
                aVar = ((e) wu1Var).actionBar;
                if (aVar.D()) {
                    wu1Var.S5(false);
                    return;
                } else if (wu1Var.k4 == 5 && (wu1Var.R6.isEmpty() || wu1Var.w4 == 0)) {
                    wu1Var.Kc();
                    return;
                } else if (wu1Var.k4 == 6 && wu1Var.e0.C()) {
                    wu1Var.oc(new Runnable(this) {
                        public final dr1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            dr1 dr1Var = this.b;
                            switch (b) {
                                case 0:
                                    dr1Var.b.finishFragment();
                                    return;
                                default:
                                    wu1 wu1Var2 = dr1Var.b;
                                    Intent intent = new Intent(wu1Var2.getParentActivity(), LaunchActivity.class);
                                    intent.setAction("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", wu1Var2.i4.link);
                                    wu1Var2.startActivityForResult(intent, 500);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!wu1Var.q5(true, true)) {
                    wu1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            }
            wu1Var.Ua();
        } else if (i == 59) {
            if (wu1Var.getUserConfig().e() == wu1Var.q6) {
                wu1Var.getMessagesController().g5(true);
                wu1Var.t1.e(false, true);
                return;
            }
            r5f r5fVar = wu1Var.getMessagesController().m4;
            r5fVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.channel = r5fVar.getMessagesController().j1(-wu1Var.q6);
            tLMethod.enabled = false;
            r5fVar.getConnectionsManager().sendRequest(tLMethod, new oka(r5fVar, (byte) 13));
            l6f.U0(wu1Var);
        } else {
            String str = null;
            z77 z77Var = null;
            if (i == 10) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long j3 = 0;
                for (int i9 = 1; i9 >= 0; i9--) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                        arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                    }
                    if (wu1Var.h == null) {
                        Collections.sort(arrayList);
                    } else {
                        Collections.sort(arrayList, Collections.reverseOrder());
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        z77 z77Var2 = (z77) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                        }
                        if (arrayList.size() != 1 && ((s8dVar2 = wu1Var.f) == null || !s8dVar2.self)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        spannableStringBuilder.append((CharSequence) wu1.i7(j3, z77Var2, z6));
                        j3 = z77Var2.d1();
                    }
                }
                if (spannableStringBuilder.length() != 0) {
                    pm.g(spannableStringBuilder);
                    wu1Var.o6();
                    wu1Var.R3.j(58, 0L, null);
                }
                wu1Var.S5(false);
            } else if (i == 12) {
                if (wu1Var.getParentActivity() != null) {
                    wu1Var.a6(null, null, false);
                }
            } else if (i == 11) {
                wu1Var.Ba(true);
            } else if (i == 69) {
                wu1Var.hc();
            } else if (i == 70) {
                iqb iqbVar = wu1Var.e;
                if (iqbVar != null) {
                    wu1Var.presentFragment(wu1.ra(-iqbVar.linked_monoforum_id));
                }
            } else if (i == 72) {
                long j4 = wu1Var.q6;
                if (gd2.p0(wu1Var.e)) {
                    i8 = ((e) wu1Var).currentAccount;
                    if (gd2.A(i8, wu1Var.e, 24)) {
                        j4 = wu1Var.w4;
                        j2 = wu1Var.q6;
                        long j5 = j4;
                        i7 = ((e) wu1Var).currentAccount;
                        l0b.v(i7, false).h0(j5, j2, false, false);
                    }
                }
                j2 = 0;
                long j52 = j4;
                i7 = ((e) wu1Var).currentAccount;
                l0b.v(i7, false).h0(j52, j2, false, false);
            } else if (i == 71) {
                long j6 = wu1Var.q6;
                if (gd2.p0(wu1Var.e)) {
                    i6 = ((e) wu1Var).currentAccount;
                    if (gd2.A(i6, wu1Var.e, 24)) {
                        j6 = wu1Var.w4;
                        j = wu1Var.q6;
                        long j7 = j6;
                        i5 = ((e) wu1Var).currentAccount;
                        l0b.v(i5, false).z(j7, j, new yn1(this, j7, j, (byte) 1));
                    }
                }
                j = 0;
                long j72 = j6;
                i5 = ((e) wu1Var).currentAccount;
                l0b.v(i5, false).z(j72, j, new yn1(this, j72, j, (byte) 1));
            } else if (i == 28) {
                if (wu1Var.fc == null) {
                    wu1Var.Oc();
                } else {
                    wu1Var.S7();
                }
            } else if (i == 25) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 1; i12 >= 0; i12--) {
                    for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                        arrayList2.add((z77) sparseArrayArr3[i12].valueAt(i13));
                    }
                    sparseArrayArr3[i12].clear();
                    sparseArrayArr2[i12].clear();
                    sparseArrayArr[i12].clear();
                }
                if (wu1Var.C6 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                wu1Var.K7();
                wu1Var.Bd(0, true);
                wu1Var.be(false);
                MediaController.d0(wu1Var.getParentActivity(), wu1Var.getAccountInstance(), arrayList2, new cr1(this, z5, (byte) 0));
            } else if (i == 13) {
                if (wu1Var.getParentActivity() != null) {
                    wu1Var.showDialog(sk.S(wu1Var.getParentActivity(), wu1Var.h, wu1Var.Na).a);
                }
            } else if (i != 15 && i != 16 && i != 26) {
                if (i == 17) {
                    if (wu1Var.f != null && wu1Var.getParentActivity() != null) {
                        TextView textView = wu1Var.e2;
                        if (textView != null && textView.getTag() != null) {
                            wu1Var.ic(((Integer) wu1Var.e2.getTag()).intValue(), null);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", wu1Var.f.id);
                        bundle.putBoolean("addContact", true);
                        wu1Var.presentFragment(new nu2(bundle));
                    }
                } else if (i == 18) {
                    wu1Var.Zc(false);
                } else if (i == 24) {
                    try {
                        cw6 mediaDataController = wu1Var.getMediaDataController();
                        long j8 = wu1Var.f.id;
                        Pattern pattern = cw6.X1;
                        mediaDataController.A0(j8, 0, null);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                } else if (i == 29) {
                    if (gd2.N(wu1Var.e)) {
                        zp0 zp0Var = new zp0(wu1Var.q6);
                        osd osdVar = wu1Var.W1;
                        zp0Var.X = osdVar;
                        if (osdVar != null) {
                            zp0Var.getMessagesController().I0().G(zp0Var.V, zp0Var.X, new tp0(zp0Var, (byte) 0));
                        }
                        wu1Var.presentFragment(zp0Var);
                        return;
                    }
                    wu1Var.getNotificationCenter().k(ws7.t3, Long.valueOf(wu1Var.q6));
                } else if (i == 21) {
                    int i14 = bg9.u1;
                    int currentAccount = wu1Var.getCurrentAccount();
                    Activity parentActivity = wu1Var.getParentActivity();
                    long a = wu1Var.a();
                    if (parentActivity != null) {
                        bg9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                    }
                } else if (i == 22) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                            z77 z77Var3 = (z77) sparseArrayArr[i15].valueAt(i16);
                            wu1Var.getMediaDataController().d(2, z77Var3, z77Var3.I0(), (int) (System.currentTimeMillis() / 1000), !wu1Var.w6);
                        }
                    }
                    wu1Var.S5(false);
                } else if (i == 23) {
                    for (int i17 = 1; i17 >= 0; i17--) {
                        if (z77Var == null && sparseArrayArr3[i17].size() == 1) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                                arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                            }
                            z77Var = (z77) wu1Var.L6[i17].get(((Integer) arrayList3.get(0)).intValue());
                        }
                        sparseArrayArr3[i17].clear();
                        sparseArrayArr2[i17].clear();
                        sparseArrayArr[i17].clear();
                    }
                    if (z77Var != null && z77Var.Q4()) {
                        wu1Var.A5 = z77Var;
                        wu1Var.eb(109);
                    } else {
                        wu1Var.Uc(z77Var, false);
                    }
                    wu1Var.K7();
                    wu1Var.Bd(0, true);
                    wu1Var.be(false);
                } else if (i == 64) {
                    i3 = ((e) wu1Var).currentAccount;
                    b69 c = c69.f(i3).c(wu1Var.n7());
                    Activity parentActivity2 = wu1Var.getParentActivity();
                    i4 = ((e) wu1Var).currentAccount;
                    y59.o0(parentActivity2, i4, wu1Var.j4, c, wu1Var.getResourceProvider(), new x0(this, c, (byte) 25));
                } else if (i == 14) {
                    c8 c8Var = new c8(0, wu1Var.getResourceProvider(), this.a, true, true);
                    c8Var.k(rf6.M0(2131753906, null), 2131231504, null);
                    c8Var.setOnClickListener(new d81(this, (byte) 10));
                    t7 t7Var = wu1Var.n0;
                    s6 s6Var = wu1Var.k0;
                    s6Var.a();
                    t7Var.V(c8Var, s6Var.m);
                } else if (i == 30) {
                    wu1Var.getSendMessagesHelper().q0(fba.d("/help", wu1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 31) {
                    wu1Var.getSendMessagesHelper().q0(fba.d("/settings", wu1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                } else if (i == 40) {
                    if (wu1Var.t8()) {
                        str = "";
                    }
                    wu1Var.Ma(str);
                } else if (i == 62) {
                    wu1Var.getMessagesController().o4.T(wu1Var.a(), false, true);
                    if (!wu1Var.getMessagesController().o4.U(wu1Var.a(), true)) {
                        wu1Var.Ud(true);
                    }
                } else if (i != 32 && i != 33) {
                    if (i == 27) {
                        wu1Var.qc();
                    } else if (i == 60) {
                        if (wu1Var.v4 != null) {
                            r5f r5fVar2 = wu1Var.getMessagesController().m4;
                            long j9 = wu1Var.e.id;
                            fyb fybVar = wu1Var.v4;
                            int i19 = fybVar.id;
                            fybVar.closed = true;
                            r5fVar2.A(i19, j9, true);
                            wu1Var.Vd();
                            wu1Var.hd(false);
                            wu1Var.Ud(true);
                        }
                    } else if (i == 61) {
                        l6f.U0(wu1Var);
                    } else if (i == 65) {
                        pm.g(wu1Var.i4.link);
                        j41.b0(LaunchActivity.R()).k(false).j();
                    } else if (i == 66) {
                        Runnable runnable = new Runnable(this) {
                            public final dr1 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r2;
                                dr1 dr1Var = this.b;
                                switch (b) {
                                    case 0:
                                        dr1Var.b.finishFragment();
                                        return;
                                    default:
                                        wu1 wu1Var2 = dr1Var.b;
                                        Intent intent = new Intent(wu1Var2.getParentActivity(), LaunchActivity.class);
                                        intent.setAction("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", wu1Var2.i4.link);
                                        wu1Var2.startActivityForResult(intent, 500);
                                        return;
                                }
                            }
                        };
                        if (wu1Var.e0.C()) {
                            wu1Var.oc(runnable);
                        } else {
                            runnable.run();
                        }
                    } else if (i == 67) {
                        Activity parentActivity3 = wu1Var.getParentActivity();
                        i2 = ((e) wu1Var).currentAccount;
                        lnb lnbVar = wu1Var.i4;
                        wueVar = ((e) wu1Var).resourceProvider;
                        t51.o0(parentActivity3, i2, lnbVar, wueVar);
                    } else if (i == 68) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.getResourceProvider(), wu1Var.getParentActivity());
                        String M0 = rf6.M0(2131752650, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131752651, null);
                        alertDialog$Builder.j(rf6.M0(2131745852, null), new xc1(this, (byte) 9));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        wu1Var.showDialog(bfVar);
                        TextView textView2 = (TextView) bfVar.d(-1);
                        if (textView2 != null) {
                            bwe.X(textView2, ave.k7, wu1Var.getResourceProvider());
                        }
                    } else if (i == 75) {
                        if (wu1Var.v8() && wu1Var.K6() != null) {
                            pm.x1(wu1Var.q1);
                            wu1Var.r0.requestLayout();
                            b7f b7fVar2 = wu1Var.r0;
                            b7fVar2.n();
                            b7fVar2.a(1.0f, 0.0f);
                        }
                    } else if (i == 73) {
                        y4f m0 = y4f.m0(-wu1Var.q6, 0L);
                        m0.H = wu1Var;
                        wu1Var.presentFragment(m0);
                    } else if (i == 888) {
                        wu1Var.dumpCanvas();
                    } else if (i == 889) {
                        HashSet hashSet = l.g1;
                        j41.b0(wu1Var).t("No rich message copied", null).j();
                    }
                } else if (wu1Var.f != null && wu1Var.getParentActivity() != null) {
                    s8d s8dVar3 = wu1Var.f;
                    if (i == 33) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    t8d t8dVar = wu1Var.z8;
                    if (t8dVar != null && t8dVar.video_calls_available) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pei.m(s8dVar3, z3, z4, wu1Var.getParentActivity(), wu1Var.getMessagesController().c2(wu1Var.f.id), wu1Var.getAccountInstance());
                }
            } else if (wu1Var.getParentActivity() != null) {
                if (i == 15 && gd2.p0(wu1Var.e)) {
                    if (wu1Var.w4 != 0 && (b2 = wu1Var.getMessagesController().b2(Long.valueOf(wu1Var.w4))) != null) {
                        sk.q(wu1Var, -1, b2, wu1Var.e, true, new o11(this, b2, (byte) 17), wu1Var.getResourceProvider());
                        return;
                    }
                    return;
                }
                lqb lqbVar2 = wu1Var.y8;
                if (lqbVar2 != null && lqbVar2.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 26) {
                    int i20 = 15;
                    if (i == 15) {
                        if (wu1Var.h != null || (((s8dVar = wu1Var.f) == null || iif.D(s8dVar) || iif.z(wu1Var.f)) && ((lqbVar = wu1Var.y8) == null || !lqbVar.can_delete_channel))) {
                            i20 = 15;
                        }
                    }
                    if (i == i20) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iqb iqbVar2 = wu1Var.e;
                    boolean z8 = z2;
                    s8d s8dVar4 = wu1Var.f;
                    if (wu1Var.h == null) {
                        z7 = false;
                    }
                    sk.r(wu1Var, z8, iqbVar2, s8dVar4, z7, true, false, z, new qi(this, i, z));
                    return;
                }
                boolean z9 = z;
                sk.q(wu1Var, -1, wu1Var.f, wu1Var.e, z9, new t41(this, z9, (byte) 2), wu1Var.getResourceProvider());
            }
        }
    }
}
