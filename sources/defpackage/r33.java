package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class r33 extends a33 {
    public r33(String str, Bundle bundle) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
        if (str.length() != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        of6.i("registrationResponseJson must not be empty, and must be a valid JSON");
        throw null;
    }
}
