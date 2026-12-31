package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public class lgc extends mfc {
    public static final int constructor = -1618676578;

    @Override
    public String getName() {
        return "messageMediaUnsupported";
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1618676578);
    }
}
