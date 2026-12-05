package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class hwe {
    public static sd4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        n4f.h(googleSignInOptions);
        return new a45(context, n50.a, googleSignInOptions, new z35(new arf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        y45 y45Var;
        GoogleSignInAccount googleSignInAccount;
        ki0 ki0Var = fhd.a;
        Status status = Status.h;
        if (intent == null) {
            y45Var = new y45(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                y45Var = new y45(null, status);
            } else {
                y45Var = new y45(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = y45Var.a;
        if (status3.b() && (googleSignInAccount = y45Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(gzd.a(status3));
    }
}
