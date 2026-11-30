package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class pgc {
    public final ps a;
    public final ps b;
    public final ps c;

    public pgc(ps psVar, ps psVar2, ps psVar3) {
        this.a = psVar;
        this.b = psVar2;
        this.c = psVar3;
    }

    public abstract qgc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        ps psVar = this.c;
        Class cls2 = (Class) psVar.get(name);
        if (cls2 == null) {
            String name2 = cls.getPackage().getName();
            String simpleName = cls.getSimpleName();
            Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
            psVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        ps psVar = this.a;
        Method method = (Method) psVar.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, pgc.class.getClassLoader()).getDeclaredMethod("read", pgc.class);
            psVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        ps psVar = this.b;
        Method method = (Method) psVar.get(name);
        if (method == null) {
            Class b = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b.getDeclaredMethod("write", cls, pgc.class);
            psVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        if (!e(i2)) {
            return i;
        }
        return ((qgc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((qgc) this).e.readParcelable(qgc.class.getClassLoader());
    }

    public final rgc h() {
        String readString = ((qgc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (rgc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            wtb.j("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            wtb.j("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            wtb.j("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                wtb.j("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((qgc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((qgc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(rgc rgcVar) {
        if (rgcVar == null) {
            ((qgc) this).e.writeString(null);
            return;
        }
        try {
            ((qgc) this).e.writeString(b(rgcVar.getClass()).getName());
            qgc a = a();
            try {
                d(rgcVar.getClass()).invoke(null, rgcVar, a);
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
                wtb.j("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                wtb.j("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                wtb.j("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    wtb.j("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            wtb.j(rgcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
