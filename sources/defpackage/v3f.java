package defpackage;

import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public final class v3f extends TLObject {
    public final boolean a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final String f;
    public final w3f i;

    public v3f(w3f w3fVar, NativeByteBuffer nativeByteBuffer) {
        this.i = w3fVar;
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 2058772876) {
            this.b = nativeByteBuffer.readInt64(true);
            this.d = nativeByteBuffer.readInt32(true);
            this.e = nativeByteBuffer.readString(true);
            this.f = nativeByteBuffer.readString(true);
        } else if (readInt32 == 2058772877) {
            this.a = true;
            long readInt64 = nativeByteBuffer.readInt64(true);
            this.c = readInt64;
            this.b = readInt64;
            this.d = nativeByteBuffer.readInt32(true);
            this.e = nativeByteBuffer.readString(true);
            this.f = nativeByteBuffer.readString(true);
        } else {
            TLParseException.doThrowOrLog(nativeByteBuffer, "UnconfirmedAuth", readInt32, true);
        }
    }

    public final long a() {
        w3f w3fVar = this.i;
        return (gj7.w1(w3fVar.a).r4.y3.g(TimeUnit.SECONDS) + ConnectionsManager.getInstance(w3fVar.a).getCurrentTime()) - this.d;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z = this.a;
        String str = this.f;
        String str2 = this.e;
        int i = this.d;
        if (z) {
            outputSerializedData.writeInt32(2058772877);
            outputSerializedData.writeInt64(this.c);
            outputSerializedData.writeInt32(i);
            outputSerializedData.writeString(str2);
            outputSerializedData.writeString(str);
            return;
        }
        outputSerializedData.writeInt32(2058772876);
        outputSerializedData.writeInt64(this.b);
        outputSerializedData.writeInt32(i);
        outputSerializedData.writeString(str2);
        outputSerializedData.writeString(str);
    }

    public v3f(w3f w3fVar, bwc bwcVar) {
        this.i = w3fVar;
        this.b = bwcVar.hash;
        this.d = bwcVar.date;
        this.e = bwcVar.device;
        this.f = bwcVar.location;
    }

    public v3f(w3f w3fVar, cwc cwcVar) {
        this.i = w3fVar;
        this.a = true;
        long j = cwcVar.bot_id;
        this.c = j;
        this.b = j;
        this.d = cwcVar.date;
        this.e = cwcVar.device;
        this.f = cwcVar.location;
    }
}
