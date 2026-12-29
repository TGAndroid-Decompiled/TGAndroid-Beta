package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class l9d extends j9d {
    public ArrayList<urc> options;
    public String title;

    @Override
    public final String getName() {
        return "channels.sponsoredMessageReportResultChooseOption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.options = Vector.deserialize(inputSerializedData, new wxc((byte) 28), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2073059774);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.options);
    }
}
