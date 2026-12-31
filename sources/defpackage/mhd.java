package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class mhd extends lhd {
    @Override
    public final String getName() {
        return "channels.sponsoredMessageReportResultAdsHidden";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1044107055);
    }
}
