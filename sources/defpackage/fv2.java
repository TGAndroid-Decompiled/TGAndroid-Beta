package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class fv2 implements OnSuccessListener, OnFailureListener {
    public final int a;
    public final long b;
    public final int c;
    public final Object d;

    public fv2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(mhb mhbVar, boolean z) {
        String str;
        String str2;
        uhb uhbVar = (uhb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        cl2 cl2Var = null;
        if (!z && mhbVar != null && mhbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                cl2Var = DictationAsr.C(mhbVar.a, strArr, zArr);
            } catch (Throwable th) {
                ug4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder m = mob.m(i, "Dictation: captions: chunk ", " heard in ");
            m.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            m.append(" ms (decoded in ");
            m.append(elapsedRealtime - this.b);
            m.append(" ms): ");
            if (cl2Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(cl2Var);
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
            y69.r(str, m);
        }
        nm.h3(new pm7(uhbVar, i, z, this.c, cl2Var, zArr, mhbVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$23(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$22(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public fv2(uhb uhbVar, int i, long j, int i2) {
        this.d = uhbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
