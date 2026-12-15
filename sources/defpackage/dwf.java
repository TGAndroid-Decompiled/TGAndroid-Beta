package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class dwf {
    public static final zk6 a = new zk6("MediaSessionUtils", null);

    public static ArrayList a(l8e l8eVar) {
        try {
            Parcel T = l8eVar.T(l8eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(av7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", l8e.class.getSimpleName()};
            zk6 zk6Var = a;
            Log.e(zk6Var.a, zk6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(l8e l8eVar) {
        try {
            Parcel T = l8eVar.T(l8eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", l8e.class.getSimpleName()};
            zk6 zk6Var = a;
            Log.e(zk6Var.a, zk6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
