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
public final class g9b implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public g9b(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        y8c y8cVar = (y8c) this.c;
        long j = this.b;
        t8c t8cVar = (t8c) this.d;
        synchronized (y8cVar) {
            ArrayList arrayList = (ArrayList) y8cVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(t8cVar);
                if (arrayList.isEmpty()) {
                    y8cVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = y8cVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = t8cVar.b;
        tL_messages_translateRichMessage.to_lang = y8c.D(t8cVar.d);
        int sendRequest = y8cVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new za7(y8cVar, t8cVar, j, (byte) 21));
        synchronized (y8cVar) {
            t8cVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        y8c y8cVar = (y8c) this.c;
        long j = this.b;
        s8c s8cVar = (s8c) this.d;
        synchronized (y8cVar) {
            ArrayList arrayList = (ArrayList) y8cVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(s8cVar);
                if (arrayList.isEmpty()) {
                    y8cVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = s8cVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            v8c v8cVar = (v8c) pair.first;
            v8c v8cVar2 = (v8c) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = v8cVar.a;
            if (tL_textWithEntities != null && (v8cVar2 == null || v8cVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = v8cVar.b.size();
            if (v8cVar2 == null) {
                size = 0;
            } else {
                size = v8cVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = v8cVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = v8cVar.c;
            if (tL_textWithEntities2 != null && (v8cVar2 == null || v8cVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = y8c.D(s8cVar.e);
        int sendRequest = y8cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new za7(y8cVar, s8cVar, j, (byte) 20));
        synchronized (y8cVar) {
            s8cVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                z9b z9bVar = (z9b) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = z9bVar.a;
                z9bVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    ef7.s1(i).j4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    z9bVar.i.k(ig3.n(peerStories.peer), peerStories);
                    if (X1 != null && (z9bVar.N(X1) || X1.self)) {
                        z9bVar.f(peerStories);
                        kab kabVar = z9bVar.k;
                        kabVar.b.a.c(new jab(kabVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = tn8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    ed4.b(o.toString());
                    lq7.f(i).k(328, new Object[0]);
                    return;
                }
                return;
            case 1:
                y9b y9bVar = (y9b) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                z9b z9bVar2 = y9bVar.N;
                nr3 nr3Var = z9bVar2.w;
                y9bVar.d = true;
                zbb zbbVar = y9bVar.c;
                if (zbbVar.w) {
                    nr3Var.b(zbbVar);
                }
                zbbVar.w = false;
                zbbVar.x = null;
                if (!zbbVar.b0) {
                    ArrayList arrayList = nr3Var.b;
                    if (!zbbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            zbb zbbVar2 = (zbb) obj;
                            if (zbbVar2.g && zbbVar2.f == storyItem.id) {
                                arrayList2.add(zbbVar2);
                            }
                        }
                        nr3Var.c(arrayList2);
                        nr3Var.e(zbbVar);
                        zbbVar.b = Utilities.b.nextLong();
                        mr3 mr3Var = new mr3(zbbVar);
                        zbbVar.g = true;
                        mr3Var.G = true;
                        zbbVar.e = j3;
                        mr3Var.I = j3;
                        int i3 = storyItem.id;
                        zbbVar.f = i3;
                        mr3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        zbbVar.J = j4;
                        mr3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            zbbVar.H = j5;
                            mr3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                zbbVar.I = j6;
                                mr3Var.K = j6;
                            }
                        }
                        arrayList.remove(zbbVar);
                        arrayList.add(0, zbbVar);
                        nr3Var.a(mr3Var);
                    }
                }
                if (!y9bVar.b) {
                    z9bVar2.R = false;
                    z9bVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((kab) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                uh7 uh7Var = ((kab) this.c).b;
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    uh7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                ef7.s1(((oab) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((pdb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                p2c p2cVar = (p2c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                p2cVar.c.put(j9, 0);
                ArrayList l = p2cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    p2cVar.d.put(j9, 1);
                    p2cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                p2cVar.getNotificationCenter().k(323, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                p2c p2cVar2 = (p2c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                p2cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    p2cVar2.f.k(j10, arrayList4);
                    p2cVar2.h.put(j10, System.currentTimeMillis());
                    p2cVar2.getNotificationCenter().k(323, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                p2c p2cVar3 = (p2c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                ik6 ik6Var = p2cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    ik6 ik6Var2 = (ik6) p2cVar3.b.f(j11);
                    if (ik6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) ik6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            ik6Var.l(p2c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            ik6Var.k(p2c.p(i5, j11), tL_forumTopic2);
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
                    p2cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    p2cVar3.v(j11, arrayList6, null);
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
                String str = egc.a;
                d74 d74Var = ((y64) ((ujc) ((gbb) this.c).c)).a;
                qa3 qa3Var = d74Var.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 26, new x72(U, obj2, j12));
                if (d74Var.T == obj2) {
                    d74Var.m.e(26, new js3((byte) 19));
                    return;
                }
                return;
            default:
                a3d a3dVar = (a3d) this.c;
                z2d z2dVar = (z2d) this.d;
                long j13 = this.b;
                if (((z2d) a3dVar.c) == z2dVar) {
                    x2d x2dVar = (x2d) a3dVar.e;
                    if (x2dVar != null) {
                        hl.r(x2dVar);
                        a3dVar.e = null;
                    }
                    synchronized (e3d.y) {
                        e3d e3dVar = e3d.A;
                        if (e3dVar != null) {
                            e3dVar.q();
                            e3d.A = null;
                        }
                    }
                    a3dVar.c = null;
                    z2dVar.c.run(j13);
                    a3dVar.L();
                    return;
                }
                return;
        }
    }

    public g9b(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
