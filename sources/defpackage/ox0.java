package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class ox0 extends gq3 {
    public final boolean[] M4;
    public final jy0 N4;
    public final my0 O4;

    public ox0(my0 my0Var, Bundle bundle, boolean[] zArr, jy0 jy0Var) {
        super(bundle);
        this.O4 = my0Var;
        this.M4 = zArr;
        this.N4 = jy0Var;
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
