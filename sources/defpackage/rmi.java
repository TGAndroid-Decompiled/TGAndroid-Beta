package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class rmi {
    public static final zl6 a = new zl6("MediaSessionUtils", null);

    public static ArrayList a(dzg dzgVar) {
        try {
            Parcel T = dzgVar.T(dzgVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(qw7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", dzg.class.getSimpleName()};
            zl6 zl6Var = a;
            Log.e(zl6Var.a, zl6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(dzg dzgVar) {
        try {
            Parcel T = dzgVar.T(dzgVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", dzg.class.getSimpleName()};
            zl6 zl6Var = a;
            Log.e(zl6Var.a, zl6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
