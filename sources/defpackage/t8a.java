package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.StickersActivity;
public final class t8a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public t8a(noa noaVar, TLObject tLObject, Context context) {
        this.a = (byte) 14;
        this.b = noaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b;
        String[] strArr;
        long j = 0;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (this.a) {
            case 0:
                ((u8a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 1:
                qba qbaVar = (qba) this.b;
                qbaVar.u(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, qbaVar.P0));
                gba gbaVar = qbaVar.Y1;
                if (gbaVar != null) {
                    gbaVar.run();
                    return;
                }
                return;
            case 2:
                uba ubaVar = (uba) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = ubaVar.W1;
                ubaVar.o2 = false;
                ubaVar.n2 = false;
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    mk7.w1(ubaVar.a).o4(ifdVar.users, false);
                    mk7.w1(ubaVar.a).h4(ifdVar.chats, false);
                    ArrayList<TLRPC.Message> arrayList2 = ifdVar.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Message message2 = arrayList2.get(i);
                        i++;
                        arrayList.add(new dc7(ubaVar.a, message2, false, true));
                    }
                    if ((ifdVar instanceof mfd) && arrayList.size() < ifdVar.count) {
                        z = true;
                    }
                    ubaVar.m2 = z;
                    ubaVar.l2 = ifdVar.next_rate;
                } else {
                    ubaVar.m2 = false;
                    ubaVar.l2 = 0;
                }
                ubaVar.i2.O(true);
                return;
            case 3:
                uba ubaVar2 = (uba) this.b;
                ubaVar2.D2 = false;
                ubaVar2.V1.addAll((ArrayList) this.c);
                ubaVar2.i2.O(true);
                return;
            case 4:
                jda jdaVar = (jda) this.b;
                jdaVar.f = null;
                wda wdaVar = jdaVar.h;
                wdaVar.U = false;
                wdaVar.S.c = ((String) this.c).toLowerCase();
                wdaVar.e();
                return;
            case 5:
                c2d c2dVar = (c2d) this.c;
                ((oha) this.b).getMessagesController().b4(c2dVar.pts, c2dVar.date, c2dVar.pts_count);
                return;
            case 6:
                oha ohaVar = (oha) this.b;
                dc7 dc7Var = (dc7) this.c;
                if (dc7Var != null && (message = dc7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ohaVar.getNotificationCenter().k(52, Long.valueOf(dc7.E0(dc7Var.k)), zt6.t(dc7Var));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                fha fhaVar = ((dha) this.b).b;
                HashSet hashSet = fhaVar.c;
                hashSet.remove((String) this.c);
                oha ohaVar2 = fhaVar.q;
                ohaVar2.getNotificationCenter().k(113, Long.valueOf(fhaVar.j));
                if (hashSet.isEmpty()) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = fhaVar.g;
                    tLMethod.import_id = fhaVar.k;
                    ohaVar2.getConnectionsManager().sendRequest(tLMethod, new eha(fhaVar, tLMethod));
                    return;
                }
                return;
            case 8:
                jha jhaVar = (jha) this.b;
                HashMap hashMap = jhaVar.a;
                hashMap.remove((String) this.c);
                jhaVar.o.getNotificationCenter().k(114, jhaVar.e);
                if (hashMap.isEmpty()) {
                    jhaVar.b();
                    return;
                }
                return;
            case 9:
                wha whaVar = (wha) this.b;
                yv1 yv1Var = (yv1) this.c;
                if (yv1Var != null) {
                    yv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    whaVar.dismiss();
                    return;
                }
                return;
            case 10:
                ((WindowManager) this.c).removeView(((wha) this.b).C);
                return;
            case 11:
                ((fia) this.b).i((Bitmap) this.c);
                return;
            case 12:
                nm.g((String) this.c);
                v41.b0((ula) this.b).k(false).j();
                return;
            case 13:
                ((ula) this.b).o0((wrb) this.c);
                return;
            case 14:
                noa noaVar = (noa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    noaVar.e2 = (t2c) tLObject2;
                    noaVar.R0();
                    if (noaVar.g2) {
                        noaVar.B0();
                    }
                }
                noaVar.f2 = false;
                return;
            case 15:
                lra lraVar = (lra) this.b;
                sn8 sn8Var = (sn8) this.c;
                lraVar.H = null;
                lraVar.I = null;
                sn8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new by8(sn8Var, (byte) 25)).start();
                return;
            case 16:
                y6b y6bVar = (y6b) this.b;
                y6bVar.e = !y6bVar.e;
                ((Runnable[]) this.c)[0].run();
                y6bVar.k(true);
                return;
            case 17:
                qfb qfbVar = (qfb) this.c;
                gqa gqaVar = ((nsa) this.b).P;
                if (gqaVar != null) {
                    int i2 = qfbVar.a;
                    gqaVar.b.f(i2, gqaVar.d.i(i2));
                    return;
                }
                return;
            case 18:
                v41.b0(((bra) this.b).f.k1).Q(2131623990, 36, fj6.a0(null, null, 2131742147, ((bxb) this.c).title)).k(true);
                return;
            case 19:
                mra mraVar = (mra) this.b;
                String str = (String) this.c;
                if (!mraVar.w.i1[mraVar.r].a.isEmpty() && ((b = mraVar.r) == 1 || b == 4)) {
                    dc7 dc7Var2 = (dc7) h50.g(1, mraVar.w.i1[b].a);
                    int j1 = dc7Var2.j1();
                    long E0 = dc7.E0(dc7Var2.k);
                    nsa nsaVar = mraVar.w;
                    if (nsaVar.c1 == nsaVar.k1.getUserConfig().e()) {
                        j = dc7Var2.X1();
                    }
                    mraVar.F(j1, E0, j, str);
                } else if (mraVar.r == 3) {
                    nsa nsaVar2 = mraVar.w;
                    mraVar.F(0, nsaVar2.c1, nsaVar2.d, str);
                }
                byte b2 = mraVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList3 = new ArrayList(mraVar.w.i1[mraVar.r].a);
                    mraVar.s++;
                    Utilities.g.b(new uka(mraVar, str, arrayList3, (byte) 7));
                    return;
                }
                return;
            case 20:
                mra mraVar2 = (mra) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                nsa nsaVar3 = mraVar2.w;
                boolean z3 = nsaVar3.M0;
                lra[] lraVarArr = nsaVar3.b0;
                if (z3) {
                    mraVar2.s--;
                    int b3 = mraVar2.b();
                    mraVar2.d = arrayList4;
                    int b4 = mraVar2.b();
                    if (mraVar2.s == 0 || b4 != 0) {
                        nsaVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < lraVarArr.length; i3++) {
                        lra lraVar2 = lraVarArr[i3];
                        if (lraVar2.y == mraVar2.r) {
                            if (mraVar2.s == 0 && b4 == 0) {
                                lraVar2.r.d.setText(fj6.M0(2131747703, "NoResult"));
                                lraVarArr[i3].r.f.setVisibility(8);
                                lraVarArr[i3].r.e(false, true);
                            } else if (b3 == 0) {
                                nsaVar3.j(lraVar2.h, 0, null);
                            }
                        }
                    }
                    mraVar2.f();
                    return;
                }
                return;
            case 21:
                ((yua) this.b).c(((v0d) this.c).state, "update");
                return;
            case 22:
                yua yuaVar = (yua) this.b;
                ubf ubfVar = (ubf) this.c;
                if (!yuaVar.r()) {
                    nm.h3(new gp0(ubfVar, (byte) 13));
                    return;
                }
                yuaVar.V = true;
                long d = yuaVar.d("recovery", true);
                if (d == 0) {
                    yuaVar.l(2, ubfVar);
                    return;
                }
                yuaVar.K = d;
                yuaVar.L = new wua(yuaVar, ubfVar, d, false);
                return;
            case 23:
                ((yn9) this.b).a((String) this.c);
                return;
            case 24:
                ((ox1) this.b).a((Boolean) this.c);
                return;
            case 25:
                yua yuaVar2 = (yua) this.b;
                tua tuaVar = (tua) this.c;
                if (tuaVar != null) {
                    z2 = true;
                }
                if (!yuaVar2.H || z2) {
                    yuaVar2.H = true;
                    yuaVar2.getConnectionsManager().sendRequest(new cnd((byte) 10), new mk1(yuaVar2, z2, tuaVar, (byte) 15), 2);
                    return;
                }
                return;
            case 26:
                ((dwa) ((ui2) this.b).c).d.d((hef) this.c);
                return;
            case 27:
                rya ryaVar = (rya) this.b;
                DictationAsr.F0(ryaVar.a, (String) this.c);
                ryaVar.f();
                return;
            case 28:
                sya syaVar = (sya) this.b;
                rya ryaVar2 = (rya) this.c;
                View view = ryaVar2.y0;
                View view2 = syaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    t25 t25Var = new t25(syaVar.getParentActivity(), view, syaVar.getResourceProvider(), new w6a(syaVar, (byte) 13));
                    t25Var.i(220);
                    t25Var.n = nm.M(292.0f);
                    t25Var.O = 0;
                    t25Var.e0 = true;
                    int u0 = yle.u0(yle.A6, syaVar.getResourceProvider());
                    String M0 = DictationAsr.M0(ryaVar2.L, ryaVar2.a);
                    for (String str2 : ryaVar2.x0) {
                        t25Var.a(new k7(syaVar.getParentActivity(), nq3.S(str2), null, u0, str2.equals(M0)), 44, new t8a(ryaVar2, str2, (byte) 27));
                    }
                    t25Var.setFocusableInTouchMode(true);
                    t25Var.setOnKeyListener(new dz1(t25Var, (byte) 4));
                    viewGroup.addView(t25Var, new FrameLayout.LayoutParams(-1, -1));
                    t25Var.requestFocus();
                    t25Var.g();
                    return;
                }
                return;
            default:
                e eVar = (e) this.b;
                new n0b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (x0) this.c).show();
                return;
        }
    }

    public t8a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
