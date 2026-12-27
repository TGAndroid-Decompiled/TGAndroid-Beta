package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class qsh {
    public static final lr6 a = new lr6("MediaSessionUtils", null);

    public static ArrayList a(b5g b5gVar) {
        try {
            Parcel T = b5gVar.T(b5gVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(p28.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", b5g.class.getSimpleName()};
            lr6 lr6Var = a;
            Log.e(lr6Var.a, lr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(b5g b5gVar) {
        try {
            Parcel T = b5gVar.T(b5gVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", b5g.class.getSimpleName()};
            lr6 lr6Var = a;
            Log.e(lr6Var.a, lr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
