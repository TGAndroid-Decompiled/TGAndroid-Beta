package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class qmd implements le9 {
    public final byte a;
    public final kpd b;
    public final String c;
    public final String d;

    public qmd(kpd kpdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = kpdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                kpd kpdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                srf srfVar = (srf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (kpdVar.G != 2) {
                    z2 = false;
                }
                w1f.j("Not connected to device", z2);
                ihd ihdVar = (ihd) srfVar.k();
                Parcel R = ihdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = sqd.a;
                R.writeInt(0);
                ihdVar.W(R, 14);
                synchronized (kpdVar.s) {
                    if (kpdVar.p != null) {
                        kpdVar.i(2477);
                    }
                    kpdVar.p = taskCompletionSource;
                }
                return;
            default:
                kpd kpdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                srf srfVar2 = (srf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = kpdVar2.C;
                long incrementAndGet = kpdVar2.r.incrementAndGet();
                if (kpdVar2.G == 2) {
                    z = true;
                }
                w1f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    ihd ihdVar2 = (ihd) srfVar2.k();
                    Parcel R2 = ihdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    ihdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
