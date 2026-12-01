package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
public final class id2 {
    public final ov1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public id2(ov1 ov1Var) {
        this.a = ov1Var;
    }

    public final void a(xt1 xt1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        TLRPC.MessageMedia messageMedia;
        final id2 id2Var = this;
        ArrayList G = xt1Var.G();
        ov1 ov1Var = id2Var.a;
        if (!ov1Var.W7() && i >= 0 && i2 >= 0) {
            int i3 = xt1Var.K;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            ArrayList arrayList = id2Var.b;
            arrayList.clear();
            ArrayList arrayList2 = id2Var.c;
            arrayList2.clear();
            ArrayList arrayList3 = id2Var.d;
            arrayList3.clear();
            while (i4 < i5) {
                z77 z77Var = (z77) G.get(i4);
                if (ov1Var.m4 != z77Var && z77Var.e1() > 0 && ((z77Var.k.action == null || z77Var.z()) && j - z77Var.E > 15000)) {
                    z77Var.E = j;
                    arrayList.add(z77Var);
                }
                if (ov1Var.m4 != z77Var && z77Var.e1() > 0 && ((z77Var.q2() || ((messageMedia = z77Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (z77Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - z77Var.F > 30000)) {
                    z77Var.F = j;
                    arrayList2.add(z77Var);
                }
                int i6 = z77Var.D;
                if (i6 == 23 || i6 == 24 || z77Var.k.replyStory != null) {
                    if (i6 != 23 && i6 != 24) {
                        storyItem2 = z77Var.k.replyStory;
                    } else {
                        storyItem2 = z77Var.k.media.storyItem;
                    }
                    if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                        storyItem2.lastUpdateTime = j;
                        arrayList3.add(z77Var);
                    }
                }
                i4++;
            }
            long a = ov1Var.a();
            if (!arrayList.isEmpty()) {
                TLRPC.TL_messages_getMessagesReactions tL_messages_getMessagesReactions = new TLRPC.TL_messages_getMessagesReactions();
                tL_messages_getMessagesReactions.peer = ov1Var.getMessagesController().j1(a);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    tL_messages_getMessagesReactions.id.add(Integer.valueOf(((z77) arrayList.get(i7)).e1()));
                }
                Integer valueOf = Integer.valueOf(ov1Var.getConnectionsManager().sendRequest(tL_messages_getMessagesReactions, new RequestDelegate(id2Var) {
                    public final id2 b;

                    {
                        this.b = id2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        id2 id2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    id2Var2.a.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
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
                                    id2Var2.a.getMessagesController().Y3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                }));
                ArrayList arrayList4 = id2Var.e;
                arrayList4.add(valueOf);
                if (arrayList4.size() > 5) {
                    ov1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
                }
            }
            long a2 = ov1Var.a();
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList5 = id2Var.f;
            if (!isEmpty) {
                TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                tL_messages_getExtendedMedia.peer = ov1Var.getMessagesController().j1(a2);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(((z77) arrayList2.get(i8)).e1()));
                }
                arrayList5.add(Integer.valueOf(ov1Var.getConnectionsManager().sendRequest(tL_messages_getExtendedMedia, new RequestDelegate(id2Var) {
                    public final id2 b;

                    {
                        this.b = id2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        id2 id2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    id2Var2.a.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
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
                                    id2Var2.a.getMessagesController().Y3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 10) {
                    ov1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
            if (!arrayList3.isEmpty()) {
                int i9 = 0;
                while (i9 < arrayList3.size()) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    z77 z77Var2 = (z77) arrayList3.get(i9);
                    new TL_stories.TL_storyItem();
                    int i10 = z77Var2.D;
                    if (i10 != 23 && i10 != 24) {
                        TLRPC.Message message = z77Var2.k;
                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                        if (messageReplyHeader != null) {
                            storyItem = message.replyStory;
                            storyItem.dialogId = bh3.n(messageReplyHeader.peer);
                        } else {
                            i9++;
                            id2Var = this;
                        }
                    } else {
                        TLRPC.MessageMedia messageMedia2 = z77Var2.k.media;
                        TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                        storyItem3.dialogId = messageMedia2.user_id;
                        storyItem = storyItem3;
                    }
                    long j2 = storyItem.dialogId;
                    tL_stories_getStoriesByID.peer = ov1Var.getMessagesController().j1(j2);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    arrayList5.add(Integer.valueOf(ov1Var.getConnectionsManager().sendRequest(tL_stories_getStoriesByID, new fg(id2Var, storyItem.id, z77Var2, j2, (byte) 2))));
                    i9++;
                    id2Var = this;
                }
                if (arrayList5.size() > 10) {
                    ov1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
        }
    }
}
