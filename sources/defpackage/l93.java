package defpackage;

import android.net.Uri;
import java.util.Map;
public interface l93 extends d93 {
    void addTransferListener(nac nacVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(r93 r93Var);
}
