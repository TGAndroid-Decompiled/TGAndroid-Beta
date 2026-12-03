package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class rv0 extends sl3 {
    public final boolean[] J4;
    public final nw0 K4;
    public final pw0 L4;

    public rv0(pw0 pw0Var, Bundle bundle, boolean[] zArr, nw0 nw0Var) {
        super(bundle);
        this.L4 = pw0Var;
        this.J4 = zArr;
        this.K4 = nw0Var;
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
