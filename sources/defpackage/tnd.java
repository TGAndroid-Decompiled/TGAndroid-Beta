package defpackage;

import android.os.Parcel;
public final class tnd extends m9d {
    public final zea b;
    public final Class c;

    public tnd(zea zeaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = zeaVar;
        this.c = ae1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        zea zeaVar = this.b;
        switch (i) {
            case 1:
                iv7 iv7Var = new iv7(zeaVar);
                parcel2.writeNoException();
                sqd.d(parcel2, iv7Var);
                return true;
            case 2:
                bo5 T = iv7.T(parcel.readStrongBinder());
                sqd.b(parcel);
                sda sdaVar = (sda) iv7.U(T);
                if (cls.isInstance(sdaVar) && zeaVar != null) {
                    zeaVar.q((sda) cls.cast(sdaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                bo5 T2 = iv7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                sqd.b(parcel);
                sda sdaVar2 = (sda) iv7.U(T2);
                if (cls.isInstance(sdaVar2) && zeaVar != null) {
                    zeaVar.S((sda) cls.cast(sdaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                bo5 T3 = iv7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                sqd.b(parcel);
                sda sdaVar3 = (sda) iv7.U(T3);
                if (cls.isInstance(sdaVar3) && zeaVar != null) {
                    zeaVar.L((sda) cls.cast(sdaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                bo5 T4 = iv7.T(parcel.readStrongBinder());
                sqd.b(parcel);
                sda sdaVar4 = (sda) iv7.U(T4);
                if (cls.isInstance(sdaVar4) && zeaVar != null) {
                    zeaVar.C((sda) cls.cast(sdaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                bo5 T5 = iv7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                sqd.b(parcel);
                sda sdaVar5 = (sda) iv7.U(T5);
                if (cls.isInstance(sdaVar5) && zeaVar != null) {
                    zeaVar.o((sda) cls.cast(sdaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                bo5 T6 = iv7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                sqd.b(parcel);
                sda sdaVar6 = (sda) iv7.U(T6);
                if (cls.isInstance(sdaVar6) && zeaVar != null) {
                    zeaVar.Q((sda) cls.cast(sdaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                bo5 T7 = iv7.T(parcel.readStrongBinder());
                int i2 = sqd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                sqd.b(parcel);
                sda sdaVar7 = (sda) iv7.U(T7);
                if (cls.isInstance(sdaVar7) && zeaVar != null) {
                    zeaVar.E((sda) cls.cast(sdaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                bo5 T8 = iv7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                sqd.b(parcel);
                sda sdaVar8 = (sda) iv7.U(T8);
                if (cls.isInstance(sdaVar8) && zeaVar != null) {
                    zeaVar.F((sda) cls.cast(sdaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                bo5 T9 = iv7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                sqd.b(parcel);
                sda sdaVar9 = (sda) iv7.U(T9);
                if (cls.isInstance(sdaVar9) && zeaVar != null) {
                    zeaVar.r((sda) cls.cast(sdaVar9), readInt4);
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
