package defpackage;

import android.net.Uri;
import java.util.Map;
public interface t73 extends l73 {
    void addTransferListener(l9f l9fVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(z73 z73Var);
}
