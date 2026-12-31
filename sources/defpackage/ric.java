package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ric extends qic {
    public final byte a;

    public ric(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputMessagesFilterChatPhotos";
            case 1:
                return "inputMessagesFilterContacts";
            case 2:
                return "inputMessagesFilterEmpty";
            case 3:
                return "inputMessagesFilterGeo";
            case 4:
                return "inputMessagesFilterMyMentions";
            case 5:
                return "inputMessagesFilterPinned";
            case 6:
                return "inputMessagesFilterRoundVideo";
            default:
                return "inputMessagesFilterVoice";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(975236280);
                return;
            case 1:
                outputSerializedData.writeInt32(-530392189);
                return;
            case 2:
                outputSerializedData.writeInt32(1474492012);
                return;
            case 3:
                outputSerializedData.writeInt32(-419271411);
                return;
            case 4:
                outputSerializedData.writeInt32(-1040652646);
                return;
            case 5:
                outputSerializedData.writeInt32(464520273);
                return;
            case 6:
                outputSerializedData.writeInt32(-1253451181);
                return;
            default:
                outputSerializedData.writeInt32(1358283666);
                return;
        }
    }
}
