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
public final class lq1 implements vwc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public lq1(Object obj, int i, Object obj2, byte b) {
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
                wx1 wx1Var = (wx1) obj4;
                wx1Var.getClass();
                cn.g3(new pk7(wx1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TLMethod_messages_getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                mc6 mc6Var = (mc6) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.I1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    cq7.w1(launchActivity.S).e4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new mc6(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 2));
                }
                cn.g3(new pk7(launchActivity, mc6Var, tL_error, updates, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    b61.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    b61.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                vwc vwcVar = (vwc) obj4;
                Context context = (Context) obj3;
                b63 b63Var = (b63) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof r53) && !(th instanceof v53)) {
                    if (th instanceof w53) {
                        cn.g3(new xd5(vwcVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        rk4.g(th, true);
                        cn.g3(new t18(vwcVar, th, (byte) 19));
                        return;
                    } else {
                        TLMethod_account_registerPasskey tLMethod_account_registerPasskey = new TLMethod_account_registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(b63Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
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
                            rk4.b(sb.toString());
                            tLMethod_account_registerPasskey.credential.response = inputpasskeyresponseregister;
                            cn.g3(new bh6(context, this.b, tLMethod_account_registerPasskey, vwcVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            cn.g3(new yd5(vwcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                cn.g3(new xd5(vwcVar, (byte) 1));
                return;
            case 4:
                cxc cxcVar = (cxc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((yoc) obj4).K;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    cxcVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        u51 K = b61.b0(T).K(2131624228, uo6.M0(2131743780, null), uo6.M0(2131743779, null), new p89(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    cxcVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                dfd dfdVar = (dfd) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                dfdVar.j1 = 0;
                if (cardVar2 != null) {
                    dfd.g0(i, cardVar2);
                    if (!dfdVar.e1) {
                        if (dfdVar.h1) {
                            dfdVar.f1 = cardVar2;
                            dfdVar.g1 = dfd.U(cardVar2);
                            dfdVar.R();
                            return;
                        }
                        dfdVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    dfd.g0(i, cardVar);
                }
                if (!dfdVar.e1) {
                    if (tL_error4 != null) {
                        b61.b0(dfdVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            dfdVar.H1 = true;
                            c.F(i).D().d();
                        }
                    }
                    dfdVar.h1 = false;
                    TL_wallet.card cardVar3 = dfdVar.f1;
                    if (cardVar3 != null) {
                        dfdVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lq1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
