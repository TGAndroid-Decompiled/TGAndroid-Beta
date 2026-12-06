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
public final class p83 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public p83(g61 g61Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, qy0 qy0Var, g61 g61Var2, uw0 uw0Var, int i) {
        this.c = g61Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = qy0Var;
        this.h = g61Var2;
        this.n = uw0Var;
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
                ((DataAutoDownloadActivity) obj6).o0((lsb) obj5, (lsb[]) obj4, this.b, (mq6[]) obj3, (osb[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                qy0 qy0Var = (qy0) obj3;
                g61 g61Var = (g61) obj2;
                uw0 uw0Var = (uw0) obj;
                if (!((g61) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!g61Var.R) {
                            g61Var.setLoading(true);
                            if (uw0Var != null) {
                                boolean z = uw0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                uw0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new sc((byte) 0), new ff7(zArr, qy0Var, (byte) 4));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    qy0Var.dismiss();
                    return;
                }
                return;
            case 2:
                g61 g61Var2 = (g61) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                qy0[] qy0VarArr = (qy0[]) obj4;
                nvb nvbVar = (nvb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!g61Var2.R) {
                    g61Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new iv0(g61Var2, qy0VarArr, nvbVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        q11.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new e6b(g61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                dq7[] dq7VarArr = (dq7[]) obj5;
                nvb nvbVar2 = (nvb) obj4;
                hxa hxaVar = (hxa) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    rv0 rv0Var = new rv0(zArr3, dq7VarArr, nvbVar2, hxaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        rv0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c D = c.D(i);
                    String str2 = wallettransaction.comment;
                    c.S("decrypting transaction comment");
                    D.F(true, false, false, new p(D, rv0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public p83(g61 g61Var, TL_stars.StarsSubscription starsSubscription, int i, qy0[] qy0VarArr, nvb nvbVar, boolean[] zArr, Activity activity) {
        this.c = g61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = qy0VarArr;
        this.f = nvbVar;
        this.h = zArr;
        this.n = activity;
    }

    public p83(DataAutoDownloadActivity dataAutoDownloadActivity, lsb lsbVar, lsb[] lsbVarArr, int i, mq6[] mq6VarArr, osb[] osbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = lsbVar;
        this.e = lsbVarArr;
        this.b = i;
        this.f = mq6VarArr;
        this.h = osbVarArr;
        this.n = animatorSetArr;
    }

    public p83(boolean[] zArr, dq7[] dq7VarArr, nvb nvbVar, hxa hxaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = dq7VarArr;
        this.e = nvbVar;
        this.f = hxaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
