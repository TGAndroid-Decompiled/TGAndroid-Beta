package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;
public final class u63 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public u63(d51 d51Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, nx0 nx0Var, d51 d51Var2, rv0 rv0Var, int i) {
        this.c = d51Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = nx0Var;
        this.h = d51Var2;
        this.n = rv0Var;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        JSONObject jSONObject = null;
        int i = this.b;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ((DataAutoDownloadActivity) obj6).m0((inb) obj5, (inb[]) obj4, this.b, (bn6[]) obj3, (lnb[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                nx0 nx0Var = (nx0) obj3;
                d51 d51Var = (d51) obj2;
                rv0 rv0Var = (rv0) obj;
                if (!((d51) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!d51Var.R) {
                            d51Var.setLoading(true);
                            if (rv0Var != null) {
                                boolean z = rv0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                rv0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new hc((byte) 0), new qb7(zArr, nx0Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    nx0Var.dismiss();
                    return;
                }
                return;
            case 2:
                d51 d51Var2 = (d51) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                nx0[] nx0VarArr = (nx0[]) obj4;
                kqb kqbVar = (kqb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new eu0(d51Var2, nx0VarArr, kqbVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        n01.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new f1b(d51Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                um7[] um7VarArr = (um7[]) obj5;
                kqb kqbVar2 = (kqb) obj4;
                fsa fsaVar = (fsa) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    nu0 nu0Var = new nu0(zArr3, um7VarArr, kqbVar2, fsaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        nu0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c C = c.C(i);
                    String str2 = wallettransaction.comment;
                    c.P("decrypting transaction comment");
                    C.E(true, false, false, new p(C, nu0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public u63(d51 d51Var, TL_stars.StarsSubscription starsSubscription, int i, nx0[] nx0VarArr, kqb kqbVar, boolean[] zArr, Activity activity) {
        this.c = d51Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = nx0VarArr;
        this.f = kqbVar;
        this.h = zArr;
        this.n = activity;
    }

    public u63(DataAutoDownloadActivity dataAutoDownloadActivity, inb inbVar, inb[] inbVarArr, int i, bn6[] bn6VarArr, lnb[] lnbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = inbVar;
        this.e = inbVarArr;
        this.b = i;
        this.f = bn6VarArr;
        this.h = lnbVarArr;
        this.n = animatorSetArr;
    }

    public u63(boolean[] zArr, um7[] um7VarArr, kqb kqbVar, fsa fsaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = um7VarArr;
        this.e = kqbVar;
        this.f = fsaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
