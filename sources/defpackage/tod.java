package defpackage;

import android.os.Parcel;
public final class tod extends lad {
    public final ofa b;
    public final Class c;

    public tod(ofa ofaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = ofaVar;
        this.c = me1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        ofa ofaVar = this.b;
        switch (i) {
            case 1:
                yv7 yv7Var = new yv7(ofaVar);
                parcel2.writeNoException();
                srd.d(parcel2, yv7Var);
                return true;
            case 2:
                uo5 T = yv7.T(parcel.readStrongBinder());
                srd.b(parcel);
                hea heaVar = (hea) yv7.U(T);
                if (cls.isInstance(heaVar) && ofaVar != null) {
                    ofaVar.b((hea) cls.cast(heaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                uo5 T2 = yv7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                srd.b(parcel);
                hea heaVar2 = (hea) yv7.U(T2);
                if (cls.isInstance(heaVar2) && ofaVar != null) {
                    ofaVar.o((hea) cls.cast(heaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                uo5 T3 = yv7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                srd.b(parcel);
                hea heaVar3 = (hea) yv7.U(T3);
                if (cls.isInstance(heaVar3) && ofaVar != null) {
                    ofaVar.k((hea) cls.cast(heaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                uo5 T4 = yv7.T(parcel.readStrongBinder());
                srd.b(parcel);
                hea heaVar4 = (hea) yv7.U(T4);
                if (cls.isInstance(heaVar4) && ofaVar != null) {
                    ofaVar.d((hea) cls.cast(heaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                uo5 T5 = yv7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                srd.b(parcel);
                hea heaVar5 = (hea) yv7.U(T5);
                if (cls.isInstance(heaVar5) && ofaVar != null) {
                    ofaVar.a((hea) cls.cast(heaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                uo5 T6 = yv7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                srd.b(parcel);
                hea heaVar6 = (hea) yv7.U(T6);
                if (cls.isInstance(heaVar6) && ofaVar != null) {
                    ofaVar.m((hea) cls.cast(heaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                uo5 T7 = yv7.T(parcel.readStrongBinder());
                int i2 = srd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                srd.b(parcel);
                hea heaVar7 = (hea) yv7.U(T7);
                if (cls.isInstance(heaVar7) && ofaVar != null) {
                    ofaVar.f((hea) cls.cast(heaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                uo5 T8 = yv7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                srd.b(parcel);
                hea heaVar8 = (hea) yv7.U(T8);
                if (cls.isInstance(heaVar8) && ofaVar != null) {
                    ofaVar.j((hea) cls.cast(heaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                uo5 T9 = yv7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                srd.b(parcel);
                hea heaVar9 = (hea) yv7.U(T9);
                if (cls.isInstance(heaVar9) && ofaVar != null) {
                    ofaVar.c((hea) cls.cast(heaVar9), readInt4);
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
