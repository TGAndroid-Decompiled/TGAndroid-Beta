package defpackage;

import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public final class sff extends TLObject {
    public final boolean a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final String f;
    public final tff i;

    public sff(tff tffVar, NativeByteBuffer nativeByteBuffer) {
        this.i = tffVar;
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
        tff tffVar = this.i;
        return (gg7.w1(tffVar.a).r4.A3.g(TimeUnit.SECONDS) + ConnectionsManager.getInstance(tffVar.a).getCurrentTime()) - this.d;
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

    public sff(tff tffVar, c5d c5dVar) {
        this.i = tffVar;
        this.b = c5dVar.hash;
        this.d = c5dVar.date;
        this.e = c5dVar.device;
        this.f = c5dVar.location;
    }

    public sff(tff tffVar, d5d d5dVar) {
        this.i = tffVar;
        this.a = true;
        long j = d5dVar.bot_id;
        this.c = j;
        this.b = j;
        this.d = d5dVar.date;
        this.e = d5dVar.device;
        this.f = d5dVar.location;
    }
}
