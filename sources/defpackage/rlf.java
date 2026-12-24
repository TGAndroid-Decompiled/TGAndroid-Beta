package defpackage;

import java.nio.ByteBuffer;
import java.util.UUID;
public abstract class rlf {
    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int i;
        int i2;
        if (bArr != null) {
            i = bArr.length;
        } else {
            i = 0;
        }
        int i3 = i + 32;
        if (uuidArr != null) {
            i3 += (uuidArr.length << 4) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i3);
        allocate.putInt(i3);
        allocate.putInt(1886614376);
        if (uuidArr != null) {
            i2 = 16777216;
        } else {
            i2 = 0;
        }
        allocate.putInt(i2);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        } else {
            allocate.putInt(0);
        }
        return allocate.array();
    }

    public static kf9 b(byte[] bArr) {
        UUID[] uuidArr;
        ye8 ye8Var = new ye8(bArr);
        if (ye8Var.c < 32) {
            return null;
        }
        ye8Var.N(0);
        int a = ye8Var.a();
        int m = ye8Var.m();
        if (m != a) {
            j3e.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = ye8Var.m();
        if (m2 != 1886614376) {
            j19.q(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = x11.e(ye8Var.m());
        if (e > 1) {
            j19.q(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(ye8Var.u(), ye8Var.u());
        if (e == 1) {
            int E = ye8Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(ye8Var.u(), ye8Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = ye8Var.E();
        int a2 = ye8Var.a();
        if (E2 != a2) {
            j3e.g("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
            return null;
        }
        byte[] bArr2 = new byte[E2];
        ye8Var.k(0, E2, bArr2);
        return new kf9(uuid, e, bArr2, uuidArr);
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        kf9 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (!uuid.equals(uuid2)) {
            j3e.g("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
            return null;
        }
        return (byte[]) b.b;
    }
}
