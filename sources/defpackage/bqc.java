package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class bqc extends aqc {
    public final byte b;

    public bqc(byte b) {
        this.b = b;
    }

    @Override
    public final String getName() {
        switch (this.b) {
            case 0:
                return "starGiftAuctionRound";
            default:
                return "starGiftAuctionRoundExtendable";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.b) {
            case 0:
                this.num = inputSerializedData.readInt32(z);
                this.duration = inputSerializedData.readInt32(z);
                return;
            default:
                this.num = inputSerializedData.readInt32(z);
                this.duration = inputSerializedData.readInt32(z);
                this.extend_top = inputSerializedData.readInt32(z);
                this.current_window = inputSerializedData.readInt32(z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.b) {
            case 0:
                outputSerializedData.writeInt32(984483112);
                outputSerializedData.writeInt32(this.num);
                outputSerializedData.writeInt32(this.duration);
                return;
            default:
                outputSerializedData.writeInt32(178266597);
                outputSerializedData.writeInt32(this.num);
                outputSerializedData.writeInt32(this.duration);
                outputSerializedData.writeInt32(this.extend_top);
                outputSerializedData.writeInt32(this.current_window);
                return;
        }
    }
}
