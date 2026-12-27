package defpackage;

import android.content.Context;
import android.media.metrics.EditingSession;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
public final class o14 implements AutoCloseable {
    public EditingSession a;
    public boolean b;

    public o14(Context context) {
        MediaMetricsManager g = po6.g(context.getSystemService("media_metrics"));
        if (g != null) {
            this.a = g.createEditingSession();
        }
    }

    public final LogSessionId a() {
        EditingSession editingSession = this.a;
        if (editingSession != null) {
            return editingSession.getSessionId();
        }
        return null;
    }

    @Override
    public final void close() {
        EditingSession editingSession = this.a;
        if (editingSession != null) {
            editingSession.close();
            this.a = null;
        }
    }
}
