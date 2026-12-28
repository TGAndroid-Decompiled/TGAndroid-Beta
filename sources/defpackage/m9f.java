package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class m9f {
    public final bu a;
    public final bu b;
    public final bu c;

    public m9f(bu buVar, bu buVar2, bu buVar3) {
        this.a = buVar;
        this.b = buVar2;
        this.c = buVar3;
    }

    public abstract n9f a();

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
            Method declaredMethod = Class.forName(str, true, m9f.class.getClassLoader()).getDeclaredMethod("read", m9f.class);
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
            Method declaredMethod = b.getDeclaredMethod("write", cls, m9f.class);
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
        return ((n9f) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((n9f) this).e.readParcelable(n9f.class.getClassLoader());
    }

    public final o9f h() {
        String readString = ((n9f) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (o9f) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            wte.i("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            wte.i("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            wte.i("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                wte.i("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((n9f) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((n9f) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(o9f o9fVar) {
        if (o9fVar == null) {
            ((n9f) this).e.writeString(null);
            return;
        }
        try {
            ((n9f) this).e.writeString(b(o9fVar.getClass()).getName());
            n9f a = a();
            try {
                d(o9fVar.getClass()).invoke(null, o9fVar, a);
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
                wte.i("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                wte.i("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                wte.i("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    wte.i("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            wte.i(o9fVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
