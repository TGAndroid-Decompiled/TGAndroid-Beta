package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class p7g extends n1g {
    public volatile int b;
    public final WearAuthListenerService c;

    public p7g(WearAuthListenerService wearAuthListenerService) {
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
            if (unh.a(this.c).b() && e1i.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (e1i.a(this.c, callingUid)) {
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
        o1g o1gVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) hjg.a(parcel, DataHolder.CREATOR);
                        hjg.b(parcel);
                        Runnable u5gVar = new u5g(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(u5gVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (l7h) hjg.a(parcel, l7h.CREATOR);
                        hjg.b(parcel);
                        T(new zng(this, obj, false, (byte) 21), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (cbh) hjg.a(parcel, cbh.CREATOR);
                        hjg.b(parcel);
                        T(new bx(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (cbh) hjg.a(parcel, cbh.CREATOR);
                        hjg.b(parcel);
                        T(new bx(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(cbh.CREATOR);
                        hjg.b(parcel);
                        T(new bx(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (nyh) hjg.a(parcel, nyh.CREATOR);
                        hjg.b(parcel);
                        T(new bx(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (zeg) hjg.a(parcel, zeg.CREATOR);
                        hjg.b(parcel);
                        T(new zng(this, obj5, false, (byte) 23), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (yag) hjg.a(parcel, yag.CREATOR);
                        hjg.b(parcel);
                        T(new bx(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (ujh) hjg.a(parcel, ujh.CREATOR);
                        hjg.b(parcel);
                        T(new bx(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            xkg xkgVar = (xkg) hjg.a(parcel, xkg.CREATOR);
            hjg.b(parcel);
            return true;
        }
        l7h l7hVar = (l7h) hjg.a(parcel, l7h.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            o1gVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof wzg) {
                o1gVar = (wzg) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        hjg.b(parcel);
        T(new zx4(this, l7hVar, o1gVar, (byte) 23), "onRequestReceived", l7hVar);
        return true;
    }
}
