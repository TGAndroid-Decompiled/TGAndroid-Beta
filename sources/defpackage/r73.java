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
public final class r73 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public r73(o51 o51Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, yx0 yx0Var, o51 o51Var2, cw0 cw0Var, int i) {
        this.c = o51Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = yx0Var;
        this.h = o51Var2;
        this.n = cw0Var;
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
                ((DataAutoDownloadActivity) obj6).n0((wpb) obj5, (wpb[]) obj4, this.b, (cp6[]) obj3, (zpb[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                yx0 yx0Var = (yx0) obj3;
                o51 o51Var = (o51) obj2;
                cw0 cw0Var = (cw0) obj;
                if (!((o51) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!o51Var.R) {
                            o51Var.setLoading(true);
                            if (cw0Var != null) {
                                boolean z = cw0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                cw0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new hc((byte) 0), new td7(zArr, yx0Var, (byte) 4));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    yx0Var.dismiss();
                    return;
                }
                return;
            case 2:
                o51 o51Var2 = (o51) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                yx0[] yx0VarArr = (yx0[]) obj4;
                ysb ysbVar = (ysb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!o51Var2.R) {
                    o51Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new qu0(o51Var2, yx0VarArr, ysbVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        y01.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new p3b(o51Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                wo7[] wo7VarArr = (wo7[]) obj5;
                ysb ysbVar2 = (ysb) obj4;
                rua ruaVar = (rua) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    zu0 zu0Var = new zu0(zArr3, wo7VarArr, ysbVar2, ruaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        zu0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c D = c.D(i);
                    String str2 = wallettransaction.comment;
                    c.S("decrypting transaction comment");
                    D.F(true, false, false, new p(D, zu0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public r73(o51 o51Var, TL_stars.StarsSubscription starsSubscription, int i, yx0[] yx0VarArr, ysb ysbVar, boolean[] zArr, Activity activity) {
        this.c = o51Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = yx0VarArr;
        this.f = ysbVar;
        this.h = zArr;
        this.n = activity;
    }

    public r73(DataAutoDownloadActivity dataAutoDownloadActivity, wpb wpbVar, wpb[] wpbVarArr, int i, cp6[] cp6VarArr, zpb[] zpbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = wpbVar;
        this.e = wpbVarArr;
        this.b = i;
        this.f = cp6VarArr;
        this.h = zpbVarArr;
        this.n = animatorSetArr;
    }

    public r73(boolean[] zArr, wo7[] wo7VarArr, ysb ysbVar, rua ruaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = wo7VarArr;
        this.e = ysbVar;
        this.f = ruaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
