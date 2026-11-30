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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class pf4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public pf4(Object obj, Object obj2, byte b) {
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
                kg4 kg4Var = (kg4) obj2;
                kg4Var.getClass();
                kg4Var.q0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 1:
                og4 og4Var = (og4) obj2;
                qab qabVar = (qab) obj;
                og4Var.a();
                og4Var.e(qabVar);
                rg4 rg4Var = og4Var.K;
                rg4Var.h1 = qabVar;
                rg4Var.j();
                return;
            case 2:
                ((og4) obj2).K.f1 = (qg4) obj;
                return;
            case 3:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.d0(new yh4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity2 = ((fi4) obj2).e;
                filtersSetupActivity2.getMessagesController().M0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(185, new Object[0]);
                return;
            case 5:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 6:
                ((nl4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 7:
                um4 um4Var = (um4) obj2;
                pg8 pg8Var = (pg8) obj;
                lg8 lg8Var = um4Var.b;
                if (um4Var.l == pg8Var) {
                    ImageView imageView = um4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        pg8Var.setFirstFrameCallback(new jm4(um4Var, (byte) 4));
                    }
                    if (lg8Var.Y()) {
                        lg8Var.j();
                        return;
                    } else if (!lg8Var.i()) {
                        lg8Var.g(lg8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 8:
                um4 um4Var2 = (um4) obj2;
                gfc gfcVar = (gfc) obj;
                um4Var2.m();
                pg8 pg8Var2 = um4Var2.l;
                um4Var2.l = null;
                if (pg8Var2 != null) {
                    gl.C2(pg8Var2);
                    SurfaceTexture surfaceTexture2 = pg8Var2.a;
                    pg8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                gfcVar.a(surfaceTexture);
                return;
            case 9:
                ((no4) obj2).u2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 10:
                ((ux1) obj2).a((e) obj);
                return;
            case 11:
                ((jy4) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 12:
                py4 py4Var = (py4) obj2;
                py4Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    py4Var.G.setVisibility(8);
                    return;
                }
                return;
            case 13:
                v25 v25Var = (v25) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = v25Var.a;
                if (w25.b[i] == v25Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        ce7.s1(i).j4(starsStatus.users, false);
                        ce7.s1(i).c4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str2 = v25Var.g;
                                if (str2 != null) {
                                    if (str2.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= v25Var.d - 120 && !w25.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (v25Var.g == null) {
                                String str3 = starsTransaction.id;
                                v25Var.g = str3;
                                HashSet e2 = w25.e(i);
                                if (e2.add(str3)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str3)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    ce7.s1(i).Y3.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            wza v = wza.v(i, true);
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
                            ep7.f(i).k(225, new Object[0]);
                            if (!starsTransaction.pending) {
                                v25Var.h = true;
                                wza.v(i, true).L();
                                kt0.g(i).j(pdc.h(i).e(), true);
                                c.C(i).J();
                                e eVar = (e) v25Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = v25Var.c;
                                    e31 b0 = e31.b0(eVar);
                                    String a0 = sc6.a0(null, null, 2131749263, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131749262, null));
                                    w25.f(spannableStringBuilder, "⚙", 2131232368, -1);
                                    w25.f(spannableStringBuilder, "💎", 2131231962, pqb.v6);
                                    w21 L = b0.L(2131623990, a0, spannableStringBuilder, sc6.M0(2131747536, null), new bw1(eVar, (byte) 2));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    gl.e3(new r25(v25Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 14:
                c cVar = (c) obj2;
                c.P("enable backup: ready! getting secret phrase...");
                cVar.E(false, true, false, new ze2(cVar, (xvc) obj, (byte) 17));
                return;
            case 15:
                ce7.s1(((c) obj2).a).Y3((TLRPC.Updates) obj, false);
                return;
            case 16:
                c cVar2 = (c) obj2;
                p pVar = (p) obj;
                c.P("emulate disable backup: ready");
                if (cVar2.z() <= 0) {
                    pVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.m("emulate disable backup: no engine!");
                    pVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new vu4(cVar2, pVar));
                return;
            case 17:
                boolean[] zArr = (boolean[]) obj2;
                a35 a35Var = (a35) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    a35Var.run();
                    return;
                }
                return;
            case 18:
                ce7.s1(((x55) obj2).a).Y3((TLRPC.Updates) obj, false);
                return;
            case 19:
                k65 k65Var = (k65) obj2;
                dm7 dm7Var = (dm7) obj;
                if (!k65Var.e) {
                    dm7Var.d0 = true;
                    Runnable runnable = k65Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((ha5) obj2).R3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((hb5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((hb5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    ed2 ed2Var = (ed2) arrayList3.get(i6);
                    if (ed2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, ed2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(ed2Var.a, ed2Var.b);
                    }
                }
                return;
            case 21:
                ha5 ha5Var = (ha5) obj2;
                ep7.f(ha5Var.n1.a).k(76, 6, ((TLRPC.TL_error) obj).text);
                ha5Var.dismiss();
                return;
            case 22:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                return;
            case 23:
                hb5 hb5Var = (hb5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = hb5Var.G.h;
                ed2 ed2Var2 = hb5Var.x;
                boolean z = ed2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = ed2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 24:
                hb5 hb5Var2 = (hb5) obj;
                ((kc5) obj2).getClass();
                hb5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new fb5(hb5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 25:
                ((le5) obj2).e0((TLRPC.TL_error) obj);
                return;
            case 26:
                TLObject tLObject2 = (TLObject) obj;
                le5 le5Var = ((he5) obj2).a.h;
                if (tLObject2 != null) {
                    le5Var.g0((TLRPC.TL_messages_stickerSet) tLObject2);
                    return;
                } else {
                    le5Var.g0(null);
                    return;
                }
            case 27:
                he5 he5Var = (he5) obj2;
                String str4 = (String) obj;
                ie5 ie5Var = he5Var.a;
                ie5Var.e = str4;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str4;
                ie5Var.c = ie5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new vw3(he5Var, str4, (byte) 10), 66);
                return;
            case 28:
                ke5 ke5Var = (ke5) obj2;
                String str5 = (String) obj;
                ke5Var.h = str5;
                le5 le5Var2 = ke5Var.r;
                if (le5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str5;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                ke5Var.n = le5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new j75(ke5Var, str5, str5, (byte) 1), 66);
                return;
            default:
                mh5 mh5Var = (mh5) ((cm0) obj2).c;
                ArrayList arrayList5 = mh5Var.h;
                arrayList5.clear();
                arrayList5.addAll((ArrayList) obj);
                mh5Var.n = false;
                va vaVar = mh5Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
