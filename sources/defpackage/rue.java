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
    public static id4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        u2f.h(googleSignInOptions);
        return new q35(context, m50.a, googleSignInOptions, new p35(new lpf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        o45 o45Var;
        GoogleSignInAccount googleSignInAccount;
        ji0 ji0Var = qfd.a;
        Status status = Status.h;
        if (intent == null) {
            o45Var = new o45(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                o45Var = new o45(null, status);
            } else {
                o45Var = new o45(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = o45Var.a;
        if (status3.b() && (googleSignInAccount = o45Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(qxd.a(status3));
    }
}
