package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class h20 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final i20 c;

    public h20(i20 i20Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = i20Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.q();
    }
}
