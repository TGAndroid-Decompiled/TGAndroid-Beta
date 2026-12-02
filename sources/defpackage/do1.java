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
public final class do1 implements ohc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public do1(Object obj, int i, Object obj2, byte b) {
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
                ov1 ov1Var = (ov1) obj4;
                ov1Var.getClass();
                gl.d3(new va7(ov1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TL_account.getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                tj5 tj5Var = (tj5) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.C1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    fg7.s1(launchActivity.P).Y3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    gl.d3(new tj5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 18));
                }
                gl.d3(new va7(launchActivity, tj5Var, tL_error, updates, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    p31.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    p31.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                ohc ohcVar = (ohc) obj4;
                Context context = (Context) obj3;
                h23 h23Var = (h23) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof x13) && !(th instanceof b23)) {
                    if (th instanceof c23) {
                        gl.d3(new v45(ohcVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        zd4.g(th, true);
                        gl.d3(new cp7(ohcVar, th, (byte) 24));
                        return;
                    } else {
                        TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(h23Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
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
                            zd4.b(sb.toString());
                            registerpasskey.credential.response = inputpasskeyresponseregister;
                            gl.d3(new a76(context, this.b, registerpasskey, ohcVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            gl.d3(new w45(ohcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                gl.d3(new v45(ohcVar, (byte) 1));
                return;
            case 4:
                vhc vhcVar = (vhc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((gac) obj4).G;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    vhcVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        h31 K = p31.b0(S).K(2131624213, ue6.M0(2131743971, null), ue6.M0(2131743970, null), new ww8(S, (byte) 28));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    vhcVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                iyc iycVar = (iyc) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                iycVar.g1 = 0;
                if (cardVar2 != null) {
                    iyc.g0(i, cardVar2);
                    if (!iycVar.b1) {
                        if (iycVar.e1) {
                            iycVar.c1 = cardVar2;
                            iycVar.d1 = iyc.U(cardVar2);
                            iycVar.R();
                            return;
                        }
                        iycVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    iyc.g0(i, cardVar);
                }
                if (!iycVar.b1) {
                    if (tL_error4 != null) {
                        p31.b0(iycVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            iycVar.E1 = true;
                            c.D(i).B().d();
                        }
                    }
                    iycVar.e1 = false;
                    TL_wallet.card cardVar3 = iycVar.c1;
                    if (cardVar3 != null) {
                        iycVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public do1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
