package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class cdd extends TLObject {
    public qsb app;
    private int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;

    @Override
    public final String getName() {
        return "messages.botApp";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inactive = TLObject.hasFlag(readInt32, 1);
        this.request_write_access = TLObject.hasFlag(this.flags, 2);
        this.has_settings = TLObject.hasFlag(this.flags, 4);
        this.app = qsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-347034123);
        int flag = TLObject.setFlag(this.flags, 1, this.inactive);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.request_write_access);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.has_settings);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.app.serializeToStream(outputSerializedData);
    }
}
