package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum usc implements TLEnum {
    topPeerCategoryBotsApp(-39945236),
    topPeerCategoryBotsGuestChat(1814361053),
    topPeerCategoryBotsInline(344356834),
    topPeerCategoryBotsPM(-1419371685),
    topPeerCategoryChannels(371037736),
    topPeerCategoryCorrespondents(104314861),
    topPeerCategoryForwardChats(-68239120),
    topPeerCategoryForwardUsers(-1472172887),
    topPeerCategoryGroups(-1122524854),
    topPeerCategoryPhoneCalls(511092620);
    
    private final int constructor;

    usc(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
