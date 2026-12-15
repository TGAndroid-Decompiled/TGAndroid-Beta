package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class bld extends xed {
    public volatile int b;
    public final WearAuthListenerService c;

    public bld(WearAuthListenerService wearAuthListenerService) {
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
            if (n1f.a(this.c).b() && odf.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (odf.a(this.c, callingUid)) {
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
        yed yedVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) wwd.a(parcel, DataHolder.CREATOR);
                        wwd.b(parcel);
                        Runnable x3eVar = new x3e(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(x3eVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (cle) wwd.a(parcel, cle.CREATOR);
                        wwd.b(parcel);
                        T(new yw4(this, obj, false, (byte) 23), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (uoe) wwd.a(parcel, uoe.CREATOR);
                        wwd.b(parcel);
                        T(new pw(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (uoe) wwd.a(parcel, uoe.CREATOR);
                        wwd.b(parcel);
                        T(new pw(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(uoe.CREATOR);
                        wwd.b(parcel);
                        T(new pw(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (gcf) wwd.a(parcel, gcf.CREATOR);
                        wwd.b(parcel);
                        T(new pw(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (rsd) wwd.a(parcel, rsd.CREATOR);
                        wwd.b(parcel);
                        T(new yw4(this, obj5, false, (byte) 25), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (mod) wwd.a(parcel, mod.CREATOR);
                        wwd.b(parcel);
                        T(new pw(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (nxe) wwd.a(parcel, nxe.CREATOR);
                        wwd.b(parcel);
                        T(new pw(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            nyd nydVar = (nyd) wwd.a(parcel, nyd.CREATOR);
            wwd.b(parcel);
            return true;
        }
        cle cleVar = (cle) wwd.a(parcel, cle.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            yedVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof nde) {
                yedVar = (nde) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        wwd.b(parcel);
        T(new p1e(this, cleVar, yedVar, (byte) 20), "onRequestReceived", cleVar);
        return true;
    }
}
