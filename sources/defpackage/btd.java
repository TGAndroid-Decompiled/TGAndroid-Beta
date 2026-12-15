package defpackage;

import android.os.Parcel;
public final class btd extends ted {
    public final hja b;
    public final Class c;

    public btd(hja hjaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = hjaVar;
        this.c = af1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        hja hjaVar = this.b;
        switch (i) {
            case 1:
                hz7 hz7Var = new hz7(hjaVar);
                parcel2.writeNoException();
                awd.d(parcel2, hz7Var);
                return true;
            case 2:
                jr5 T = hz7.T(parcel.readStrongBinder());
                awd.b(parcel);
                aia aiaVar = (aia) hz7.U(T);
                if (cls.isInstance(aiaVar) && hjaVar != null) {
                    hjaVar.j((aia) cls.cast(aiaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                jr5 T2 = hz7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                awd.b(parcel);
                aia aiaVar2 = (aia) hz7.U(T2);
                if (cls.isInstance(aiaVar2) && hjaVar != null) {
                    hjaVar.D((aia) cls.cast(aiaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                jr5 T3 = hz7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                awd.b(parcel);
                aia aiaVar3 = (aia) hz7.U(T3);
                if (cls.isInstance(aiaVar3) && hjaVar != null) {
                    hjaVar.y((aia) cls.cast(aiaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                jr5 T4 = hz7.T(parcel.readStrongBinder());
                awd.b(parcel);
                aia aiaVar4 = (aia) hz7.U(T4);
                if (cls.isInstance(aiaVar4) && hjaVar != null) {
                    hjaVar.r((aia) cls.cast(aiaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                jr5 T5 = hz7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                awd.b(parcel);
                aia aiaVar5 = (aia) hz7.U(T5);
                if (cls.isInstance(aiaVar5) && hjaVar != null) {
                    hjaVar.f((aia) cls.cast(aiaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                jr5 T6 = hz7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                awd.b(parcel);
                aia aiaVar6 = (aia) hz7.U(T6);
                if (cls.isInstance(aiaVar6) && hjaVar != null) {
                    hjaVar.C((aia) cls.cast(aiaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                jr5 T7 = hz7.T(parcel.readStrongBinder());
                int i2 = awd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                awd.b(parcel);
                aia aiaVar7 = (aia) hz7.U(T7);
                if (cls.isInstance(aiaVar7) && hjaVar != null) {
                    hjaVar.u((aia) cls.cast(aiaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                jr5 T8 = hz7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                awd.b(parcel);
                aia aiaVar8 = (aia) hz7.U(T8);
                if (cls.isInstance(aiaVar8) && hjaVar != null) {
                    hjaVar.w((aia) cls.cast(aiaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                jr5 T9 = hz7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                awd.b(parcel);
                aia aiaVar9 = (aia) hz7.U(T9);
                if (cls.isInstance(aiaVar9) && hjaVar != null) {
                    hjaVar.l((aia) cls.cast(aiaVar9), readInt4);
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
