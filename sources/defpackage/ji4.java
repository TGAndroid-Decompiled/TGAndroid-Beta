package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.widget.ImageView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ji4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ji4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        String str;
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mi4 mi4Var = (mi4) obj2;
                vdb vdbVar = (vdb) obj;
                mi4Var.a();
                mi4Var.e(vdbVar);
                pi4 pi4Var = mi4Var.K;
                pi4Var.h1 = vdbVar;
                pi4Var.j();
                return;
            case 1:
                ((mi4) obj2).K.f1 = (oi4) obj;
                return;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new xj4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 3:
                FiltersSetupActivity filtersSetupActivity2 = ((dk4) obj2).e;
                filtersSetupActivity2.getMessagesController().O0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(184, new Object[0]);
                return;
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 5:
                ((kn4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 6:
                ro4 ro4Var = (ro4) obj2;
                tj8 tj8Var = (tj8) obj;
                oj8 oj8Var = ro4Var.b;
                if (ro4Var.l == tj8Var) {
                    ImageView imageView = ro4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        tj8Var.setFirstFrameCallback(new ho4(ro4Var, (byte) 4));
                    }
                    if (oj8Var.X()) {
                        oj8Var.j();
                        return;
                    } else if (!oj8Var.g()) {
                        oj8Var.d(oj8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                ro4 ro4Var2 = (ro4) obj2;
                qic qicVar = (qic) obj;
                ro4Var2.m();
                tj8 tj8Var2 = ro4Var2.l;
                ro4Var2.l = null;
                if (tj8Var2 != null) {
                    pl.D2(tj8Var2);
                    SurfaceTexture surfaceTexture2 = tj8Var2.a;
                    tj8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                qicVar.a(surfaceTexture);
                return;
            case 8:
                ((jq4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 9:
                ((uy1) obj2).a((e) obj);
                return;
            case 10:
                ((w05) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 11:
                c15 c15Var = (c15) obj2;
                c15Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    c15Var.G.setVisibility(8);
                    return;
                }
                return;
            case 12:
                j55 j55Var = (j55) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = j55Var.a;
                if (k55.b[i] == j55Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        ah7.s1(i).k4(starsStatus.users, false);
                        ah7.s1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str2 = j55Var.g;
                                if (str2 != null) {
                                    if (str2.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= j55Var.d - 120 && !k55.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (j55Var.g == null) {
                                String str3 = starsTransaction.id;
                                j55Var.g = str3;
                                HashSet e2 = k55.e(i);
                                if (e2.add(str3)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str3)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    ah7.s1(i).a4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            c3b v = c3b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList2 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 < arrayList2.size()) {
                                        if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList2.get(i4)).id)) {
                                            arrayList2.set(i4, starsTransaction);
                                        } else {
                                            i4++;
                                        }
                                    } else {
                                        arrayList2.add(0, starsTransaction);
                                    }
                                }
                            }
                            es7.f(i).k(224, new Object[0]);
                            if (!starsTransaction.pending) {
                                j55Var.h = true;
                                c3b.v(i, true).L();
                                ju0.g(i).j(ygc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) j55Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = j55Var.c;
                                    c41 b0 = c41.b0(eVar);
                                    String a0 = qf6.a0(null, null, 2131749263, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131749262, null));
                                    k55.f(spannableStringBuilder, "⚙", 2131232368, -1);
                                    k55.f(spannableStringBuilder, "💎", 2131231962, wtb.v6);
                                    u31 L = b0.L(2131623990, a0, spannableStringBuilder, qf6.M0(2131747531, null), new bx1(eVar, (byte) 2));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    pl.f3(new f55(j55Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 13:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new hg2(cVar, (izc) obj, (byte) 17));
                return;
            case 14:
                ah7.s1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 15:
                c cVar2 = (c) obj2;
                p pVar = (p) obj;
                c.S("emulate disable backup: ready");
                if (cVar2.A() <= 0) {
                    pVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.m("emulate disable backup: no engine!");
                    pVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new ax4(cVar2, pVar));
                return;
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                o55 o55Var = (o55) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    o55Var.run();
                    return;
                }
                return;
            case 17:
                ((a75) obj2).h((TL_wallet.walletStakingInfo) obj);
                return;
            case 18:
                ah7.s1(((t85) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 19:
                g95 g95Var = (g95) obj2;
                vo7 vo7Var = (vo7) obj;
                if (!g95Var.e) {
                    vo7Var.c0 = true;
                    Runnable runnable = g95Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((fd5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((ge5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((ge5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    ne2 ne2Var = (ne2) arrayList3.get(i6);
                    if (ne2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, ne2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(ne2Var.a, ne2Var.b);
                    }
                }
                return;
            case 21:
                fd5 fd5Var = (fd5) obj2;
                es7.f(fd5Var.j1.a).k(76, 6, ((TLRPC.TL_error) obj).text);
                fd5Var.dismiss();
                return;
            case 22:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                return;
            case 23:
                ge5 ge5Var = (ge5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = ge5Var.G.h;
                ne2 ne2Var2 = ge5Var.x;
                boolean z = ne2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = ne2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 24:
                ge5 ge5Var2 = (ge5) obj;
                ((if5) obj2).getClass();
                ge5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new ee5(ge5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 25:
                ((ih5) obj2).g0((TLRPC.TL_error) obj);
                return;
            case 26:
                TLObject tLObject2 = (TLObject) obj;
                ih5 ih5Var = ((eh5) obj2).a.h;
                if (tLObject2 != null) {
                    ih5Var.i0((TLRPC.TL_messages_stickerSet) tLObject2);
                    return;
                } else {
                    ih5Var.i0(null);
                    return;
                }
            case 27:
                eh5 eh5Var = (eh5) obj2;
                String str4 = (String) obj;
                fh5 fh5Var = eh5Var.a;
                fh5Var.e = str4;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str4;
                fh5Var.c = fh5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new qy3(eh5Var, str4, (byte) 10), 66);
                return;
            case 28:
                hh5 hh5Var = (hh5) obj2;
                String str5 = (String) obj;
                hh5Var.h = str5;
                ih5 ih5Var2 = hh5Var.r;
                if (ih5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                hh5Var.n = ih5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new ga5(hh5Var, str5, str5, (byte) 1), 66);
                return;
            default:
                jk5 jk5Var = (jk5) ((an0) obj2).c;
                ArrayList arrayList5 = jk5Var.h;
                arrayList5.clear();
                arrayList5.addAll((ArrayList) obj);
                jk5Var.n = false;
                wa waVar = jk5Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
