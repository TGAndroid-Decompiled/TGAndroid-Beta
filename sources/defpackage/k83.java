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
public final class k83 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public k83(a61 a61Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, ky0 ky0Var, a61 a61Var2, ow0 ow0Var, int i) {
        this.c = a61Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = ky0Var;
        this.h = a61Var2;
        this.n = ow0Var;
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
                ((DataAutoDownloadActivity) obj6).o0((qqb) obj5, (qqb[]) obj4, this.b, (up6[]) obj3, (tqb[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                ky0 ky0Var = (ky0) obj3;
                a61 a61Var = (a61) obj2;
                ow0 ow0Var = (ow0) obj;
                if (!((a61) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!a61Var.R) {
                            a61Var.setLoading(true);
                            if (ow0Var != null) {
                                boolean z = ow0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                ow0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new pc((byte) 0), new le7(zArr, ky0Var, (byte) 4));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    ky0Var.dismiss();
                    return;
                }
                return;
            case 2:
                a61 a61Var2 = (a61) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                ky0[] ky0VarArr = (ky0[]) obj4;
                rtb rtbVar = (rtb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!a61Var2.R) {
                    a61Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new cv0(a61Var2, ky0VarArr, rtbVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        k11.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new i4b(a61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                lp7[] lp7VarArr = (lp7[]) obj5;
                rtb rtbVar2 = (rtb) obj4;
                kva kvaVar = (kva) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    lv0 lv0Var = new lv0(zArr3, lp7VarArr, rtbVar2, kvaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        lv0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c D = c.D(i);
                    String str2 = wallettransaction.comment;
                    c.S("decrypting transaction comment");
                    D.F(true, false, false, new p(D, lv0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public k83(a61 a61Var, TL_stars.StarsSubscription starsSubscription, int i, ky0[] ky0VarArr, rtb rtbVar, boolean[] zArr, Activity activity) {
        this.c = a61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = ky0VarArr;
        this.f = rtbVar;
        this.h = zArr;
        this.n = activity;
    }

    public k83(DataAutoDownloadActivity dataAutoDownloadActivity, qqb qqbVar, qqb[] qqbVarArr, int i, up6[] up6VarArr, tqb[] tqbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = qqbVar;
        this.e = qqbVarArr;
        this.b = i;
        this.f = up6VarArr;
        this.h = tqbVarArr;
        this.n = animatorSetArr;
    }

    public k83(boolean[] zArr, lp7[] lp7VarArr, rtb rtbVar, kva kvaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = lp7VarArr;
        this.e = rtbVar;
        this.f = kvaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
