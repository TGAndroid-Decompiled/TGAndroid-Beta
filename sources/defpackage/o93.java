package defpackage;

import android.net.Uri;
import java.util.Map;
public interface o93 extends g93 {
    void addTransferListener(bbc bbcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(u93 u93Var);
}
