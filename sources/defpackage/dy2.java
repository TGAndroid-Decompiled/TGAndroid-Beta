package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class dy2 implements OnSuccessListener, OnFailureListener {
    public final int a;
    public final long b;
    public final int c;
    public final Object d;

    public dy2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(jrb jrbVar, boolean z) {
        String str;
        String str2;
        qrb qrbVar = (qrb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        b73 b73Var = null;
        if (!z && jrbVar != null && jrbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                b73Var = DictationAsr.C(jrbVar.a, strArr, zArr);
            } catch (Throwable th) {
                tk4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder k = xyb.k(i, "Dictation: captions: chunk ", " heard in ");
            k.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            k.append(" ms (decoded in ");
            k.append(elapsedRealtime - this.b);
            k.append(" ms): ");
            if (b73Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(b73Var);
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
            dg9.s(str, k);
        }
        cn.g3(new ts7(qrbVar, i, z, this.c, b73Var, zArr, jrbVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public dy2(qrb qrbVar, int i, long j, int i2) {
        this.d = qrbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
