package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class bx2 implements OnSuccessListener, OnFailureListener, ipb {
    public final int a;
    public final long b;
    public final int c;
    public final Object d;

    public bx2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    @Override
    public final void a(hpb hpbVar, boolean z) {
        String str;
        String str2;
        ppb ppbVar = (ppb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        re3 re3Var = null;
        if (!z && hpbVar != null && hpbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                re3Var = DictationAsr.t(hpbVar.a, strArr, zArr);
            } catch (Throwable th) {
                pj4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder m = le9.m(i, "Dictation: captions: chunk ", " heard in ");
            m.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            m.append(" ms (decoded in ");
            m.append(elapsedRealtime - this.b);
            m.append(" ms): ");
            if (re3Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(re3Var);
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
            le9.s(str, m);
        }
        cm.f3(new hr7(ppbVar, i, z, this.c, re3Var, zArr, hpbVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public bx2(ppb ppbVar, int i, long j, int i2) {
        this.d = ppbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
