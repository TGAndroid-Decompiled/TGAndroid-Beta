package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class j20 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final k20 c;

    public j20(k20 k20Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = k20Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.p();
    }
}
