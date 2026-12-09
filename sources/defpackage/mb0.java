package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class mb0 {
    public final long a;

    public mb0(long j) {
        this.a = j;
    }

    public static mb0 a(BufferedReader bufferedReader) {
        mb0 mb0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        mb0Var = new mb0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        mb0Var = new mb0(jsonReader.nextLong());
                    }
                    return mb0Var;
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
        if ((obj instanceof mb0) && this.a == ((mb0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return j07.p(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
