package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class nse {
    public static sb4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        r0f.h(googleSignInOptions);
        return new y15(context, p40.a, googleSignInOptions, new x15(new jnf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        x25 x25Var;
        GoogleSignInAccount googleSignInAccount;
        mh0 mh0Var = odd.a;
        Status status = Status.h;
        if (intent == null) {
            x25Var = new x25(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                x25Var = new x25(null, status);
            } else {
                x25Var = new x25(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = x25Var.a;
        if (status3.b() && (googleSignInAccount = x25Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(nvd.a(status3));
    }
}
