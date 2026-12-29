package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class uzc extends rvc {
    public bnc key;
    public ArrayList<cnc> rules;

    @Override
    public final String getName() {
        return "updatePrivacy";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        bnc bncVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                bncVar = bnc.privacyKeyProfilePhoto;
                break;
            case -1534675103:
                bncVar = bnc.privacyKeyAbout;
                break;
            case -1137792208:
                bncVar = bnc.privacyKeyStatusTimestamp;
                break;
            case -778378131:
                bncVar = bnc.privacyKeyPhoneNumber;
                break;
            case -8759525:
                bncVar = bnc.privacyKeySavedMusic;
                break;
            case 110621716:
                bncVar = bnc.privacyKeyVoiceMessages;
                break;
            case 399722706:
                bncVar = bnc.privacyKeyNoPaidMessages;
                break;
            case 536913176:
                bncVar = bnc.privacyKeyBirthday;
                break;
            case 749010424:
                bncVar = bnc.privacyKeyStarGiftsAutoSave;
                break;
            case 961092808:
                bncVar = bnc.privacyKeyPhoneP2P;
                break;
            case 1030105979:
                bncVar = bnc.privacyKeyPhoneCall;
                break;
            case 1124062251:
                bncVar = bnc.privacyKeyAddedByPhone;
                break;
            case 1343122938:
                bncVar = bnc.privacyKeyChatInvite;
                break;
            case 1777096355:
                bncVar = bnc.privacyKeyForwards;
                break;
            default:
                bncVar = null;
                break;
        }
        if (bncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = bncVar;
        this.rules = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
