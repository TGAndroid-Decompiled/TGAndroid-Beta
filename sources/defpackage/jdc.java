package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class jdc extends gdc {
    private int flags;

    @Override
    public final String getName() {
        return "langPackStringPluralized";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.key = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.zero_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.one_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.two_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.few_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.many_value = inputSerializedData.readString(z);
        }
        this.other_value = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1816636575);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.key);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.zero_value);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.one_value);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.two_value);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.few_value);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.many_value);
        }
        outputSerializedData.writeString(this.other_value);
    }
}
