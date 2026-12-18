package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class r53 extends a53 {
    public r53(String str, Bundle bundle) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        nn6.k("registrationResponseJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
