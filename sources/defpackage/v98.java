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
public final class v98 implements w43 {
    public final to6 a;
    public final Context b;
    public final int c;

    public v98(to6 to6Var, Context context, int i) {
        this.a = to6Var;
        this.b = context;
        this.c = i;
    }

    @Override
    public final void b(Object obj) {
        vz4 vz4Var = (vz4) obj;
        boolean z = vz4Var instanceof bw7;
        to6 to6Var = this.a;
        if (z) {
            to6Var.a(0L, null, "EMPTY");
        } else if (vz4Var instanceof sz4) {
            to6Var.a(0L, null, "CANCELLED");
        } else if (vz4Var instanceof wz4) {
            to6Var.a(0L, null, "CANCELLED");
        } else if (vz4Var != null) {
            to6Var.a(0L, null, vz4Var.getMessage());
        }
    }

    @Override
    public final void onResult(Object obj) {
        final to6 to6Var = this.a;
        t43 t43Var = ((yz4) obj).a;
        TLMethod_auth_finishPasskeyLogin tLMethod_auth_finishPasskeyLogin = new TLMethod_auth_finishPasskeyLogin();
        tLMethod_auth_finishPasskeyLogin.credential = new TL_account.inputPasskeyCredentialPublicKey();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) t43Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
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
            de deVar = new de(3, null, this.b);
            deVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                tLMethod_auth_finishPasskeyLogin.flags |= 1;
                tLMethod_auth_finishPasskeyLogin.from_dc_id = currentDatacenterId;
                tLMethod_auth_finishPasskeyLogin.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_finishPasskeyLogin, new tc((byte) 0), new f05(deVar, to6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    to6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            zf4.g(e, true);
            to6Var.a(0L, null, e.getMessage());
        }
    }
}
