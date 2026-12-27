package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;
public final class ib3 implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ib3(z71 z71Var, jad jadVar, boolean[] zArr, d01 d01Var, z71 z71Var2, hy0 hy0Var, int i) {
        this.c = z71Var;
        this.d = jadVar;
        this.e = zArr;
        this.f = d01Var;
        this.h = z71Var2;
        this.n = hy0Var;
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
                ((DataAutoDownloadActivity) obj6).w0((iod) obj5, (iod[]) obj4, this.b, (pz6[]) obj3, (lod[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                jad jadVar = (jad) obj5;
                boolean[] zArr = (boolean[]) obj4;
                d01 d01Var = (d01) obj3;
                z71 z71Var = (z71) obj2;
                hy0 hy0Var = (hy0) obj;
                if (!((z71) obj6).U) {
                    if (jadVar != null && !TextUtils.isEmpty(jadVar.url)) {
                        if (!z71Var.U) {
                            z71Var.setLoading(true);
                            if (hy0Var != null) {
                                boolean z = hy0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                hy0Var.v("oauth_result_failed", jSONObject);
                            }
                            ?? tLMethod = new TLMethod();
                            tLMethod.url = jadVar.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new en7(zArr, d01Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    d01Var.dismiss();
                    return;
                }
                return;
            case 2:
                z71 z71Var2 = (z71) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                d01[] d01VarArr = (d01[]) obj4;
                krd krdVar = (krd) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!z71Var2.U) {
                    z71Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new vw0(z71Var2, d01VarArr, krdVar, i2, (o3d) tLMethod2));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        g31.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new zhb(z71Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                lz7[] lz7VarArr = (lz7[]) obj5;
                krd krdVar2 = (krd) obj4;
                x8b x8bVar = (x8b) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    ex0 ex0Var = new ex0(zArr3, lz7VarArr, krdVar2, x8bVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        ex0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c F = c.F(i);
                    String str2 = wallettransaction.comment;
                    c.V("decrypting transaction comment");
                    F.H(true, false, false, new o(F, ex0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public ib3(z71 z71Var, TL_stars.StarsSubscription starsSubscription, int i, d01[] d01VarArr, krd krdVar, boolean[] zArr, Activity activity) {
        this.c = z71Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = d01VarArr;
        this.f = krdVar;
        this.h = zArr;
        this.n = activity;
    }

    public ib3(DataAutoDownloadActivity dataAutoDownloadActivity, iod iodVar, iod[] iodVarArr, int i, pz6[] pz6VarArr, lod[] lodVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = iodVar;
        this.e = iodVarArr;
        this.b = i;
        this.f = pz6VarArr;
        this.h = lodVarArr;
        this.n = animatorSetArr;
    }

    public ib3(boolean[] zArr, lz7[] lz7VarArr, krd krdVar, x8b x8bVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = lz7VarArr;
        this.e = krdVar;
        this.f = x8bVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
