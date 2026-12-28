package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uxb extends TLObject {
    public static final int a = 0;
    public String currency;
    public String decimalSeparator;
    public boolean dropZeros;
    public int exp;
    public double rate;
    public boolean spaceBetween;
    public String symbol;
    public boolean symbolLeft;
    public String thousandsSeparator;
    public String title;
    public String translatedTitle;

    @Override
    public final String getName() {
        return "currencyRate";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.currency = inputSerializedData.readString(z);
        this.rate = inputSerializedData.readDouble(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(819557436);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeDouble(this.rate);
    }
}
