package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class nx0 extends eq3 {
    public final boolean[] M4;
    public final iy0 N4;
    public final ly0 O4;

    public nx0(ly0 ly0Var, Bundle bundle, boolean[] zArr, iy0 iy0Var) {
        super(bundle);
        this.O4 = ly0Var;
        this.M4 = zArr;
        this.N4 = iy0Var;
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
