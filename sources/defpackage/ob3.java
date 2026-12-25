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
public final class ob3 implements View.OnClickListener {
    public final byte a = 2;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ob3(d81 d81Var, TL_stars.StarsSubscription starsSubscription, int i, h01[] h01VarArr, z6c z6cVar, boolean[] zArr, Activity activity) {
        this.c = d81Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = h01VarArr;
        this.f = z6cVar;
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
                ((DataAutoDownloadActivity) obj6).w0((x3c) obj5, (x3c[]) obj4, this.b, (iz6[]) obj3, (a4c[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                h01 h01Var = (h01) obj3;
                d81 d81Var = (d81) obj2;
                ly0 ly0Var = (ly0) obj;
                if (!((d81) obj6).U) {
                    if (tLMethod_messages_requestUrlAuth != null && !TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                        if (!d81Var.U) {
                            d81Var.setLoading(true);
                            if (ly0Var != null) {
                                boolean z = ly0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                ly0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLMethod_messages_declineUrlAuth tLMethod_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
                            tLMethod_messages_declineUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_declineUrlAuth, new oc((byte) 0), new ym7(zArr, h01Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    h01Var.dismiss();
                    return;
                }
                return;
            case 2:
                d81 d81Var2 = (d81) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                h01[] h01VarArr = (h01[]) obj4;
                z6c z6cVar = (z6c) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!d81Var2.U) {
                    d81Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite = new TLMethod_messages_checkChatInvite();
                        tLMethod_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_checkChatInvite, new zw0(d81Var2, h01VarArr, z6cVar, i2, tLMethod_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        k31.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new ghb(d81Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                az7[] az7VarArr = (az7[]) obj5;
                z6c z6cVar2 = (z6c) obj4;
                f8b f8bVar = (f8b) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    ix0 ix0Var = new ix0(zArr3, az7VarArr, z6cVar2, f8bVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        ix0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c F = c.F(i);
                    String str2 = wallettransaction.comment;
                    c.V("decrypting transaction comment");
                    F.H(true, false, false, new o(F, ix0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public ob3(d81 d81Var, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, boolean[] zArr, h01 h01Var, d81 d81Var2, ly0 ly0Var, int i) {
        this.c = d81Var;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = zArr;
        this.f = h01Var;
        this.h = d81Var2;
        this.n = ly0Var;
        this.b = i;
    }

    public ob3(DataAutoDownloadActivity dataAutoDownloadActivity, x3c x3cVar, x3c[] x3cVarArr, int i, iz6[] iz6VarArr, a4c[] a4cVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = x3cVar;
        this.e = x3cVarArr;
        this.b = i;
        this.f = iz6VarArr;
        this.h = a4cVarArr;
        this.n = animatorSetArr;
    }

    public ob3(boolean[] zArr, az7[] az7VarArr, z6c z6cVar, f8b f8bVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = az7VarArr;
        this.e = z6cVar;
        this.f = f8bVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
