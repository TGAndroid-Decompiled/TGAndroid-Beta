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
public final class lfb implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public lfb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        lfc lfcVar = (lfc) this.c;
        long j = this.b;
        gfc gfcVar = (gfc) this.d;
        synchronized (lfcVar) {
            ArrayList arrayList = (ArrayList) lfcVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(gfcVar);
                if (arrayList.isEmpty()) {
                    lfcVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = lfcVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = gfcVar.b;
        tL_messages_translateRichMessage.to_lang = lfc.E(gfcVar.d);
        int sendRequest = lfcVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new gf7(lfcVar, gfcVar, j, (byte) 21));
        synchronized (lfcVar) {
            gfcVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        lfc lfcVar = (lfc) this.c;
        long j = this.b;
        ffc ffcVar = (ffc) this.d;
        synchronized (lfcVar) {
            ArrayList arrayList = (ArrayList) lfcVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(ffcVar);
                if (arrayList.isEmpty()) {
                    lfcVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = ffcVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            ifc ifcVar = (ifc) pair.first;
            ifc ifcVar2 = (ifc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = ifcVar.a;
            if (tL_textWithEntities != null && (ifcVar2 == null || ifcVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = ifcVar.b.size();
            if (ifcVar2 == null) {
                size = 0;
            } else {
                size = ifcVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = ifcVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = ifcVar.c;
            if (tL_textWithEntities2 != null && (ifcVar2 == null || ifcVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = lfc.E(ffcVar.e);
        int sendRequest = lfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new gf7(lfcVar, ffcVar, j, (byte) 20));
        synchronized (lfcVar) {
            ffcVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                egb egbVar = (egb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = egbVar.a;
                egbVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    oj7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    egbVar.i.k(si3.n(peerStories.peer), peerStories);
                    if (X1 != null && (egbVar.N(X1) || X1.self)) {
                        egbVar.f(peerStories);
                        pgb pgbVar = egbVar.k;
                        pgbVar.b.a.b(new ogb(pgbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = ft8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    cg4.b(o.toString());
                    uv7.f(i).k(330, new Object[0]);
                    return;
                }
                return;
            case 1:
                dgb dgbVar = (dgb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                egb egbVar2 = dgbVar.N;
                au3 au3Var = egbVar2.w;
                dgbVar.d = true;
                iib iibVar = dgbVar.c;
                if (iibVar.w) {
                    au3Var.b(iibVar);
                }
                iibVar.w = false;
                iibVar.x = null;
                if (!iibVar.b0) {
                    ArrayList arrayList = au3Var.b;
                    if (!iibVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            iib iibVar2 = (iib) obj;
                            if (iibVar2.g && iibVar2.f == storyItem.id) {
                                arrayList2.add(iibVar2);
                            }
                        }
                        au3Var.c(arrayList2);
                        au3Var.e(iibVar);
                        iibVar.b = Utilities.b.nextLong();
                        zt3 zt3Var = new zt3(iibVar);
                        iibVar.g = true;
                        zt3Var.G = true;
                        iibVar.e = j3;
                        zt3Var.I = j3;
                        int i3 = storyItem.id;
                        iibVar.f = i3;
                        zt3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        iibVar.J = j4;
                        zt3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            iibVar.H = j5;
                            zt3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                iibVar.I = j6;
                                zt3Var.K = j6;
                            }
                        }
                        arrayList.remove(iibVar);
                        arrayList.add(0, iibVar);
                        au3Var.a(zt3Var);
                    }
                }
                if (!dgbVar.b) {
                    egbVar2.R = false;
                    egbVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((pgb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                cm7 cm7Var = ((pgb) this.c).b;
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    cm7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                oj7.s1(((tgb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((xjb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                d9c d9cVar = (d9c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                d9cVar.c.put(j9, 0);
                ArrayList l = d9cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    d9cVar.d.put(j9, 1);
                    d9cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                d9cVar.getNotificationCenter().k(325, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                d9c d9cVar2 = (d9c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                d9cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    d9cVar2.f.k(j10, arrayList4);
                    d9cVar2.h.put(j10, System.currentTimeMillis());
                    d9cVar2.getNotificationCenter().k(325, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                d9c d9cVar3 = (d9c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                wo6 wo6Var = d9cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    wo6 wo6Var2 = (wo6) d9cVar3.b.f(j11);
                    if (wo6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) wo6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            wo6Var.l(d9c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            wo6Var.k(d9c.p(i5, j11), tL_forumTopic2);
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
                    d9cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    d9cVar3.v(j11, arrayList6, null);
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
                String str = smc.a;
                r94 r94Var = ((m94) ((jqc) ((ugc) this.c).c)).a;
                zc3 zc3Var = r94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 26, new l92(U, obj2, j12));
                if (r94Var.T == obj2) {
                    r94Var.m.e(26, new wu3((byte) 19));
                    return;
                }
                return;
            default:
                s9d s9dVar = (s9d) this.c;
                r9d r9dVar = (r9d) this.d;
                long j13 = this.b;
                if (((r9d) s9dVar.b) == r9dVar) {
                    p9d p9dVar = (p9d) s9dVar.d;
                    if (p9dVar != null) {
                        bm.r(p9dVar);
                        s9dVar.d = null;
                    }
                    synchronized (w9d.y) {
                        w9d w9dVar = w9d.A;
                        if (w9dVar != null) {
                            w9dVar.q();
                            w9d.A = null;
                        }
                    }
                    s9dVar.b = null;
                    r9dVar.c.run(j13);
                    s9dVar.r();
                    return;
                }
                return;
        }
    }

    public lfb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
