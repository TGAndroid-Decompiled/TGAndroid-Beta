package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class f00 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final g00 c;

    public f00(g00 g00Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = g00Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.o();
    }
}
