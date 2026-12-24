package defpackage;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_translateRichMessage;
import org.telegram.tlgen.TLMethod_messages_translateText;
public final class fhb implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public fhb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        bic bicVar = (bic) this.c;
        long j = this.b;
        vhc vhcVar = (vhc) this.d;
        synchronized (bicVar) {
            ArrayList arrayList = (ArrayList) bicVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(vhcVar);
                if (arrayList.isEmpty()) {
                    bicVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLMethod_messages_translateRichMessage tLMethod_messages_translateRichMessage = new TLMethod_messages_translateRichMessage();
        tLMethod_messages_translateRichMessage.flags |= 1;
        tLMethod_messages_translateRichMessage.peer = bicVar.getMessagesController().l1(j);
        tLMethod_messages_translateRichMessage.id = vhcVar.b;
        tLMethod_messages_translateRichMessage.to_lang = bic.E(vhcVar.d);
        int sendRequest = bicVar.getConnectionsManager().sendRequest(tLMethod_messages_translateRichMessage, new ig7(bicVar, vhcVar, j, (byte) 21));
        synchronized (bicVar) {
            vhcVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        bic bicVar = (bic) this.c;
        long j = this.b;
        uhc uhcVar = (uhc) this.d;
        synchronized (bicVar) {
            ArrayList arrayList = (ArrayList) bicVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(uhcVar);
                if (arrayList.isEmpty()) {
                    bicVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        tLMethod_messages_translateText.flags |= 2;
        ArrayList arrayList2 = uhcVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            yhc yhcVar = (yhc) pair.first;
            yhc yhcVar2 = (yhc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = yhcVar.a;
            if (tL_textWithEntities != null && (yhcVar2 == null || yhcVar2.a == null)) {
                tLMethod_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = yhcVar.b.size();
            if (yhcVar2 == null) {
                size = 0;
            } else {
                size = yhcVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = yhcVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tLMethod_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = yhcVar.c;
            if (tL_textWithEntities2 != null && (yhcVar2 == null || yhcVar2.c == null)) {
                tLMethod_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tLMethod_messages_translateText.to_lang = bic.E(uhcVar.e);
        int sendRequest = bicVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new ig7(bicVar, uhcVar, j, (byte) 20));
        synchronized (bicVar) {
            uhcVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                yhb yhbVar = (yhb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = yhbVar.a;
                yhbVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    pk7.u1(i).m4(tL_stories_peerStories.users, false);
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    yhbVar.i.k(qi3.n(peerStories.peer), peerStories);
                    if (Z1 != null && (yhbVar.N(Z1) || Z1.self)) {
                        yhbVar.f(peerStories);
                        jib jibVar = yhbVar.k;
                        jibVar.b.a.b(new iib(jibVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = vu8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    zf4.b(o.toString());
                    xw7.f(i).k(333, new Object[0]);
                    return;
                }
                return;
            case 1:
                xhb xhbVar = (xhb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                yhb yhbVar2 = xhbVar.N;
                du3 du3Var = yhbVar2.w;
                xhbVar.d = true;
                hkb hkbVar = xhbVar.c;
                if (hkbVar.w) {
                    du3Var.b(hkbVar);
                }
                hkbVar.w = false;
                hkbVar.x = null;
                if (!hkbVar.b0) {
                    ArrayList arrayList = du3Var.b;
                    if (!hkbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            hkb hkbVar2 = (hkb) obj;
                            if (hkbVar2.g && hkbVar2.f == storyItem.id) {
                                arrayList2.add(hkbVar2);
                            }
                        }
                        du3Var.c(arrayList2);
                        du3Var.e(hkbVar);
                        hkbVar.b = Utilities.b.nextLong();
                        cu3 cu3Var = new cu3(hkbVar);
                        hkbVar.g = true;
                        cu3Var.G = true;
                        hkbVar.e = j3;
                        cu3Var.I = j3;
                        int i3 = storyItem.id;
                        hkbVar.f = i3;
                        cu3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        hkbVar.J = j4;
                        cu3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            hkbVar.H = j5;
                            cu3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                hkbVar.I = j6;
                                cu3Var.K = j6;
                            }
                        }
                        arrayList.remove(hkbVar);
                        arrayList.add(0, hkbVar);
                        du3Var.a(cu3Var);
                    }
                }
                if (!xhbVar.b) {
                    yhbVar2.R = false;
                    yhbVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((jib) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                en7 en7Var = ((jib) this.c).b;
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    en7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                pk7.u1(((nib) this.c).a).Q1().g0(j8, false);
                return;
            case 5:
                ((vlb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                sbc sbcVar = (sbc) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                sbcVar.c.put(j9, 0);
                ArrayList m = sbcVar.m(j9);
                if (m != null) {
                    j = m.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    sbcVar.d.put(j9, 1);
                    sbcVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                sbcVar.getNotificationCenter().k(328, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                sbc sbcVar2 = (sbc) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                sbcVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    sbcVar2.f.k(j10, arrayList4);
                    sbcVar2.h.put(j10, System.currentTimeMillis());
                    sbcVar2.getNotificationCenter().k(328, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                sbc sbcVar3 = (sbc) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                kp6 kp6Var = sbcVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    kp6 kp6Var2 = (kp6) sbcVar3.b.f(j11);
                    if (kp6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) kp6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            kp6Var.l(sbc.q(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            kp6Var.k(sbc.q(i5, j11), tL_forumTopic2);
                            z = true;
                        } else if (tL_forumTopic.top_message == -1 || tL_forumTopic.topMessage == null) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(tL_forumTopic);
                        }
                    }
                }
                if (z) {
                    sbcVar3.z(j11, true);
                }
                if (arrayList6 != null) {
                    sbcVar3.w(j11, arrayList6, null);
                    return;
                }
                return;
            case 9:
                a();
                return;
            case 10:
                b();
                return;
            case 11:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 12:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 13:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 14:
                Object obj2 = this.d;
                long j12 = this.b;
                String str = spc.a;
                o94 o94Var = ((j94) ((qtc) ((zob) this.c).c)).a;
                uc3 uc3Var = o94Var.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 26, new g92(U, obj2, j12));
                if (o94Var.T == obj2) {
                    o94Var.m.e(26, new xu3((byte) 18));
                    return;
                }
                return;
            default:
                xcd xcdVar = (xcd) this.c;
                wcd wcdVar = (wcd) this.d;
                long j13 = this.b;
                if (((wcd) xcdVar.b) == wcdVar) {
                    ucd ucdVar = (ucd) xcdVar.d;
                    if (ucdVar != null) {
                        bm.r(ucdVar);
                        xcdVar.d = null;
                    }
                    synchronized (bdd.y) {
                        bdd bddVar = bdd.A;
                        if (bddVar != null) {
                            bddVar.q();
                            bdd.A = null;
                        }
                    }
                    xcdVar.b = null;
                    wcdVar.c.run(j13);
                    xcdVar.r();
                    return;
                }
                return;
        }
    }

    public fhb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
