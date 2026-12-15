package defpackage;

import android.os.Parcel;
public final class dtd extends ved {
    public final ija b;
    public final Class c;

    public dtd(ija ijaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = ijaVar;
        this.c = af1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        ija ijaVar = this.b;
        switch (i) {
            case 1:
                iz7 iz7Var = new iz7(ijaVar);
                parcel2.writeNoException();
                cwd.d(parcel2, iz7Var);
                return true;
            case 2:
                kr5 T = iz7.T(parcel.readStrongBinder());
                cwd.b(parcel);
                bia biaVar = (bia) iz7.U(T);
                if (cls.isInstance(biaVar) && ijaVar != null) {
                    ijaVar.j((bia) cls.cast(biaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                kr5 T2 = iz7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                cwd.b(parcel);
                bia biaVar2 = (bia) iz7.U(T2);
                if (cls.isInstance(biaVar2) && ijaVar != null) {
                    ijaVar.D((bia) cls.cast(biaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                kr5 T3 = iz7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                cwd.b(parcel);
                bia biaVar3 = (bia) iz7.U(T3);
                if (cls.isInstance(biaVar3) && ijaVar != null) {
                    ijaVar.y((bia) cls.cast(biaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                kr5 T4 = iz7.T(parcel.readStrongBinder());
                cwd.b(parcel);
                bia biaVar4 = (bia) iz7.U(T4);
                if (cls.isInstance(biaVar4) && ijaVar != null) {
                    ijaVar.r((bia) cls.cast(biaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                kr5 T5 = iz7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                cwd.b(parcel);
                bia biaVar5 = (bia) iz7.U(T5);
                if (cls.isInstance(biaVar5) && ijaVar != null) {
                    ijaVar.f((bia) cls.cast(biaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                kr5 T6 = iz7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                cwd.b(parcel);
                bia biaVar6 = (bia) iz7.U(T6);
                if (cls.isInstance(biaVar6) && ijaVar != null) {
                    ijaVar.C((bia) cls.cast(biaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                kr5 T7 = iz7.T(parcel.readStrongBinder());
                int i2 = cwd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                cwd.b(parcel);
                bia biaVar7 = (bia) iz7.U(T7);
                if (cls.isInstance(biaVar7) && ijaVar != null) {
                    ijaVar.u((bia) cls.cast(biaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                kr5 T8 = iz7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                cwd.b(parcel);
                bia biaVar8 = (bia) iz7.U(T8);
                if (cls.isInstance(biaVar8) && ijaVar != null) {
                    ijaVar.w((bia) cls.cast(biaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                kr5 T9 = iz7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                cwd.b(parcel);
                bia biaVar9 = (bia) iz7.U(T9);
                if (cls.isInstance(biaVar9) && ijaVar != null) {
                    ijaVar.l((bia) cls.cast(biaVar9), readInt4);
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
