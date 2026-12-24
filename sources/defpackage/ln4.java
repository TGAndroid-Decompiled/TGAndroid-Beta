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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_toggleDialogFilterTags;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ln4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ln4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        q65 q65Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                go4 go4Var = (go4) obj2;
                dn4 dn4Var = new dn4(go4Var.r, ((yn4) obj).m);
                dn4Var.y = new hn4(go4Var, (byte) 1);
                dn4Var.x = new hn4(go4Var, (byte) 2);
                go4Var.presentFragment(dn4Var);
                return;
            case 1:
                go4 go4Var2 = (go4) obj2;
                go4Var2.h = false;
                go4Var2.s = false;
                go4Var2.r.g = go4Var2.H;
                go4Var2.s0(true);
                go4Var2.getNotificationCenter().k(186, new Object[0]);
                ((Runnable) obj).run();
                return;
            case 2:
                go4 go4Var3 = (go4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = go4Var3.P;
                go4Var3.R = false;
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                    go4Var3.getMessagesController().h4(tL_chatlists_exportedInvites.chats, false);
                    go4Var3.getMessagesController().o4(tL_chatlists_exportedInvites.users, false);
                    arrayList.clear();
                    arrayList.addAll(tL_chatlists_exportedInvites.invites);
                    go4Var3.K0();
                }
                go4Var3.Q = 0;
                return;
            case 3:
                go4 go4Var4 = (go4) obj2;
                ef efVar = (ef) obj;
                vp7 vp7Var = go4Var4.r;
                if (efVar != null) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                go4Var4.getMessagesController().x4(vp7Var);
                et7 messagesStorage = go4Var4.getMessagesStorage();
                messagesStorage.a.b(new ar7(messagesStorage, vp7Var, (byte) 8));
                go4Var4.finishFragment();
                return;
            case 4:
                go4 go4Var5 = (go4) obj2;
                go4Var5.getClass();
                go4Var5.A0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 5:
                ko4 ko4Var = (ko4) obj2;
                asb asbVar = (asb) obj;
                ko4Var.a();
                ko4Var.e(asbVar);
                po4 po4Var = ko4Var.N;
                po4Var.h1 = asbVar;
                po4Var.j();
                return;
            case 6:
                ((ko4) obj2).N.f1 = (no4) obj;
                return;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLMethod_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.m0(new aq4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = ((gq4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 9:
                ((sq4) obj2).j.c(v0d.a((InterruptedException) obj, -9223372036854775807L));
                return;
            case 10:
                ((sq4) obj2).j.c(v0d.a((w95) obj, -9223372036854775807L));
                return;
            case 11:
                ((sq4) obj2).j.c((v0d) obj);
                return;
            case 12:
                d6b d6bVar = (d6b) obj;
                ((sq4) obj2).j.g(d6bVar.a, d6bVar.b);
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
                ((nt4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 15:
                su4 su4Var = (su4) obj2;
                mv8 mv8Var = (mv8) obj;
                iv8 iv8Var = su4Var.b;
                if (su4Var.m == mv8Var) {
                    ImageView imageView = su4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        mv8Var.setFirstFrameCallback(new ju4(su4Var, (byte) 4));
                    }
                    if (iv8Var.b0()) {
                        iv8Var.i();
                        return;
                    } else if (!iv8Var.g()) {
                        iv8Var.c(iv8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                su4 su4Var2 = (su4) obj2;
                kyc kycVar = (kyc) obj;
                su4Var2.m();
                mv8 mv8Var2 = su4Var2.m;
                su4Var2.m = null;
                if (mv8Var2 != null) {
                    cn.F2(mv8Var2);
                    SurfaceTexture surfaceTexture2 = mv8Var2.a;
                    mv8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                kycVar.a(surfaceTexture);
                return;
            case 17:
                ((nw4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 18:
                ((ww1) obj2).a((e) obj);
                return;
            case 19:
                c05 c05Var = (c05) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    c05Var.dismiss();
                    cid cidVar = new cid();
                    cidVar.u0(nftitem);
                    T.presentFragment(cidVar);
                    return;
                }
                return;
            case 20:
                ((g05) obj2).removeView((LinearLayout) obj);
                return;
            case 21:
                omd omdVar = (omd) obj2;
                bh9 bh9Var = (bh9) obj;
                if (omdVar != null && (q65Var = (q65) omdVar.e) != null) {
                    q65Var.b(false);
                }
                bh9Var.run();
                return;
            case 22:
                ((c75) obj2).getOverlay().remove((View) obj);
                return;
            case 23:
                ((q85) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 24:
                w85 w85Var = (w85) obj2;
                w85Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    w85Var.J.setVisibility(8);
                    return;
                }
                return;
            case 25:
                td5 td5Var = (td5) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = td5Var.a;
                if (ud5.b[i] == td5Var) {
                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                        pq7.v1(i).o4(starsStatus.users, false);
                        pq7.v1(i).h4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = td5Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= td5Var.d - 120 && !ud5.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (td5Var.g == null) {
                                String str2 = starsTransaction.id;
                                td5Var.g = str2;
                                HashSet e3 = ud5.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    pq7.v1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            ygb v = ygb.v(i, true);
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
                            j38.f(i).k(229, new Object[0]);
                            if (!starsTransaction.pending) {
                                td5Var.h = true;
                                ygb.v(i, true).L();
                                gw0.g(i).j(hwc.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) td5Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = td5Var.c;
                                    d61 b0 = d61.b0(eVar);
                                    String a0 = xo6.a0(null, null, 2131749156, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131749155, null));
                                    ud5.f(spannableStringBuilder, "⚙", 2131232375, -1);
                                    ud5.f(spannableStringBuilder, "💎", 2131231969, l8c.p6);
                                    w51 L = b0.L(2131623990, a0, spannableStringBuilder, xo6.M0(2131747379, null), new ti0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    cn.h3(new qd5(td5Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new ej2(cVar, (qgd) obj, (byte) 18));
                return;
            case 27:
                pq7.v1(((c) obj2).a).d4((TLRPC.Updates) obj, false);
                return;
            case 28:
                c cVar2 = (c) obj2;
                ddd dddVar = (ddd) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    dddVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.o("emulate disable backup: no engine!");
                    dddVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new o35(cVar2, dddVar));
                return;
            default:
                boolean[] zArr = (boolean[]) obj2;
                yd5 yd5Var = (yd5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    yd5Var.run();
                    return;
                }
                return;
        }
    }
}
