package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class nqh {
    public static if4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        ryh.h(googleSignInOptions);
        return new u75(context, s60.a, googleSignInOptions, new t75(new ll2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        s85 s85Var;
        GoogleSignInAccount googleSignInAccount;
        lj0 lj0Var = nag.a;
        Status status = Status.h;
        if (intent == null) {
            s85Var = new s85(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                s85Var = new s85(null, status);
            } else {
                s85Var = new s85(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = s85Var.a;
        if (status3.b() && (googleSignInAccount = s85Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(rsg.a(status3));
    }
}
