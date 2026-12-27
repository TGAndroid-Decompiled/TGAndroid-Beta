package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class v9c extends TLObject {
    public static final int a = 0;
    public u9c category;
    public int count;
    public ArrayList<t9c> peers;

    @Override
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        u9c u9cVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                u9cVar = u9c.topPeerCategoryForwardUsers;
                break;
            case -1419371685:
                u9cVar = u9c.topPeerCategoryBotsPM;
                break;
            case -1122524854:
                u9cVar = u9c.topPeerCategoryGroups;
                break;
            case -68239120:
                u9cVar = u9c.topPeerCategoryForwardChats;
                break;
            case -39945236:
                u9cVar = u9c.topPeerCategoryBotsApp;
                break;
            case 104314861:
                u9cVar = u9c.topPeerCategoryCorrespondents;
                break;
            case 344356834:
                u9cVar = u9c.topPeerCategoryBotsInline;
                break;
            case 371037736:
                u9cVar = u9c.topPeerCategoryChannels;
                break;
            case 511092620:
                u9cVar = u9c.topPeerCategoryPhoneCalls;
                break;
            case 1814361053:
                u9cVar = u9c.topPeerCategoryBotsGuestChat;
                break;
            default:
                u9cVar = null;
                break;
        }
        if (u9cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = u9cVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new b1c((byte) 7), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
