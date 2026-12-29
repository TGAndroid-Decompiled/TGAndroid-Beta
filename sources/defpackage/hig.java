package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class hig implements pj9 {
    public final byte a;
    public final alg b;
    public final String c;
    public final String d;

    public hig(alg algVar, String str, String str2, byte b) {
        this.a = b;
        this.b = algVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                alg algVar = this.b;
                String str = this.c;
                String str2 = this.d;
                fni fniVar = (fni) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (algVar.G != 2) {
                    z2 = false;
                }
                ryh.j("Not connected to device", z2);
                adg adgVar = (adg) fniVar.k();
                Parcel R = adgVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = jmg.a;
                R.writeInt(0);
                adgVar.W(R, 14);
                synchronized (algVar.s) {
                    if (algVar.p != null) {
                        algVar.i(2477);
                    }
                    algVar.p = taskCompletionSource;
                }
                return;
            default:
                alg algVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                fni fniVar2 = (fni) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = algVar2.C;
                long incrementAndGet = algVar2.r.incrementAndGet();
                if (algVar2.G == 2) {
                    z = true;
                }
                ryh.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    adg adgVar2 = (adg) fniVar2.k();
                    Parcel R2 = adgVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    adgVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
