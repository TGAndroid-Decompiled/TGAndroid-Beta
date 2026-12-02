package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class qv0 extends rl3 {
    public final boolean[] I4;
    public final mw0 J4;
    public final ow0 K4;

    public qv0(ow0 ow0Var, Bundle bundle, boolean[] zArr, mw0 mw0Var) {
        super(bundle);
        this.K4 = ow0Var;
        this.I4 = zArr;
        this.J4 = mw0Var;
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
