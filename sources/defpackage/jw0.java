package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class jw0 extends an3 {
    public final boolean[] M4;
    public final fx0 N4;
    public final hx0 O4;

    public jw0(hx0 hx0Var, Bundle bundle, boolean[] zArr, fx0 fx0Var) {
        super(bundle);
        this.O4 = hx0Var;
        this.M4 = zArr;
        this.N4 = fx0Var;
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
