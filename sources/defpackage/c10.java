package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class c10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final d10 c;

    public c10(d10 d10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = d10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.o();
    }
}
