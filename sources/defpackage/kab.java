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
public final class kab implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public kab(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        dac dacVar = (dac) this.c;
        long j = this.b;
        y9c y9cVar = (y9c) this.d;
        synchronized (dacVar) {
            ArrayList arrayList = (ArrayList) dacVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(y9cVar);
                if (arrayList.isEmpty()) {
                    dacVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = dacVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = y9cVar.b;
        tL_messages_translateRichMessage.to_lang = dac.D(y9cVar.d);
        int sendRequest = dacVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new zb7(dacVar, y9cVar, j, (byte) 21));
        synchronized (dacVar) {
            y9cVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        dac dacVar = (dac) this.c;
        long j = this.b;
        x9c x9cVar = (x9c) this.d;
        synchronized (dacVar) {
            ArrayList arrayList = (ArrayList) dacVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(x9cVar);
                if (arrayList.isEmpty()) {
                    dacVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = x9cVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            aac aacVar = (aac) pair.first;
            aac aacVar2 = (aac) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = aacVar.a;
            if (tL_textWithEntities != null && (aacVar2 == null || aacVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = aacVar.b.size();
            if (aacVar2 == null) {
                size = 0;
            } else {
                size = aacVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = aacVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = aacVar.c;
            if (tL_textWithEntities2 != null && (aacVar2 == null || aacVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = dac.D(x9cVar.e);
        int sendRequest = dacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new zb7(dacVar, x9cVar, j, (byte) 20));
        synchronized (dacVar) {
            x9cVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                dbb dbbVar = (dbb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = dbbVar.a;
                dbbVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    fg7.s1(i).j4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    dbbVar.i.k(bh3.n(peerStories.peer), peerStories);
                    if (X1 != null && (dbbVar.N(X1) || X1.self)) {
                        dbbVar.f(peerStories);
                        obb obbVar = dbbVar.k;
                        obbVar.b.a.c(new nbb(obbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = yo8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    ae4.b(o.toString());
                    nr7.f(i).k(328, new Object[0]);
                    return;
                }
                return;
            case 1:
                cbb cbbVar = (cbb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                dbb dbbVar2 = cbbVar.N;
                is3 is3Var = dbbVar2.w;
                cbbVar.d = true;
                cdb cdbVar = cbbVar.c;
                if (cdbVar.w) {
                    is3Var.b(cdbVar);
                }
                cdbVar.w = false;
                cdbVar.x = null;
                if (!cdbVar.b0) {
                    ArrayList arrayList = is3Var.b;
                    if (!cdbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            cdb cdbVar2 = (cdb) obj;
                            if (cdbVar2.g && cdbVar2.f == storyItem.id) {
                                arrayList2.add(cdbVar2);
                            }
                        }
                        is3Var.c(arrayList2);
                        is3Var.e(cdbVar);
                        cdbVar.b = Utilities.b.nextLong();
                        hs3 hs3Var = new hs3(cdbVar);
                        cdbVar.g = true;
                        hs3Var.G = true;
                        cdbVar.e = j3;
                        hs3Var.I = j3;
                        int i3 = storyItem.id;
                        cdbVar.f = i3;
                        hs3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        cdbVar.J = j4;
                        hs3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            cdbVar.H = j5;
                            hs3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                cdbVar.I = j6;
                                hs3Var.K = j6;
                            }
                        }
                        arrayList.remove(cdbVar);
                        arrayList.add(0, cdbVar);
                        is3Var.a(hs3Var);
                    }
                }
                if (!cbbVar.b) {
                    dbbVar2.R = false;
                    dbbVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((obb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                vi7 vi7Var = ((obb) this.c).b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    vi7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                fg7.s1(((sbb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((teb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                v3c v3cVar = (v3c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                v3cVar.c.put(j9, 0);
                ArrayList l = v3cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    v3cVar.d.put(j9, 1);
                    v3cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                v3cVar.getNotificationCenter().k(323, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                v3c v3cVar2 = (v3c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                v3cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    v3cVar2.f.k(j10, arrayList4);
                    v3cVar2.h.put(j10, System.currentTimeMillis());
                    v3cVar2.getNotificationCenter().k(323, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                v3c v3cVar3 = (v3c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                gl6 gl6Var = v3cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    gl6 gl6Var2 = (gl6) v3cVar3.b.f(j11);
                    if (gl6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) gl6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            gl6Var.l(v3c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            gl6Var.k(v3c.p(i5, j11), tL_forumTopic2);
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
                    v3cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    v3cVar3.v(j11, arrayList6, null);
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
                String str = jhc.a;
                z74 z74Var = ((u74) ((zkc) ((whb) this.c).c)).a;
                kb3 kb3Var = z74Var.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 26, new r82(U, obj2, j12));
                if (z74Var.T == obj2) {
                    z74Var.m.e(26, new et3((byte) 19));
                    return;
                }
                return;
            default:
                d4d d4dVar = (d4d) this.c;
                c4d c4dVar = (c4d) this.d;
                long j13 = this.b;
                if (((c4d) d4dVar.c) == c4dVar) {
                    a4d a4dVar = (a4d) d4dVar.e;
                    if (a4dVar != null) {
                        gl.r(a4dVar);
                        d4dVar.e = null;
                    }
                    synchronized (h4d.y) {
                        h4d h4dVar = h4d.A;
                        if (h4dVar != null) {
                            h4dVar.q();
                            h4d.A = null;
                        }
                    }
                    d4dVar.c = null;
                    c4dVar.c.run(j13);
                    d4dVar.L();
                    return;
                }
                return;
        }
    }

    public kab(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
