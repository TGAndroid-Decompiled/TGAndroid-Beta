package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class k2e implements qp9 {
    public final byte a;
    public final c5e b;
    public final String c;
    public final String d;

    public k2e(c5e c5eVar, String str, String str2, byte b) {
        this.a = b;
        this.b = c5eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                c5e c5eVar = this.b;
                String str = this.c;
                String str2 = this.d;
                l7g l7gVar = (l7g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (c5eVar.G != 2) {
                    z2 = false;
                }
                mif.j("Not connected to device", z2);
                exd exdVar = (exd) l7gVar.k();
                Parcel R = exdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = l6e.a;
                R.writeInt(0);
                exdVar.W(R, 14);
                synchronized (c5eVar.s) {
                    if (c5eVar.p != null) {
                        c5eVar.i(2477);
                    }
                    c5eVar.p = taskCompletionSource;
                }
                return;
            default:
                c5e c5eVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                l7g l7gVar2 = (l7g) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = c5eVar2.C;
                long incrementAndGet = c5eVar2.r.incrementAndGet();
                if (c5eVar2.G == 2) {
                    z = true;
                }
                mif.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    exd exdVar2 = (exd) l7gVar2.k();
                    Parcel R2 = exdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    exdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
