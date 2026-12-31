package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class n10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final o10 c;

    public n10(o10 o10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = o10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.q();
    }
}
