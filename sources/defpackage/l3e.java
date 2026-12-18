package defpackage;

import android.os.Parcel;
public final class l3e extends jpd {
    public final hra b;
    public final Class c;

    public l3e(hra hraVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = hraVar;
        this.c = rf1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        hra hraVar = this.b;
        switch (i) {
            case 1:
                l58 l58Var = new l58(hraVar);
                parcel2.writeNoException();
                l6e.d(parcel2, l58Var);
                return true;
            case 2:
                ew5 T = l58.T(parcel.readStrongBinder());
                l6e.b(parcel);
                aqa aqaVar = (aqa) l58.U(T);
                if (cls.isInstance(aqaVar) && hraVar != null) {
                    hraVar.i((aqa) cls.cast(aqaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ew5 T2 = l58.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                l6e.b(parcel);
                aqa aqaVar2 = (aqa) l58.U(T2);
                if (cls.isInstance(aqaVar2) && hraVar != null) {
                    hraVar.P((aqa) cls.cast(aqaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                ew5 T3 = l58.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                l6e.b(parcel);
                aqa aqaVar3 = (aqa) l58.U(T3);
                if (cls.isInstance(aqaVar3) && hraVar != null) {
                    hraVar.F((aqa) cls.cast(aqaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                ew5 T4 = l58.T(parcel.readStrongBinder());
                l6e.b(parcel);
                aqa aqaVar4 = (aqa) l58.U(T4);
                if (cls.isInstance(aqaVar4) && hraVar != null) {
                    hraVar.t((aqa) cls.cast(aqaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                ew5 T5 = l58.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                l6e.b(parcel);
                aqa aqaVar5 = (aqa) l58.U(T5);
                if (cls.isInstance(aqaVar5) && hraVar != null) {
                    hraVar.c((aqa) cls.cast(aqaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                ew5 T6 = l58.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                l6e.b(parcel);
                aqa aqaVar6 = (aqa) l58.U(T6);
                if (cls.isInstance(aqaVar6) && hraVar != null) {
                    hraVar.L((aqa) cls.cast(aqaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                ew5 T7 = l58.T(parcel.readStrongBinder());
                int i2 = l6e.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                l6e.b(parcel);
                aqa aqaVar7 = (aqa) l58.U(T7);
                if (cls.isInstance(aqaVar7) && hraVar != null) {
                    hraVar.z((aqa) cls.cast(aqaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                ew5 T8 = l58.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                l6e.b(parcel);
                aqa aqaVar8 = (aqa) l58.U(T8);
                if (cls.isInstance(aqaVar8) && hraVar != null) {
                    hraVar.C((aqa) cls.cast(aqaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                ew5 T9 = l58.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                l6e.b(parcel);
                aqa aqaVar9 = (aqa) l58.U(T9);
                if (cls.isInstance(aqaVar9) && hraVar != null) {
                    hraVar.k((aqa) cls.cast(aqaVar9), readInt4);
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
