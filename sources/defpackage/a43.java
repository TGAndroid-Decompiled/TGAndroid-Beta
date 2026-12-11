package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class a43 extends j33 {
    public a43(String str, Bundle bundle) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        ih6.i("registrationResponseJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
