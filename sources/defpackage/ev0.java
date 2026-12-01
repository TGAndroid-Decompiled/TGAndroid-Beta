package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class ev0 extends yk3 {
    public final boolean[] I4;
    public final aw0 J4;
    public final cw0 K4;

    public ev0(cw0 cw0Var, Bundle bundle, boolean[] zArr, aw0 aw0Var) {
        super(bundle);
        this.K4 = cw0Var;
        this.I4 = zArr;
        this.J4 = aw0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.I4;
        if (!zArr[0]) {
            zArr[0] = true;
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
                jSONObject = null;
            }
            this.K4.u(this.J4, "requested_chat_failed", jSONObject);
        }
    }
}
