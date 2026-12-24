package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class ocf {
    public static hj4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        zkf.h(googleSignInOptions);
        return new bc5(context, j70.a, googleSignInOptions, new ac5(new ho2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        ad5 ad5Var;
        GoogleSignInAccount googleSignInAccount;
        hk0 hk0Var = exd.a;
        Status status = Status.h;
        if (intent == null) {
            ad5Var = new ad5(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                ad5Var = new ad5(null, status);
            } else {
                ad5Var = new ad5(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = ad5Var.a;
        if (status3.b() && (googleSignInAccount = ad5Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(efe.a(status3));
    }
}
