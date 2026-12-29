package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class gdf {
    public final bu a;
    public final bu b;
    public final bu c;

    public gdf(bu buVar, bu buVar2, bu buVar3) {
        this.a = buVar;
        this.b = buVar2;
        this.c = buVar3;
    }

    public abstract hdf a();

    public final Class b(Class cls) {
        String name = cls.getName();
        bu buVar = this.c;
        Class cls2 = (Class) buVar.get(name);
        if (cls2 == null) {
            String name2 = cls.getPackage().getName();
            String simpleName = cls.getSimpleName();
            Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
            buVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        bu buVar = this.a;
        Method method = (Method) buVar.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, gdf.class.getClassLoader()).getDeclaredMethod("read", gdf.class);
            buVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        bu buVar = this.b;
        Method method = (Method) buVar.get(name);
        if (method == null) {
            Class b = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b.getDeclaredMethod("write", cls, gdf.class);
            buVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        if (!e(i2)) {
            return i;
        }
        return ((hdf) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((hdf) this).e.readParcelable(hdf.class.getClassLoader());
    }

    public final idf h() {
        String readString = ((hdf) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (idf) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            cze.g("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            cze.g("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            cze.g("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                cze.g("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((hdf) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((hdf) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(idf idfVar) {
        if (idfVar == null) {
            ((hdf) this).e.writeString(null);
            return;
        }
        try {
            ((hdf) this).e.writeString(b(idfVar.getClass()).getName());
            hdf a = a();
            try {
                d(idfVar.getClass()).invoke(null, idfVar, a);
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
                cze.g("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                cze.g("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                cze.g("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    cze.g("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            cze.g(idfVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
