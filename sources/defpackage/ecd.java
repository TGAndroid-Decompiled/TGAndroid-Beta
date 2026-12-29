package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class ecd extends dcd {
    public static final int constructor = 145021050;
    public nlc custom_pending_suggestion;
    public int expires;
    public int flags;
    public ukc peer;
    public boolean proxy;
    public String psa_message;
    public String psa_type;
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<String> dismissed_suggestions = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    @Override
    public String getName() {
        return "help.promoData";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.proxy = TLObject.hasFlag(readInt32, 1);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.psa_type = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.psa_message = inputSerializedData.readString(z);
        }
        this.pending_suggestions = Vector.deserializeString(inputSerializedData, z);
        this.dismissed_suggestions = Vector.deserializeString(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 16)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-404214254 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.custom_pending_suggestion = (nlc) TLObject.TLdeserialize("pendingSuggestion", tLObject, inputSerializedData, readInt322, z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(145021050);
        int flag = TLObject.setFlag(this.flags, 1, this.proxy);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.psa_type);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.psa_message);
        }
        Vector.serializeString(outputSerializedData, this.pending_suggestions);
        Vector.serializeString(outputSerializedData, this.dismissed_suggestions);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.custom_pending_suggestion.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
