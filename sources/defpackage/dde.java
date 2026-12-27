package defpackage;

import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public final class dde extends TLObject {
    public final boolean a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;
    public final String f;
    public final ede i;

    public dde(ede edeVar, NativeByteBuffer nativeByteBuffer) {
        this.i = edeVar;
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
        ede edeVar = this.i;
        return (kq7.w1(edeVar.a).r4.z3.g(TimeUnit.SECONDS) + ConnectionsManager.getInstance(edeVar.a).getCurrentTime()) - this.d;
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

    public dde(ede edeVar, zcc zccVar) {
        this.i = edeVar;
        this.b = zccVar.hash;
        this.d = zccVar.date;
        this.e = zccVar.device;
        this.f = zccVar.location;
    }

    public dde(ede edeVar, adc adcVar) {
        this.i = edeVar;
        this.a = true;
        long j = adcVar.bot_id;
        this.c = j;
        this.b = j;
        this.d = adcVar.date;
        this.e = adcVar.device;
        this.f = adcVar.location;
    }
}
