package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class d10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final e10 c;

    public d10(e10 e10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = e10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.o();
    }
}
