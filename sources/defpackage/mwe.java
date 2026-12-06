package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class mwe {
    public static wd4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        r4f.h(googleSignInOptions);
        return new g45(context, s50.a, googleSignInOptions, new f45(new grf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        e55 e55Var;
        GoogleSignInAccount googleSignInAccount;
        pi0 pi0Var = lhd.a;
        Status status = Status.h;
        if (intent == null) {
            e55Var = new e55(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                e55Var = new e55(null, status);
            } else {
                e55Var = new e55(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = e55Var.a;
        if (status3.b() && (googleSignInAccount = e55Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(kzd.a(status3));
    }
}
