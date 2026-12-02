package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class bb0 {
    public final long a;

    public bb0(long j) {
        this.a = j;
    }

    public static bb0 a(BufferedReader bufferedReader) {
        bb0 bb0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        bb0Var = new bb0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        bb0Var = new bb0(jsonReader.nextLong());
                    }
                    return bb0Var;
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
        if ((obj instanceof bb0) && this.a == ((bb0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return ny6.p(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
