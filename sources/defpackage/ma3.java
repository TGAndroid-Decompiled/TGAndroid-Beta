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
public final class ma3 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ma3(f71 f71Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, jz0 jz0Var, f71 f71Var2, nx0 nx0Var, int i) {
        this.c = f71Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = jz0Var;
        this.h = f71Var2;
        this.n = nx0Var;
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
                ((DataAutoDownloadActivity) obj6).v0((c3c) obj5, (c3c[]) obj4, this.b, (my6[]) obj3, (f3c[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                jz0 jz0Var = (jz0) obj3;
                f71 f71Var = (f71) obj2;
                nx0 nx0Var = (nx0) obj;
                if (!((f71) obj6).U) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!f71Var.U) {
                            f71Var.setLoading(true);
                            if (nx0Var != null) {
                                boolean z = nx0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                nx0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new tc((byte) 0), new tm7(zArr, jz0Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    jz0Var.dismiss();
                    return;
                }
                return;
            case 2:
                f71 f71Var2 = (f71) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                jz0[] jz0VarArr = (jz0[]) obj4;
                f6c f6cVar = (f6c) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!f71Var2.U) {
                    f71Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new bw0(f71Var2, jz0VarArr, f6cVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        l21.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new hgb(f71Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                dy7[] dy7VarArr = (dy7[]) obj5;
                f6c f6cVar2 = (f6c) obj4;
                h7b h7bVar = (h7b) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    kw0 kw0Var = new kw0(zArr3, dy7VarArr, f6cVar2, h7bVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        kw0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c D = c.D(i);
                    String str2 = wallettransaction.comment;
                    c.S("decrypting transaction comment");
                    D.F(true, false, false, new o(D, kw0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public ma3(f71 f71Var, TL_stars.StarsSubscription starsSubscription, int i, jz0[] jz0VarArr, f6c f6cVar, boolean[] zArr, Activity activity) {
        this.c = f71Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = jz0VarArr;
        this.f = f6cVar;
        this.h = zArr;
        this.n = activity;
    }

    public ma3(DataAutoDownloadActivity dataAutoDownloadActivity, c3c c3cVar, c3c[] c3cVarArr, int i, my6[] my6VarArr, f3c[] f3cVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = c3cVar;
        this.e = c3cVarArr;
        this.b = i;
        this.f = my6VarArr;
        this.h = f3cVarArr;
        this.n = animatorSetArr;
    }

    public ma3(boolean[] zArr, dy7[] dy7VarArr, f6c f6cVar, h7b h7bVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = dy7VarArr;
        this.e = f6cVar;
        this.f = h7bVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
