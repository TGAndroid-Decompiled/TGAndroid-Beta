package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class qnd implements cf9 {
    public final byte a;
    public final kqd b;
    public final String c;
    public final String d;

    public qnd(kqd kqdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = kqdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                kqd kqdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                ssf ssfVar = (ssf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (kqdVar.G != 2) {
                    z2 = false;
                }
                u2f.j("Not connected to device", z2);
                hid hidVar = (hid) ssfVar.k();
                Parcel R = hidVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = srd.a;
                R.writeInt(0);
                hidVar.W(R, 14);
                synchronized (kqdVar.s) {
                    if (kqdVar.p != null) {
                        kqdVar.i(2477);
                    }
                    kqdVar.p = taskCompletionSource;
                }
                return;
            default:
                kqd kqdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                ssf ssfVar2 = (ssf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = kqdVar2.C;
                long incrementAndGet = kqdVar2.r.incrementAndGet();
                if (kqdVar2.G == 2) {
                    z = true;
                }
                u2f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    hid hidVar2 = (hid) ssfVar2.k();
                    Parcel R2 = hidVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    hidVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
