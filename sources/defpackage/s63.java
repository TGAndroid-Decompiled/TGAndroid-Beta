package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class s63 extends b63 {
    public s63(String str, Bundle bundle) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        to6.k("registrationResponseJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
