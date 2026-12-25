package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class lyc {
    public final ru a;
    public final ru b;
    public final ru c;

    public lyc(ru ruVar, ru ruVar2, ru ruVar3) {
        this.a = ruVar;
        this.b = ruVar2;
        this.c = ruVar3;
    }

    public abstract myc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        ru ruVar = this.c;
        Class cls2 = (Class) ruVar.get(name);
        if (cls2 == null) {
            String name2 = cls.getPackage().getName();
            String simpleName = cls.getSimpleName();
            Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
            ruVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        ru ruVar = this.a;
        Method method = (Method) ruVar.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, lyc.class.getClassLoader()).getDeclaredMethod("read", lyc.class);
            ruVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        ru ruVar = this.b;
        Method method = (Method) ruVar.get(name);
        if (method == null) {
            Class b = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b.getDeclaredMethod("write", cls, lyc.class);
            ruVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        if (!e(i2)) {
            return i;
        }
        return ((myc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((myc) this).e.readParcelable(myc.class.getClassLoader());
    }

    public final nyc h() {
        String readString = ((myc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (nyc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            qac.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            qac.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            qac.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                qac.h("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((myc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((myc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(nyc nycVar) {
        if (nycVar == null) {
            ((myc) this).e.writeString(null);
            return;
        }
        try {
            ((myc) this).e.writeString(b(nycVar.getClass()).getName());
            myc a = a();
            try {
                d(nycVar.getClass()).invoke(null, nycVar, a);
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
                qac.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                qac.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                qac.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    qac.h("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            qac.h(nycVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
