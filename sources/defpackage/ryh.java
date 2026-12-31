package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class ryh {
    public static fd4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        z6i.h(googleSignInOptions);
        return new z45(context, n60.a, googleSignInOptions, new y45(new yj2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        x55 x55Var;
        GoogleSignInAccount googleSignInAccount;
        fj0 fj0Var = cig.a;
        Status status = Status.h;
        if (intent == null) {
            x55Var = new x55(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                x55Var = new x55(null, status);
            } else {
                x55Var = new x55(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = x55Var.a;
        if (status3.b() && (googleSignInAccount = x55Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(j0h.a(status3));
    }
}
