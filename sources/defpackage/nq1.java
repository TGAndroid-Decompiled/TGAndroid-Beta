package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_registerPasskey;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;
public final class nq1 implements dyc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public nq1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        e T;
        byte b = this.a;
        TLRPC.Updates updates = null;
        int i = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) obj4;
                yx1Var.getClass();
                cn.g3(new fl7(yx1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TLMethod_messages_getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                pc6 pc6Var = (pc6) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.J1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    pq7.v1(launchActivity.S).d4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new pc6(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 1));
                }
                cn.g3(new fl7(launchActivity, pc6Var, tL_error, updates, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    d61.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    d61.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                dyc dycVar = (dyc) obj4;
                Context context = (Context) obj3;
                d63 d63Var = (d63) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof t53) && !(th instanceof x53)) {
                    if (th instanceof y53) {
                        cn.g3(new be5(dycVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        tk4.g(th, true);
                        cn.g3(new d28(dycVar, th, (byte) 22));
                        return;
                    } else {
                        TLMethod_account_registerPasskey tLMethod_account_registerPasskey = new TLMethod_account_registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(d63Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            TL_account.inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey = new TL_account.inputPasskeyCredentialPublicKey();
                            tLMethod_account_registerPasskey.credential = inputpasskeycredentialpublickey;
                            inputpasskeycredentialpublickey.id = jSONObject.getString("id");
                            tLMethod_account_registerPasskey.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            TL_account.inputPasskeyResponseRegister inputpasskeyresponseregister = new TL_account.inputPasskeyResponseRegister();
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            inputpasskeyresponseregister.client_data = tL_dataJSON;
                            tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            inputpasskeyresponseregister.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(inputpasskeyresponseregister.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            int length = copyOfRange.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                sb2.append(String.format("%02x", Byte.valueOf(copyOfRange[i2])));
                            }
                            sb.append(sb2.toString());
                            tk4.b(sb.toString());
                            tLMethod_account_registerPasskey.credential.response = inputpasskeyresponseregister;
                            cn.g3(new dh6(context, this.b, tLMethod_account_registerPasskey, dycVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            cn.g3(new ce5(dycVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                cn.g3(new be5(dycVar, (byte) 1));
                return;
            case 4:
                kyc kycVar = (kyc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((hqc) obj4).K;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    kycVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        w51 K = d61.b0(T).K(2131624228, xo6.M0(2131743777, null), xo6.M0(2131743776, null), new o99(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    kycVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                mgd mgdVar = (mgd) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                mgdVar.j1 = 0;
                if (cardVar2 != null) {
                    mgd.g0(i, cardVar2);
                    if (!mgdVar.e1) {
                        if (mgdVar.h1) {
                            mgdVar.f1 = cardVar2;
                            mgdVar.g1 = mgd.U(cardVar2);
                            mgdVar.R();
                            return;
                        }
                        mgdVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    mgd.g0(i, cardVar);
                }
                if (!mgdVar.e1) {
                    if (tL_error4 != null) {
                        d61.b0(mgdVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            mgdVar.H1 = true;
                            c.F(i).D().d();
                        }
                    }
                    mgdVar.h1 = false;
                    TL_wallet.card cardVar3 = mgdVar.f1;
                    if (cardVar3 != null) {
                        mgdVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public nq1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
