package defpackage;

import android.os.Parcel;
public final class nqd extends gcd {
    public final hha b;
    public final Class c;

    public nqd(hha hhaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = hhaVar;
        this.c = se1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        hha hhaVar = this.b;
        switch (i) {
            case 1:
                px7 px7Var = new px7(hhaVar);
                parcel2.writeNoException();
                ntd.d(parcel2, px7Var);
                return true;
            case 2:
                jp5 T = px7.T(parcel.readStrongBinder());
                ntd.b(parcel);
                aga agaVar = (aga) px7.U(T);
                if (cls.isInstance(agaVar) && hhaVar != null) {
                    hhaVar.b((aga) cls.cast(agaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                jp5 T2 = px7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                ntd.b(parcel);
                aga agaVar2 = (aga) px7.U(T2);
                if (cls.isInstance(agaVar2) && hhaVar != null) {
                    hhaVar.m((aga) cls.cast(agaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                jp5 T3 = px7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                ntd.b(parcel);
                aga agaVar3 = (aga) px7.U(T3);
                if (cls.isInstance(agaVar3) && hhaVar != null) {
                    hhaVar.k((aga) cls.cast(agaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                jp5 T4 = px7.T(parcel.readStrongBinder());
                ntd.b(parcel);
                aga agaVar4 = (aga) px7.U(T4);
                if (cls.isInstance(agaVar4) && hhaVar != null) {
                    hhaVar.e((aga) cls.cast(agaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                jp5 T5 = px7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                ntd.b(parcel);
                aga agaVar5 = (aga) px7.U(T5);
                if (cls.isInstance(agaVar5) && hhaVar != null) {
                    hhaVar.a((aga) cls.cast(agaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                jp5 T6 = px7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                ntd.b(parcel);
                aga agaVar6 = (aga) px7.U(T6);
                if (cls.isInstance(agaVar6) && hhaVar != null) {
                    hhaVar.l((aga) cls.cast(agaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                jp5 T7 = px7.T(parcel.readStrongBinder());
                int i2 = ntd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                ntd.b(parcel);
                aga agaVar7 = (aga) px7.U(T7);
                if (cls.isInstance(agaVar7) && hhaVar != null) {
                    hhaVar.f((aga) cls.cast(agaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                jp5 T8 = px7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                ntd.b(parcel);
                aga agaVar8 = (aga) px7.U(T8);
                if (cls.isInstance(agaVar8) && hhaVar != null) {
                    hhaVar.g((aga) cls.cast(agaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                jp5 T9 = px7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                ntd.b(parcel);
                aga agaVar9 = (aga) px7.U(T9);
                if (cls.isInstance(agaVar9) && hhaVar != null) {
                    hhaVar.d((aga) cls.cast(agaVar9), readInt4);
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
