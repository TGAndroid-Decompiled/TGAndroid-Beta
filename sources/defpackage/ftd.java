package defpackage;

import android.os.Parcel;
public final class ftd extends xed {
    public final kja b;
    public final Class c;

    public ftd(kja kjaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = kjaVar;
        this.c = af1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        kja kjaVar = this.b;
        switch (i) {
            case 1:
                kz7 kz7Var = new kz7(kjaVar);
                parcel2.writeNoException();
                ewd.d(parcel2, kz7Var);
                return true;
            case 2:
                mr5 T = kz7.T(parcel.readStrongBinder());
                ewd.b(parcel);
                dia diaVar = (dia) kz7.U(T);
                if (cls.isInstance(diaVar) && kjaVar != null) {
                    kjaVar.j((dia) cls.cast(diaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                mr5 T2 = kz7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                ewd.b(parcel);
                dia diaVar2 = (dia) kz7.U(T2);
                if (cls.isInstance(diaVar2) && kjaVar != null) {
                    kjaVar.D((dia) cls.cast(diaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                mr5 T3 = kz7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                ewd.b(parcel);
                dia diaVar3 = (dia) kz7.U(T3);
                if (cls.isInstance(diaVar3) && kjaVar != null) {
                    kjaVar.y((dia) cls.cast(diaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                mr5 T4 = kz7.T(parcel.readStrongBinder());
                ewd.b(parcel);
                dia diaVar4 = (dia) kz7.U(T4);
                if (cls.isInstance(diaVar4) && kjaVar != null) {
                    kjaVar.r((dia) cls.cast(diaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                mr5 T5 = kz7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                ewd.b(parcel);
                dia diaVar5 = (dia) kz7.U(T5);
                if (cls.isInstance(diaVar5) && kjaVar != null) {
                    kjaVar.f((dia) cls.cast(diaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                mr5 T6 = kz7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                ewd.b(parcel);
                dia diaVar6 = (dia) kz7.U(T6);
                if (cls.isInstance(diaVar6) && kjaVar != null) {
                    kjaVar.C((dia) cls.cast(diaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                mr5 T7 = kz7.T(parcel.readStrongBinder());
                int i2 = ewd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                ewd.b(parcel);
                dia diaVar7 = (dia) kz7.U(T7);
                if (cls.isInstance(diaVar7) && kjaVar != null) {
                    kjaVar.u((dia) cls.cast(diaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                mr5 T8 = kz7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                ewd.b(parcel);
                dia diaVar8 = (dia) kz7.U(T8);
                if (cls.isInstance(diaVar8) && kjaVar != null) {
                    kjaVar.w((dia) cls.cast(diaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                mr5 T9 = kz7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                ewd.b(parcel);
                dia diaVar9 = (dia) kz7.U(T9);
                if (cls.isInstance(diaVar9) && kjaVar != null) {
                    kjaVar.l((dia) cls.cast(diaVar9), readInt4);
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
