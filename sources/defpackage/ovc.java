package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class ovc extends TLObject {
    public static final int a = 0;
    public nvc category;
    public int count;
    public ArrayList<mvc> peers;

    @Override
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        nvc nvcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                nvcVar = nvc.topPeerCategoryForwardUsers;
                break;
            case -1419371685:
                nvcVar = nvc.topPeerCategoryBotsPM;
                break;
            case -1122524854:
                nvcVar = nvc.topPeerCategoryGroups;
                break;
            case -68239120:
                nvcVar = nvc.topPeerCategoryForwardChats;
                break;
            case -39945236:
                nvcVar = nvc.topPeerCategoryBotsApp;
                break;
            case 104314861:
                nvcVar = nvc.topPeerCategoryCorrespondents;
                break;
            case 344356834:
                nvcVar = nvc.topPeerCategoryBotsInline;
                break;
            case 371037736:
                nvcVar = nvc.topPeerCategoryChannels;
                break;
            case 511092620:
                nvcVar = nvc.topPeerCategoryPhoneCalls;
                break;
            case 1814361053:
                nvcVar = nvc.topPeerCategoryBotsGuestChat;
                break;
            default:
                nvcVar = null;
                break;
        }
        if (nvcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = nvcVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new xrb((byte) 29), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
