package defpackage;

import android.os.Parcel;
public final class qnd extends j9d {
    public final wea b;
    public final Class c;

    public qnd(wea weaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = weaVar;
        this.c = ae1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        wea weaVar = this.b;
        switch (i) {
            case 1:
                fv7 fv7Var = new fv7(weaVar);
                parcel2.writeNoException();
                pqd.d(parcel2, fv7Var);
                return true;
            case 2:
                ao5 T = fv7.T(parcel.readStrongBinder());
                pqd.b(parcel);
                pda pdaVar = (pda) fv7.U(T);
                if (cls.isInstance(pdaVar) && weaVar != null) {
                    weaVar.q((pda) cls.cast(pdaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ao5 T2 = fv7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                pqd.b(parcel);
                pda pdaVar2 = (pda) fv7.U(T2);
                if (cls.isInstance(pdaVar2) && weaVar != null) {
                    weaVar.S((pda) cls.cast(pdaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                ao5 T3 = fv7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                pqd.b(parcel);
                pda pdaVar3 = (pda) fv7.U(T3);
                if (cls.isInstance(pdaVar3) && weaVar != null) {
                    weaVar.L((pda) cls.cast(pdaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                ao5 T4 = fv7.T(parcel.readStrongBinder());
                pqd.b(parcel);
                pda pdaVar4 = (pda) fv7.U(T4);
                if (cls.isInstance(pdaVar4) && weaVar != null) {
                    weaVar.C((pda) cls.cast(pdaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                ao5 T5 = fv7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                pqd.b(parcel);
                pda pdaVar5 = (pda) fv7.U(T5);
                if (cls.isInstance(pdaVar5) && weaVar != null) {
                    weaVar.o((pda) cls.cast(pdaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                ao5 T6 = fv7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                pqd.b(parcel);
                pda pdaVar6 = (pda) fv7.U(T6);
                if (cls.isInstance(pdaVar6) && weaVar != null) {
                    weaVar.Q((pda) cls.cast(pdaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                ao5 T7 = fv7.T(parcel.readStrongBinder());
                int i2 = pqd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                pqd.b(parcel);
                pda pdaVar7 = (pda) fv7.U(T7);
                if (cls.isInstance(pdaVar7) && weaVar != null) {
                    weaVar.E((pda) cls.cast(pdaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                ao5 T8 = fv7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                pqd.b(parcel);
                pda pdaVar8 = (pda) fv7.U(T8);
                if (cls.isInstance(pdaVar8) && weaVar != null) {
                    weaVar.F((pda) cls.cast(pdaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                ao5 T9 = fv7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                pqd.b(parcel);
                pda pdaVar9 = (pda) fv7.U(T9);
                if (cls.isInstance(pdaVar9) && weaVar != null) {
                    weaVar.r((pda) cls.cast(pdaVar9), readInt4);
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
