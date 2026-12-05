package defpackage;

import android.net.Uri;
import java.util.Map;
public interface g93 extends y83 {
    void addTransferListener(hac hacVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(m93 m93Var);
}
