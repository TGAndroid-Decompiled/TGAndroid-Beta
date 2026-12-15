package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
public final class hz7 extends ted implements jr5 {
    public final Object b;

    public hz7(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", (byte) 6);
        this.b = obj;
    }

    public static jr5 T(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof jr5) {
            return (jr5) queryLocalInterface;
        }
        return new ued(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", (byte) 4);
    }

    public static Object U(jr5 jr5Var) {
        if (jr5Var instanceof hz7) {
            return ((hz7) jr5Var).b;
        }
        IBinder asBinder = jr5Var.asBinder();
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
            j7f.h(field);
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
            gi6.j("IObjectWrapper declared field not private!");
            return null;
        }
        int length = declaredFields.length;
        oqf.b(String.valueOf(length).length() + 53, length, "Unexpected number of IObjectWrapper declared fields: ");
        return null;
    }
}
