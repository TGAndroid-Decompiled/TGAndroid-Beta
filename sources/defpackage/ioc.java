package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class ioc {
    public final pt a;
    public final pt b;
    public final pt c;

    public ioc(pt ptVar, pt ptVar2, pt ptVar3) {
        this.a = ptVar;
        this.b = ptVar2;
        this.c = ptVar3;
    }

    public abstract joc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        pt ptVar = this.c;
        Class cls2 = (Class) ptVar.get(name);
        if (cls2 == null) {
            String name2 = cls.getPackage().getName();
            String simpleName = cls.getSimpleName();
            Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
            ptVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        pt ptVar = this.a;
        Method method = (Method) ptVar.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, ioc.class.getClassLoader()).getDeclaredMethod("read", ioc.class);
            ptVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        pt ptVar = this.b;
        Method method = (Method) ptVar.get(name);
        if (method == null) {
            Class b = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b.getDeclaredMethod("write", cls, ioc.class);
            ptVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        if (!e(i2)) {
            return i;
        }
        return ((joc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((joc) this).e.readParcelable(joc.class.getClassLoader());
    }

    public final koc h() {
        String readString = ((joc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (koc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            pfc.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            pfc.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            pfc.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                pfc.h("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((joc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((joc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(koc kocVar) {
        if (kocVar == null) {
            ((joc) this).e.writeString(null);
            return;
        }
        try {
            ((joc) this).e.writeString(b(kocVar.getClass()).getName());
            joc a = a();
            try {
                d(kocVar.getClass()).invoke(null, kocVar, a);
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
                pfc.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                pfc.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                pfc.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    pfc.h("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            pfc.h(kocVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
