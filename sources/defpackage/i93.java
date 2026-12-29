package defpackage;

import android.net.Uri;
import java.util.Map;
public interface i93 extends a93 {
    void addTransferListener(b1f b1fVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(o93 o93Var);
}
