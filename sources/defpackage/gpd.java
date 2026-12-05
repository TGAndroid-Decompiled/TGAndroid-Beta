package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class gpd implements hg9 {
    public final byte a;
    public final asd b;
    public final String c;
    public final String d;

    public gpd(asd asdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = asdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                asd asdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                iuf iufVar = (iuf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (asdVar.G != 2) {
                    z2 = false;
                }
                n4f.j("Not connected to device", z2);
                wjd wjdVar = (wjd) iufVar.k();
                Parcel R = wjdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = itd.a;
                R.writeInt(0);
                wjdVar.W(R, 14);
                synchronized (asdVar.s) {
                    if (asdVar.p != null) {
                        asdVar.i(2477);
                    }
                    asdVar.p = taskCompletionSource;
                }
                return;
            default:
                asd asdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                iuf iufVar2 = (iuf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = asdVar2.C;
                long incrementAndGet = asdVar2.r.incrementAndGet();
                if (asdVar2.G == 2) {
                    z = true;
                }
                n4f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    wjd wjdVar2 = (wjd) iufVar2.k();
                    Parcel R2 = wjdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    wjdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
