package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class dac extends TLObject {
    public hpc data;
    public int flags;
    public aac front_side;
    public qpc plain_data;
    public aac reverse_side;
    public aac selfie;
    public jqc type;
    public ArrayList<aac> translation = new ArrayList<>();
    public ArrayList<aac> files = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputSecureValue";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.type = jqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (-1964327229 != readInt32) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.data = (hpc) TLObject.TLdeserialize("secureData", tLObject, inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side = aac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side = aac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie = aac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.translation = Vector.deserialize(inputSerializedData, new xrb((byte) 10), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.files = Vector.deserialize(inputSerializedData, new xrb((byte) 10), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data = qpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-618540889);
        outputSerializedData.writeInt32(this.flags);
        this.type.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.data.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            Vector.serialize(outputSerializedData, this.translation);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.files);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data.serializeToStream(outputSerializedData);
        }
    }
}
