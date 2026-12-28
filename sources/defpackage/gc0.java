package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class gc0 {
    public final long a;

    public gc0(long j) {
        this.a = j;
    }

    public static gc0 a(BufferedReader bufferedReader) {
        gc0 gc0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        gc0Var = new gc0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        gc0Var = new gc0(jsonReader.nextLong());
                    }
                    return gc0Var;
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
        if ((obj instanceof gc0) && this.a == ((gc0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return ss6.r(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
