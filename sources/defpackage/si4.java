package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class si4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public si4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        g15 g15Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        String str;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nj4 nj4Var = (nj4) obj2;
                nj4Var.getClass();
                nj4Var.t0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 1:
                sj4 sj4Var = (sj4) obj2;
                fib fibVar = (fib) obj;
                sj4Var.a();
                sj4Var.e(fibVar);
                vj4 vj4Var = sj4Var.K;
                vj4Var.h1 = fibVar;
                vj4Var.j();
                return;
            case 2:
                ((sj4) obj2).K.f1 = (uj4) obj;
                return;
            case 3:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.g0(new cl4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity2 = ((il4) obj2).e;
                filtersSetupActivity2.getMessagesController().O0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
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
                ((po4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 7:
                up4 up4Var = (up4) obj2;
                in8 in8Var = (in8) obj;
                en8 en8Var = up4Var.b;
                if (up4Var.l == in8Var) {
                    ImageView imageView = up4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        in8Var.setFirstFrameCallback(new lp4(up4Var, (byte) 4));
                    }
                    if (en8Var.g1()) {
                        en8Var.l();
                        return;
                    } else if (!en8Var.k()) {
                        en8Var.g(en8Var.n());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 8:
                up4 up4Var2 = (up4) obj2;
                zmc zmcVar = (zmc) obj;
                up4Var2.m();
                in8 in8Var2 = up4Var2.l;
                up4Var2.l = null;
                if (in8Var2 != null) {
                    bm.E2(in8Var2);
                    SurfaceTexture surfaceTexture2 = in8Var2.a;
                    in8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                zmcVar.a(surfaceTexture);
                return;
            case 9:
                ((nr4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 10:
                ((ux1) obj2).a((e) obj);
                return;
            case 11:
                v11.u((Activity) obj2, ((TL_fragment.TL_collectibleInfo) obj).url);
                return;
            case 12:
                q9d q9dVar = (q9d) obj2;
                ek9 ek9Var = (ek9) obj;
                if (q9dVar != null && (g15Var = (g15) q9dVar.d) != null) {
                    g15Var.b(false);
                }
                ek9Var.run();
                return;
            case 13:
                ((s15) obj2).getOverlay().remove((View) obj);
                return;
            case 14:
                ((e35) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 15:
                k35 k35Var = (k35) obj2;
                k35Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    k35Var.G.setVisibility(8);
                    return;
                }
                return;
            case 16:
                u75 u75Var = (u75) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = u75Var.a;
                if (v75.b[i] == u75Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        mj7.s1(i).k4(starsStatus.users, false);
                        mj7.s1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str2 = u75Var.g;
                                if (str2 != null) {
                                    if (str2.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= u75Var.d - 120 && !v75.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (u75Var.g == null) {
                                String str3 = starsTransaction.id;
                                u75Var.g = str3;
                                HashSet e2 = v75.e(i);
                                if (e2.add(str3)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str3)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    mj7.s1(i).a4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            e7b v = e7b.v(i, true);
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
                            sv7.f(i).k(226, new Object[0]);
                            if (!starsTransaction.pending) {
                                u75Var.h = true;
                                e7b.v(i, true).L();
                                tu0.g(i).j(glc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) u75Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = u75Var.c;
                                    m41 b0 = m41.b0(eVar);
                                    String a0 = ii6.a0(null, null, 2131749238, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131749237, null));
                                    v75.f(spannableStringBuilder, "⚙", 2131232370, -1);
                                    v75.f(spannableStringBuilder, "💎", 2131231964, eyb.p6);
                                    e41 L = b0.L(2131623990, a0, spannableStringBuilder, ii6.M0(2131747459, null), new hh0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    bm.g3(new q75(u75Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 17:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new xg2(cVar, (u3d) obj, (byte) 16));
                return;
            case 18:
                mj7.s1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 19:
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
                walletEngine2.emulateRotateKey(new hy4(cVar2, pVar));
                return;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                z75 z75Var = (z75) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    z75Var.run();
                    return;
                }
                return;
            case 21:
                ((m95) obj2).h((TL_wallet.walletStakingInfo) obj);
                return;
            case 22:
                mj7.s1(((fb5) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 23:
                tb5 tb5Var = (tb5) obj2;
                hr7 hr7Var = (hr7) obj;
                if (!tb5Var.e) {
                    hr7Var.c0 = true;
                    Runnable runnable = tb5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((vf5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((wg5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((wg5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    af2 af2Var = (af2) arrayList3.get(i6);
                    if (af2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, af2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(af2Var.a, af2Var.b);
                    }
                }
                return;
            case 25:
                vf5 vf5Var = (vf5) obj2;
                sv7.f(vf5Var.j1.a).k(78, 6, ((TLRPC.TL_error) obj).text);
                vf5Var.dismiss();
                return;
            case 26:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                return;
            case 27:
                wg5 wg5Var = (wg5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = wg5Var.G.h;
                af2 af2Var2 = wg5Var.x;
                boolean z = af2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = af2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 28:
                wg5 wg5Var2 = (wg5) obj;
                ((xh5) obj2).getClass();
                wg5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new ug5(wg5Var2, (byte) 4)).setDuration(150L).start();
                return;
            default:
                ((xj5) obj2).h0((TLRPC.TL_error) obj);
                return;
        }
    }
}
