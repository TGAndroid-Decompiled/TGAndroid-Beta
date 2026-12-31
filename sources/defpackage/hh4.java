package defpackage;

import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class hh4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hh4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        uz4 uz4Var;
        kyc kycVar;
        xxc xxcVar;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yh4 yh4Var = (yh4) obj2;
                zg4 zg4Var = new zg4(yh4Var.r, ((th4) obj).m);
                zg4Var.y = new eh4(yh4Var, (byte) 1);
                zg4Var.x = new eh4(yh4Var, (byte) 2);
                yh4Var.presentFragment(zg4Var);
                return;
            case 1:
                yh4 yh4Var2 = (yh4) obj2;
                yh4Var2.h = false;
                yh4Var2.s = false;
                yh4Var2.r.g = yh4Var2.H;
                yh4Var2.s0(true);
                yh4Var2.getNotificationCenter().k(186, new Object[0]);
                ((Runnable) obj).run();
                return;
            case 2:
                yh4 yh4Var3 = (yh4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = yh4Var3.P;
                yh4Var3.R = false;
                if (tLObject instanceof vhd) {
                    vhd vhdVar = (vhd) tLObject;
                    yh4Var3.getMessagesController().h4(vhdVar.chats, false);
                    yh4Var3.getMessagesController().o4(vhdVar.users, false);
                    arrayList.clear();
                    arrayList.addAll(vhdVar.invites);
                    yh4Var3.K0();
                }
                yh4Var3.Q = 0;
                return;
            case 3:
                yh4 yh4Var4 = (yh4) obj2;
                bf bfVar = (bf) obj;
                mf7 mf7Var = yh4Var4.r;
                if (bfVar != null) {
                    try {
                        bfVar.dismiss();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                yh4Var4.getMessagesController().x4(mf7Var);
                wi7 messagesStorage = yh4Var4.getMessagesStorage();
                messagesStorage.a.b(new zf7(messagesStorage, mf7Var, (byte) 11));
                yh4Var4.finishFragment();
                return;
            case 4:
                yh4 yh4Var5 = (yh4) obj2;
                yh4Var5.getClass();
                yh4Var5.z0(((uhd) obj).invite);
                return;
            case 5:
                ci4 ci4Var = (ci4) obj2;
                abb abbVar = (abb) obj;
                ci4Var.a();
                ci4Var.e(abbVar);
                fi4 fi4Var = ci4Var.N;
                fi4Var.h1 = abbVar;
                fi4Var.j();
                return;
            case 6:
                ((ci4) obj2).N.f1 = (ei4) obj;
                return;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((qfe) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.m0(new kj4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = ((rj4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((sub) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 9:
                ((dk4) obj2).j.d(kmf.a((InterruptedException) obj, -9223372036854775807L));
                return;
            case 10:
                ((dk4) obj2).j.d(kmf.a((v25) obj, -9223372036854775807L));
                return;
            case 11:
                ((dk4) obj2).j.d((kmf) obj);
                return;
            case 12:
                ypa ypaVar = (ypa) obj;
                ((dk4) obj2).j.g(ypaVar.a, ypaVar.b);
                return;
            case 13:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 14:
                ((xm4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 15:
                do4 do4Var = (do4) obj2;
                wj8 wj8Var = (wj8) obj;
                sj8 sj8Var = do4Var.b;
                if (do4Var.m == wj8Var) {
                    ImageView imageView = do4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        wj8Var.setFirstFrameCallback(new tn4(do4Var, (byte) 4));
                    }
                    if (sj8Var.c0()) {
                        sj8Var.i();
                        return;
                    } else if (!sj8Var.g()) {
                        sj8Var.f(sj8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                do4 do4Var2 = (do4) obj2;
                yjf yjfVar = (yjf) obj;
                do4Var2.m();
                wj8 wj8Var2 = do4Var2.m;
                do4Var2.m = null;
                if (wj8Var2 != null) {
                    pm.F2(wj8Var2);
                    SurfaceTexture surfaceTexture2 = wj8Var2.a;
                    wj8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                yjfVar.a(surfaceTexture);
                return;
            case 17:
                ((mw1) obj2).a((e) obj);
                return;
            case 18:
                ((vp4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 19:
                jt4 jt4Var = (jt4) obj2;
                wud wudVar = (wud) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    jt4Var.dismiss();
                    m3g m3gVar = new m3g();
                    m3gVar.u0(wudVar);
                    T.presentFragment(m3gVar);
                    return;
                }
                return;
            case 20:
                ((mt4) obj2).removeView((LinearLayout) obj);
                return;
            case 21:
                sca scaVar = (sca) obj2;
                e49 e49Var = (e49) obj;
                if (scaVar != null && (uz4Var = (uz4) scaVar.e) != null) {
                    uz4Var.b(false);
                }
                e49Var.run();
                return;
            case 22:
                ((g05) obj2).getOverlay().remove((View) obj);
                return;
            case 23:
                ((r15) obj2).j().f0((jxb) obj, false);
                return;
            case 24:
                x15 x15Var = (x15) obj2;
                x15Var.getClass();
                if (!((etc) obj).unsaved) {
                    x15Var.J.setVisibility(8);
                    return;
                }
                return;
            case 25:
                p65 p65Var = (p65) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = p65Var.a;
                if (q65.b[i] == p65Var) {
                    if (tLObject2 instanceof trd) {
                        trd trdVar = (trd) tLObject2;
                        gg7.w1(i).o4(trdVar.users, false);
                        gg7.w1(i).h4(trdVar.chats, false);
                        ArrayList<kyc> arrayList2 = trdVar.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                kyc kycVar2 = arrayList2.get(i2);
                                i2++;
                                kycVar = kycVar2;
                                String str = p65Var.g;
                                if (str != null) {
                                    if (str.equals(kycVar.id)) {
                                    }
                                } else if (kycVar != null && kycVar.id != null && (kycVar.peer instanceof qyc) && (xxcVar = kycVar.amount) != null && xxcVar.amount < 0 && kycVar.date >= p65Var.d - 120 && !q65.e(i).contains(kycVar.id)) {
                                }
                            } else {
                                kycVar = null;
                            }
                        }
                        if (kycVar != null) {
                            if (p65Var.g == null) {
                                String str2 = kycVar.id;
                                p65Var.g = str2;
                                HashSet e3 = q65.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    gg7.w1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            l0b v = l0b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList3 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 < arrayList3.size()) {
                                        if (kycVar.id.equals(((kyc) arrayList3.get(i4)).id)) {
                                            arrayList3.set(i4, kycVar);
                                        } else {
                                            i4++;
                                        }
                                    } else {
                                        arrayList3.add(0, kycVar);
                                    }
                                }
                            }
                            ws7.f(i).k(229, new Object[0]);
                            if (!kycVar.pending) {
                                p65Var.h = true;
                                l0b.v(i, true).L();
                                qu0.g(i).j(zhf.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) p65Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = p65Var.c;
                                    j41 b0 = j41.b0(eVar);
                                    String a0 = rf6.a0(null, null, 2131749159, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131749158, null));
                                    q65.f(spannableStringBuilder, "⚙", 2131232375, -1);
                                    q65.f(spannableStringBuilder, "💎", 2131231969, ave.p6);
                                    c41 L = b0.L(2131623990, a0, spannableStringBuilder, rf6.M0(2131747349, null), new rh0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    pm.i3(new n65(p65Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new ye2(cVar, (d2g) obj, (byte) 18));
                return;
            case 27:
                gg7.w1(((c) obj2).a).d4((g8d) obj, false);
                return;
            case 28:
                c cVar2 = (c) obj2;
                f2g f2gVar = (f2g) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    f2gVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.o("emulate disable backup: no engine!");
                    f2gVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new tw4(cVar2, f2gVar));
                return;
            default:
                boolean[] zArr = (boolean[]) obj2;
                v65 v65Var = (v65) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    v65Var.run();
                    return;
                }
                return;
        }
    }
}
