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

    public k83(b61 b61Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, ly0 ly0Var, b61 b61Var2, pw0 pw0Var, int i) {
        this.c = b61Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = ly0Var;
        this.h = b61Var2;
        this.n = pw0Var;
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
                ((DataAutoDownloadActivity) obj6).o0((esb) obj5, (esb[]) obj4, this.b, (gq6[]) obj3, (hsb[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                ly0 ly0Var = (ly0) obj3;
                b61 b61Var = (b61) obj2;
                pw0 pw0Var = (pw0) obj;
                if (!((b61) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!b61Var.R) {
                            b61Var.setLoading(true);
                            if (pw0Var != null) {
                                boolean z = pw0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                pw0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new qc((byte) 0), new xe7(zArr, ly0Var, (byte) 4));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    ly0Var.dismiss();
                    return;
                }
                return;
            case 2:
                b61 b61Var2 = (b61) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                ly0[] ly0VarArr = (ly0[]) obj4;
                hvb hvbVar = (hvb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!b61Var2.R) {
                    b61Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new dv0(b61Var2, ly0VarArr, hvbVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        l11.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new v5b(b61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                xp7[] xp7VarArr = (xp7[]) obj5;
                hvb hvbVar2 = (hvb) obj4;
                ywa ywaVar = (ywa) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    mv0 mv0Var = new mv0(zArr3, xp7VarArr, hvbVar2, ywaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        mv0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c D = c.D(i);
                    String str2 = wallettransaction.comment;
                    c.S("decrypting transaction comment");
                    D.F(true, false, false, new p(D, mv0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public k83(b61 b61Var, TL_stars.StarsSubscription starsSubscription, int i, ly0[] ly0VarArr, hvb hvbVar, boolean[] zArr, Activity activity) {
        this.c = b61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = ly0VarArr;
        this.f = hvbVar;
        this.h = zArr;
        this.n = activity;
    }

    public k83(DataAutoDownloadActivity dataAutoDownloadActivity, esb esbVar, esb[] esbVarArr, int i, gq6[] gq6VarArr, hsb[] hsbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = esbVar;
        this.e = esbVarArr;
        this.b = i;
        this.f = gq6VarArr;
        this.h = hsbVarArr;
        this.n = animatorSetArr;
    }

    public k83(boolean[] zArr, xp7[] xp7VarArr, hvb hvbVar, ywa ywaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = xp7VarArr;
        this.e = hvbVar;
        this.f = ywaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
