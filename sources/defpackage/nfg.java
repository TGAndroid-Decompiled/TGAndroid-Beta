package defpackage;

import android.os.Parcel;
public final class nfg extends n1g {
    public final iia b;
    public final Class c;

    public nfg(iia iiaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = iiaVar;
        this.c = cf1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        iia iiaVar = this.b;
        switch (i) {
            case 1:
                oz7 oz7Var = new oz7(iiaVar);
                parcel2.writeNoException();
                pig.d(parcel2, oz7Var);
                return true;
            case 2:
                nr5 T = oz7.T(parcel.readStrongBinder());
                pig.b(parcel);
                gha ghaVar = (gha) oz7.U(T);
                if (cls.isInstance(ghaVar) && iiaVar != null) {
                    iiaVar.k((gha) cls.cast(ghaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                nr5 T2 = oz7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                pig.b(parcel);
                gha ghaVar2 = (gha) oz7.U(T2);
                if (cls.isInstance(ghaVar2) && iiaVar != null) {
                    iiaVar.o0((gha) cls.cast(ghaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                nr5 T3 = oz7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                pig.b(parcel);
                gha ghaVar3 = (gha) oz7.U(T3);
                if (cls.isInstance(ghaVar3) && iiaVar != null) {
                    iiaVar.S((gha) cls.cast(ghaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                nr5 T4 = oz7.T(parcel.readStrongBinder());
                pig.b(parcel);
                gha ghaVar4 = (gha) oz7.U(T4);
                if (cls.isInstance(ghaVar4) && iiaVar != null) {
                    iiaVar.B((gha) cls.cast(ghaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                nr5 T5 = oz7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                pig.b(parcel);
                gha ghaVar5 = (gha) oz7.U(T5);
                if (cls.isInstance(ghaVar5) && iiaVar != null) {
                    iiaVar.g((gha) cls.cast(ghaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                nr5 T6 = oz7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                pig.b(parcel);
                gha ghaVar6 = (gha) oz7.U(T6);
                if (cls.isInstance(ghaVar6) && iiaVar != null) {
                    iiaVar.l0((gha) cls.cast(ghaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                nr5 T7 = oz7.T(parcel.readStrongBinder());
                int i2 = pig.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                pig.b(parcel);
                gha ghaVar7 = (gha) oz7.U(T7);
                if (cls.isInstance(ghaVar7) && iiaVar != null) {
                    iiaVar.C((gha) cls.cast(ghaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                nr5 T8 = oz7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                pig.b(parcel);
                gha ghaVar8 = (gha) oz7.U(T8);
                if (cls.isInstance(ghaVar8) && iiaVar != null) {
                    iiaVar.D((gha) cls.cast(ghaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                nr5 T9 = oz7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                pig.b(parcel);
                gha ghaVar9 = (gha) oz7.U(T9);
                if (cls.isInstance(ghaVar9) && iiaVar != null) {
                    iiaVar.s((gha) cls.cast(ghaVar9), readInt4);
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
