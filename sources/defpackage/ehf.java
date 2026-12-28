package defpackage;

import java.io.File;
import org.telegram.messenger.a;
public final class ehf implements Runnable {
    public final byte a;
    public final Object b;

    public ehf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        long j;
        yuf yufVar = (yuf) this.b;
        File databasePath = a.b.getDatabasePath("webview.db");
        long j2 = 0;
        if (databasePath != null && databasePath.exists()) {
            j = databasePath.length();
        } else {
            j = 0;
        }
        File databasePath2 = a.b.getDatabasePath("webviewCache.db");
        if (databasePath2 != null && databasePath2.exists()) {
            j += databasePath2.length();
        }
        File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
        if (file.exists()) {
            j += yuf.m0(file, Boolean.FALSE);
        }
        File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
        if (file2.exists()) {
            j += yuf.m0(file2, null);
        }
        File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
        if (file3.exists()) {
            j2 = yuf.m0(file3, Boolean.TRUE);
        }
        nm.h3(new x40(yufVar, j, j2, (byte) 5));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ehf.run():void");
    }
}
