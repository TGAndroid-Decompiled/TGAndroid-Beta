package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class rnd implements cf9 {
    public final byte a;
    public final lqd b;
    public final String c;
    public final String d;

    public rnd(lqd lqdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = lqdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                lqd lqdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                tsf tsfVar = (tsf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (lqdVar.G != 2) {
                    z2 = false;
                }
                v2f.j("Not connected to device", z2);
                iid iidVar = (iid) tsfVar.k();
                Parcel R = iidVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = trd.a;
                R.writeInt(0);
                iidVar.W(R, 14);
                synchronized (lqdVar.s) {
                    if (lqdVar.p != null) {
                        lqdVar.i(2477);
                    }
                    lqdVar.p = taskCompletionSource;
                }
                return;
            default:
                lqd lqdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                tsf tsfVar2 = (tsf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = lqdVar2.C;
                long incrementAndGet = lqdVar2.r.incrementAndGet();
                if (lqdVar2.G == 2) {
                    z = true;
                }
                v2f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    iid iidVar2 = (iid) tsfVar2.k();
                    Parcel R2 = iidVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    iidVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
