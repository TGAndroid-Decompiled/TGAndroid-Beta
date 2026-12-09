package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
public final class uy7 extends zcd implements nq5 {
    public final Object b;

    public uy7(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", (byte) 6);
        this.b = obj;
    }

    public static nq5 T(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof nq5) {
            return (nq5) queryLocalInterface;
        }
        return new add(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", (byte) 4);
    }

    public static Object U(nq5 nq5Var) {
        if (nq5Var instanceof uy7) {
            return ((uy7) nq5Var).b;
        }
        IBinder asBinder = nq5Var.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i == 1) {
            o5f.h(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (IllegalAccessException e) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
                } catch (NullPointerException e2) {
                    throw new IllegalArgumentException("Binder object is null.", e2);
                }
            }
            jh6.j("IObjectWrapper declared field not private!");
            return null;
        }
        int length = declaredFields.length;
        c9d.d(String.valueOf(length).length() + 53, length, "Unexpected number of IObjectWrapper declared fields: ");
        return null;
    }
}
