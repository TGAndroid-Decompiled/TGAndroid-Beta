package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class s10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final t10 c;

    public s10(t10 t10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = t10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.q();
    }
}
