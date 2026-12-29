package defpackage;

import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public final class n7f extends TLObject {
    public final boolean a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final String f;
    public final o7f i;

    public n7f(o7f o7fVar, NativeByteBuffer nativeByteBuffer) {
        this.i = o7fVar;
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
        o7f o7fVar = this.i;
        return (mk7.w1(o7fVar.a).r4.A3.g(TimeUnit.SECONDS) + ConnectionsManager.getInstance(o7fVar.a).getCurrentTime()) - this.d;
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

    public n7f(o7f o7fVar, uyc uycVar) {
        this.i = o7fVar;
        this.b = uycVar.hash;
        this.d = uycVar.date;
        this.e = uycVar.device;
        this.f = uycVar.location;
    }

    public n7f(o7f o7fVar, vyc vycVar) {
        this.i = o7fVar;
        this.a = true;
        long j = vycVar.bot_id;
        this.c = j;
        this.b = j;
        this.d = vycVar.date;
        this.e = vycVar.device;
        this.f = vycVar.location;
    }
}
