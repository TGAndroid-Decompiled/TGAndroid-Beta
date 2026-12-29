package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class ogc extends aec {
    public czb theme;

    @Override
    public final String getName() {
        return "messageActionSetChatTheme";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.theme = czb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1189364422);
        this.theme.serializeToStream(outputSerializedData);
    }
}
