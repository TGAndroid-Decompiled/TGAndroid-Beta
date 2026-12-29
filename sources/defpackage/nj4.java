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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class nj4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public nj4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        k25 k25Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ik4 ik4Var = (ik4) obj2;
                fj4 fj4Var = new fj4(ik4Var.r, ((ak4) obj).m);
                fj4Var.y = new jj4(ik4Var, (byte) 1);
                fj4Var.x = new jj4(ik4Var, (byte) 2);
                ik4Var.presentFragment(fj4Var);
                return;
            case 1:
                ik4 ik4Var2 = (ik4) obj2;
                ik4Var2.h = false;
                ik4Var2.s = false;
                ik4Var2.r.g = ik4Var2.H;
                ik4Var2.t0(true);
                ik4Var2.getNotificationCenter().k(186, new Object[0]);
                ((Runnable) obj).run();
                return;
            case 2:
                ik4 ik4Var3 = (ik4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = ik4Var3.P;
                ik4Var3.R = false;
                if (tLObject instanceof s9d) {
                    s9d s9dVar = (s9d) tLObject;
                    ik4Var3.getMessagesController().h4(s9dVar.chats, false);
                    ik4Var3.getMessagesController().o4(s9dVar.users, false);
                    arrayList.clear();
                    arrayList.addAll(s9dVar.invites);
                    ik4Var3.K0();
                }
                ik4Var3.Q = 0;
                return;
            case 3:
                ik4 ik4Var4 = (ik4) obj2;
                ze zeVar = (ze) obj;
                sj7 sj7Var = ik4Var4.r;
                if (zeVar != null) {
                    try {
                        zeVar.dismiss();
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                ik4Var4.getMessagesController().x4(sj7Var);
                cn7 messagesStorage = ik4Var4.getMessagesStorage();
                messagesStorage.a.b(new fk7(messagesStorage, sj7Var, (byte) 10));
                ik4Var4.finishFragment();
                return;
            case 4:
                ik4 ik4Var5 = (ik4) obj2;
                ik4Var5.getClass();
                ik4Var5.A0(((r9d) obj).invite);
                return;
            case 5:
                mk4 mk4Var = (mk4) obj2;
                eib eibVar = (eib) obj;
                mk4Var.a();
                mk4Var.e(eibVar);
                qk4 qk4Var = mk4Var.N;
                qk4Var.h1 = eibVar;
                qk4Var.j();
                return;
            case 6:
                ((mk4) obj2).N.f1 = (pk4) obj;
                return;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((p6e) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.n0(new yl4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = ((em4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((i0c) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 9:
                ((qm4) obj2).j.d(hef.a((InterruptedException) obj, -9223372036854775807L));
                return;
            case 10:
                ((qm4) obj2).j.d(hef.a((p55) obj, -9223372036854775807L));
                return;
            case 11:
                ((qm4) obj2).j.d((hef) obj);
                return;
            case 12:
                pwa pwaVar = (pwa) obj;
                ((qm4) obj2).j.f(pwaVar.a, pwaVar.b);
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
                ((jp4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 15:
                pq4 pq4Var = (pq4) obj2;
                qo8 qo8Var = (qo8) obj;
                mo8 mo8Var = pq4Var.b;
                if (pq4Var.m == qo8Var) {
                    ImageView imageView = pq4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        qo8Var.setFirstFrameCallback(new fq4(pq4Var, (byte) 4));
                    }
                    if (mo8Var.Q()) {
                        mo8Var.i();
                        return;
                    } else if (!mo8Var.g()) {
                        mo8Var.d(mo8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                pq4 pq4Var2 = (pq4) obj2;
                ubf ubfVar = (ubf) obj;
                pq4Var2.m();
                qo8 qo8Var2 = pq4Var2.m;
                pq4Var2.m = null;
                if (qo8Var2 != null) {
                    nm.F2(qo8Var2);
                    SurfaceTexture surfaceTexture2 = qo8Var2.a;
                    qo8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                ubfVar.a(surfaceTexture);
                return;
            case 17:
                ((js4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 18:
                ((ox1) obj2).a((e) obj);
                return;
            case 19:
                xv4 xv4Var = (xv4) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    xv4Var.dismiss();
                    pvf pvfVar = new pvf();
                    pvfVar.v0(nftitem);
                    T.presentFragment(pvfVar);
                    return;
                }
                return;
            case 20:
                ((bw4) obj2).removeView((LinearLayout) obj);
                return;
            case 21:
                zia ziaVar = (zia) obj2;
                n99 n99Var = (n99) obj;
                if (ziaVar != null && (k25Var = (k25) ziaVar.e) != null) {
                    k25Var.b(false);
                }
                n99Var.run();
                return;
            case 22:
                ((w25) obj2).getOverlay().remove((View) obj);
                return;
            case 23:
                ((k45) obj2).i().g0((TLRPC.TL_error) obj, false);
                return;
            case 24:
                q45 q45Var = (q45) obj2;
                q45Var.getClass();
                if (!((voc) obj).unsaved) {
                    q45Var.J.setVisibility(8);
                    return;
                }
                return;
            case 25:
                k95 k95Var = (k95) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = k95Var.a;
                if (l95.b[i] == k95Var) {
                    if (tLObject2 instanceof ajd) {
                        ajd ajdVar = (ajd) tLObject2;
                        mk7.w1(i).o4(ajdVar.users, false);
                        mk7.w1(i).h4(ajdVar.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = ajdVar.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = k95Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof stc) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= k95Var.d - 120 && !l95.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (k95Var.g == null) {
                                String str2 = starsTransaction.id;
                                k95Var.g = str2;
                                HashSet e3 = l95.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    mk7.w1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            h7b v = h7b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList3 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 < arrayList3.size()) {
                                        if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList3.get(i4)).id)) {
                                            arrayList3.set(i4, starsTransaction);
                                        } else {
                                            i4++;
                                        }
                                    } else {
                                        arrayList3.add(0, starsTransaction);
                                    }
                                }
                            }
                            ex7.f(i).k(229, new Object[0]);
                            if (!starsTransaction.pending) {
                                k95Var.h = true;
                                h7b.v(i, true).L();
                                bv0.g(i).j(t9f.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) k95Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = k95Var.c;
                                    v41 b0 = v41.b0(eVar);
                                    String a0 = fj6.a0(null, null, 2131749159, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131749158, null));
                                    l95.f(spannableStringBuilder, "⚙", 2131232375, -1);
                                    l95.f(spannableStringBuilder, "💎", 2131231969, yle.p6);
                                    o41 L = b0.L(2131623990, a0, spannableStringBuilder, fj6.M0(2131747349, null), new xh0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    nm.i3(new i95(k95Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new kg2(cVar, (fuf) obj, (byte) 18));
                return;
            case 27:
                mk7.w1(((c) obj2).a).d4((y1d) obj, false);
                return;
            case 28:
                c cVar2 = (c) obj2;
                huf hufVar = (huf) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    hufVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.o("emulate disable backup: no engine!");
                    hufVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new jz4(cVar2, hufVar));
                return;
            default:
                boolean[] zArr = (boolean[]) obj2;
                p95 p95Var = (p95) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    p95Var.run();
                    return;
                }
                return;
        }
    }
}
