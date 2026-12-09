package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class eqd implements vh9 {
    public final byte a;
    public final xsd b;
    public final String c;
    public final String d;

    public eqd(xsd xsdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = xsdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                xsd xsdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                hvf hvfVar = (hvf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (xsdVar.G != 2) {
                    z2 = false;
                }
                o5f.j("Not connected to device", z2);
                vkd vkdVar = (vkd) hvfVar.k();
                Parcel R = vkdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = fud.a;
                R.writeInt(0);
                vkdVar.W(R, 14);
                synchronized (xsdVar.s) {
                    if (xsdVar.p != null) {
                        xsdVar.i(2477);
                    }
                    xsdVar.p = taskCompletionSource;
                }
                return;
            default:
                xsd xsdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                hvf hvfVar2 = (hvf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = xsdVar2.C;
                long incrementAndGet = xsdVar2.r.incrementAndGet();
                if (xsdVar2.G == 2) {
                    z = true;
                }
                o5f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    vkd vkdVar2 = (vkd) hvfVar2.k();
                    Parcel R2 = vkdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    vkdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
