package defpackage;

import android.net.Uri;
import java.util.Map;
public interface n83 extends f83 {
    void addTransferListener(v7c v7cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(t83 t83Var);
}
