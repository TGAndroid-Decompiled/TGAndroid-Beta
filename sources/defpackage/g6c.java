package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum g6c implements TLEnum {
    inputPrivacyKeyAbout(941870144),
    inputPrivacyKeyAddedByPhone(-786326563),
    inputPrivacyKeyBirthday(-698740276),
    inputPrivacyKeyChatInvite(-1107622874),
    inputPrivacyKeyForwards(-1529000952),
    inputPrivacyKeyNoPaidMessages(-1111124044),
    inputPrivacyKeyPhoneCall(-88417185),
    inputPrivacyKeyPhoneNumber(55761658),
    inputPrivacyKeyPhoneP2P(-610373422),
    inputPrivacyKeyProfilePhoto(1461304012),
    inputPrivacyKeySavedMusic(1304334886),
    inputPrivacyKeyStarGiftsAutoSave(-512548031),
    inputPrivacyKeyStatusTimestamp(1335282456),
    inputPrivacyKeyVoiceMessages(-1360618136);
    
    private final int constructor;

    g6c(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
