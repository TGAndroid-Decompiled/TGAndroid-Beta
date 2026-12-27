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
public final class en4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public en4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        k65 k65Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                zn4 zn4Var = (zn4) obj2;
                wm4 wm4Var = new wm4(zn4Var.r, ((rn4) obj).m);
                wm4Var.y = new an4(zn4Var, (byte) 1);
                wm4Var.x = new an4(zn4Var, (byte) 2);
                zn4Var.presentFragment(wm4Var);
                return;
            case 1:
                zn4 zn4Var2 = (zn4) obj2;
                zn4Var2.h = false;
                zn4Var2.s = false;
                zn4Var2.r.g = zn4Var2.H;
                zn4Var2.t0(true);
                zn4Var2.getNotificationCenter().k(186, new Object[0]);
                ((Runnable) obj).run();
                return;
            case 2:
                zn4 zn4Var3 = (zn4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = zn4Var3.P;
                zn4Var3.R = false;
                if (tLObject instanceof xic) {
                    xic xicVar = (xic) tLObject;
                    zn4Var3.getMessagesController().j4(xicVar.chats, false);
                    zn4Var3.getMessagesController().q4(xicVar.users, false);
                    arrayList.clear();
                    arrayList.addAll(xicVar.invites);
                    zn4Var3.K0();
                }
                zn4Var3.Q = 0;
                return;
            case 3:
                zn4 zn4Var4 = (zn4) obj2;
                df dfVar = (df) obj;
                qp7 qp7Var = zn4Var4.r;
                if (dfVar != null) {
                    try {
                        dfVar.dismiss();
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                zn4Var4.getMessagesController().z4(qp7Var);
                at7 messagesStorage = zn4Var4.getMessagesStorage();
                messagesStorage.a.b(new vq7(messagesStorage, qp7Var, (byte) 8));
                zn4Var4.finishFragment();
                return;
            case 4:
                zn4 zn4Var5 = (zn4) obj2;
                zn4Var5.getClass();
                zn4Var5.A0(((wic) obj).invite);
                return;
            case 5:
                do4 do4Var = (do4) obj2;
                trb trbVar = (trb) obj;
                do4Var.a();
                do4Var.e(trbVar);
                go4 go4Var = do4Var.N;
                go4Var.h1 = trbVar;
                go4Var.j();
                return;
            case 6:
                ((do4) obj2).N.f1 = (fo4) obj;
                return;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((ubd) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.n0(new rp4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = ((xp4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((n2c) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 9:
                ((jq4) obj2).j.c(ake.a((InterruptedException) obj, -9223372036854775807L));
                return;
            case 10:
                ((jq4) obj2).j.c(ake.a((q95) obj, -9223372036854775807L));
                return;
            case 11:
                ((jq4) obj2).j.c((ake) obj);
                return;
            case 12:
                w5b w5bVar = (w5b) obj;
                ((jq4) obj2).j.i(w5bVar.a, w5bVar.b);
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
                ((gt4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 15:
                mu4 mu4Var = (mu4) obj2;
                iv8 iv8Var = (iv8) obj;
                ev8 ev8Var = mu4Var.b;
                if (mu4Var.m == iv8Var) {
                    ImageView imageView = mu4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        iv8Var.setFirstFrameCallback(new cu4(mu4Var, (byte) 4));
                    }
                    if (ev8Var.V()) {
                        ev8Var.i();
                        return;
                    } else if (!ev8Var.g()) {
                        ev8Var.c(ev8Var.j());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                mu4 mu4Var2 = (mu4) obj2;
                qhe qheVar = (qhe) obj;
                mu4Var2.m();
                iv8 iv8Var2 = mu4Var2.m;
                mu4Var2.m = null;
                if (iv8Var2 != null) {
                    an.F2(iv8Var2);
                    SurfaceTexture surfaceTexture2 = iv8Var2.a;
                    iv8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                qheVar.a(surfaceTexture);
                return;
            case 17:
                ((hw4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 18:
                ((pw1) obj2).a((e) obj);
                return;
            case 19:
                wz4 wz4Var = (wz4) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    wz4Var.dismiss();
                    k1f k1fVar = new k1f();
                    k1fVar.v0(nftitem);
                    T.presentFragment(k1fVar);
                    return;
                }
                return;
            case 20:
                ((a05) obj2).removeView((LinearLayout) obj);
                return;
            case 21:
                t5f t5fVar = (t5f) obj2;
                wg9 wg9Var = (wg9) obj;
                if (t5fVar != null && (k65Var = (k65) t5fVar.e) != null) {
                    k65Var.b(false);
                }
                wg9Var.run();
                return;
            case 22:
                ((w65) obj2).getOverlay().remove((View) obj);
                return;
            case 23:
                ((l85) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 24:
                r85 r85Var = (r85) obj2;
                r85Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    r85Var.J.setVisibility(8);
                    return;
                }
                return;
            case 25:
                md5 md5Var = (md5) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = md5Var.a;
                if (nd5.b[i] == md5Var) {
                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                        kq7.w1(i).q4(starsStatus.users, false);
                        kq7.w1(i).j4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = md5Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= md5Var.d - 120 && !nd5.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (md5Var.g == null) {
                                String str2 = starsTransaction.id;
                                md5Var.g = str2;
                                HashSet e3 = nd5.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    kq7.w1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            sgb v = sgb.v(i, true);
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
                            e38.f(i).k(229, new Object[0]);
                            if (!starsTransaction.pending) {
                                md5Var.h = true;
                                sgb.v(i, true).L();
                                bw0.g(i).j(mfe.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) md5Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = md5Var.c;
                                    x51 b0 = x51.b0(eVar);
                                    String a0 = qo6.a0(null, null, 2131749159, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131749158, null));
                                    nd5.f(spannableStringBuilder, "⚙", 2131232375, -1);
                                    nd5.f(spannableStringBuilder, "💎", 2131231969, ord.p6);
                                    q51 L = b0.L(2131623990, a0, spannableStringBuilder, qo6.M0(2131747382, null), new qi0(eVar, (byte) 3));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    an.i3(new kd5(md5Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new vi2(cVar, (zze) obj, (byte) 18));
                return;
            case 27:
                kq7.w1(((c) obj2).a).f4((TLRPC.Updates) obj, false);
                return;
            case 28:
                c cVar2 = (c) obj2;
                b0f b0fVar = (b0f) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    b0fVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.o("emulate disable backup: no engine!");
                    b0fVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new j35(cVar2, b0fVar));
                return;
            default:
                boolean[] zArr = (boolean[]) obj2;
                rd5 rd5Var = (rd5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    rd5Var.run();
                    return;
                }
                return;
        }
    }
}
