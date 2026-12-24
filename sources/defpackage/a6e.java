package defpackage;

import android.os.Parcel;
public final class a6e extends xrd {
    public final ysa b;
    public final Class c;

    public a6e(ysa ysaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = ysaVar;
        this.c = rg1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        ysa ysaVar = this.b;
        switch (i) {
            case 1:
                a78 a78Var = new a78(ysaVar);
                parcel2.writeNoException();
                a9e.d(parcel2, a78Var);
                return true;
            case 2:
                lx5 T = a78.T(parcel.readStrongBinder());
                a9e.b(parcel);
                rra rraVar = (rra) a78.U(T);
                if (cls.isInstance(rraVar) && ysaVar != null) {
                    ysaVar.b((rra) cls.cast(rraVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                lx5 T2 = a78.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                a9e.b(parcel);
                rra rraVar2 = (rra) a78.U(T2);
                if (cls.isInstance(rraVar2) && ysaVar != null) {
                    ysaVar.z((rra) cls.cast(rraVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                lx5 T3 = a78.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                a9e.b(parcel);
                rra rraVar3 = (rra) a78.U(T3);
                if (cls.isInstance(rraVar3) && ysaVar != null) {
                    ysaVar.k((rra) cls.cast(rraVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                lx5 T4 = a78.T(parcel.readStrongBinder());
                a9e.b(parcel);
                rra rraVar4 = (rra) a78.U(T4);
                if (cls.isInstance(rraVar4) && ysaVar != null) {
                    ysaVar.e((rra) cls.cast(rraVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                lx5 T5 = a78.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                a9e.b(parcel);
                rra rraVar5 = (rra) a78.U(T5);
                if (cls.isInstance(rraVar5) && ysaVar != null) {
                    ysaVar.a((rra) cls.cast(rraVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                lx5 T6 = a78.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                a9e.b(parcel);
                rra rraVar6 = (rra) a78.U(T6);
                if (cls.isInstance(rraVar6) && ysaVar != null) {
                    ysaVar.w((rra) cls.cast(rraVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                lx5 T7 = a78.T(parcel.readStrongBinder());
                int i2 = a9e.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                a9e.b(parcel);
                rra rraVar7 = (rra) a78.U(T7);
                if (cls.isInstance(rraVar7) && ysaVar != null) {
                    ysaVar.f((rra) cls.cast(rraVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                lx5 T8 = a78.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                a9e.b(parcel);
                rra rraVar8 = (rra) a78.U(T8);
                if (cls.isInstance(rraVar8) && ysaVar != null) {
                    ysaVar.j((rra) cls.cast(rraVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                lx5 T9 = a78.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                a9e.b(parcel);
                rra rraVar9 = (rra) a78.U(T9);
                if (cls.isInstance(rraVar9) && ysaVar != null) {
                    ysaVar.d((rra) cls.cast(rraVar9), readInt4);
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
