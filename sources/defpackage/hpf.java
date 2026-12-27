package defpackage;

import android.os.Parcel;
public final class hpf extends dbf {
    public final qsa b;
    public final Class c;

    public hpf(qsa qsaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = qsaVar;
        this.c = lg1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        qsa qsaVar = this.b;
        switch (i) {
            case 1:
                v68 v68Var = new v68(qsaVar);
                parcel2.writeNoException();
                hsf.d(parcel2, v68Var);
                return true;
            case 2:
                cx5 T = v68.T(parcel.readStrongBinder());
                hsf.b(parcel);
                jra jraVar = (jra) v68.U(T);
                if (cls.isInstance(jraVar) && qsaVar != null) {
                    qsaVar.m((jra) cls.cast(jraVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                cx5 T2 = v68.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                hsf.b(parcel);
                jra jraVar2 = (jra) v68.U(T2);
                if (cls.isInstance(jraVar2) && qsaVar != null) {
                    qsaVar.D((jra) cls.cast(jraVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                cx5 T3 = v68.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                hsf.b(parcel);
                jra jraVar3 = (jra) v68.U(T3);
                if (cls.isInstance(jraVar3) && qsaVar != null) {
                    qsaVar.y((jra) cls.cast(jraVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                cx5 T4 = v68.T(parcel.readStrongBinder());
                hsf.b(parcel);
                jra jraVar4 = (jra) v68.U(T4);
                if (cls.isInstance(jraVar4) && qsaVar != null) {
                    qsaVar.o((jra) cls.cast(jraVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                cx5 T5 = v68.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                hsf.b(parcel);
                jra jraVar5 = (jra) v68.U(T5);
                if (cls.isInstance(jraVar5) && qsaVar != null) {
                    qsaVar.d((jra) cls.cast(jraVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                cx5 T6 = v68.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                hsf.b(parcel);
                jra jraVar6 = (jra) v68.U(T6);
                if (cls.isInstance(jraVar6) && qsaVar != null) {
                    qsaVar.C((jra) cls.cast(jraVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                cx5 T7 = v68.T(parcel.readStrongBinder());
                int i2 = hsf.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                hsf.b(parcel);
                jra jraVar7 = (jra) v68.U(T7);
                if (cls.isInstance(jraVar7) && qsaVar != null) {
                    qsaVar.r((jra) cls.cast(jraVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                cx5 T8 = v68.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                hsf.b(parcel);
                jra jraVar8 = (jra) v68.U(T8);
                if (cls.isInstance(jraVar8) && qsaVar != null) {
                    qsaVar.t((jra) cls.cast(jraVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                cx5 T9 = v68.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                hsf.b(parcel);
                jra jraVar9 = (jra) v68.U(T9);
                if (cls.isInstance(jraVar9) && qsaVar != null) {
                    qsaVar.n((jra) cls.cast(jraVar9), readInt4);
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
