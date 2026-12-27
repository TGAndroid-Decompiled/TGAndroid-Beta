package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ddd extends TLMethod {
    public String address;
    public String base_amount;
    public String base_currency;
    public String crypto_amount;
    public String crypto_currency;
    public String fail_return_url;
    private int flags;
    public String memo;
    public String payment_method;
    public String provider;
    public String success_return_url;
    public String theme;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-773575132 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (i6c) TLObject.TLdeserialize("onrampSession", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.createOnrampSession";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        outputSerializedData.writeInt32(-1575387914);
        int i = this.flags;
        boolean z8 = false;
        if (this.payment_method != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.base_currency != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        if (this.base_amount != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z3);
        this.flags = flag3;
        if (this.memo != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z4);
        this.flags = flag4;
        if (this.theme != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 16, z5);
        this.flags = flag5;
        if (this.success_return_url != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 32, z6);
        this.flags = flag6;
        if (this.fail_return_url != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 64, z7);
        this.flags = flag7;
        if (this.crypto_amount != null) {
            z8 = true;
        }
        int flag8 = TLObject.setFlag(flag7, 128, z8);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.crypto_currency);
        outputSerializedData.writeString(this.address);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.payment_method);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.base_currency);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.base_amount);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.memo);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.theme);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.success_return_url);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.fail_return_url);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.crypto_amount);
        }
    }
}
