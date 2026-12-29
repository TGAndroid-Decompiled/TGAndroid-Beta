package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;
public final class m83 implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public m83(w61 w61Var, itc itcVar, int i, dz0[] dz0VarArr, ule uleVar, boolean[] zArr, Activity activity) {
        this.c = w61Var;
        this.d = itcVar;
        this.b = i;
        this.e = dz0VarArr;
        this.f = uleVar;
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
                ((DataAutoDownloadActivity) obj6).w0((qie) obj5, (qie[]) obj4, this.b, (yt6[]) obj3, (tie[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                e5e e5eVar = (e5e) obj5;
                boolean[] zArr = (boolean[]) obj4;
                dz0 dz0Var = (dz0) obj3;
                w61 w61Var = (w61) obj2;
                hx0 hx0Var = (hx0) obj;
                if (!((w61) obj6).U) {
                    if (e5eVar != null && !TextUtils.isEmpty(e5eVar.url)) {
                        if (!w61Var.U) {
                            w61Var.setLoading(true);
                            if (hx0Var != null) {
                                boolean z = hx0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                hx0Var.v("oauth_result_failed", jSONObject);
                            }
                            ?? tLMethod = new TLMethod();
                            tLMethod.url = e5eVar.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new fh7(zArr, dz0Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    dz0Var.dismiss();
                    return;
                }
                return;
            case 2:
                w61 w61Var2 = (w61) obj6;
                itc itcVar = (itc) obj5;
                dz0[] dz0VarArr = (dz0[]) obj4;
                ule uleVar = (ule) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!w61Var2.U) {
                    w61Var2.setLoading(true);
                    if (itcVar.chat_invite_hash != null) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.hash = itcVar.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new vv0(w61Var2, dz0VarArr, uleVar, i2, (lyd) tLMethod2));
                        return;
                    } else if (itcVar.invoice_slug != null) {
                        zArr2[0] = true;
                        f21.t(activity, Uri.parse("https://t.me/$" + itcVar.invoice_slug), true, false, false, new n8b(w61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                kt7[] kt7VarArr = (kt7[]) obj5;
                ule uleVar2 = (ule) obj4;
                qza qzaVar = (qza) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    ew0 ew0Var = new ew0(zArr3, kt7VarArr, uleVar2, qzaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        ew0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c F = c.F(i);
                    String str2 = wallettransaction.comment;
                    c.V("decrypting transaction comment");
                    F.H(true, false, false, new p(F, ew0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public m83(w61 w61Var, e5e e5eVar, boolean[] zArr, dz0 dz0Var, w61 w61Var2, hx0 hx0Var, int i) {
        this.c = w61Var;
        this.d = e5eVar;
        this.e = zArr;
        this.f = dz0Var;
        this.h = w61Var2;
        this.n = hx0Var;
        this.b = i;
    }

    public m83(DataAutoDownloadActivity dataAutoDownloadActivity, qie qieVar, qie[] qieVarArr, int i, yt6[] yt6VarArr, tie[] tieVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = qieVar;
        this.e = qieVarArr;
        this.b = i;
        this.f = yt6VarArr;
        this.h = tieVarArr;
        this.n = animatorSetArr;
    }

    public m83(boolean[] zArr, kt7[] kt7VarArr, ule uleVar, qza qzaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = kt7VarArr;
        this.e = uleVar;
        this.f = qzaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
