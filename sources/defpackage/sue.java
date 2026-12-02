package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class sue {
    public static jd4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        v2f.h(googleSignInOptions);
        return new r35(context, m50.a, googleSignInOptions, new q35(new mpf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        p45 p45Var;
        GoogleSignInAccount googleSignInAccount;
        ji0 ji0Var = rfd.a;
        Status status = Status.h;
        if (intent == null) {
            p45Var = new p45(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                p45Var = new p45(null, status);
            } else {
                p45Var = new p45(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = p45Var.a;
        if (status3.b() && (googleSignInAccount = p45Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(rxd.a(status3));
    }
}
