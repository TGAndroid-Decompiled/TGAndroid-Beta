package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class j9g {
    public static final sr6 a = new sr6("MediaSessionUtils", null);

    public static ArrayList a(vle vleVar) {
        try {
            Parcel T = vleVar.T(vleVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(u28.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", vle.class.getSimpleName()};
            sr6 sr6Var = a;
            Log.e(sr6Var.a, sr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(vle vleVar) {
        try {
            Parcel T = vleVar.T(vleVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", vle.class.getSimpleName()};
            sr6 sr6Var = a;
            Log.e(sr6Var.a, sr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
