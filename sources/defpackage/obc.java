package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class obc extends x9c {
    @Override
    public final String getName() {
        return "updateDialogFilters";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(889491791);
    }
}
