package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
public final class vd2 {
    public final bw1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public vd2(bw1 bw1Var) {
        this.a = bw1Var;
    }

    public final void a(ku1 ku1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        TLRPC.MessageMedia messageMedia;
        final vd2 vd2Var = this;
        ArrayList G = ku1Var.G();
        bw1 bw1Var = vd2Var.a;
        if (!bw1Var.W7() && i >= 0 && i2 >= 0) {
            int i3 = ku1Var.K;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            ArrayList arrayList = vd2Var.b;
            arrayList.clear();
            ArrayList arrayList2 = vd2Var.c;
            arrayList2.clear();
            ArrayList arrayList3 = vd2Var.d;
            arrayList3.clear();
            while (i4 < i5) {
                s87 s87Var = (s87) G.get(i4);
                if (bw1Var.m4 != s87Var && s87Var.e1() > 0 && ((s87Var.k.action == null || s87Var.z()) && j - s87Var.E > 15000)) {
                    s87Var.E = j;
                    arrayList.add(s87Var);
                }
                if (bw1Var.m4 != s87Var && s87Var.e1() > 0 && ((s87Var.q2() || ((messageMedia = s87Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (s87Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - s87Var.F > 30000)) {
                    s87Var.F = j;
                    arrayList2.add(s87Var);
                }
                int i6 = s87Var.D;
                if (i6 == 23 || i6 == 24 || s87Var.k.replyStory != null) {
                    if (i6 != 23 && i6 != 24) {
                        storyItem2 = s87Var.k.replyStory;
                    } else {
                        storyItem2 = s87Var.k.media.storyItem;
                    }
                    if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                        storyItem2.lastUpdateTime = j;
                        arrayList3.add(s87Var);
                    }
                }
                i4++;
            }
            long a = bw1Var.a();
            if (!arrayList.isEmpty()) {
                TLRPC.TL_messages_getMessagesReactions tL_messages_getMessagesReactions = new TLRPC.TL_messages_getMessagesReactions();
                tL_messages_getMessagesReactions.peer = bw1Var.getMessagesController().j1(a);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    tL_messages_getMessagesReactions.id.add(Integer.valueOf(((s87) arrayList.get(i7)).e1()));
                }
                Integer valueOf = Integer.valueOf(bw1Var.getConnectionsManager().sendRequest(tL_messages_getMessagesReactions, new RequestDelegate(vd2Var) {
                    public final vd2 b;

                    {
                        this.b = vd2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        vd2 vd2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    vd2Var2.a.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                    for (int i8 = 0; i8 < updates.updates.size(); i8++) {
                                        if (updates.updates.get(i8) instanceof TL_update.TL_updateMessageReactions) {
                                            ((TL_update.TL_updateMessageReactions) updates.updates.get(i8)).updateUnreadState = false;
                                        }
                                    }
                                    vd2Var2.a.getMessagesController().X3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                }));
                ArrayList arrayList4 = vd2Var.e;
                arrayList4.add(valueOf);
                if (arrayList4.size() > 5) {
                    bw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
                }
            }
            long a2 = bw1Var.a();
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList5 = vd2Var.f;
            if (!isEmpty) {
                TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                tL_messages_getExtendedMedia.peer = bw1Var.getMessagesController().j1(a2);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(((s87) arrayList2.get(i8)).e1()));
                }
                arrayList5.add(Integer.valueOf(bw1Var.getConnectionsManager().sendRequest(tL_messages_getExtendedMedia, new RequestDelegate(vd2Var) {
                    public final vd2 b;

                    {
                        this.b = vd2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        vd2 vd2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    vd2Var2.a.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                    for (int i82 = 0; i82 < updates.updates.size(); i82++) {
                                        if (updates.updates.get(i82) instanceof TL_update.TL_updateMessageReactions) {
                                            ((TL_update.TL_updateMessageReactions) updates.updates.get(i82)).updateUnreadState = false;
                                        }
                                    }
                                    vd2Var2.a.getMessagesController().X3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 10) {
                    bw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
            if (!arrayList3.isEmpty()) {
                int i9 = 0;
                while (i9 < arrayList3.size()) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    s87 s87Var2 = (s87) arrayList3.get(i9);
                    new TL_stories.TL_storyItem();
                    int i10 = s87Var2.D;
                    if (i10 != 23 && i10 != 24) {
                        TLRPC.Message message = s87Var2.k;
                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                        if (messageReplyHeader != null) {
                            storyItem = message.replyStory;
                            storyItem.dialogId = uh3.n(messageReplyHeader.peer);
                        } else {
                            i9++;
                            vd2Var = this;
                        }
                    } else {
                        TLRPC.MessageMedia messageMedia2 = s87Var2.k.media;
                        TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                        storyItem3.dialogId = messageMedia2.user_id;
                        storyItem = storyItem3;
                    }
                    long j2 = storyItem.dialogId;
                    tL_stories_getStoriesByID.peer = bw1Var.getMessagesController().j1(j2);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    arrayList5.add(Integer.valueOf(bw1Var.getConnectionsManager().sendRequest(tL_stories_getStoriesByID, new ng(vd2Var, storyItem.id, s87Var2, j2, (byte) 2))));
                    i9++;
                    vd2Var = this;
                }
                if (arrayList5.size() > 10) {
                    bw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
        }
    }
}
