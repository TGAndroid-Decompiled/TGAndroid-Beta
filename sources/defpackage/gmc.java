package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class gmc {
    public final ot a;
    public final ot b;
    public final ot c;

    public gmc(ot otVar, ot otVar2, ot otVar3) {
        this.a = otVar;
        this.b = otVar2;
        this.c = otVar3;
    }

    public abstract hmc a();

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
            Method declaredMethod = Class.forName(str, true, gmc.class.getClassLoader()).getDeclaredMethod("read", gmc.class);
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
            Method declaredMethod = b.getDeclaredMethod("write", cls, gmc.class);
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
        return ((hmc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((hmc) this).e.readParcelable(hmc.class.getClassLoader());
    }

    public final imc h() {
        String readString = ((hmc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (imc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            odc.g("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            odc.g("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            odc.g("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                odc.g("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((hmc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((hmc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(imc imcVar) {
        if (imcVar == null) {
            ((hmc) this).e.writeString(null);
            return;
        }
        try {
            ((hmc) this).e.writeString(b(imcVar.getClass()).getName());
            hmc a = a();
            try {
                d(imcVar.getClass()).invoke(null, imcVar, a);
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
                odc.g("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                odc.g("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                odc.g("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    odc.g("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            odc.g(imcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
