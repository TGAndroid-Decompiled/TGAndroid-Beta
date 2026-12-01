package defpackage;

import android.os.Parcel;
public final class und extends n9d {
    public final afa b;
    public final Class c;

    public und(afa afaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = afaVar;
        this.c = ae1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        afa afaVar = this.b;
        switch (i) {
            case 1:
                jv7 jv7Var = new jv7(afaVar);
                parcel2.writeNoException();
                tqd.d(parcel2, jv7Var);
                return true;
            case 2:
                ao5 T = jv7.T(parcel.readStrongBinder());
                tqd.b(parcel);
                tda tdaVar = (tda) jv7.U(T);
                if (cls.isInstance(tdaVar) && afaVar != null) {
                    afaVar.q((tda) cls.cast(tdaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ao5 T2 = jv7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                tqd.b(parcel);
                tda tdaVar2 = (tda) jv7.U(T2);
                if (cls.isInstance(tdaVar2) && afaVar != null) {
                    afaVar.S((tda) cls.cast(tdaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                ao5 T3 = jv7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                tqd.b(parcel);
                tda tdaVar3 = (tda) jv7.U(T3);
                if (cls.isInstance(tdaVar3) && afaVar != null) {
                    afaVar.L((tda) cls.cast(tdaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                ao5 T4 = jv7.T(parcel.readStrongBinder());
                tqd.b(parcel);
                tda tdaVar4 = (tda) jv7.U(T4);
                if (cls.isInstance(tdaVar4) && afaVar != null) {
                    afaVar.C((tda) cls.cast(tdaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                ao5 T5 = jv7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                tqd.b(parcel);
                tda tdaVar5 = (tda) jv7.U(T5);
                if (cls.isInstance(tdaVar5) && afaVar != null) {
                    afaVar.o((tda) cls.cast(tdaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                ao5 T6 = jv7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                tqd.b(parcel);
                tda tdaVar6 = (tda) jv7.U(T6);
                if (cls.isInstance(tdaVar6) && afaVar != null) {
                    afaVar.Q((tda) cls.cast(tdaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                ao5 T7 = jv7.T(parcel.readStrongBinder());
                int i2 = tqd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                tqd.b(parcel);
                tda tdaVar7 = (tda) jv7.U(T7);
                if (cls.isInstance(tdaVar7) && afaVar != null) {
                    afaVar.E((tda) cls.cast(tdaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                ao5 T8 = jv7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                tqd.b(parcel);
                tda tdaVar8 = (tda) jv7.U(T8);
                if (cls.isInstance(tdaVar8) && afaVar != null) {
                    afaVar.F((tda) cls.cast(tdaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                ao5 T9 = jv7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                tqd.b(parcel);
                tda tdaVar9 = (tda) jv7.U(T9);
                if (cls.isInstance(tdaVar9) && afaVar != null) {
                    afaVar.r((tda) cls.cast(tdaVar9), readInt4);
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
