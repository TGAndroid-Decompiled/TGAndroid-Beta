package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dqb extends cqb {
    public final byte a;

    public dqb(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "channelParticipantsAdmins";
            case 1:
                return "channelParticipantsBanned";
            case 2:
                return "channelParticipantsKicked";
            default:
                return "channelParticipantsRecent";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 1:
                this.q = inputSerializedData.readString(z);
                return;
            case 2:
                this.q = inputSerializedData.readString(z);
                return;
            default:
                super.readParams(inputSerializedData, z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1268741783);
                return;
            case 1:
                outputSerializedData.writeInt32(338142689);
                outputSerializedData.writeString(this.q);
                return;
            case 2:
                outputSerializedData.writeInt32(-1548400251);
                outputSerializedData.writeString(this.q);
                return;
            default:
                outputSerializedData.writeInt32(-566281095);
                return;
        }
    }
}
