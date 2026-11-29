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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;
public final class po1 implements kfc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public po1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        e S;
        byte b = this.a;
        TLRPC.Updates updates = null;
        int i = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj4;
                zv1Var.getClass();
                hm.c3(new o97(zv1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TL_account.getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                hi5 hi5Var = (hi5) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.C1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ye7.t1(launchActivity.P).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    hm.c3(new hi5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 19));
                }
                hm.c3(new o97(launchActivity, hi5Var, tL_error, updates, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    d41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    d41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                kfc kfcVar = (kfc) obj4;
                Context context = (Context) obj3;
                j23 j23Var = (j23) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof z13) && !(th instanceof d23)) {
                    if (th instanceof e23) {
                        hm.c3(new y35(kfcVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        fd4.g(th, true);
                        hm.c3(new vn7(kfcVar, th, (byte) 20));
                        return;
                    } else {
                        TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(j23Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            TL_account.inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey = new TL_account.inputPasskeyCredentialPublicKey();
                            registerpasskey.credential = inputpasskeycredentialpublickey;
                            inputpasskeycredentialpublickey.id = jSONObject.getString("id");
                            registerpasskey.credential.raw_id = jSONObject.getString("rawId");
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
                            fd4.b(sb.toString());
                            registerpasskey.credential.response = inputpasskeyresponseregister;
                            hm.c3(new v56(context, this.b, registerpasskey, kfcVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            hm.c3(new z35(kfcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                hm.c3(new y35(kfcVar, (byte) 1));
                return;
            case 4:
                rfc rfcVar = (rfc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((b8c) obj4).G;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    rfcVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        v31 K = d41.b0(S).K(2131624211, nd6.M0(2131743952, null), nd6.M0(2131743951, null), new su8(S, (byte) 28));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    rfcVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                cwc cwcVar = (cwc) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                cwcVar.g1 = 0;
                if (cardVar2 != null) {
                    cwc.g0(i, cardVar2);
                    if (!cwcVar.b1) {
                        if (cwcVar.e1) {
                            cwcVar.c1 = cardVar2;
                            cwcVar.d1 = cwc.U(cardVar2);
                            cwcVar.R();
                            return;
                        }
                        cwcVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    cwc.g0(i, cardVar);
                }
                if (!cwcVar.b1) {
                    if (tL_error4 != null) {
                        d41.b0(cwcVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            cwcVar.E1 = true;
                            c.C(i).A().d();
                        }
                    }
                    cwcVar.e1 = false;
                    TL_wallet.card cardVar3 = cwcVar.c1;
                    if (cardVar3 != null) {
                        cwcVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public po1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
