package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
public final class ld2 {
    public final zv1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public ld2(zv1 zv1Var) {
        this.a = zv1Var;
    }

    public final void a(iu1 iu1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        TLRPC.MessageMedia messageMedia;
        final ld2 ld2Var = this;
        ArrayList G = iu1Var.G();
        zv1 zv1Var = ld2Var.a;
        if (!zv1Var.X7() && i >= 0 && i2 >= 0) {
            int i3 = iu1Var.K;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            ArrayList arrayList = ld2Var.b;
            arrayList.clear();
            ArrayList arrayList2 = ld2Var.c;
            arrayList2.clear();
            ArrayList arrayList3 = ld2Var.d;
            arrayList3.clear();
            while (i4 < i5) {
                s67 s67Var = (s67) G.get(i4);
                if (zv1Var.m4 != s67Var && s67Var.e1() > 0 && ((s67Var.k.action == null || s67Var.z()) && j - s67Var.E > 15000)) {
                    s67Var.E = j;
                    arrayList.add(s67Var);
                }
                if (zv1Var.m4 != s67Var && s67Var.e1() > 0 && ((s67Var.q2() || ((messageMedia = s67Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (s67Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - s67Var.F > 30000)) {
                    s67Var.F = j;
                    arrayList2.add(s67Var);
                }
                int i6 = s67Var.D;
                if (i6 == 23 || i6 == 24 || s67Var.k.replyStory != null) {
                    if (i6 != 23 && i6 != 24) {
                        storyItem2 = s67Var.k.replyStory;
                    } else {
                        storyItem2 = s67Var.k.media.storyItem;
                    }
                    if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                        storyItem2.lastUpdateTime = j;
                        arrayList3.add(s67Var);
                    }
                }
                i4++;
            }
            long a = zv1Var.a();
            if (!arrayList.isEmpty()) {
                TLRPC.TL_messages_getMessagesReactions tL_messages_getMessagesReactions = new TLRPC.TL_messages_getMessagesReactions();
                tL_messages_getMessagesReactions.peer = zv1Var.getMessagesController().k1(a);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    tL_messages_getMessagesReactions.id.add(Integer.valueOf(((s67) arrayList.get(i7)).e1()));
                }
                Integer valueOf = Integer.valueOf(zv1Var.getConnectionsManager().sendRequest(tL_messages_getMessagesReactions, new RequestDelegate(ld2Var) {
                    public final ld2 b;

                    {
                        this.b = ld2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        ld2 ld2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    ld2Var2.a.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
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
                                    ld2Var2.a.getMessagesController().Z3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                }));
                ArrayList arrayList4 = ld2Var.e;
                arrayList4.add(valueOf);
                if (arrayList4.size() > 5) {
                    zv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
                }
            }
            long a2 = zv1Var.a();
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList5 = ld2Var.f;
            if (!isEmpty) {
                TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                tL_messages_getExtendedMedia.peer = zv1Var.getMessagesController().k1(a2);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(((s67) arrayList2.get(i8)).e1()));
                }
                arrayList5.add(Integer.valueOf(zv1Var.getConnectionsManager().sendRequest(tL_messages_getExtendedMedia, new RequestDelegate(ld2Var) {
                    public final ld2 b;

                    {
                        this.b = ld2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        ld2 ld2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    ld2Var2.a.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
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
                                    ld2Var2.a.getMessagesController().Z3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 10) {
                    zv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
            if (!arrayList3.isEmpty()) {
                int i9 = 0;
                while (i9 < arrayList3.size()) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    s67 s67Var2 = (s67) arrayList3.get(i9);
                    new TL_stories.TL_storyItem();
                    int i10 = s67Var2.D;
                    if (i10 != 23 && i10 != 24) {
                        TLRPC.Message message = s67Var2.k;
                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                        if (messageReplyHeader != null) {
                            storyItem = message.replyStory;
                            storyItem.dialogId = fh3.n(messageReplyHeader.peer);
                        } else {
                            i9++;
                            ld2Var = this;
                        }
                    } else {
                        TLRPC.MessageMedia messageMedia2 = s67Var2.k.media;
                        TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                        storyItem3.dialogId = messageMedia2.user_id;
                        storyItem = storyItem3;
                    }
                    long j2 = storyItem.dialogId;
                    tL_stories_getStoriesByID.peer = zv1Var.getMessagesController().k1(j2);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    arrayList5.add(Integer.valueOf(zv1Var.getConnectionsManager().sendRequest(tL_stories_getStoriesByID, new gh(ld2Var, storyItem.id, s67Var2, j2, (byte) 2))));
                    i9++;
                    ld2Var = this;
                }
                if (arrayList5.size() > 10) {
                    zv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
        }
    }
}
