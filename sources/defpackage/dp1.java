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
public final class dp1 implements zkc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public dp1(Object obj, int i, Object obj2, byte b) {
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
                kw1 kw1Var = (kw1) obj4;
                kw1Var.getClass();
                bm.f3(new md7(kw1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TL_account.getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                g76 g76Var = (g76) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.C1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    xi7.s1(launchActivity.P).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.f3(new ui5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 23));
                }
                bm.f3(new md7(launchActivity, g76Var, tL_error, updates, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    m41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    m41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                zkc zkcVar = (zkc) obj4;
                Context context = (Context) obj3;
                l33 l33Var = (l33) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof b33) && !(th instanceof f33)) {
                    if (th instanceof g33) {
                        bm.f3(new j75(zkcVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        mf4.g(th, true);
                        bm.f3(new y38(zkcVar, th, (byte) 6));
                        return;
                    } else {
                        TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(l33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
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
                            mf4.b(sb.toString());
                            registerpasskey.credential.response = inputpasskeyresponseregister;
                            bm.f3(new r96(context, this.b, registerpasskey, zkcVar, (byte) 20));
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            bm.f3(new l75(zkcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                bm.f3(new j75(zkcVar, (byte) 1));
                return;
            case 4:
                glc glcVar = (glc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((ndc) obj4).H;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    glcVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        e41 K = m41.b0(S).K(2131624214, kh6.M0(2131743917, null), kh6.M0(2131743916, null), new m09(S, (byte) 8));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    glcVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                t1d t1dVar = (t1d) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                t1dVar.g1 = 0;
                if (cardVar2 != null) {
                    t1d.g0(i, cardVar2);
                    if (!t1dVar.b1) {
                        if (t1dVar.e1) {
                            t1dVar.c1 = cardVar2;
                            t1dVar.d1 = t1d.U(cardVar2);
                            t1dVar.R();
                            return;
                        }
                        t1dVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    t1d.g0(i, cardVar);
                }
                if (!t1dVar.b1) {
                    if (tL_error4 != null) {
                        m41.b0(t1dVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            t1dVar.E1 = true;
                            c.D(i).B().d();
                        }
                    }
                    t1dVar.e1 = false;
                    TL_wallet.card cardVar3 = t1dVar.c1;
                    if (cardVar3 != null) {
                        t1dVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dp1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
