package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class bw0 extends bm3 {
    public final boolean[] J4;
    public final xw0 K4;
    public final zw0 L4;

    public bw0(zw0 zw0Var, Bundle bundle, boolean[] zArr, xw0 xw0Var) {
        super(bundle);
        this.L4 = zw0Var;
        this.J4 = zArr;
        this.K4 = xw0Var;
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
