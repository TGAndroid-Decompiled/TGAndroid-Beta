package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class cje {
    public final pu a;
    public final pu b;
    public final pu c;

    public cje(pu puVar, pu puVar2, pu puVar3) {
        this.a = puVar;
        this.b = puVar2;
        this.c = puVar3;
    }

    public abstract dje a();

    public final Class b(Class cls) {
        String name = cls.getName();
        pu puVar = this.c;
        Class cls2 = (Class) puVar.get(name);
        if (cls2 == null) {
            String name2 = cls.getPackage().getName();
            String simpleName = cls.getSimpleName();
            Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
            puVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        pu puVar = this.a;
        Method method = (Method) puVar.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, cje.class.getClassLoader()).getDeclaredMethod("read", cje.class);
            puVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        pu puVar = this.b;
        Method method = (Method) puVar.get(name);
        if (method == null) {
            Class b = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b.getDeclaredMethod("write", cls, cje.class);
            puVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        if (!e(i2)) {
            return i;
        }
        return ((dje) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((dje) this).e.readParcelable(dje.class.getClassLoader());
    }

    public final eje h() {
        String readString = ((dje) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (eje) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            zwd.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            zwd.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            zwd.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                zwd.h("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((dje) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((dje) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(eje ejeVar) {
        if (ejeVar == null) {
            ((dje) this).e.writeString(null);
            return;
        }
        try {
            ((dje) this).e.writeString(b(ejeVar.getClass()).getName());
            dje a = a();
            try {
                d(ejeVar.getClass()).invoke(null, ejeVar, a);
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
                zwd.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                zwd.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                zwd.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    zwd.h("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            zwd.h(ejeVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
