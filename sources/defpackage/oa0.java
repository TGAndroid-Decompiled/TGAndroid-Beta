package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class oa0 {
    public final long a;

    public oa0(long j) {
        this.a = j;
    }

    public static oa0 a(BufferedReader bufferedReader) {
        oa0 oa0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        oa0Var = new oa0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        oa0Var = new oa0(jsonReader.nextLong());
                    }
                    return oa0Var;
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
        if ((obj instanceof oa0) && this.a == ((oa0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return sw6.q(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
