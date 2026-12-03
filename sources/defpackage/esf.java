package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class esf {
    public static final ii6 a = new ii6("MediaSessionUtils", null);

    public static ArrayList a(m4e m4eVar) {
        try {
            Parcel T = m4eVar.T(m4eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(pr7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", m4e.class.getSimpleName()};
            ii6 ii6Var = a;
            Log.e(ii6Var.a, ii6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(m4e m4eVar) {
        try {
            Parcel T = m4eVar.T(m4eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", m4e.class.getSimpleName()};
            ii6 ii6Var = a;
            Log.e(ii6Var.a, ii6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
