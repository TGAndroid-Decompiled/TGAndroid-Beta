package defpackage;

import android.os.Parcel;
public final class owd extends hid {
    public final gla b;
    public final Class c;

    public owd(gla glaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = glaVar;
        this.c = we1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        gla glaVar = this.b;
        switch (i) {
            case 1:
                o08 o08Var = new o08(glaVar);
                parcel2.writeNoException();
                ozd.d(parcel2, o08Var);
                return true;
            case 2:
                xr5 T = o08.T(parcel.readStrongBinder());
                ozd.b(parcel);
                zja zjaVar = (zja) o08.U(T);
                if (cls.isInstance(zjaVar) && glaVar != null) {
                    glaVar.h((zja) cls.cast(zjaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                xr5 T2 = o08.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                ozd.b(parcel);
                zja zjaVar2 = (zja) o08.U(T2);
                if (cls.isInstance(zjaVar2) && glaVar != null) {
                    glaVar.D((zja) cls.cast(zjaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                xr5 T3 = o08.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                ozd.b(parcel);
                zja zjaVar3 = (zja) o08.U(T3);
                if (cls.isInstance(zjaVar3) && glaVar != null) {
                    glaVar.y((zja) cls.cast(zjaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                xr5 T4 = o08.T(parcel.readStrongBinder());
                ozd.b(parcel);
                zja zjaVar4 = (zja) o08.U(T4);
                if (cls.isInstance(zjaVar4) && glaVar != null) {
                    glaVar.k((zja) cls.cast(zjaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                xr5 T5 = o08.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                ozd.b(parcel);
                zja zjaVar5 = (zja) o08.U(T5);
                if (cls.isInstance(zjaVar5) && glaVar != null) {
                    glaVar.f((zja) cls.cast(zjaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                xr5 T6 = o08.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                ozd.b(parcel);
                zja zjaVar6 = (zja) o08.U(T6);
                if (cls.isInstance(zjaVar6) && glaVar != null) {
                    glaVar.C((zja) cls.cast(zjaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                xr5 T7 = o08.T(parcel.readStrongBinder());
                int i2 = ozd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                ozd.b(parcel);
                zja zjaVar7 = (zja) o08.U(T7);
                if (cls.isInstance(zjaVar7) && glaVar != null) {
                    glaVar.m((zja) cls.cast(zjaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                xr5 T8 = o08.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                ozd.b(parcel);
                zja zjaVar8 = (zja) o08.U(T8);
                if (cls.isInstance(zjaVar8) && glaVar != null) {
                    glaVar.v((zja) cls.cast(zjaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                xr5 T9 = o08.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                ozd.b(parcel);
                zja zjaVar9 = (zja) o08.U(T9);
                if (cls.isInstance(zjaVar9) && glaVar != null) {
                    glaVar.j((zja) cls.cast(zjaVar9), readInt4);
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
