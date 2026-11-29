package defpackage;

import android.net.Uri;
import java.util.Map;
public interface p83 extends h83 {
    void addTransferListener(w5c w5cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(v83 v83Var);
}
