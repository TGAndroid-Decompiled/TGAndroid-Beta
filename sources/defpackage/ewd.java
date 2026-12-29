package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ewd extends TLMethod {
    public boolean bots_app;
    public boolean bots_guestchat;
    public boolean bots_inline;
    public boolean bots_pm;
    public boolean channels;
    public boolean correspondents;
    private int flags;
    public boolean forward_chats;
    public boolean forward_users;
    public boolean groups;
    public long hash;
    public int limit;
    public int offset;
    public boolean phone_calls;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1255369827) {
            if (i != -567906571) {
                if (i != 1891070632) {
                    tLObject = null;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.categories = new ArrayList<>();
                    tLObject2.chats = new ArrayList<>();
                    tLObject2.users = new ArrayList<>();
                    tLObject = tLObject2;
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (jad) TLObject.TLdeserialize("contacts.TopPeers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.getTopPeers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1758168906);
        int flag = TLObject.setFlag(this.flags, 1, this.correspondents);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bots_pm);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.bots_inline);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.phone_calls);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.forward_users);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.forward_chats);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 1024, this.groups);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 32768, this.channels);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 65536, this.bots_app);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 131072, this.bots_guestchat);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
