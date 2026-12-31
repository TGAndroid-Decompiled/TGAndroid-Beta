package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class sdc extends gac {
    public elb birthday;

    @Override
    public final String getName() {
        return "messageActionSuggestBirthday";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.birthday = elb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(747579941);
        this.birthday.serializeToStream(outputSerializedData);
    }
}
