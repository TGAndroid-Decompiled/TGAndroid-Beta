package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_getExtendedMedia;
import org.telegram.tlgen.TLMethod_messages_getMessagesReactions;
import org.telegram.tlgen.TLMethod_stories_getStoriesByID;
public final class pg2 {
    public final yx1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public pg2(yx1 yx1Var) {
        this.a = yx1Var;
    }

    public final void a(gw1 gw1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        TLRPC.MessageMedia messageMedia;
        final pg2 pg2Var = this;
        ArrayList G = gw1Var.G();
        yx1 yx1Var = pg2Var.a;
        if (!yx1Var.b8() && i >= 0 && i2 >= 0) {
            int i3 = gw1Var.N;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            ArrayList arrayList = pg2Var.b;
            arrayList.clear();
            ArrayList arrayList2 = pg2Var.c;
            arrayList2.clear();
            ArrayList arrayList3 = pg2Var.d;
            arrayList3.clear();
            while (i4 < i5) {
                fi7 fi7Var = (fi7) G.get(i4);
                if (yx1Var.q4 != fi7Var && fi7Var.i1() > 0 && ((fi7Var.k.action == null || fi7Var.z()) && j - fi7Var.E > 15000)) {
                    fi7Var.E = j;
                    arrayList.add(fi7Var);
                }
                if (yx1Var.q4 != fi7Var && fi7Var.i1() > 0 && ((fi7Var.z2() || ((messageMedia = fi7Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (fi7Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - fi7Var.F > 30000)) {
                    fi7Var.F = j;
                    arrayList2.add(fi7Var);
                }
                int i6 = fi7Var.D;
                if (i6 == 23 || i6 == 24 || fi7Var.k.replyStory != null) {
                    if (i6 != 23 && i6 != 24) {
                        storyItem2 = fi7Var.k.replyStory;
                    } else {
                        storyItem2 = fi7Var.k.media.storyItem;
                    }
                    if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                        storyItem2.lastUpdateTime = j;
                        arrayList3.add(fi7Var);
                    }
                }
                i4++;
            }
            long a = yx1Var.a();
            if (!arrayList.isEmpty()) {
                TLMethod_messages_getMessagesReactions tLMethod_messages_getMessagesReactions = new TLMethod_messages_getMessagesReactions();
                tLMethod_messages_getMessagesReactions.peer = yx1Var.getMessagesController().m1(a);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    tLMethod_messages_getMessagesReactions.id.add(Integer.valueOf(((fi7) arrayList.get(i7)).i1()));
                }
                Integer valueOf = Integer.valueOf(yx1Var.getConnectionsManager().sendRequest(tLMethod_messages_getMessagesReactions, new RequestDelegate(pg2Var) {
                    public final pg2 b;

                    {
                        this.b = pg2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        pg2 pg2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    pg2Var2.a.getMessagesController().d4((TLRPC.Updates) tLObject, false);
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
                                    pg2Var2.a.getMessagesController().d4(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                }));
                ArrayList arrayList4 = pg2Var.e;
                arrayList4.add(valueOf);
                if (arrayList4.size() > 5) {
                    yx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
                }
            }
            long a2 = yx1Var.a();
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList5 = pg2Var.f;
            if (!isEmpty) {
                TLMethod_messages_getExtendedMedia tLMethod_messages_getExtendedMedia = new TLMethod_messages_getExtendedMedia();
                tLMethod_messages_getExtendedMedia.peer = yx1Var.getMessagesController().m1(a2);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    tLMethod_messages_getExtendedMedia.id.add(Integer.valueOf(((fi7) arrayList2.get(i8)).i1()));
                }
                arrayList5.add(Integer.valueOf(yx1Var.getConnectionsManager().sendRequest(tLMethod_messages_getExtendedMedia, new RequestDelegate(pg2Var) {
                    public final pg2 b;

                    {
                        this.b = pg2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        pg2 pg2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    pg2Var2.a.getMessagesController().d4((TLRPC.Updates) tLObject, false);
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
                                    pg2Var2.a.getMessagesController().d4(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 10) {
                    yx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
            if (!arrayList3.isEmpty()) {
                int i9 = 0;
                while (i9 < arrayList3.size()) {
                    TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
                    fi7 fi7Var2 = (fi7) arrayList3.get(i9);
                    new TL_stories.TL_storyItem();
                    int i10 = fi7Var2.D;
                    if (i10 != 23 && i10 != 24) {
                        TLRPC.Message message = fi7Var2.k;
                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                        if (messageReplyHeader != null) {
                            storyItem = message.replyStory;
                            storyItem.dialogId = km3.n(messageReplyHeader.peer);
                        } else {
                            i9++;
                            pg2Var = this;
                        }
                    } else {
                        TLRPC.MessageMedia messageMedia2 = fi7Var2.k.media;
                        TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                        storyItem3.dialogId = messageMedia2.user_id;
                        storyItem = storyItem3;
                    }
                    long j2 = storyItem.dialogId;
                    tLMethod_stories_getStoriesByID.peer = yx1Var.getMessagesController().m1(j2);
                    tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    arrayList5.add(Integer.valueOf(yx1Var.getConnectionsManager().sendRequest(tLMethod_stories_getStoriesByID, new bi(pg2Var, storyItem.id, fi7Var2, j2, (byte) 2))));
                    i9++;
                    pg2Var = this;
                }
                if (arrayList5.size() > 10) {
                    yx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
        }
    }
}
