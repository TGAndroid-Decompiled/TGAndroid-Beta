package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class bxc extends zsc {
    public jkc key;
    public ArrayList<kkc> rules;

    @Override
    public final String getName() {
        return "updatePrivacy";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        jkc jkcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                jkcVar = jkc.privacyKeyProfilePhoto;
                break;
            case -1534675103:
                jkcVar = jkc.privacyKeyAbout;
                break;
            case -1137792208:
                jkcVar = jkc.privacyKeyStatusTimestamp;
                break;
            case -778378131:
                jkcVar = jkc.privacyKeyPhoneNumber;
                break;
            case -8759525:
                jkcVar = jkc.privacyKeySavedMusic;
                break;
            case 110621716:
                jkcVar = jkc.privacyKeyVoiceMessages;
                break;
            case 399722706:
                jkcVar = jkc.privacyKeyNoPaidMessages;
                break;
            case 536913176:
                jkcVar = jkc.privacyKeyBirthday;
                break;
            case 749010424:
                jkcVar = jkc.privacyKeyStarGiftsAutoSave;
                break;
            case 961092808:
                jkcVar = jkc.privacyKeyPhoneP2P;
                break;
            case 1030105979:
                jkcVar = jkc.privacyKeyPhoneCall;
                break;
            case 1124062251:
                jkcVar = jkc.privacyKeyAddedByPhone;
                break;
            case 1343122938:
                jkcVar = jkc.privacyKeyChatInvite;
                break;
            case 1777096355:
                jkcVar = jkc.privacyKeyForwards;
                break;
            default:
                jkcVar = null;
                break;
        }
        if (jkcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = jkcVar;
        this.rules = Vector.deserialize(inputSerializedData, new vce((byte) 21), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
