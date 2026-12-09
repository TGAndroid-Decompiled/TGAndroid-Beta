package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class pmc {
    public final ot a;
    public final ot b;
    public final ot c;

    public pmc(ot otVar, ot otVar2, ot otVar3) {
        this.a = otVar;
        this.b = otVar2;
        this.c = otVar3;
    }

    public abstract qmc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        ot otVar = this.c;
        Class cls2 = (Class) otVar.get(name);
        if (cls2 == null) {
            String name2 = cls.getPackage().getName();
            String simpleName = cls.getSimpleName();
            Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
            otVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        ot otVar = this.a;
        Method method = (Method) otVar.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, pmc.class.getClassLoader()).getDeclaredMethod("read", pmc.class);
            otVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        ot otVar = this.b;
        Method method = (Method) otVar.get(name);
        if (method == null) {
            Class b = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b.getDeclaredMethod("write", cls, pmc.class);
            otVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        if (!e(i2)) {
            return i;
        }
        return ((qmc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((qmc) this).e.readParcelable(qmc.class.getClassLoader());
    }

    public final rmc h() {
        String readString = ((qmc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (rmc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            ffc.g("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            ffc.g("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ffc.g("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                ffc.g("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((qmc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((qmc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(rmc rmcVar) {
        if (rmcVar == null) {
            ((qmc) this).e.writeString(null);
            return;
        }
        try {
            ((qmc) this).e.writeString(b(rmcVar.getClass()).getName());
            qmc a = a();
            try {
                d(rmcVar.getClass()).invoke(null, rmcVar, a);
                Parcel parcel = a.e;
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                ffc.g("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                ffc.g("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                ffc.g("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    ffc.g("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            ffc.g(rmcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
