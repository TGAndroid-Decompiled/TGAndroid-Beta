package defpackage;

import android.os.SystemClock;
public final class b94 extends Exception {
    public static final vd9 b;
    public final int a;

    static {
        ?? yqVar = new yq(4, (byte) 6);
        yqVar.J("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        yqVar.J("ERROR_CODE_IO_UNSPECIFIED", 2000);
        yqVar.J("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        yqVar.J("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        yqVar.J("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        yqVar.J("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        yqVar.J("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        yqVar.J("ERROR_CODE_IO_NO_PERMISSION", 2006);
        yqVar.J("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        yqVar.J("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        yqVar.J("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        yqVar.J("ERROR_CODE_DECODING_FAILED", 3002);
        yqVar.J("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        yqVar.J("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        yqVar.J("ERROR_CODE_ENCODING_FAILED", 4002);
        yqVar.J("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        yqVar.J("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        yqVar.J("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        yqVar.J("ERROR_CODE_MUXING_FAILED", 7001);
        yqVar.J("ERROR_CODE_MUXING_TIMEOUT", 7002);
        yqVar.J("ERROR_CODE_MUXING_APPEND", 7003);
        b = yqVar.H();
    }

    public b94(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static b94 a(int i, Throwable th) {
        return new b94("Asset loader error", th, i, 0);
    }

    public static b94 b(k40 k40Var, String str) {
        StringBuilder p = qp8.p("Audio error: ", str, ", audioFormat=");
        p.append(k40Var.a);
        return new b94(p.toString(), k40Var, 6001, 0);
    }

    public static b94 c(Exception exc, int i, k44 k44Var) {
        return new b94("Codec exception: " + k44Var, exc, i, 0);
    }

    public static b94 d(Exception exc) {
        if (exc instanceof RuntimeException) {
            return new b94("Unexpected runtime error", exc, 1001, 0);
        }
        return new b94("Unexpected error", exc, 1000, 0);
    }

    public static b94 e(kmf kmfVar) {
        return new b94("Video frame processing error", kmfVar, 5001, 0);
    }
}
