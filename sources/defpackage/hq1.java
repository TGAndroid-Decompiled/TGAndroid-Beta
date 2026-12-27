package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;
public final class hq1 implements jhe {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public hq1(Object obj, int i, Object obj2, byte b) {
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
                rx1 rx1Var = (rx1) obj4;
                rx1Var.getClass();
                an.h3(new tk7(rx1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (t8d) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                hc6 hc6Var = (hc6) obj3;
                dlc dlcVar = (dlc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.I1;
                if (dlcVar instanceof elc) {
                    updates = ((elc) dlcVar).updates;
                    kq7.w1(launchActivity.S).f4(updates, false);
                } else if (dlcVar instanceof flc) {
                    an.h3(new hc6(launchActivity, (flc) dlcVar, (byte) 2));
                }
                an.h3(new tk7(launchActivity, hc6Var, tL_error, updates, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                m6c m6cVar = (m6c) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    x51.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), m6cVar);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    x51.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), m6cVar);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                jhe jheVar = (jhe) obj4;
                Context context = (Context) obj3;
                v53 v53Var = (v53) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof l53) && !(th instanceof p53)) {
                    if (th instanceof q53) {
                        an.h3(new ud5(jheVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        mk4.g(th, true);
                        an.h3(new y18(jheVar, th, (byte) 22));
                        return;
                    } else {
                        ?? tLMethod = new TLMethod();
                        try {
                            JSONObject jSONObject = new JSONObject(v53Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            TL_account.inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey = new TL_account.inputPasskeyCredentialPublicKey();
                            tLMethod.credential = inputpasskeycredentialpublickey;
                            inputpasskeycredentialpublickey.id = jSONObject.getString("id");
                            tLMethod.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            TL_account.inputPasskeyResponseRegister inputpasskeyresponseregister = new TL_account.inputPasskeyResponseRegister();
                            ?? tLObject = new TLObject();
                            inputpasskeyresponseregister.client_data = tLObject;
                            tLObject.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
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
                            mk4.b(sb.toString());
                            tLMethod.credential.response = inputpasskeyresponseregister;
                            an.h3(new wg6(context, this.b, (Object) tLMethod, jheVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            an.h3(new vd5(jheVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                an.h3(new ud5(jheVar, (byte) 1));
                return;
            case 4:
                qhe qheVar = (qhe) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((l9e) obj4).L;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    qheVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        q51 K = x51.b0(T).K(2131624228, qo6.M0(2131743780, null), qo6.M0(2131743779, null), new k99(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    qheVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                uze uzeVar = (uze) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                uzeVar.j1 = 0;
                if (cardVar2 != null) {
                    uze.g0(i, cardVar2);
                    if (!uzeVar.e1) {
                        if (uzeVar.h1) {
                            uzeVar.f1 = cardVar2;
                            uzeVar.g1 = uze.U(cardVar2);
                            uzeVar.R();
                            return;
                        }
                        uzeVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    uze.g0(i, cardVar);
                }
                if (!uzeVar.e1) {
                    if (tL_error4 != null) {
                        x51.b0(uzeVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            uzeVar.H1 = true;
                            c.F(i).D().d();
                        }
                    }
                    uzeVar.h1 = false;
                    TL_wallet.card cardVar3 = uzeVar.f1;
                    if (cardVar3 != null) {
                        uzeVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hq1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
