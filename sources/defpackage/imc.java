package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class imc extends TLObject {
    private int flags;
    public boolean group;
    public boolean pm;
    public String title;

    @Override
    public final String getName() {
        return "messages.historyImportParsed";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pm = TLObject.hasFlag(readInt32, 1);
        this.group = TLObject.hasFlag(this.flags, 2);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.title = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1578088377);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.pm);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.group);
        this.flags = flag2;
        if (this.title == null) {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.title);
        }
    }
}
