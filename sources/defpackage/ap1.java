package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;
public final class ap1 implements nbf {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ap1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        e T;
        byte b = this.a;
        y1d y1dVar = null;
        int i = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj4;
                yv1Var.getClass();
                nm.h3(new xe7(yv1Var, this.b, (Boolean) obj, (d5d) obj2, (o3e) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                m66 m66Var = (m66) obj3;
                ldd lddVar = (ldd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.I1;
                if (lddVar instanceof mdd) {
                    y1dVar = ((mdd) lddVar).updates;
                    mk7.w1(launchActivity.S).d4(y1dVar, false);
                } else if (lddVar instanceof ndd) {
                    nm.h3(new m66(launchActivity, (ndd) lddVar, (byte) 2));
                }
                nm.h3(new xe7(launchActivity, m66Var, tL_error, y1dVar, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                mkc mkcVar = (mkc) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (mob.d(psb.boolFalse, (TLEnumObject) obj)) {
                    v41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), mkcVar);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    v41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), mkcVar);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                nbf nbfVar = (nbf) obj4;
                Context context = (Context) obj3;
                a33 a33Var = (a33) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof r23) && !(th instanceof v23)) {
                    if (th instanceof w23) {
                        nm.h3(new r95(nbfVar, (byte) 3));
                        return;
                    } else if (th != null) {
                        ug4.g(th, true);
                        nm.h3(new lv7(nbfVar, th, (byte) 24));
                        return;
                    } else {
                        ?? tLMethod = new TLMethod();
                        try {
                            JSONObject jSONObject = new JSONObject(a33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            ?? tLObject = new TLObject();
                            tLMethod.credential = tLObject;
                            tLObject.id = jSONObject.getString("id");
                            tLMethod.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            ?? tLObject2 = new TLObject();
                            ?? tLObject3 = new TLObject();
                            tLObject2.client_data = tLObject3;
                            tLObject3.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            tLObject2.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(tLObject2.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            int length = copyOfRange.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                sb2.append(String.format("%02x", Byte.valueOf(copyOfRange[i2])));
                            }
                            sb.append(sb2.toString());
                            ug4.b(sb.toString());
                            tLMethod.credential.response = tLObject2;
                            nm.h3(new ya6(context, this.b, (Object) tLMethod, nbfVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            nm.h3(new t95(nbfVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                nm.h3(new r95(nbfVar, (byte) 2));
                return;
            case 4:
                ubf ubfVar = (ubf) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((x3f) obj4).L;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    ubfVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        o41 K = v41.b0(T).K(2131624228, fj6.M0(2131743746, null), fj6.M0(2131743745, null), new h29(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    ubfVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                auf aufVar = (auf) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                aufVar.j1 = 0;
                if (cardVar2 != null) {
                    auf.g0(i, cardVar2);
                    if (!aufVar.e1) {
                        if (aufVar.h1) {
                            aufVar.f1 = cardVar2;
                            aufVar.g1 = auf.U(cardVar2);
                            aufVar.R();
                            return;
                        }
                        aufVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    auf.g0(i, cardVar);
                }
                if (!aufVar.e1) {
                    if (tL_error4 != null) {
                        v41.b0(aufVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            aufVar.H1 = true;
                            c.F(i).D().d();
                        }
                    }
                    aufVar.h1 = false;
                    TL_wallet.card cardVar3 = aufVar.f1;
                    if (cardVar3 != null) {
                        aufVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ap1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
