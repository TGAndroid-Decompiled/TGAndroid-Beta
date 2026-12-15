package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class bw0 extends nm3 {
    public final boolean[] J4;
    public final ww0 K4;
    public final zw0 L4;

    public bw0(zw0 zw0Var, Bundle bundle, boolean[] zArr, ww0 ww0Var) {
        super(bundle);
        this.L4 = zw0Var;
        this.J4 = zArr;
        this.K4 = ww0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.J4;
        if (!zArr[0]) {
            zArr[0] = true;
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
                jSONObject = null;
            }
            this.L4.u(this.K4, "requested_chat_failed", jSONObject);
        }
    }
}
