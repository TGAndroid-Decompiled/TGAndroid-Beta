package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class m2f {
    public static ne4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        raf.h(googleSignInOptions);
        return new n65(context, y50.a, googleSignInOptions, new m65(new gxf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        l75 l75Var;
        GoogleSignInAccount googleSignInAccount;
        vi0 vi0Var = lnd.a;
        Status status = Status.h;
        if (intent == null) {
            l75Var = new l75(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                l75Var = new l75(null, status);
            } else {
                l75Var = new l75(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = l75Var.a;
        if (status3.b() && (googleSignInAccount = l75Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(l5e.a(status3));
    }
}
