package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class p3e implements iq9 {
    public final byte a;
    public final i6e b;
    public final String c;
    public final String d;

    public p3e(i6e i6eVar, String str, String str2, byte b) {
        this.a = b;
        this.b = i6eVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                i6e i6eVar = this.b;
                String str = this.c;
                String str2 = this.d;
                o8g o8gVar = (o8g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (i6eVar.G != 2) {
                    z2 = false;
                }
                rjf.j("Not connected to device", z2);
                jyd jydVar = (jyd) o8gVar.k();
                Parcel R = jydVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = r7e.a;
                R.writeInt(0);
                jydVar.W(R, 14);
                synchronized (i6eVar.s) {
                    if (i6eVar.p != null) {
                        i6eVar.i(2477);
                    }
                    i6eVar.p = taskCompletionSource;
                }
                return;
            default:
                i6e i6eVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                o8g o8gVar2 = (o8g) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = i6eVar2.C;
                long incrementAndGet = i6eVar2.r.incrementAndGet();
                if (i6eVar2.G == 2) {
                    z = true;
                }
                rjf.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    jyd jydVar2 = (jyd) o8gVar2.k();
                    Parcel R2 = jydVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    jydVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
