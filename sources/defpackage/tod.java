package defpackage;

import android.os.Parcel;
public final class tod extends lad {
    public final pfa b;
    public final Class c;

    public tod(pfa pfaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = pfaVar;
        this.c = ne1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        pfa pfaVar = this.b;
        switch (i) {
            case 1:
                zv7 zv7Var = new zv7(pfaVar);
                parcel2.writeNoException();
                srd.d(parcel2, zv7Var);
                return true;
            case 2:
                wo5 T = zv7.T(parcel.readStrongBinder());
                srd.b(parcel);
                iea ieaVar = (iea) zv7.U(T);
                if (cls.isInstance(ieaVar) && pfaVar != null) {
                    pfaVar.b((iea) cls.cast(ieaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                wo5 T2 = zv7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                srd.b(parcel);
                iea ieaVar2 = (iea) zv7.U(T2);
                if (cls.isInstance(ieaVar2) && pfaVar != null) {
                    pfaVar.o((iea) cls.cast(ieaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                wo5 T3 = zv7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                srd.b(parcel);
                iea ieaVar3 = (iea) zv7.U(T3);
                if (cls.isInstance(ieaVar3) && pfaVar != null) {
                    pfaVar.k((iea) cls.cast(ieaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                wo5 T4 = zv7.T(parcel.readStrongBinder());
                srd.b(parcel);
                iea ieaVar4 = (iea) zv7.U(T4);
                if (cls.isInstance(ieaVar4) && pfaVar != null) {
                    pfaVar.d((iea) cls.cast(ieaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                wo5 T5 = zv7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                srd.b(parcel);
                iea ieaVar5 = (iea) zv7.U(T5);
                if (cls.isInstance(ieaVar5) && pfaVar != null) {
                    pfaVar.a((iea) cls.cast(ieaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                wo5 T6 = zv7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                srd.b(parcel);
                iea ieaVar6 = (iea) zv7.U(T6);
                if (cls.isInstance(ieaVar6) && pfaVar != null) {
                    pfaVar.m((iea) cls.cast(ieaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                wo5 T7 = zv7.T(parcel.readStrongBinder());
                int i2 = srd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                srd.b(parcel);
                iea ieaVar7 = (iea) zv7.U(T7);
                if (cls.isInstance(ieaVar7) && pfaVar != null) {
                    pfaVar.f((iea) cls.cast(ieaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                wo5 T8 = zv7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                srd.b(parcel);
                iea ieaVar8 = (iea) zv7.U(T8);
                if (cls.isInstance(ieaVar8) && pfaVar != null) {
                    pfaVar.j((iea) cls.cast(ieaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                wo5 T9 = zv7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                srd.b(parcel);
                iea ieaVar9 = (iea) zv7.U(T9);
                if (cls.isInstance(ieaVar9) && pfaVar != null) {
                    pfaVar.c((iea) cls.cast(ieaVar9), readInt4);
                }
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            default:
                return false;
        }
    }
}
