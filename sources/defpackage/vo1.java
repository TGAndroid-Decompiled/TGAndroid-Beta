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
public final class vo1 implements vpc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public vo1(Object obj, int i, Object obj2, byte b) {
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
                zv1 zv1Var = (zv1) obj4;
                zv1Var.getClass();
                bm.g3(new ef7(zv1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TLMethod_messages_getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                n86 n86Var = (n86) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.G1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    pk7.u1(launchActivity.P).b4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.g3(new ek5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 23));
                }
                bm.g3(new ef7(launchActivity, n86Var, tL_error, updates, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    j41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    j41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                vpc vpcVar = (vpc) obj4;
                Context context = (Context) obj3;
                s33 s33Var = (s33) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof j33) && !(th instanceof n33)) {
                    if (th instanceof o33) {
                        bm.g3(new m85(vpcVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        zf4.g(th, true);
                        bm.g3(new b08(vpcVar, th, (byte) 12));
                        return;
                    } else {
                        TLMethod_account_registerPasskey tLMethod_account_registerPasskey = new TLMethod_account_registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(s33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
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
                            zf4.b(sb.toString());
                            tLMethod_account_registerPasskey.credential.response = inputpasskeyresponseregister;
                            bm.g3(new cb6(context, this.b, tLMethod_account_registerPasskey, vpcVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            bm.g3(new n85(vpcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                bm.g3(new m85(vpcVar, (byte) 1));
                return;
            case 4:
                cqc cqcVar = (cqc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((aic) obj4).H;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    cqcVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        b41 K = j41.b0(T).K(2131624215, wi6.M0(2131743808, null), wi6.M0(2131743807, null), new w29(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    cqcVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                x6d x6dVar = (x6d) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                x6dVar.g1 = 0;
                if (cardVar2 != null) {
                    x6d.g0(i, cardVar2);
                    if (!x6dVar.b1) {
                        if (x6dVar.e1) {
                            x6dVar.c1 = cardVar2;
                            x6dVar.d1 = x6d.U(cardVar2);
                            x6dVar.R();
                            return;
                        }
                        x6dVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    x6d.g0(i, cardVar);
                }
                if (!x6dVar.b1) {
                    if (tL_error4 != null) {
                        j41.b0(x6dVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            x6dVar.E1 = true;
                            c.F(i).D().d();
                        }
                    }
                    x6dVar.e1 = false;
                    TL_wallet.card cardVar3 = x6dVar.c1;
                    if (cardVar3 != null) {
                        x6dVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vo1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
