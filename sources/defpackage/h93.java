package defpackage;

import android.net.Uri;
import java.util.Map;
public interface h93 extends z83 {
    void addTransferListener(t8c t8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(n93 n93Var);
}
