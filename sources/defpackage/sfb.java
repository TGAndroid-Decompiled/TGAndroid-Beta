package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class sfb implements RequestDelegate {
    public final byte a;
    public final wfb b;

    public sfb(wfb wfbVar, byte b) {
        this.a = b;
        this.b = wfbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b;
        wy6 wy6Var;
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        switch (this.a) {
            case 0:
                wfb wfbVar = this.b;
                long j = wfbVar.N;
                String str = wfbVar.f;
                boolean z4 = wfbVar.b;
                fib fibVar = wfbVar.c;
                int i7 = wfbVar.Q.a;
                vjb vjbVar = null;
                if (tLObject instanceof y1d) {
                    wfbVar.M = false;
                    y1d y1dVar = (y1d) tLObject;
                    if (fibVar.b0) {
                        mk7.w1(i7).d4(y1dVar, false);
                        nm.h3(new tfb(wfbVar, (byte) 1));
                        return;
                    }
                    int i8 = 0;
                    int i9 = 0;
                    TL_stories.StoryItem storyItem = null;
                    while (i8 < y1dVar.updates.size()) {
                        if (y1dVar.updates.get(i8) instanceof e1d) {
                            TL_stories.StoryItem storyItem2 = ((e1d) y1dVar.updates.get(i8)).story;
                            storyItem2.attachPath = wfbVar.e;
                            storyItem2.firstFramePath = str;
                            storyItem2.justUploaded = !z4;
                            int i10 = storyItem2.id;
                            if (storyItem == null) {
                                storyItem = storyItem2;
                            } else {
                                storyItem.media = storyItem2.media;
                            }
                            i9 = i10;
                        }
                        if (y1dVar.updates.get(i8) instanceof g1d) {
                            g1d g1dVar = (g1d) y1dVar.updates.get(i8);
                            if (storyItem == null) {
                                storyItem = new TL_stories.TL_storyItem();
                                int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                storyItem.date = currentTime;
                                int i11 = fibVar.I0;
                                if (i11 == Integer.MAX_VALUE) {
                                    i11 = 86400;
                                }
                                storyItem.expire_date = currentTime + i11;
                                storyItem.parsedPrivacy = vjbVar;
                                ArrayList arrayList2 = fibVar.F0;
                                ArrayList<cnc> arrayList3 = new ArrayList<>();
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    y8c y8cVar = (y8c) arrayList2.get(i12);
                                    int i13 = i8;
                                    if (y8cVar != null) {
                                        if (y8cVar instanceof z8c) {
                                            arrayList3.add(new TLObject());
                                        } else if (y8cVar instanceof c9c) {
                                            arrayList3.add(new TLObject());
                                        } else if (y8cVar instanceof d9c) {
                                            arrayList3.add(new TLObject());
                                        } else {
                                            if (y8cVar instanceof g9c) {
                                                g9c g9cVar = (g9c) y8cVar;
                                                onc oncVar = new onc();
                                                z3 = z4;
                                                i4 = i9;
                                                int i14 = 0;
                                                while (i14 < g9cVar.users.size()) {
                                                    i14 = zkg.f(i14, 1, g9cVar.users.get(i14).user_id, oncVar.users);
                                                    i7 = i7;
                                                    arrayList2 = arrayList2;
                                                    i12 = i12;
                                                }
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                arrayList3.add(oncVar);
                                            } else {
                                                z3 = z4;
                                                i4 = i9;
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                if (y8cVar instanceof e9c) {
                                                    e9c e9cVar = (e9c) y8cVar;
                                                    jnc jncVar = new jnc();
                                                    for (int i15 = 0; i15 < e9cVar.users.size(); i15 = zkg.f(i15, 1, e9cVar.users.get(i15).user_id, jncVar.users)) {
                                                    }
                                                    arrayList3.add(jncVar);
                                                }
                                            }
                                            i12 = i6 + 1;
                                            i8 = i13;
                                            z4 = z3;
                                            i9 = i4;
                                            i7 = i5;
                                            arrayList2 = arrayList;
                                        }
                                    }
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = i7;
                                    arrayList = arrayList2;
                                    i6 = i12;
                                    i12 = i6 + 1;
                                    i8 = i13;
                                    z4 = z3;
                                    i9 = i4;
                                    i7 = i5;
                                    arrayList2 = arrayList;
                                }
                                i = i8;
                                z = z4;
                                i2 = i9;
                                i3 = i7;
                                storyItem.privacy = arrayList3;
                                if (fibVar.I0 == Integer.MAX_VALUE) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                storyItem.pinned = z2;
                                storyItem.dialogId = t9f.h(i3).n;
                                storyItem.attachPath = wfbVar.e;
                                storyItem.firstFramePath = str;
                                storyItem.id = g1dVar.id;
                                storyItem.justUploaded = !z;
                                i8 = i + 1;
                                z4 = z;
                                i9 = i2;
                                i7 = i3;
                                vjbVar = null;
                            }
                        }
                        i = i8;
                        z = z4;
                        i2 = i9;
                        i3 = i7;
                        i8 = i + 1;
                        z4 = z;
                        i9 = i2;
                        i7 = i3;
                        vjbVar = null;
                    }
                    boolean z5 = z4;
                    int i16 = i7;
                    if (wfbVar.w) {
                        ade adeVar = new ade();
                        adeVar.peer = mk7.w1(i16).n1(j);
                        adeVar.id.add(Integer.valueOf(i9));
                        ConnectionsManager.getInstance(i16).sendRequest(adeVar, new sfb(wfbVar, (byte) 1));
                    } else {
                        if ((i9 == 0 || z5) && storyItem != null) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.peer = mk7.w1(i16).C1(j);
                            tLObject2.story = storyItem;
                            nm.h3(new ufb(wfbVar, tLObject2, (byte) 0));
                        }
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        if (messageMedia != null && storyItem.attachPath != null) {
                            if (messageMedia.document != null) {
                                pg4.I(i16).h0(storyItem.attachPath, storyItem.media.document);
                            } else {
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    pg4.I(i16).h0(storyItem.attachPath, pg4.y(photo.sizes, Integer.MAX_VALUE, false, null, false));
                                }
                            }
                        }
                        nm.h3(new l3a(wfbVar, j, storyItem, (byte) 7));
                        mk7.w1(i16).c4(y1dVar.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date);
                    }
                } else if (tLObject instanceof utb) {
                    wfbVar.P = (utb) tLObject;
                } else if (tL_error != null && rh4.r(tL_error.text) && fibVar.c0 != null && (wy6Var = fibVar.d0) != null) {
                    wy6Var.a(new vfb(wfbVar, (byte) 0));
                    fibVar.d0 = null;
                    return;
                } else if (tL_error != null && !z4) {
                    b = 1;
                    nm.h3(new ufb(wfbVar, tL_error, (byte) 1));
                    nm.h3(new tfb(wfbVar, b));
                    return;
                }
                b = 1;
                nm.h3(new tfb(wfbVar, b));
                return;
            default:
                nm.h3(new zeb(this.b.Q, (byte) 2));
                return;
        }
    }
}
