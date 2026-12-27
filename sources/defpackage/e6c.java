package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class e6c extends c6c {
    public String data;
    public String title;

    @Override
    public final String getName() {
        return "notificationSoundLocal";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.data = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2096391452);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.data);
    }
}
