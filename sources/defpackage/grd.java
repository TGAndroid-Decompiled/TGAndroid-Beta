package defpackage;

import android.os.Parcel;
public final class grd extends zcd {
    public final cia b;
    public final Class c;

    public grd(cia ciaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = ciaVar;
        this.c = xe1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        cia ciaVar = this.b;
        switch (i) {
            case 1:
                uy7 uy7Var = new uy7(ciaVar);
                parcel2.writeNoException();
                fud.d(parcel2, uy7Var);
                return true;
            case 2:
                nq5 T = uy7.T(parcel.readStrongBinder());
                fud.b(parcel);
                vga vgaVar = (vga) uy7.U(T);
                if (cls.isInstance(vgaVar) && ciaVar != null) {
                    ciaVar.m((vga) cls.cast(vgaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                nq5 T2 = uy7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                fud.b(parcel);
                vga vgaVar2 = (vga) uy7.U(T2);
                if (cls.isInstance(vgaVar2) && ciaVar != null) {
                    ciaVar.P((vga) cls.cast(vgaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                nq5 T3 = uy7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                fud.b(parcel);
                vga vgaVar3 = (vga) uy7.U(T3);
                if (cls.isInstance(vgaVar3) && ciaVar != null) {
                    ciaVar.K((vga) cls.cast(vgaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                nq5 T4 = uy7.T(parcel.readStrongBinder());
                fud.b(parcel);
                vga vgaVar4 = (vga) uy7.U(T4);
                if (cls.isInstance(vgaVar4) && ciaVar != null) {
                    ciaVar.B((vga) cls.cast(vgaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                nq5 T5 = uy7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                fud.b(parcel);
                vga vgaVar5 = (vga) uy7.U(T5);
                if (cls.isInstance(vgaVar5) && ciaVar != null) {
                    ciaVar.l((vga) cls.cast(vgaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                nq5 T6 = uy7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                fud.b(parcel);
                vga vgaVar6 = (vga) uy7.U(T6);
                if (cls.isInstance(vgaVar6) && ciaVar != null) {
                    ciaVar.O((vga) cls.cast(vgaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                nq5 T7 = uy7.T(parcel.readStrongBinder());
                int i2 = fud.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                fud.b(parcel);
                vga vgaVar7 = (vga) uy7.U(T7);
                if (cls.isInstance(vgaVar7) && ciaVar != null) {
                    ciaVar.C((vga) cls.cast(vgaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                nq5 T8 = uy7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                fud.b(parcel);
                vga vgaVar8 = (vga) uy7.U(T8);
                if (cls.isInstance(vgaVar8) && ciaVar != null) {
                    ciaVar.D((vga) cls.cast(vgaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                nq5 T9 = uy7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                fud.b(parcel);
                vga vgaVar9 = (vga) uy7.U(T9);
                if (cls.isInstance(vgaVar9) && ciaVar != null) {
                    ciaVar.p((vga) cls.cast(vgaVar9), readInt4);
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
