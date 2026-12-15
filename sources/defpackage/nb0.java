package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class nb0 {
    public final long a;

    public nb0(long j) {
        this.a = j;
    }

    public static nb0 a(BufferedReader bufferedReader) {
        nb0 nb0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        nb0Var = new nb0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        nb0Var = new nb0(jsonReader.nextLong());
                    }
                    return nb0Var;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof nb0) && this.a == ((nb0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return g37.p(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
