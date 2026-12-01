package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class ste {
    public static oc4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        w1f.h(googleSignInOptions);
        return new x25(context, z40.a, googleSignInOptions, new w25(new lof((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        v35 v35Var;
        GoogleSignInAccount googleSignInAccount;
        wh0 wh0Var = qed.a;
        Status status = Status.h;
        if (intent == null) {
            v35Var = new v35(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                v35Var = new v35(null, status);
            } else {
                v35Var = new v35(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = v35Var.a;
        if (status3.b() && (googleSignInAccount = v35Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(qwd.a(status3));
    }
}
