package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class eb0 {
    public final long a;

    public eb0(long j) {
        this.a = j;
    }

    public static eb0 a(BufferedReader bufferedReader) {
        eb0 eb0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        eb0Var = new eb0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        eb0Var = new eb0(jsonReader.nextLong());
                    }
                    return eb0Var;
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
        if ((obj instanceof eb0) && this.a == ((eb0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return ow6.p(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
