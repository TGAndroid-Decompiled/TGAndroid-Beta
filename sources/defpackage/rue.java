package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class rue {
    public static jd4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        u2f.h(googleSignInOptions);
        return new s35(context, n50.a, googleSignInOptions, new r35(new lpf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        q45 q45Var;
        GoogleSignInAccount googleSignInAccount;
        ki0 ki0Var = qfd.a;
        Status status = Status.h;
        if (intent == null) {
            q45Var = new q45(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                q45Var = new q45(null, status);
            } else {
                q45Var = new q45(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = q45Var.a;
        if (status3.b() && (googleSignInAccount = q45Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(qxd.a(status3));
    }
}
