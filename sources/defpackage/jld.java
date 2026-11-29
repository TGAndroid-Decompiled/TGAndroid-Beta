package defpackage;

import android.os.Parcel;
public final class jld extends d7d {
    public final vca b;
    public final Class c;

    public jld(vca vcaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = vcaVar;
        this.c = ne1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        vca vcaVar = this.b;
        switch (i) {
            case 1:
                gt7 gt7Var = new gt7(vcaVar);
                parcel2.writeNoException();
                jod.d(parcel2, gt7Var);
                return true;
            case 2:
                um5 T = gt7.T(parcel.readStrongBinder());
                jod.b(parcel);
                oba obaVar = (oba) gt7.U(T);
                if (cls.isInstance(obaVar) && vcaVar != null) {
                    vcaVar.b((oba) cls.cast(obaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                um5 T2 = gt7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                jod.b(parcel);
                oba obaVar2 = (oba) gt7.U(T2);
                if (cls.isInstance(obaVar2) && vcaVar != null) {
                    vcaVar.q((oba) cls.cast(obaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                um5 T3 = gt7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                jod.b(parcel);
                oba obaVar3 = (oba) gt7.U(T3);
                if (cls.isInstance(obaVar3) && vcaVar != null) {
                    vcaVar.k((oba) cls.cast(obaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                um5 T4 = gt7.T(parcel.readStrongBinder());
                jod.b(parcel);
                oba obaVar4 = (oba) gt7.U(T4);
                if (cls.isInstance(obaVar4) && vcaVar != null) {
                    vcaVar.e((oba) cls.cast(obaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                um5 T5 = gt7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                jod.b(parcel);
                oba obaVar5 = (oba) gt7.U(T5);
                if (cls.isInstance(obaVar5) && vcaVar != null) {
                    vcaVar.a((oba) cls.cast(obaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                um5 T6 = gt7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                jod.b(parcel);
                oba obaVar6 = (oba) gt7.U(T6);
                if (cls.isInstance(obaVar6) && vcaVar != null) {
                    vcaVar.p((oba) cls.cast(obaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                um5 T7 = gt7.T(parcel.readStrongBinder());
                int i2 = jod.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                jod.b(parcel);
                oba obaVar7 = (oba) gt7.U(T7);
                if (cls.isInstance(obaVar7) && vcaVar != null) {
                    vcaVar.f((oba) cls.cast(obaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                um5 T8 = gt7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                jod.b(parcel);
                oba obaVar8 = (oba) gt7.U(T8);
                if (cls.isInstance(obaVar8) && vcaVar != null) {
                    vcaVar.j((oba) cls.cast(obaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                um5 T9 = gt7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                jod.b(parcel);
                oba obaVar9 = (oba) gt7.U(T9);
                if (cls.isInstance(obaVar9) && vcaVar != null) {
                    vcaVar.d((oba) cls.cast(obaVar9), readInt4);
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
