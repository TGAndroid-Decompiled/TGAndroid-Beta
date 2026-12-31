package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class c6d extends a2d {
    public xpc key;
    public ArrayList<ypc> rules;

    @Override
    public final String getName() {
        return "updatePrivacy";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        xpc xpcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                xpcVar = xpc.privacyKeyProfilePhoto;
                break;
            case -1534675103:
                xpcVar = xpc.privacyKeyAbout;
                break;
            case -1137792208:
                xpcVar = xpc.privacyKeyStatusTimestamp;
                break;
            case -778378131:
                xpcVar = xpc.privacyKeyPhoneNumber;
                break;
            case -8759525:
                xpcVar = xpc.privacyKeySavedMusic;
                break;
            case 110621716:
                xpcVar = xpc.privacyKeyVoiceMessages;
                break;
            case 399722706:
                xpcVar = xpc.privacyKeyNoPaidMessages;
                break;
            case 536913176:
                xpcVar = xpc.privacyKeyBirthday;
                break;
            case 749010424:
                xpcVar = xpc.privacyKeyStarGiftsAutoSave;
                break;
            case 961092808:
                xpcVar = xpc.privacyKeyPhoneP2P;
                break;
            case 1030105979:
                xpcVar = xpc.privacyKeyPhoneCall;
                break;
            case 1124062251:
                xpcVar = xpc.privacyKeyAddedByPhone;
                break;
            case 1343122938:
                xpcVar = xpc.privacyKeyChatInvite;
                break;
            case 1777096355:
                xpcVar = xpc.privacyKeyForwards;
                break;
            default:
                xpcVar = null;
                break;
        }
        if (xpcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = xpcVar;
        this.rules = Vector.deserialize(inputSerializedData, new zgc((byte) 19), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
