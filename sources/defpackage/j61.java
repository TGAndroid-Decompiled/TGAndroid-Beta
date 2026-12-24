package defpackage;

import android.os.SharedMemory;
import android.system.OsConstants;
import java.nio.ByteBuffer;
public final class j61 {
    public final SharedMemory a;

    public j61(SharedMemory sharedMemory) {
        this.a = sharedMemory;
    }

    public static j61 a(byte[] bArr) {
        SharedMemory sharedMemory;
        try {
            sharedMemory = SharedMemory.create("BundleableByteArray", bArr.length);
        } catch (Exception e) {
            e = e;
            sharedMemory = null;
        }
        try {
            ByteBuffer mapReadWrite = sharedMemory.mapReadWrite();
            mapReadWrite.put(bArr);
            SharedMemory.unmap(mapReadWrite);
            sharedMemory.setProtect(OsConstants.PROT_READ);
            return new j61(sharedMemory);
        } catch (Exception e2) {
            e = e2;
            j3e.h("BundleableByteArray", "Failed to allocate shared memory for byte array, size=" + bArr.length, e);
            if (sharedMemory != null) {
                sharedMemory.close();
            }
            return null;
        }
    }

    public static byte[] b(android.os.Bundle r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j61.b(android.os.Bundle):byte[]");
    }
}
