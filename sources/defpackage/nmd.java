package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class nmd implements ie9 {
    public final byte a;
    public final hpd b;
    public final String c;
    public final String d;

    public nmd(hpd hpdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = hpdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                hpd hpdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                prf prfVar = (prf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (hpdVar.G != 2) {
                    z2 = false;
                }
                t1f.j("Not connected to device", z2);
                fhd fhdVar = (fhd) prfVar.k();
                Parcel R = fhdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = pqd.a;
                R.writeInt(0);
                fhdVar.W(R, 14);
                synchronized (hpdVar.s) {
                    if (hpdVar.p != null) {
                        hpdVar.i(2477);
                    }
                    hpdVar.p = taskCompletionSource;
                }
                return;
            default:
                hpd hpdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                prf prfVar2 = (prf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = hpdVar2.C;
                long incrementAndGet = hpdVar2.r.incrementAndGet();
                if (hpdVar2.G == 2) {
                    z = true;
                }
                t1f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    fhd fhdVar2 = (fhd) prfVar2.k();
                    Parcel R2 = fhdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    fhdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
