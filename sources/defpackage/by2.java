package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class by2 implements OnSuccessListener, OnFailureListener {
    public final int a;
    public final long b;
    public final int c;
    public final Object d;

    public by2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(kqb kqbVar, boolean z) {
        String str;
        String str2;
        rqb rqbVar = (rqb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        z63 z63Var = null;
        if (!z && kqbVar != null && kqbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                z63Var = DictationAsr.C(kqbVar.a, strArr, zArr);
            } catch (Throwable th) {
                rk4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder l = bxb.l(i, "Dictation: captions: chunk ", " heard in ");
            l.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            l.append(" ms (decoded in ");
            l.append(elapsedRealtime - this.b);
            l.append(" ms): ");
            if (z63Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(z63Var);
                if (zArr[0]) {
                    str2 = "";
                } else {
                    str2 = ", unsure";
                }
                sb.append(str2);
                str = sb.toString();
            } else {
                str = strArr[0];
                if (str == null) {
                    str = "no verdict";
                }
            }
            hd9.r(str, l);
        }
        cn.g3(new fs7(rqbVar, i, z, this.c, z63Var, zArr, kqbVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public by2(rqb rqbVar, int i, long j, int i2) {
        this.d = rqbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
