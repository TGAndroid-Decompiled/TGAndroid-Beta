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
public final class g93 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public g93(o61 o61Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, vy0 vy0Var, o61 o61Var2, zw0 zw0Var, int i) {
        this.c = o61Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = vy0Var;
        this.h = o61Var2;
        this.n = zw0Var;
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
                ((DataAutoDownloadActivity) obj6).p0((zub) obj5, (zub[]) obj4, this.b, (ps6[]) obj3, (cvb[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                vy0 vy0Var = (vy0) obj3;
                o61 o61Var = (o61) obj2;
                zw0 zw0Var = (zw0) obj;
                if (!((o61) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!o61Var.R) {
                            o61Var.setLoading(true);
                            if (zw0Var != null) {
                                boolean z = zw0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                zw0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new tc((byte) 0), new ch7(zArr, vy0Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    vy0Var.dismiss();
                    return;
                }
                return;
            case 2:
                o61 o61Var2 = (o61) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                vy0[] vy0VarArr = (vy0[]) obj4;
                ayb aybVar = (ayb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!o61Var2.R) {
                    o61Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new nv0(o61Var2, vy0VarArr, aybVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        v11.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new l8b(o61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                yr7[] yr7VarArr = (yr7[]) obj5;
                ayb aybVar2 = (ayb) obj4;
                lza lzaVar = (lza) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    wv0 wv0Var = new wv0(zArr3, yr7VarArr, aybVar2, lzaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        wv0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c D = c.D(i);
                    String str2 = wallettransaction.comment;
                    c.S("decrypting transaction comment");
                    D.F(true, false, false, new p(D, wv0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public g93(o61 o61Var, TL_stars.StarsSubscription starsSubscription, int i, vy0[] vy0VarArr, ayb aybVar, boolean[] zArr, Activity activity) {
        this.c = o61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = vy0VarArr;
        this.f = aybVar;
        this.h = zArr;
        this.n = activity;
    }

    public g93(DataAutoDownloadActivity dataAutoDownloadActivity, zub zubVar, zub[] zubVarArr, int i, ps6[] ps6VarArr, cvb[] cvbVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = zubVar;
        this.e = zubVarArr;
        this.b = i;
        this.f = ps6VarArr;
        this.h = cvbVarArr;
        this.n = animatorSetArr;
    }

    public g93(boolean[] zArr, yr7[] yr7VarArr, ayb aybVar, lza lzaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = yr7VarArr;
        this.e = aybVar;
        this.f = lzaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
