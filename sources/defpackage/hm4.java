package defpackage;

import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class hm4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hm4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        j55 j55Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bn4 bn4Var = (bn4) obj2;
                bn4Var.h = false;
                bn4Var.s = false;
                bn4Var.r.g = bn4Var.H;
                bn4Var.s0(true);
                bn4Var.getNotificationCenter().k(186, new Object[0]);
                ((Runnable) obj).run();
                return;
            case 1:
                bn4 bn4Var2 = (bn4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = bn4Var2.P;
                bn4Var2.R = false;
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                    bn4Var2.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    bn4Var2.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList.clear();
                    arrayList.addAll(tL_chatlists_exportedInvites.invites);
                    bn4Var2.K0();
                }
                bn4Var2.Q = 0;
                return;
            case 2:
                bn4 bn4Var3 = (bn4) obj2;
                ee eeVar = (ee) obj;
                ko7 ko7Var = bn4Var3.r;
                if (eeVar != null) {
                    try {
                        eeVar.dismiss();
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                bn4Var3.getMessagesController().t4(ko7Var);
                sr7 messagesStorage = bn4Var3.getMessagesStorage();
                messagesStorage.a.b(new dq7(messagesStorage, ko7Var, (byte) 6));
                bn4Var3.finishFragment();
                return;
            case 3:
                bn4 bn4Var4 = (bn4) obj2;
                bn4Var4.getClass();
                bn4Var4.A0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 4:
                gn4 gn4Var = (gn4) obj2;
                zpb zpbVar = (zpb) obj;
                gn4Var.a();
                gn4Var.e(zpbVar);
                ln4 ln4Var = gn4Var.N;
                ln4Var.h1 = zpbVar;
                ln4Var.j();
                return;
            case 5:
                ((gn4) obj2).N.f1 = (jn4) obj;
                return;
            case 6:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.m0(new to4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 7:
                FiltersSetupActivity filtersSetupActivity2 = ((zo4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 8:
                ((mp4) obj2).j.c(kyc.a((InterruptedException) obj, -9223372036854775807L));
                return;
            case 9:
                ((mp4) obj2).j.c(kyc.a((n85) obj, -9223372036854775807L));
                return;
            case 10:
                ((mp4) obj2).j.c((kyc) obj);
                return;
            case 11:
                h4b h4bVar = (h4b) obj;
                ((mp4) obj2).j.g(h4bVar.a, h4bVar.b);
                return;
            case 12:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 13:
                ((hs4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 14:
                nt4 nt4Var = (nt4) obj2;
                au8 au8Var = (au8) obj;
                wt8 wt8Var = nt4Var.b;
                if (nt4Var.m == au8Var) {
                    ImageView imageView = nt4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        au8Var.setFirstFrameCallback(new dt4(nt4Var, (byte) 4));
                    }
                    if (wt8Var.Y()) {
                        wt8Var.i();
                        return;
                    } else if (!wt8Var.g()) {
                        wt8Var.c(wt8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 15:
                nt4 nt4Var2 = (nt4) obj2;
                yvc yvcVar = (yvc) obj;
                nt4Var2.m();
                au8 au8Var2 = nt4Var2.m;
                nt4Var2.m = null;
                if (au8Var2 != null) {
                    cm.E2(au8Var2);
                    SurfaceTexture surfaceTexture2 = au8Var2.a;
                    au8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                yvcVar.a(surfaceTexture);
                return;
            case 16:
                ((jv4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 17:
                ((py1) obj2).a((e) obj);
                return;
            case 18:
                jz0 jz0Var = (jz0) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    jz0Var.dismiss();
                    nfd nfdVar = new nfd();
                    nfdVar.u0(nftitem);
                    S.presentFragment(nfdVar);
                    return;
                }
                return;
            case 19:
                zjd zjdVar = (zjd) obj2;
                of9 of9Var = (of9) obj;
                if (zjdVar != null && (j55Var = (j55) zjdVar.e) != null) {
                    j55Var.b(false);
                }
                of9Var.run();
                return;
            case 20:
                ((v55) obj2).getOverlay().remove((View) obj);
                return;
            case 21:
                ((i75) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 22:
                o75 o75Var = (o75) obj2;
                o75Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    o75Var.J.setVisibility(8);
                    return;
                }
                return;
            case 23:
                kc5 kc5Var = (kc5) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = kc5Var.a;
                if (lc5.b[i] == kc5Var) {
                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                        ep7.s1(i).k4(starsStatus.users, false);
                        ep7.s1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = kc5Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= kc5Var.d - 120 && !lc5.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (kc5Var.g == null) {
                                String str2 = starsTransaction.id;
                                kc5Var.g = str2;
                                HashSet e3 = lc5.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    ep7.s1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            afb v = afb.v(i, true);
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
                            v18.f(i).k(226, new Object[0]);
                            if (!starsTransaction.pending) {
                                kc5Var.h = true;
                                afb.v(i, true).L();
                                hv0.g(i).j(ztc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) kc5Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = kc5Var.c;
                                    d51 b0 = d51.b0(eVar);
                                    String a0 = on6.a0(null, null, 2131749202, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131749201, null));
                                    lc5.f(spannableStringBuilder, "⚙", 2131232374, -1);
                                    lc5.f(spannableStringBuilder, "💎", 2131231968, j6c.p6);
                                    w41 L = b0.L(2131623990, a0, spannableStringBuilder, on6.M0(2131747423, null), new sh0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    cm.g3(new gc5(kc5Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 24:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new ai2(cVar, (ded) obj, (byte) 16));
                return;
            case 25:
                ep7.s1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 26:
                c cVar2 = (c) obj2;
                o oVar = (o) obj;
                c.S("emulate disable backup: ready");
                if (cVar2.A() <= 0) {
                    oVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.m("emulate disable backup: no engine!");
                    oVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new k25(cVar2, oVar));
                return;
            case 27:
                boolean[] zArr = (boolean[]) obj2;
                pc5 pc5Var = (pc5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    pc5Var.run();
                    return;
                }
                return;
            case 28:
                ((ce5) obj2).h((TL_wallet.walletStakingInfo) obj);
                return;
            default:
                ep7.s1(((wf5) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
        }
    }
}
