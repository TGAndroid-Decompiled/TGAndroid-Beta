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
public final class mj4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mj4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        j25 j25Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hk4 hk4Var = (hk4) obj2;
                ej4 ej4Var = new ej4(hk4Var.r, ((zj4) obj).m);
                ej4Var.y = new ij4(hk4Var, (byte) 1);
                ej4Var.x = new ij4(hk4Var, (byte) 2);
                hk4Var.presentFragment(ej4Var);
                return;
            case 1:
                hk4 hk4Var2 = (hk4) obj2;
                hk4Var2.h = false;
                hk4Var2.s = false;
                hk4Var2.r.g = hk4Var2.H;
                hk4Var2.t0(true);
                hk4Var2.getNotificationCenter().k(186, new Object[0]);
                ((Runnable) obj).run();
                return;
            case 2:
                hk4 hk4Var3 = (hk4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = hk4Var3.P;
                hk4Var3.R = false;
                if (tLObject instanceof z6d) {
                    z6d z6dVar = (z6d) tLObject;
                    hk4Var3.getMessagesController().j4(z6dVar.chats, false);
                    hk4Var3.getMessagesController().q4(z6dVar.users, false);
                    arrayList.clear();
                    arrayList.addAll(z6dVar.invites);
                    hk4Var3.K0();
                }
                hk4Var3.Q = 0;
                return;
            case 3:
                hk4 hk4Var4 = (hk4) obj2;
                ze zeVar = (ze) obj;
                ni7 ni7Var = hk4Var4.r;
                if (zeVar != null) {
                    try {
                        zeVar.dismiss();
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                hk4Var4.getMessagesController().z4(ni7Var);
                xl7 messagesStorage = hk4Var4.getMessagesStorage();
                messagesStorage.a.b(new yj7(messagesStorage, ni7Var, (byte) 7));
                hk4Var4.finishFragment();
                return;
            case 4:
                hk4 hk4Var5 = (hk4) obj2;
                hk4Var5.getClass();
                hk4Var5.A0(((x6d) obj).invite);
                return;
            case 5:
                lk4 lk4Var = (lk4) obj2;
                jgb jgbVar = (jgb) obj;
                lk4Var.a();
                lk4Var.e(jgbVar);
                pk4 pk4Var = lk4Var.N;
                pk4Var.h1 = jgbVar;
                pk4Var.j();
                return;
            case 6:
                ((lk4) obj2).N.f1 = (ok4) obj;
                return;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((s3e) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.n0(new xl4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = ((dm4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((ayb) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 9:
                ((pm4) obj2).j.d(laf.a((InterruptedException) obj, -9223372036854775807L));
                return;
            case 10:
                ((pm4) obj2).j.d(laf.a((o55) obj, -9223372036854775807L));
                return;
            case 11:
                ((pm4) obj2).j.d((laf) obj);
                return;
            case 12:
                vua vuaVar = (vua) obj;
                ((pm4) obj2).j.f(vuaVar.a, vuaVar.b);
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
                ((ip4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 15:
                oq4 oq4Var = (oq4) obj2;
                ym8 ym8Var = (ym8) obj;
                um8 um8Var = oq4Var.b;
                if (oq4Var.m == ym8Var) {
                    ImageView imageView = oq4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        ym8Var.setFirstFrameCallback(new eq4(oq4Var, (byte) 4));
                    }
                    if (um8Var.Q()) {
                        um8Var.i();
                        return;
                    } else if (!um8Var.g()) {
                        um8Var.d(um8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                oq4 oq4Var2 = (oq4) obj2;
                d8f d8fVar = (d8f) obj;
                oq4Var2.m();
                ym8 ym8Var2 = oq4Var2.m;
                oq4Var2.m = null;
                if (ym8Var2 != null) {
                    nm.F2(ym8Var2);
                    SurfaceTexture surfaceTexture2 = ym8Var2.a;
                    ym8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                d8fVar.a(surfaceTexture);
                return;
            case 17:
                ((is4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 18:
                ((av1) obj2).a((e) obj);
                return;
            case 19:
                wv4 wv4Var = (wv4) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    wv4Var.dismiss();
                    wrf wrfVar = new wrf();
                    wrfVar.v0(nftitem);
                    T.presentFragment(wrfVar);
                    return;
                }
                return;
            case 20:
                ((aw4) obj2).removeView((LinearLayout) obj);
                return;
            case 21:
                fha fhaVar = (fha) obj2;
                e89 e89Var = (e89) obj;
                if (fhaVar != null && (j25Var = (j25) fhaVar.e) != null) {
                    j25Var.b(false);
                }
                e89Var.run();
                return;
            case 22:
                ((v25) obj2).getOverlay().remove((View) obj);
                return;
            case 23:
                ((j45) obj2).i().g0((TLRPC.TL_error) obj, false);
                return;
            case 24:
                p45 p45Var = (p45) obj2;
                p45Var.getClass();
                if (!((dmc) obj).unsaved) {
                    p45Var.J.setVisibility(8);
                    return;
                }
                return;
            case 25:
                j95 j95Var = (j95) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = j95Var.a;
                if (k95.b[i] == j95Var) {
                    if (tLObject2 instanceof ggd) {
                        ggd ggdVar = (ggd) tLObject2;
                        gj7.w1(i).q4(ggdVar.users, false);
                        gj7.w1(i).j4(ggdVar.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = ggdVar.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = j95Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof arc) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= j95Var.d - 120 && !k95.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (j95Var.g == null) {
                                String str2 = starsTransaction.id;
                                j95Var.g = str2;
                                HashSet e3 = k95.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    gj7.w1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            o5b v = o5b.v(i, true);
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
                            yv7.f(i).k(229, new Object[0]);
                            if (!starsTransaction.pending) {
                                j95Var.h = true;
                                o5b.v(i, true).L();
                                bv0.g(i).j(b6f.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) j95Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = j95Var.c;
                                    u41 b0 = u41.b0(eVar);
                                    String a0 = ki6.a0(null, null, 2131749159, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749158, null));
                                    k95.f(spannableStringBuilder, "⚙", 2131232375, -1);
                                    k95.f(spannableStringBuilder, "💎", 2131231969, aje.p6);
                                    n41 L = b0.L(2131623990, a0, spannableStringBuilder, ki6.M0(2131747382, null), new xh0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    nm.i3(new h95(j95Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new jg2(cVar, (mqf) obj, (byte) 18));
                return;
            case 27:
                gj7.w1(((c) obj2).a).f4((ezc) obj, false);
                return;
            case 28:
                c cVar2 = (c) obj2;
                oqf oqfVar = (oqf) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    oqfVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.o("emulate disable backup: no engine!");
                    oqfVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new iz4(cVar2, oqfVar));
                return;
            default:
                boolean[] zArr = (boolean[]) obj2;
                o95 o95Var = (o95) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    o95Var.run();
                    return;
                }
                return;
        }
    }
}
