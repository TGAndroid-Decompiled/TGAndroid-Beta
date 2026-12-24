package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_checkChatInvite;
import org.telegram.tlgen.TLMethod_messages_declineUrlAuth;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;
public final class qb3 implements View.OnClickListener {
    public final byte a = 2;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qb3(f81 f81Var, TL_stars.StarsSubscription starsSubscription, int i, i01[] i01VarArr, h8c h8cVar, boolean[] zArr, Activity activity) {
        this.c = f81Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = i01VarArr;
        this.f = h8cVar;
        this.h = zArr;
        this.n = activity;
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
                ((DataAutoDownloadActivity) obj6).w0((d5c) obj5, (d5c[]) obj4, this.b, (xz6[]) obj3, (g5c[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                i01 i01Var = (i01) obj3;
                f81 f81Var = (f81) obj2;
                my0 my0Var = (my0) obj;
                if (!((f81) obj6).U) {
                    if (tLMethod_messages_requestUrlAuth != null && !TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                        if (!f81Var.U) {
                            f81Var.setLoading(true);
                            if (my0Var != null) {
                                boolean z = my0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                my0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLMethod_messages_declineUrlAuth tLMethod_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
                            tLMethod_messages_declineUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_declineUrlAuth, new oc((byte) 0), new nn7(zArr, i01Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    i01Var.dismiss();
                    return;
                }
                return;
            case 2:
                f81 f81Var2 = (f81) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                i01[] i01VarArr = (i01[]) obj4;
                h8c h8cVar = (h8c) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!f81Var2.U) {
                    f81Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite = new TLMethod_messages_checkChatInvite();
                        tLMethod_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_checkChatInvite, new ax0(f81Var2, i01VarArr, h8cVar, i2, tLMethod_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        m31.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new fib(f81Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                oz7[] oz7VarArr = (oz7[]) obj5;
                h8c h8cVar2 = (h8c) obj4;
                e9b e9bVar = (e9b) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    jx0 jx0Var = new jx0(zArr3, oz7VarArr, h8cVar2, e9bVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        jx0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c F = c.F(i);
                    String str2 = wallettransaction.comment;
                    c.V("decrypting transaction comment");
                    F.H(true, false, false, new o(F, jx0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public qb3(f81 f81Var, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, boolean[] zArr, i01 i01Var, f81 f81Var2, my0 my0Var, int i) {
        this.c = f81Var;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = zArr;
        this.f = i01Var;
        this.h = f81Var2;
        this.n = my0Var;
        this.b = i;
    }

    public qb3(DataAutoDownloadActivity dataAutoDownloadActivity, d5c d5cVar, d5c[] d5cVarArr, int i, xz6[] xz6VarArr, g5c[] g5cVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = d5cVar;
        this.e = d5cVarArr;
        this.b = i;
        this.f = xz6VarArr;
        this.h = g5cVarArr;
        this.n = animatorSetArr;
    }

    public qb3(boolean[] zArr, oz7[] oz7VarArr, h8c h8cVar, e9b e9bVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = oz7VarArr;
        this.e = h8cVar;
        this.f = e9bVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
