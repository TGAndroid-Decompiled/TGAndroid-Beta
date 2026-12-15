package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
public abstract class jze {
    public static qe4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        l7f.h(googleSignInOptions);
        return new d65(context, y50.a, googleSignInOptions, new c65(new wtf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        b75 b75Var;
        GoogleSignInAccount googleSignInAccount;
        vi0 vi0Var = bkd.a;
        Status status = Status.h;
        if (intent == null) {
            b75Var = new b75(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                b75Var = new b75(null, status);
            } else {
                b75Var = new b75(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = b75Var.a;
        if (status3.b() && (googleSignInAccount = b75Var.b) != null) {
            return Tasks.forResult(googleSignInAccount);
        }
        return Tasks.forException(b2e.a(status3));
    }
}
