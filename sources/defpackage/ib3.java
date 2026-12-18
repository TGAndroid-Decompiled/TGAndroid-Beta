package defpackage;

import android.net.Uri;
import java.util.Map;
public interface ib3 extends ab3 {
    void addTransferListener(olc olcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(ob3 ob3Var);
}
