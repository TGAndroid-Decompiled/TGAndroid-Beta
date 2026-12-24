package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class lvd implements pk9 {
    public final byte a;
    public final fyd b;
    public final String c;
    public final String d;

    public lvd(fyd fydVar, String str, String str2, byte b) {
        this.a = b;
        this.b = fydVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                fyd fydVar = this.b;
                String str = this.c;
                String str2 = this.d;
                n0g n0gVar = (n0g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (fydVar.G != 2) {
                    z2 = false;
                }
                saf.j("Not connected to device", z2);
                cqd cqdVar = (cqd) n0gVar.k();
                Parcel R = cqdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ozd.a;
                R.writeInt(0);
                cqdVar.W(R, 14);
                synchronized (fydVar.s) {
                    if (fydVar.p != null) {
                        fydVar.i(2477);
                    }
                    fydVar.p = taskCompletionSource;
                }
                return;
            default:
                fyd fydVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                n0g n0gVar2 = (n0g) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = fydVar2.C;
                long incrementAndGet = fydVar2.r.incrementAndGet();
                if (fydVar2.G == 2) {
                    z = true;
                }
                saf.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    cqd cqdVar2 = (cqd) n0gVar2.k();
                    Parcel R2 = cqdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    cqdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
