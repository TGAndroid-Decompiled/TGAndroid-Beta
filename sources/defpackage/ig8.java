package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_auth_finishPasskeyLogin;
public final class ig8 implements i73 {
    public final xu6 a;
    public final Context b;
    public final int c;

    public ig8(xu6 xu6Var, Context context, int i) {
        this.a = xu6Var;
        this.b = context;
        this.c = i;
    }

    @Override
    public final void b(Object obj) {
        w45 w45Var = (w45) obj;
        boolean z = w45Var instanceof m28;
        xu6 xu6Var = this.a;
        if (z) {
            xu6Var.a(0L, null, "EMPTY");
        } else if (w45Var instanceof t45) {
            xu6Var.a(0L, null, "CANCELLED");
        } else if (w45Var instanceof x45) {
            xu6Var.a(0L, null, "CANCELLED");
        } else if (w45Var != null) {
            xu6Var.a(0L, null, w45Var.getMessage());
        }
    }

    @Override
    public final void onResult(Object obj) {
        final xu6 xu6Var = this.a;
        f73 f73Var = ((z45) obj).a;
        TLMethod_auth_finishPasskeyLogin tLMethod_auth_finishPasskeyLogin = new TLMethod_auth_finishPasskeyLogin();
        tLMethod_auth_finishPasskeyLogin.credential = new TL_account.inputPasskeyCredentialPublicKey();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) f73Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            tLMethod_auth_finishPasskeyLogin.credential.id = jSONObject.getString("id");
            tLMethod_auth_finishPasskeyLogin.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            TL_account.inputPasskeyResponseLogin inputpasskeyresponselogin = new TL_account.inputPasskeyResponseLogin();
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            inputpasskeyresponselogin.client_data = tL_dataJSON;
            tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            inputpasskeyresponselogin.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            inputpasskeyresponselogin.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            inputpasskeyresponselogin.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(inputpasskeyresponselogin.user_handle.split(":")[1]);
            tLMethod_auth_finishPasskeyLogin.credential.response = inputpasskeyresponselogin;
            ef efVar = new ef(3, null, this.b);
            efVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                tLMethod_auth_finishPasskeyLogin.flags |= 1;
                tLMethod_auth_finishPasskeyLogin.from_dc_id = currentDatacenterId;
                tLMethod_auth_finishPasskeyLogin.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_finishPasskeyLogin, new oc((byte) 0), new g55(efVar, xu6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            efVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    xu6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            tk4.g(e, true);
            xu6Var.a(0L, null, e.getMessage());
        }
    }
}
