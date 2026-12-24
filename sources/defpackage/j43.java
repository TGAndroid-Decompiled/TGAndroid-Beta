package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class j43 extends s33 {
    public j43(String str, Bundle bundle) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        vi6.i("registrationResponseJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
