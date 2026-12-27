package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class jx0 extends zp3 {
    public final boolean[] M4;
    public final ey0 N4;
    public final hy0 O4;

    public jx0(hy0 hy0Var, Bundle bundle, boolean[] zArr, ey0 ey0Var) {
        super(bundle);
        this.O4 = hy0Var;
        this.M4 = zArr;
        this.N4 = ey0Var;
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
