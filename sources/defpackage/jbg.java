package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class jbg extends h5g {
    public volatile int b;
    public final WearAuthListenerService c;

    public jbg(WearAuthListenerService wearAuthListenerService) {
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
            if (orh.a(this.c).b() && w4i.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (w4i.a(this.c, callingUid)) {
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
        i5g i5gVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) bng.a(parcel, DataHolder.CREATOR);
                        bng.b(parcel);
                        Runnable o9gVar = new o9g(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(o9gVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (fbh) bng.a(parcel, fbh.CREATOR);
                        bng.b(parcel);
                        T(new trg(this, obj, false, (byte) 21), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (weh) bng.a(parcel, weh.CREATOR);
                        bng.b(parcel);
                        T(new bx(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (weh) bng.a(parcel, weh.CREATOR);
                        bng.b(parcel);
                        T(new bx(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(weh.CREATOR);
                        bng.b(parcel);
                        T(new bx(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (g2i) bng.a(parcel, g2i.CREATOR);
                        bng.b(parcel);
                        T(new bx(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (tig) bng.a(parcel, tig.CREATOR);
                        bng.b(parcel);
                        T(new trg(this, obj5, false, (byte) 23), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (seg) bng.a(parcel, seg.CREATOR);
                        bng.b(parcel);
                        T(new bx(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (onh) bng.a(parcel, onh.CREATOR);
                        bng.b(parcel);
                        T(new bx(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            rog rogVar = (rog) bng.a(parcel, rog.CREATOR);
            bng.b(parcel);
            return true;
        }
        fbh fbhVar = (fbh) bng.a(parcel, fbh.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            i5gVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof q3h) {
                i5gVar = (q3h) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        bng.b(parcel);
        T(new ay4(this, fbhVar, i5gVar, (byte) 23), "onRequestReceived", fbhVar);
        return true;
    }
}
