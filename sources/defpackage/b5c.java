package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class b5c extends z4c {
    public final byte b;

    @Override
    public final String getName() {
        switch (this.b) {
            case 0:
                return "inputPrivacyValueAllowBots";
            case 1:
                return "inputPrivacyValueAllowPremium";
            case 2:
                return "inputPrivacyValueDisallowAll";
            case 3:
                return "inputPrivacyValueDisallowBots";
            default:
                return "inputPrivacyValueDisallowContacts";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.b) {
            case 0:
                outputSerializedData.writeInt32(1515179237);
                return;
            case 1:
                outputSerializedData.writeInt32(2009975281);
                return;
            case 2:
                outputSerializedData.writeInt32(-697604407);
                return;
            case 3:
                outputSerializedData.writeInt32(-991594219);
                return;
            default:
                outputSerializedData.writeInt32(195371015);
                return;
        }
    }
}
