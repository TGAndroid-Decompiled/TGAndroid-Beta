package defpackage;

import android.os.Parcel;
public final class pmd extends j8d {
    public final vda b;
    public final Class c;

    public pmd(vda vdaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = vdaVar;
        this.c = od1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        vda vdaVar = this.b;
        switch (i) {
            case 1:
                eu7 eu7Var = new eu7(vdaVar);
                parcel2.writeNoException();
                ppd.d(parcel2, eu7Var);
                return true;
            case 2:
                dn5 T = eu7.T(parcel.readStrongBinder());
                ppd.b(parcel);
                oca ocaVar = (oca) eu7.U(T);
                if (cls.isInstance(ocaVar) && vdaVar != null) {
                    vdaVar.d((oca) cls.cast(ocaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                dn5 T2 = eu7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                ppd.b(parcel);
                oca ocaVar2 = (oca) eu7.U(T2);
                if (cls.isInstance(ocaVar2) && vdaVar != null) {
                    vdaVar.q((oca) cls.cast(ocaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                dn5 T3 = eu7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                ppd.b(parcel);
                oca ocaVar3 = (oca) eu7.U(T3);
                if (cls.isInstance(ocaVar3) && vdaVar != null) {
                    vdaVar.m((oca) cls.cast(ocaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                dn5 T4 = eu7.T(parcel.readStrongBinder());
                ppd.b(parcel);
                oca ocaVar4 = (oca) eu7.U(T4);
                if (cls.isInstance(ocaVar4) && vdaVar != null) {
                    vdaVar.h((oca) cls.cast(ocaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                dn5 T5 = eu7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                ppd.b(parcel);
                oca ocaVar5 = (oca) eu7.U(T5);
                if (cls.isInstance(ocaVar5) && vdaVar != null) {
                    vdaVar.c((oca) cls.cast(ocaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                dn5 T6 = eu7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                ppd.b(parcel);
                oca ocaVar6 = (oca) eu7.U(T6);
                if (cls.isInstance(ocaVar6) && vdaVar != null) {
                    vdaVar.p((oca) cls.cast(ocaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                dn5 T7 = eu7.T(parcel.readStrongBinder());
                int i2 = ppd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                ppd.b(parcel);
                oca ocaVar7 = (oca) eu7.U(T7);
                if (cls.isInstance(ocaVar7) && vdaVar != null) {
                    vdaVar.j((oca) cls.cast(ocaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                dn5 T8 = eu7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                ppd.b(parcel);
                oca ocaVar8 = (oca) eu7.U(T8);
                if (cls.isInstance(ocaVar8) && vdaVar != null) {
                    vdaVar.l((oca) cls.cast(ocaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                dn5 T9 = eu7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                ppd.b(parcel);
                oca ocaVar9 = (oca) eu7.U(T9);
                if (cls.isInstance(ocaVar9) && vdaVar != null) {
                    vdaVar.e((oca) cls.cast(ocaVar9), readInt4);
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
