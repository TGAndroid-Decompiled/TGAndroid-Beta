package defpackage;

import android.net.Uri;
import java.util.Map;
public interface g93 extends y83 {
    void addTransferListener(s8c s8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(m93 m93Var);
}
