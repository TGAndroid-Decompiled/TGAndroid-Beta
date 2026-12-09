package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class suf {
    public static final ek6 a = new ek6("MediaSessionUtils", null);

    public static ArrayList a(a7e a7eVar) {
        try {
            Parcel T = a7eVar.T(a7eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(pu7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", a7e.class.getSimpleName()};
            ek6 ek6Var = a;
            Log.e(ek6Var.a, ek6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(a7e a7eVar) {
        try {
            Parcel T = a7eVar.T(a7eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", a7e.class.getSimpleName()};
            ek6 ek6Var = a;
            Log.e(ek6Var.a, ek6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
