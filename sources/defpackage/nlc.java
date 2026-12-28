package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum nlc implements TLEnum {
    inputReportReasonChildAbuse(-1376497949),
    inputReportReasonCopyright(-1685456582),
    inputReportReasonFake(-170010905),
    inputReportReasonGeoIrrelevant(-606798099),
    inputReportReasonIllegalDrugs(177124030),
    inputReportReasonOther(-1041980751),
    inputReportReasonPersonalDetails(-1631091139),
    inputReportReasonPornography(777640226),
    inputReportReasonSpam(1490799288),
    inputReportReasonViolence(505595789);
    
    private final int constructor;

    nlc(int i) {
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
