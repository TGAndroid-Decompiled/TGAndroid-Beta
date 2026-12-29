package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class u7c extends t7c {
    public final byte a;

    public u7c(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputNotifyBroadcasts";
            case 1:
                return "inputNotifyChats";
            default:
                return "inputNotifyUsers";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1311015810);
                return;
            case 1:
                outputSerializedData.writeInt32(1251338318);
                return;
            default:
                outputSerializedData.writeInt32(423314455);
                return;
        }
    }
}
