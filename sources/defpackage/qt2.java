package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class qt2 implements OnSuccessListener, OnFailureListener {
    public final int a;
    public final long b;
    public final int c;
    public final Object d;

    public qt2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(iab iabVar, boolean z) {
        String str;
        String str2;
        qab qabVar = (qab) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        oh2 oh2Var = null;
        if (!z && iabVar != null && iabVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                oh2Var = DictationAsr.C(iabVar.a, strArr, zArr);
            } catch (Throwable th) {
                qe4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder n = loa.n(i, "Dictation: captions: chunk ", " heard in ");
            n.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            n.append(" ms (decoded in ");
            n.append(elapsedRealtime - this.b);
            n.append(" ms): ");
            if (oh2Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(oh2Var);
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
            dd8.q(str, n);
        }
        pm.h3(new ki7(qabVar, i, z, this.c, oh2Var, zArr, iabVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$23(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$22(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public qt2(qab qabVar, int i, long j, int i2) {
        this.d = qabVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
