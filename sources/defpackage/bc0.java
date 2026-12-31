package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class bc0 {
    public final long a;

    public bc0(long j) {
        this.a = j;
    }

    public static bc0 a(BufferedReader bufferedReader) {
        bc0 bc0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        bc0Var = new bc0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        bc0Var = new bc0(jsonReader.nextLong());
                    }
                    return bc0Var;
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
        if ((obj instanceof bc0) && this.a == ((bc0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return zo6.r(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
