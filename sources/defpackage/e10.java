package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class e10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final f10 c;

    public e10(f10 f10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = f10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.o();
    }
}
