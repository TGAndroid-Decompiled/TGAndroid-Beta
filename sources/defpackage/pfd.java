package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class pfd extends m9d {
    public volatile int b;
    public final WearAuthListenerService c;

    public pfd(WearAuthListenerService wearAuthListenerService) {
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
            if (cwe.a(this.c).b() && u7f.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (u7f.a(this.c, callingUid)) {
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
        n9d n9dVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) krd.a(parcel, DataHolder.CREATOR);
                        krd.b(parcel);
                        Runnable zmdVar = new zmd(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(zmdVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (qfe) krd.a(parcel, qfe.CREATOR);
                        krd.b(parcel);
                        T(new wu4(this, obj, false, (byte) 23), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (ije) krd.a(parcel, ije.CREATOR);
                        krd.b(parcel);
                        T(new rv(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (ije) krd.a(parcel, ije.CREATOR);
                        krd.b(parcel);
                        T(new rv(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(ije.CREATOR);
                        krd.b(parcel);
                        T(new rv(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (u6f) krd.a(parcel, u6f.CREATOR);
                        krd.b(parcel);
                        T(new rv(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (fnd) krd.a(parcel, fnd.CREATOR);
                        krd.b(parcel);
                        T(new wu4(this, obj5, false, (byte) 25), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (ajd) krd.a(parcel, ajd.CREATOR);
                        krd.b(parcel);
                        T(new rv(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (bse) krd.a(parcel, bse.CREATOR);
                        krd.b(parcel);
                        T(new rv(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            btd btdVar = (btd) krd.a(parcel, btd.CREATOR);
            krd.b(parcel);
            return true;
        }
        qfe qfeVar = (qfe) krd.a(parcel, qfe.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            n9dVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof b8e) {
                n9dVar = (b8e) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        krd.b(parcel);
        T(new dwd(this, qfeVar, n9dVar, (byte) 20), "onRequestReceived", qfeVar);
        return true;
    }
}
