package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class nld implements hd9 {
    public final byte a;
    public final god b;
    public final String c;
    public final String d;

    public nld(god godVar, String str, String str2, byte b) {
        this.a = b;
        this.b = godVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                god godVar = this.b;
                String str = this.c;
                String str2 = this.d;
                qqf qqfVar = (qqf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (godVar.G != 2) {
                    z2 = false;
                }
                r0f.j("Not connected to device", z2);
                fgd fgdVar = (fgd) qqfVar.k();
                Parcel R = fgdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ppd.a;
                R.writeInt(0);
                fgdVar.W(R, 14);
                synchronized (godVar.s) {
                    if (godVar.p != null) {
                        godVar.i(2477);
                    }
                    godVar.p = taskCompletionSource;
                }
                return;
            default:
                god godVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                qqf qqfVar2 = (qqf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = godVar2.C;
                long incrementAndGet = godVar2.r.incrementAndGet();
                if (godVar2.G == 2) {
                    z = true;
                }
                r0f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    fgd fgdVar2 = (fgd) qqfVar2.k();
                    Parcel R2 = fgdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    fgdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
