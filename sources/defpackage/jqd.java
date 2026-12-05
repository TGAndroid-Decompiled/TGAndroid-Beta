package defpackage;

import android.os.Parcel;
public final class jqd extends acd {
    public final wga b;
    public final Class c;

    public jqd(wga wgaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = wgaVar;
        this.c = ne1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        wga wgaVar = this.b;
        switch (i) {
            case 1:
                ix7 ix7Var = new ix7(wgaVar);
                parcel2.writeNoException();
                itd.d(parcel2, ix7Var);
                return true;
            case 2:
                dp5 T = ix7.T(parcel.readStrongBinder());
                itd.b(parcel);
                pfa pfaVar = (pfa) ix7.U(T);
                if (cls.isInstance(pfaVar) && wgaVar != null) {
                    wgaVar.b((pfa) cls.cast(pfaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                dp5 T2 = ix7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                itd.b(parcel);
                pfa pfaVar2 = (pfa) ix7.U(T2);
                if (cls.isInstance(pfaVar2) && wgaVar != null) {
                    wgaVar.p((pfa) cls.cast(pfaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                dp5 T3 = ix7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                itd.b(parcel);
                pfa pfaVar3 = (pfa) ix7.U(T3);
                if (cls.isInstance(pfaVar3) && wgaVar != null) {
                    wgaVar.m((pfa) cls.cast(pfaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                dp5 T4 = ix7.T(parcel.readStrongBinder());
                itd.b(parcel);
                pfa pfaVar4 = (pfa) ix7.U(T4);
                if (cls.isInstance(pfaVar4) && wgaVar != null) {
                    wgaVar.e((pfa) cls.cast(pfaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                dp5 T5 = ix7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                itd.b(parcel);
                pfa pfaVar5 = (pfa) ix7.U(T5);
                if (cls.isInstance(pfaVar5) && wgaVar != null) {
                    wgaVar.a((pfa) cls.cast(pfaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                dp5 T6 = ix7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                itd.b(parcel);
                pfa pfaVar6 = (pfa) ix7.U(T6);
                if (cls.isInstance(pfaVar6) && wgaVar != null) {
                    wgaVar.o((pfa) cls.cast(pfaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                dp5 T7 = ix7.T(parcel.readStrongBinder());
                int i2 = itd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                itd.b(parcel);
                pfa pfaVar7 = (pfa) ix7.U(T7);
                if (cls.isInstance(pfaVar7) && wgaVar != null) {
                    wgaVar.h((pfa) cls.cast(pfaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                dp5 T8 = ix7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                itd.b(parcel);
                pfa pfaVar8 = (pfa) ix7.U(T8);
                if (cls.isInstance(pfaVar8) && wgaVar != null) {
                    wgaVar.j((pfa) cls.cast(pfaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                dp5 T9 = ix7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                itd.b(parcel);
                pfa pfaVar9 = (pfa) ix7.U(T9);
                if (cls.isInstance(pfaVar9) && wgaVar != null) {
                    wgaVar.c((pfa) cls.cast(pfaVar9), readInt4);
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
