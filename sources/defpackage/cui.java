package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class cui {
    public static final ii6 a = new ii6("MediaSessionUtils", null);

    public static ArrayList a(r6h r6hVar) {
        try {
            Parcel T = r6hVar.T(r6hVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(is7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", r6h.class.getSimpleName()};
            ii6 ii6Var = a;
            Log.e(ii6Var.a, ii6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(r6h r6hVar) {
        try {
            Parcel T = r6hVar.T(r6hVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", r6h.class.getSimpleName()};
            ii6 ii6Var = a;
            Log.e(ii6Var.a, ii6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
