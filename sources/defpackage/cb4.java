package defpackage;

import android.os.SystemClock;
public final class cb4 extends Exception {
    public static final fj9 b;
    public final int a;

    static {
        ?? wqVar = new wq(4);
        wqVar.E("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        wqVar.E("ERROR_CODE_IO_UNSPECIFIED", 2000);
        wqVar.E("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        wqVar.E("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        wqVar.E("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        wqVar.E("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        wqVar.E("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        wqVar.E("ERROR_CODE_IO_NO_PERMISSION", 2006);
        wqVar.E("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        wqVar.E("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        wqVar.E("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        wqVar.E("ERROR_CODE_DECODING_FAILED", 3002);
        wqVar.E("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        wqVar.E("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        wqVar.E("ERROR_CODE_ENCODING_FAILED", 4002);
        wqVar.E("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        wqVar.E("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        wqVar.E("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        wqVar.E("ERROR_CODE_MUXING_FAILED", 7001);
        wqVar.E("ERROR_CODE_MUXING_TIMEOUT", 7002);
        wqVar.E("ERROR_CODE_MUXING_APPEND", 7003);
        b = wqVar.D();
    }

    public cb4(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static cb4 a(int i, Throwable th) {
        return new cb4("Asset loader error", th, i, 0);
    }

    public static cb4 b(p40 p40Var, String str) {
        StringBuilder p = nu8.p("Audio error: ", str, ", audioFormat=");
        p.append(p40Var.a);
        return new cb4(p.toString(), p40Var, 6001, 0);
    }

    public static cb4 c(Exception exc, int i, i64 i64Var) {
        return new cb4("Codec exception: " + i64Var, exc, i, 0);
    }

    public static cb4 d(Exception exc) {
        if (exc instanceof RuntimeException) {
            return new cb4("Unexpected runtime error", exc, 1001, 0);
        }
        return new cb4("Unexpected error", exc, 1000, 0);
    }

    public static cb4 e(hef hefVar) {
        return new cb4("Video frame processing error", hefVar, 5001, 0);
    }
}
