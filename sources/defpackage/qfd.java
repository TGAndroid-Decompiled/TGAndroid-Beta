package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class qfd extends n9d {
    public volatile int b;
    public final WearAuthListenerService c;

    public qfd(WearAuthListenerService wearAuthListenerService) {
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
            if (dwe.a(this.c).b() && v7f.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (v7f.a(this.c, callingUid)) {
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
        o9d o9dVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) lrd.a(parcel, DataHolder.CREATOR);
                        lrd.b(parcel);
                        Runnable andVar = new and(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(andVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (rfe) lrd.a(parcel, rfe.CREATOR);
                        lrd.b(parcel);
                        T(new vu4(this, obj, false, (byte) 23), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (jje) lrd.a(parcel, jje.CREATOR);
                        lrd.b(parcel);
                        T(new rv(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (jje) lrd.a(parcel, jje.CREATOR);
                        lrd.b(parcel);
                        T(new rv(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(jje.CREATOR);
                        lrd.b(parcel);
                        T(new rv(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (v6f) lrd.a(parcel, v6f.CREATOR);
                        lrd.b(parcel);
                        T(new rv(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (gnd) lrd.a(parcel, gnd.CREATOR);
                        lrd.b(parcel);
                        T(new vu4(this, obj5, false, (byte) 25), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (bjd) lrd.a(parcel, bjd.CREATOR);
                        lrd.b(parcel);
                        T(new rv(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (cse) lrd.a(parcel, cse.CREATOR);
                        lrd.b(parcel);
                        T(new rv(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            ctd ctdVar = (ctd) lrd.a(parcel, ctd.CREATOR);
            lrd.b(parcel);
            return true;
        }
        rfe rfeVar = (rfe) lrd.a(parcel, rfe.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            o9dVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof c8e) {
                o9dVar = (c8e) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        lrd.b(parcel);
        T(new ewd(this, rfeVar, o9dVar, (byte) 20), "onRequestReceived", rfeVar);
        return true;
    }
}
