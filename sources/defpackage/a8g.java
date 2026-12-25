package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class a8g {
    public static final pr6 a = new pr6("MediaSessionUtils", null);

    public static ArrayList a(mke mkeVar) {
        try {
            Parcel T = mkeVar.T(mkeVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(h28.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", mke.class.getSimpleName()};
            pr6 pr6Var = a;
            Log.e(pr6Var.a, pr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(mke mkeVar) {
        try {
            Parcel T = mkeVar.T(mkeVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", mke.class.getSimpleName()};
            pr6 pr6Var = a;
            Log.e(pr6Var.a, pr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
