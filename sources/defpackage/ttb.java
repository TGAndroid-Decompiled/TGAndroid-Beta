package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ttb extends rtb {
    public final byte a;

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "botMenuButtonCommands";
            default:
                return "botMenuButtonDefault";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1113113093);
                return;
            default:
                outputSerializedData.writeInt32(1966318984);
                return;
        }
    }
}
