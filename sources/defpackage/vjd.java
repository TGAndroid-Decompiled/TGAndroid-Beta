package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class vjd implements ac9 {
    public final byte a;
    public final omd b;
    public final String c;
    public final String d;

    public vjd(omd omdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = omdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                omd omdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                yof yofVar = (yof) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (omdVar.G != 2) {
                    z2 = false;
                }
                vye.j("Not connected to device", z2);
                ned nedVar = (ned) yofVar.k();
                Parcel R = nedVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = xnd.a;
                R.writeInt(0);
                nedVar.W(R, 14);
                synchronized (omdVar.s) {
                    if (omdVar.p != null) {
                        omdVar.i(2477);
                    }
                    omdVar.p = taskCompletionSource;
                }
                return;
            default:
                omd omdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                yof yofVar2 = (yof) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = omdVar2.C;
                long incrementAndGet = omdVar2.r.incrementAndGet();
                if (omdVar2.G == 2) {
                    z = true;
                }
                vye.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    ned nedVar2 = (ned) yofVar2.k();
                    Parcel R2 = nedVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    nedVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
