package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class llc extends wjc {
    public int codeLength = -1;
    public boolean continuesNext;
    public boolean continuesPrev;
    public boolean diff;
    public int diffColumns;
    public String language;

    @Override
    public final String getName() {
        return "pageBlockPreformatted";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.language = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1066346178);
        this.text.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.language);
    }
}
