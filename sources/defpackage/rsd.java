package defpackage;

import android.os.Parcel;
public final class rsd extends ked {
    public final eja b;
    public final Class c;

    public rsd(eja ejaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = ejaVar;
        this.c = af1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        eja ejaVar = this.b;
        switch (i) {
            case 1:
                ez7 ez7Var = new ez7(ejaVar);
                parcel2.writeNoException();
                qvd.d(parcel2, ez7Var);
                return true;
            case 2:
                hr5 T = ez7.T(parcel.readStrongBinder());
                qvd.b(parcel);
                xha xhaVar = (xha) ez7.U(T);
                if (cls.isInstance(xhaVar) && ejaVar != null) {
                    ejaVar.j((xha) cls.cast(xhaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                hr5 T2 = ez7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                qvd.b(parcel);
                xha xhaVar2 = (xha) ez7.U(T2);
                if (cls.isInstance(xhaVar2) && ejaVar != null) {
                    ejaVar.D((xha) cls.cast(xhaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                hr5 T3 = ez7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                qvd.b(parcel);
                xha xhaVar3 = (xha) ez7.U(T3);
                if (cls.isInstance(xhaVar3) && ejaVar != null) {
                    ejaVar.y((xha) cls.cast(xhaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                hr5 T4 = ez7.T(parcel.readStrongBinder());
                qvd.b(parcel);
                xha xhaVar4 = (xha) ez7.U(T4);
                if (cls.isInstance(xhaVar4) && ejaVar != null) {
                    ejaVar.r((xha) cls.cast(xhaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                hr5 T5 = ez7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                qvd.b(parcel);
                xha xhaVar5 = (xha) ez7.U(T5);
                if (cls.isInstance(xhaVar5) && ejaVar != null) {
                    ejaVar.f((xha) cls.cast(xhaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                hr5 T6 = ez7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                qvd.b(parcel);
                xha xhaVar6 = (xha) ez7.U(T6);
                if (cls.isInstance(xhaVar6) && ejaVar != null) {
                    ejaVar.C((xha) cls.cast(xhaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                hr5 T7 = ez7.T(parcel.readStrongBinder());
                int i2 = qvd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                qvd.b(parcel);
                xha xhaVar7 = (xha) ez7.U(T7);
                if (cls.isInstance(xhaVar7) && ejaVar != null) {
                    ejaVar.u((xha) cls.cast(xhaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                hr5 T8 = ez7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                qvd.b(parcel);
                xha xhaVar8 = (xha) ez7.U(T8);
                if (cls.isInstance(xhaVar8) && ejaVar != null) {
                    ejaVar.w((xha) cls.cast(xhaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                hr5 T9 = ez7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                qvd.b(parcel);
                xha xhaVar9 = (xha) ez7.U(T9);
                if (cls.isInstance(xhaVar9) && ejaVar != null) {
                    ejaVar.l((xha) cls.cast(xhaVar9), readInt4);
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
