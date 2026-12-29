package defpackage;

import android.os.Parcel;
public final class hjg extends h5g {
    public final cka b;
    public final Class c;

    public hjg(cka ckaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = ckaVar;
        this.c = df1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        cka ckaVar = this.b;
        switch (i) {
            case 1:
                u08 u08Var = new u08(ckaVar);
                parcel2.writeNoException();
                jmg.d(parcel2, u08Var);
                return true;
            case 2:
                pr5 T = u08.T(parcel.readStrongBinder());
                jmg.b(parcel);
                aja ajaVar = (aja) u08.U(T);
                if (cls.isInstance(ajaVar) && ckaVar != null) {
                    ckaVar.k((aja) cls.cast(ajaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                pr5 T2 = u08.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                jmg.b(parcel);
                aja ajaVar2 = (aja) u08.U(T2);
                if (cls.isInstance(ajaVar2) && ckaVar != null) {
                    ckaVar.o0((aja) cls.cast(ajaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                pr5 T3 = u08.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                jmg.b(parcel);
                aja ajaVar3 = (aja) u08.U(T3);
                if (cls.isInstance(ajaVar3) && ckaVar != null) {
                    ckaVar.T((aja) cls.cast(ajaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                pr5 T4 = u08.T(parcel.readStrongBinder());
                jmg.b(parcel);
                aja ajaVar4 = (aja) u08.U(T4);
                if (cls.isInstance(ajaVar4) && ckaVar != null) {
                    ckaVar.B((aja) cls.cast(ajaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                pr5 T5 = u08.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                jmg.b(parcel);
                aja ajaVar5 = (aja) u08.U(T5);
                if (cls.isInstance(ajaVar5) && ckaVar != null) {
                    ckaVar.g((aja) cls.cast(ajaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                pr5 T6 = u08.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                jmg.b(parcel);
                aja ajaVar6 = (aja) u08.U(T6);
                if (cls.isInstance(ajaVar6) && ckaVar != null) {
                    ckaVar.n0((aja) cls.cast(ajaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                pr5 T7 = u08.T(parcel.readStrongBinder());
                int i2 = jmg.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                jmg.b(parcel);
                aja ajaVar7 = (aja) u08.U(T7);
                if (cls.isInstance(ajaVar7) && ckaVar != null) {
                    ckaVar.C((aja) cls.cast(ajaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                pr5 T8 = u08.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                jmg.b(parcel);
                aja ajaVar8 = (aja) u08.U(T8);
                if (cls.isInstance(ajaVar8) && ckaVar != null) {
                    ckaVar.D((aja) cls.cast(ajaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                pr5 T9 = u08.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                jmg.b(parcel);
                aja ajaVar9 = (aja) u08.U(T9);
                if (cls.isInstance(ajaVar9) && ckaVar != null) {
                    ckaVar.s((aja) cls.cast(ajaVar9), readInt4);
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
