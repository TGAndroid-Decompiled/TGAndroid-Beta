package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class med extends j8d {
    public volatile int b;
    public final WearAuthListenerService c;

    public med(WearAuthListenerService wearAuthListenerService) {
        super("com.google.android.gms.wearable.internal.IWearableListener", (byte) 12);
        this.c = wearAuthListenerService;
        this.b = -1;
    }

    public final boolean T(Runnable runnable, String str, Object obj) {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", String.format("%s: %s %s", str, this.c.a.toString(), obj));
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.b) {
            if (ave.a(this.c).b() && p6f.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (p6f.a(this.c, callingUid)) {
                this.b = callingUid;
            } else {
                Log.e("WearableLS", "Caller is not GooglePlayServices; caller UID: " + callingUid);
                return false;
            }
        }
        synchronized (this.c.f) {
            WearAuthListenerService wearAuthListenerService = this.c;
            if (wearAuthListenerService.h) {
                return false;
            }
            wearAuthListenerService.b.post(runnable);
            return true;
        }
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        k8d k8dVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) hqd.a(parcel, DataHolder.CREATOR);
                        hqd.b(parcel);
                        Runnable ixdVar = new ixd(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(ixdVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (oee) hqd.a(parcel, oee.CREATOR);
                        hqd.b(parcel);
                        T(new zt4(this, obj, false, (byte) 23), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (gie) hqd.a(parcel, gie.CREATOR);
                        hqd.b(parcel);
                        T(new sv(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (gie) hqd.a(parcel, gie.CREATOR);
                        hqd.b(parcel);
                        T(new sv(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(gie.CREATOR);
                        hqd.b(parcel);
                        T(new sv(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (s5f) hqd.a(parcel, s5f.CREATOR);
                        hqd.b(parcel);
                        T(new sv(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (bmd) hqd.a(parcel, bmd.CREATOR);
                        hqd.b(parcel);
                        T(new zt4(this, obj5, false, (byte) 25), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (xhd) hqd.a(parcel, xhd.CREATOR);
                        hqd.b(parcel);
                        T(new sv(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (zqe) hqd.a(parcel, zqe.CREATOR);
                        hqd.b(parcel);
                        T(new sv(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            xrd xrdVar = (xrd) hqd.a(parcel, xrd.CREATOR);
            hqd.b(parcel);
            return true;
        }
        oee oeeVar = (oee) hqd.a(parcel, oee.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            k8dVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof y6e) {
                k8dVar = (y6e) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        hqd.b(parcel);
        T(new avd(this, oeeVar, k8dVar, (byte) 20), "onRequestReceived", oeeVar);
        return true;
    }
}
