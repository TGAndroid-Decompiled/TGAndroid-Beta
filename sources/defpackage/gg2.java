package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class gg2 {
    public final rx1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public gg2(rx1 rx1Var) {
        this.a = rx1Var;
    }

    public final void a(zv1 zv1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        TLRPC.MessageMedia messageMedia;
        final gg2 gg2Var = this;
        ArrayList G = zv1Var.G();
        rx1 rx1Var = gg2Var.a;
        if (!rx1Var.f8() && i >= 0 && i2 >= 0) {
            int i3 = zv1Var.N;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            ArrayList arrayList = gg2Var.b;
            arrayList.clear();
            ArrayList arrayList2 = gg2Var.c;
            arrayList2.clear();
            ArrayList arrayList3 = gg2Var.d;
            arrayList3.clear();
            while (i4 < i5) {
                vh7 vh7Var = (vh7) G.get(i4);
                if (rx1Var.q4 != vh7Var && vh7Var.i1() > 0 && ((vh7Var.k.action == null || vh7Var.z()) && j - vh7Var.E > 15000)) {
                    vh7Var.E = j;
                    arrayList.add(vh7Var);
                }
                if (rx1Var.q4 != vh7Var && vh7Var.i1() > 0 && ((vh7Var.z2() || ((messageMedia = vh7Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (vh7Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - vh7Var.F > 30000)) {
                    vh7Var.F = j;
                    arrayList2.add(vh7Var);
                }
                int i6 = vh7Var.D;
                if (i6 == 23 || i6 == 24 || vh7Var.k.replyStory != null) {
                    if (i6 != 23 && i6 != 24) {
                        storyItem2 = vh7Var.k.replyStory;
                    } else {
                        storyItem2 = vh7Var.k.media.storyItem;
                    }
                    if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                        storyItem2.lastUpdateTime = j;
                        arrayList3.add(vh7Var);
                    }
                }
                i4++;
            }
            long a = rx1Var.a();
            if (!arrayList.isEmpty()) {
                ?? tLMethod = new TLMethod();
                tLMethod.id = new ArrayList<>();
                tLMethod.peer = rx1Var.getMessagesController().n1(a);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    tLMethod.id.add(Integer.valueOf(((vh7) arrayList.get(i7)).i1()));
                }
                Integer valueOf = Integer.valueOf(rx1Var.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate(gg2Var) {
                    public final gg2 b;

                    {
                        this.b = gg2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        gg2 gg2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    gg2Var2.a.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                    for (int i8 = 0; i8 < updates.updates.size(); i8++) {
                                        if (updates.updates.get(i8) instanceof vcc) {
                                            ((vcc) updates.updates.get(i8)).updateUnreadState = false;
                                        }
                                    }
                                    gg2Var2.a.getMessagesController().f4(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                }));
                ArrayList arrayList4 = gg2Var.e;
                arrayList4.add(valueOf);
                if (arrayList4.size() > 5) {
                    rx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
                }
            }
            long a2 = rx1Var.a();
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList5 = gg2Var.f;
            if (!isEmpty) {
                l6d l6dVar = new l6d();
                l6dVar.peer = rx1Var.getMessagesController().n1(a2);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    l6dVar.id.add(Integer.valueOf(((vh7) arrayList2.get(i8)).i1()));
                }
                arrayList5.add(Integer.valueOf(rx1Var.getConnectionsManager().sendRequest(l6dVar, new RequestDelegate(gg2Var) {
                    public final gg2 b;

                    {
                        this.b = gg2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        gg2 gg2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    gg2Var2.a.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                    for (int i82 = 0; i82 < updates.updates.size(); i82++) {
                                        if (updates.updates.get(i82) instanceof vcc) {
                                            ((vcc) updates.updates.get(i82)).updateUnreadState = false;
                                        }
                                    }
                                    gg2Var2.a.getMessagesController().f4(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 10) {
                    rx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
            if (!arrayList3.isEmpty()) {
                int i9 = 0;
                while (i9 < arrayList3.size()) {
                    qid qidVar = new qid();
                    vh7 vh7Var2 = (vh7) arrayList3.get(i9);
                    new TL_stories.TL_storyItem();
                    int i10 = vh7Var2.D;
                    if (i10 != 23 && i10 != 24) {
                        TLRPC.Message message = vh7Var2.k;
                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                        if (messageReplyHeader != null) {
                            storyItem = message.replyStory;
                            storyItem.dialogId = dm3.n(messageReplyHeader.peer);
                        } else {
                            i9++;
                            gg2Var = this;
                        }
                    } else {
                        TLRPC.MessageMedia messageMedia2 = vh7Var2.k.media;
                        TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                        storyItem3.dialogId = messageMedia2.user_id;
                        storyItem = storyItem3;
                    }
                    long j2 = storyItem.dialogId;
                    qidVar.peer = rx1Var.getMessagesController().n1(j2);
                    qidVar.id.add(Integer.valueOf(storyItem.id));
                    arrayList5.add(Integer.valueOf(rx1Var.getConnectionsManager().sendRequest(qidVar, new ai(gg2Var, storyItem.id, vh7Var2, j2, (byte) 2))));
                    i9++;
                    gg2Var = this;
                }
                if (arrayList5.size() > 10) {
                    rx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
        }
    }
}
