package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class bsd implements si9 {
    public final byte a;
    public final uud b;
    public final String c;
    public final String d;

    public bsd(uud uudVar, String str, String str2, byte b) {
        this.a = b;
        this.b = uudVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                uud uudVar = this.b;
                String str = this.c;
                String str2 = this.d;
                dxf dxfVar = (dxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (uudVar.G != 2) {
                    z2 = false;
                }
                l7f.j("Not connected to device", z2);
                smd smdVar = (smd) dxfVar.k();
                Parcel R = smdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = cwd.a;
                R.writeInt(0);
                smdVar.W(R, 14);
                synchronized (uudVar.s) {
                    if (uudVar.p != null) {
                        uudVar.i(2477);
                    }
                    uudVar.p = taskCompletionSource;
                }
                return;
            default:
                uud uudVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                dxf dxfVar2 = (dxf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = uudVar2.C;
                long incrementAndGet = uudVar2.r.incrementAndGet();
                if (uudVar2.G == 2) {
                    z = true;
                }
                l7f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    smd smdVar2 = (smd) dxfVar2.k();
                    Parcel R2 = smdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    smdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
