package defpackage;

import android.os.Parcel;
public final class r4e extends oqd {
    public final yra b;
    public final Class c;

    public r4e(yra yraVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = yraVar;
        this.c = pg1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        yra yraVar = this.b;
        switch (i) {
            case 1:
                m68 m68Var = new m68(yraVar);
                parcel2.writeNoException();
                r7e.d(parcel2, m68Var);
                return true;
            case 2:
                hx5 T = m68.T(parcel.readStrongBinder());
                r7e.b(parcel);
                rqa rqaVar = (rqa) m68.U(T);
                if (cls.isInstance(rqaVar) && yraVar != null) {
                    yraVar.b((rqa) cls.cast(rqaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                hx5 T2 = m68.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                r7e.b(parcel);
                rqa rqaVar2 = (rqa) m68.U(T2);
                if (cls.isInstance(rqaVar2) && yraVar != null) {
                    yraVar.z((rqa) cls.cast(rqaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                hx5 T3 = m68.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                r7e.b(parcel);
                rqa rqaVar3 = (rqa) m68.U(T3);
                if (cls.isInstance(rqaVar3) && yraVar != null) {
                    yraVar.k((rqa) cls.cast(rqaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                hx5 T4 = m68.T(parcel.readStrongBinder());
                r7e.b(parcel);
                rqa rqaVar4 = (rqa) m68.U(T4);
                if (cls.isInstance(rqaVar4) && yraVar != null) {
                    yraVar.e((rqa) cls.cast(rqaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                hx5 T5 = m68.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                r7e.b(parcel);
                rqa rqaVar5 = (rqa) m68.U(T5);
                if (cls.isInstance(rqaVar5) && yraVar != null) {
                    yraVar.a((rqa) cls.cast(rqaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                hx5 T6 = m68.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                r7e.b(parcel);
                rqa rqaVar6 = (rqa) m68.U(T6);
                if (cls.isInstance(rqaVar6) && yraVar != null) {
                    yraVar.w((rqa) cls.cast(rqaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                hx5 T7 = m68.T(parcel.readStrongBinder());
                int i2 = r7e.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                r7e.b(parcel);
                rqa rqaVar7 = (rqa) m68.U(T7);
                if (cls.isInstance(rqaVar7) && yraVar != null) {
                    yraVar.f((rqa) cls.cast(rqaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                hx5 T8 = m68.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                r7e.b(parcel);
                rqa rqaVar8 = (rqa) m68.U(T8);
                if (cls.isInstance(rqaVar8) && yraVar != null) {
                    yraVar.j((rqa) cls.cast(rqaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                hx5 T9 = m68.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                r7e.b(parcel);
                rqa rqaVar9 = (rqa) m68.U(T9);
                if (cls.isInstance(rqaVar9) && yraVar != null) {
                    yraVar.d((rqa) cls.cast(rqaVar9), readInt4);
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
