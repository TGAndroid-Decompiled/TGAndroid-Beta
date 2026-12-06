package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class hb0 {
    public final long a;

    public hb0(long j) {
        this.a = j;
    }

    public static hb0 a(BufferedReader bufferedReader) {
        hb0 hb0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        hb0Var = new hb0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        hb0Var = new hb0(jsonReader.nextLong());
                    }
                    return hb0Var;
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
        if ((obj instanceof hb0) && this.a == ((hb0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return ez6.p(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
