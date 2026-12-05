package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class ttf {
    public static final ui6 a = new ui6("MediaSessionUtils", null);

    public static ArrayList a(c6e c6eVar) {
        try {
            Parcel T = c6eVar.T(c6eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(dt7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", c6e.class.getSimpleName()};
            ui6 ui6Var = a;
            Log.e(ui6Var.a, ui6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(c6e c6eVar) {
        try {
            Parcel T = c6eVar.T(c6eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", c6e.class.getSimpleName()};
            ui6 ui6Var = a;
            Log.e(ui6Var.a, ui6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
