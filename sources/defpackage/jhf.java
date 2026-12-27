package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class jhf extends dbf {
    public volatile int b;
    public final WearAuthListenerService c;

    public jhf(WearAuthListenerService wearAuthListenerService) {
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
            if (nxg.a(this.c).b() && hah.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (hah.a(this.c, callingUid)) {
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
        ebf ebfVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) zsf.a(parcel, DataHolder.CREATOR);
                        zsf.b(parcel);
                        Runnable mofVar = new mof(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(mofVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (dhg) zsf.a(parcel, dhg.CREATOR);
                        zsf.b(parcel);
                        T(new sxf(this, obj, false, (byte) 21), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (ukg) zsf.a(parcel, ukg.CREATOR);
                        zsf.b(parcel);
                        T(new px(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (ukg) zsf.a(parcel, ukg.CREATOR);
                        zsf.b(parcel);
                        T(new px(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(ukg.CREATOR);
                        zsf.b(parcel);
                        T(new px(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (g8h) zsf.a(parcel, g8h.CREATOR);
                        zsf.b(parcel);
                        T(new px(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (tof) zsf.a(parcel, tof.CREATOR);
                        zsf.b(parcel);
                        T(new sxf(this, obj5, false, (byte) 23), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (rkf) zsf.a(parcel, rkf.CREATOR);
                        zsf.b(parcel);
                        T(new px(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (ntg) zsf.a(parcel, ntg.CREATOR);
                        zsf.b(parcel);
                        T(new px(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            quf qufVar = (quf) zsf.a(parcel, quf.CREATOR);
            zsf.b(parcel);
            return true;
        }
        dhg dhgVar = (dhg) zsf.a(parcel, dhg.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            ebfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof o9g) {
                ebfVar = (o9g) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        zsf.b(parcel);
        T(new z15(this, dhgVar, ebfVar, (byte) 23), "onRequestReceived", dhgVar);
        return true;
    }
}
