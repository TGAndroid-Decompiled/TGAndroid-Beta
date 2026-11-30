package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class cqf {
    public static final rg6 a = new rg6("MediaSessionUtils", null);

    public static ArrayList a(k2e k2eVar) {
        try {
            Parcel T = k2eVar.T(k2eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(xp7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", k2e.class.getSimpleName()};
            rg6 rg6Var = a;
            Log.e(rg6Var.a, rg6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(k2e k2eVar) {
        try {
            Parcel T = k2eVar.T(k2eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", k2e.class.getSimpleName()};
            rg6 rg6Var = a;
            Log.e(rg6Var.a, rg6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
