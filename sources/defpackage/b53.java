package defpackage;

import android.os.Bundle;
import android.os.ResultReceiver;
public final class b53 {
    public static l33 a(String str, String str2) {
        if (ry5.a(str, "CREATE_CANCELED")) {
            return new j33(str2);
        }
        if (ry5.a(str, "CREATE_INTERRUPTED")) {
            return new n33(str2);
        }
        return new k33(str2, (byte) 2);
    }

    public static vz4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new bw7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new wz4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new sz4(str2);
            }
        }
        return new uz4(str2, (byte) 2);
    }

    public static void c(ResultReceiver resultReceiver, String str, String str2) {
        resultReceiver.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
    }
}
