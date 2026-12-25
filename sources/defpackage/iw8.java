package defpackage;

import android.media.metrics.LogSessionId;
public final class iw8 {
    public LogSessionId a;

    public iw8() {
        LogSessionId logSessionId;
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        this.a = logSessionId;
    }

    public final void a(LogSessionId logSessionId) {
        LogSessionId logSessionId2;
        LogSessionId logSessionId3 = this.a;
        logSessionId2 = LogSessionId.LOG_SESSION_ID_NONE;
        tjf.q(logSessionId3.equals(logSessionId2));
        this.a = logSessionId;
    }
}
