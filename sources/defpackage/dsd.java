package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class dsd implements ui9 {
    public final byte a;
    public final wud b;
    public final String c;
    public final String d;

    public dsd(wud wudVar, String str, String str2, byte b) {
        this.a = b;
        this.b = wudVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                wud wudVar = this.b;
                String str = this.c;
                String str2 = this.d;
                fxf fxfVar = (fxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (wudVar.G != 2) {
                    z2 = false;
                }
                n7f.j("Not connected to device", z2);
                umd umdVar = (umd) fxfVar.k();
                Parcel R = umdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ewd.a;
                R.writeInt(0);
                umdVar.W(R, 14);
                synchronized (wudVar.s) {
                    if (wudVar.p != null) {
                        wudVar.i(2477);
                    }
                    wudVar.p = taskCompletionSource;
                }
                return;
            default:
                wud wudVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                fxf fxfVar2 = (fxf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = wudVar2.C;
                long incrementAndGet = wudVar2.r.incrementAndGet();
                if (wudVar2.G == 2) {
                    z = true;
                }
                n7f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    umd umdVar2 = (umd) fxfVar2.k();
                    Parcel R2 = umdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    umdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
