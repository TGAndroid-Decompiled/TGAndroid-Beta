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
public final class pp1 implements rvc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public pp1(Object obj, int i, Object obj2, byte b) {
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
                zw1 zw1Var = (zw1) obj4;
                zw1Var.getClass();
                cm.f3(new tj7(zw1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TL_account.getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                xb6 xb6Var = (xb6) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.G1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ep7.s1(launchActivity.S).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cm.f3(new dg5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 29));
                }
                cm.f3(new tj7(launchActivity, xb6Var, tL_error, updates, this.b, (byte) 19));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    d51.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.k3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    d51.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.k3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                rvc rvcVar = (rvc) obj4;
                Context context = (Context) obj3;
                a53 a53Var = (a53) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof r43) && !(th instanceof v43)) {
                    if (th instanceof w43) {
                        cm.f3(new sc5(rvcVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        pj4.g(th, true);
                        cm.f3(new j18(rvcVar, th, (byte) 19));
                        return;
                    } else {
                        TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(a53Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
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
                            pj4.b(sb.toString());
                            registerpasskey.credential.response = inputpasskeyresponseregister;
                            cm.f3(new uf6(context, this.b, registerpasskey, rvcVar, (byte) 20));
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            cm.f3(new tc5(rvcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                cm.f3(new sc5(rvcVar, (byte) 1));
                return;
            case 4:
                yvc yvcVar = (yvc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((boc) obj4).K;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    yvcVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        w41 K = d51.b0(S).K(2131624227, on6.M0(2131743851, null), on6.M0(2131743850, null), new c89(S, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    yvcVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                zdd zddVar = (zdd) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                zddVar.j1 = 0;
                if (cardVar2 != null) {
                    zdd.g0(i, cardVar2);
                    if (!zddVar.e1) {
                        if (zddVar.h1) {
                            zddVar.f1 = cardVar2;
                            zddVar.g1 = zdd.U(cardVar2);
                            zddVar.R();
                            return;
                        }
                        zddVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    zdd.g0(i, cardVar);
                }
                if (!zddVar.e1) {
                    if (tL_error4 != null) {
                        d51.b0(zddVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            zddVar.H1 = true;
                            c.D(i).B().d();
                        }
                    }
                    zddVar.h1 = false;
                    TL_wallet.card cardVar3 = zddVar.f1;
                    if (cardVar3 != null) {
                        zddVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public pp1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
