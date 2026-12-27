package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class dg8 implements a73 {
    public final qu6 a;
    public final Context b;
    public final int c;

    public dg8(qu6 qu6Var, Context context, int i) {
        this.a = qu6Var;
        this.b = context;
        this.c = i;
    }

    @Override
    public final void onResult(Object obj) {
        final qu6 qu6Var = this.a;
        x63 x63Var = ((u45) obj).a;
        ?? tLMethod = new TLMethod();
        tLMethod.credential = new TL_account.inputPasskeyCredentialPublicKey();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) x63Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            tLMethod.credential.id = jSONObject.getString("id");
            tLMethod.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            TL_account.inputPasskeyResponseLogin inputpasskeyresponselogin = new TL_account.inputPasskeyResponseLogin();
            ?? tLObject = new TLObject();
            inputpasskeyresponselogin.client_data = tLObject;
            tLObject.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            inputpasskeyresponselogin.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            inputpasskeyresponselogin.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            inputpasskeyresponselogin.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(inputpasskeyresponselogin.user_handle.split(":")[1]);
            tLMethod.credential.response = inputpasskeyresponselogin;
            df dfVar = new df(3, null, this.b);
            dfVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                tLMethod.flags |= 1;
                tLMethod.from_dc_id = currentDatacenterId;
                tLMethod.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new b55(dfVar, qu6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    qu6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            mk4.g(e, true);
            qu6Var.a(0L, null, e.getMessage());
        }
    }

    @Override
    public final void v(Object obj) {
        r45 r45Var = (r45) obj;
        boolean z = r45Var instanceof h28;
        qu6 qu6Var = this.a;
        if (z) {
            qu6Var.a(0L, null, "EMPTY");
        } else if (r45Var instanceof o45) {
            qu6Var.a(0L, null, "CANCELLED");
        } else if (r45Var instanceof s45) {
            qu6Var.a(0L, null, "CANCELLED");
        } else if (r45Var != null) {
            qu6Var.a(0L, null, r45Var.getMessage());
        }
    }
}
