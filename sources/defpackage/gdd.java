package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class gdd extends d7d {
    public volatile int b;
    public final WearAuthListenerService c;

    public gdd(WearAuthListenerService wearAuthListenerService) {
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
            if (tte.a(this.c).b() && g5f.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (g5f.a(this.c, callingUid)) {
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
        e7d e7dVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) bpd.a(parcel, DataHolder.CREATOR);
                        bpd.b(parcel);
                        Runnable cwdVar = new cwd(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(cwdVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (ide) bpd.a(parcel, ide.CREATOR);
                        bpd.b(parcel);
                        T(new zt4(this, obj, false, (byte) 23), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (ahe) bpd.a(parcel, ahe.CREATOR);
                        bpd.b(parcel);
                        T(new sw(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (ahe) bpd.a(parcel, ahe.CREATOR);
                        bpd.b(parcel);
                        T(new sw(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(ahe.CREATOR);
                        bpd.b(parcel);
                        T(new sw(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (m4f) bpd.a(parcel, m4f.CREATOR);
                        bpd.b(parcel);
                        T(new sw(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (vkd) bpd.a(parcel, vkd.CREATOR);
                        bpd.b(parcel);
                        T(new zt4(this, obj5, false, (byte) 25), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (rgd) bpd.a(parcel, rgd.CREATOR);
                        bpd.b(parcel);
                        T(new sw(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (tpe) bpd.a(parcel, tpe.CREATOR);
                        bpd.b(parcel);
                        T(new sw(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            rqd rqdVar = (rqd) bpd.a(parcel, rqd.CREATOR);
            bpd.b(parcel);
            return true;
        }
        ide ideVar = (ide) bpd.a(parcel, ide.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            e7dVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof s5e) {
                e7dVar = (s5e) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        bpd.b(parcel);
        T(new ttd(this, ideVar, e7dVar, (byte) 20), "onRequestReceived", ideVar);
        return true;
    }
}
