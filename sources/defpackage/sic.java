package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class sic extends ric {
    @Override
    public final String getName() {
        return "channels.sponsoredMessageReportResultAdsHidden";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1044107055);
    }
}
