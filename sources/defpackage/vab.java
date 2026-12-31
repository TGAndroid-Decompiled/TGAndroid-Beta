package defpackage;

import org.telegram.tgnet.NativeByteBuffer;
public abstract class vab {
    public static void a(e0d e0dVar, NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null) {
            return;
        }
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 1) {
            new uab(e0dVar).readParams(nativeByteBuffer, true);
        } else {
            tk4.h(loa.k(readInt32, "(story) can't read params version = "));
        }
    }

    public static NativeByteBuffer b(e0d e0dVar) {
        if (e0dVar.detectedLng == null && e0dVar.translatedLng == null && !e0dVar.translated && e0dVar.translatedText == null) {
            return null;
        }
        uab uabVar = new uab(e0dVar);
        try {
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(uabVar.getObjectSize());
            uabVar.serializeToStream(nativeByteBuffer);
            return nativeByteBuffer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
