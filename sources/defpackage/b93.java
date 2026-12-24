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
public final class b93 implements View.OnClickListener {
    public final byte a = 2;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public b93(l61 l61Var, TL_stars.StarsSubscription starsSubscription, int i, ry0[] ry0VarArr, k0c k0cVar, boolean[] zArr, Activity activity) {
        this.c = l61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = ry0VarArr;
        this.f = k0cVar;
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
                ((DataAutoDownloadActivity) obj6).p0((hxb) obj5, (hxb[]) obj4, this.b, (ut6[]) obj3, (kxb[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                ry0 ry0Var = (ry0) obj3;
                l61 l61Var = (l61) obj2;
                vw0 vw0Var = (vw0) obj;
                if (!((l61) obj6).R) {
                    if (tLMethod_messages_requestUrlAuth != null && !TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                        if (!l61Var.R) {
                            l61Var.setLoading(true);
                            if (vw0Var != null) {
                                boolean z = vw0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                vw0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLMethod_messages_declineUrlAuth tLMethod_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
                            tLMethod_messages_declineUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_declineUrlAuth, new tc((byte) 0), new ji7(zArr, ry0Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    ry0Var.dismiss();
                    return;
                }
                return;
            case 2:
                l61 l61Var2 = (l61) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                ry0[] ry0VarArr = (ry0[]) obj4;
                k0c k0cVar = (k0c) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite = new TLMethod_messages_checkChatInvite();
                        tLMethod_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_checkChatInvite, new jv0(l61Var2, ry0VarArr, k0cVar, i2, tLMethod_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        s11.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new hab(l61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                ct7[] ct7VarArr = (ct7[]) obj5;
                k0c k0cVar2 = (k0c) obj4;
                j1b j1bVar = (j1b) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    sv0 sv0Var = new sv0(zArr3, ct7VarArr, k0cVar2, j1bVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        sv0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c F = c.F(i);
                    String str2 = wallettransaction.comment;
                    c.V("decrypting transaction comment");
                    F.H(true, false, false, new p(F, sv0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public b93(l61 l61Var, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, boolean[] zArr, ry0 ry0Var, l61 l61Var2, vw0 vw0Var, int i) {
        this.c = l61Var;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = zArr;
        this.f = ry0Var;
        this.h = l61Var2;
        this.n = vw0Var;
        this.b = i;
    }

    public b93(DataAutoDownloadActivity dataAutoDownloadActivity, hxb hxbVar, hxb[] hxbVarArr, int i, ut6[] ut6VarArr, kxb[] kxbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = hxbVar;
        this.e = hxbVarArr;
        this.b = i;
        this.f = ut6VarArr;
        this.h = kxbVarArr;
        this.n = animatorSetArr;
    }

    public b93(boolean[] zArr, ct7[] ct7VarArr, k0c k0cVar, j1b j1bVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = ct7VarArr;
        this.e = k0cVar;
        this.f = j1bVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
