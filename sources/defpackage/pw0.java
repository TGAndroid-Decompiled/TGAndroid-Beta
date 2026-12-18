package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class pw0 extends bp3 {
    public final boolean[] M4;
    public final kx0 N4;
    public final nx0 O4;

    public pw0(nx0 nx0Var, Bundle bundle, boolean[] zArr, kx0 kx0Var) {
        super(bundle);
        this.O4 = nx0Var;
        this.M4 = zArr;
        this.N4 = kx0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.M4;
        if (!zArr[0]) {
            zArr[0] = true;
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
                jSONObject = null;
            }
            this.O4.u(this.N4, "requested_chat_failed", jSONObject);
        }
    }
}
