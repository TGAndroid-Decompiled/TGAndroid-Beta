package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class i88 implements c43 {
    public final io6 a;
    public final Context b;
    public final int c;

    public i88(io6 io6Var, Context context, int i) {
        this.a = io6Var;
        this.b = context;
        this.c = i;
    }

    @Override
    public final void onResult(Object obj) {
        final io6 io6Var = this.a;
        z33 z33Var = ((t05) obj).a;
        ?? tLMethod = new TLMethod();
        tLMethod.credential = new TLObject();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) z33Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            tLMethod.credential.id = jSONObject.getString("id");
            tLMethod.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            ?? tLObject = new TLObject();
            ?? tLObject2 = new TLObject();
            tLObject.client_data = tLObject2;
            tLObject2.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            tLObject.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            tLObject.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            tLObject.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(tLObject.user_handle.split(":")[1]);
            tLMethod.credential.response = tLObject;
            ze zeVar = new ze(3, null, this.b);
            zeVar.r(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                tLMethod.flags |= 1;
                tLMethod.from_dc_id = currentDatacenterId;
                tLMethod.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new a15(zeVar, io6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    io6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            tg4.g(e, true);
            io6Var.a(0L, null, e.getMessage());
        }
    }

    @Override
    public final void r(Object obj) {
        q05 q05Var = (q05) obj;
        boolean z = q05Var instanceof cv7;
        io6 io6Var = this.a;
        if (z) {
            io6Var.a(0L, null, "EMPTY");
        } else if (q05Var instanceof n05) {
            io6Var.a(0L, null, "CANCELLED");
        } else if (q05Var instanceof r05) {
            io6Var.a(0L, null, "CANCELLED");
        } else if (q05Var != null) {
            io6Var.a(0L, null, q05Var.getMessage());
        }
    }
}
