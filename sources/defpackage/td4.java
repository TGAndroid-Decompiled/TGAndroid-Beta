package defpackage;

import android.os.SystemClock;
public final class td4 extends Exception {
    public static final gp9 b;
    public final int a;

    static {
        ?? lqVar = new lq(4);
        lqVar.E("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001);
        lqVar.E("ERROR_CODE_IO_UNSPECIFIED", 2000);
        lqVar.E("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001);
        lqVar.E("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002);
        lqVar.E("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", 2003);
        lqVar.E("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004);
        lqVar.E("ERROR_CODE_IO_FILE_NOT_FOUND", 2005);
        lqVar.E("ERROR_CODE_IO_NO_PERMISSION", 2006);
        lqVar.E("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", 2007);
        lqVar.E("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008);
        lqVar.E("ERROR_CODE_DECODER_INIT_FAILED", 3001);
        lqVar.E("ERROR_CODE_DECODING_FAILED", 3002);
        lqVar.E("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003);
        lqVar.E("ERROR_CODE_ENCODER_INIT_FAILED", 4001);
        lqVar.E("ERROR_CODE_ENCODING_FAILED", 4002);
        lqVar.E("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003);
        lqVar.E("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001);
        lqVar.E("ERROR_CODE_AUDIO_PROCESSING_FAILED", 6001);
        lqVar.E("ERROR_CODE_MUXING_FAILED", 7001);
        lqVar.E("ERROR_CODE_MUXING_TIMEOUT", 7002);
        lqVar.E("ERROR_CODE_MUXING_APPEND", 7003);
        b = lqVar.D();
    }

    public td4(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static td4 a(int i, Throwable th) {
        return new td4("Asset loader error", th, i, 0);
    }

    public static td4 b(f40 f40Var, String str) {
        StringBuilder p = wz8.p("Audio error: ", str, ", audioFormat=");
        p.append(f40Var.a);
        return new td4(p.toString(), f40Var, 6001, 0);
    }

    public static td4 c(Exception exc, int i, w84 w84Var) {
        return new td4("Codec exception: " + w84Var, exc, i, 0);
    }

    public static td4 d(Exception exc) {
        if (exc instanceof RuntimeException) {
            return new td4("Unexpected runtime error", exc, 1001, 0);
        }
        return new td4("Unexpected error", exc, 1000, 0);
    }

    public static td4 e(kyc kycVar) {
        return new td4("Video frame processing error", kycVar, 5001, 0);
    }
}
