package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ipb implements RequestDelegate {
    public final byte a;
    public final mpb b;

    public ipb(mpb mpbVar, byte b) {
        this.a = b;
        this.b = mpbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        mn7 mn7Var;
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
                mpb mpbVar = this.b;
                long j = mpbVar.N;
                String str = mpbVar.f;
                boolean z4 = mpbVar.b;
                urb urbVar = mpbVar.c;
                int i7 = mpbVar.Q.a;
                ntb ntbVar = null;
                if (tLObject instanceof TLRPC.Updates) {
                    mpbVar.M = false;
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (urbVar.b0) {
                        kq7.w1(i7).f4(updates, false);
                        an.h3(new jpb(mpbVar, (byte) 1));
                        return;
                    }
                    int i8 = 0;
                    int i9 = 0;
                    TL_stories.StoryItem storyItem = null;
                    while (i8 < updates.updates.size()) {
                        if (updates.updates.get(i8) instanceof jfc) {
                            TL_stories.StoryItem storyItem2 = ((jfc) updates.updates.get(i8)).story;
                            storyItem2.attachPath = mpbVar.e;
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
                        if (updates.updates.get(i8) instanceof kfc) {
                            kfc kfcVar = (kfc) updates.updates.get(i8);
                            if (storyItem == null) {
                                storyItem = new TL_stories.TL_storyItem();
                                int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                storyItem.date = currentTime;
                                int i11 = urbVar.I0;
                                if (i11 == Integer.MAX_VALUE) {
                                    i11 = 86400;
                                }
                                storyItem.expire_date = currentTime + i11;
                                storyItem.parsedPrivacy = ntbVar;
                                ArrayList arrayList2 = urbVar.F0;
                                ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList2.get(i12);
                                    int i13 = i8;
                                    if (inputPrivacyRule != null) {
                                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                                            arrayList3.add(new TLRPC.TL_privacyValueAllowAll());
                                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                                            arrayList3.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                                            arrayList3.add(new TLRPC.TL_privacyValueAllowContacts());
                                        } else {
                                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                                z3 = z4;
                                                i4 = i9;
                                                int i14 = 0;
                                                while (i14 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                                    i14 = kuf.f(i14, 1, tL_inputPrivacyValueDisallowUsers.users.get(i14).user_id, tL_privacyValueDisallowUsers.users);
                                                    i7 = i7;
                                                    arrayList2 = arrayList2;
                                                    i12 = i12;
                                                }
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                arrayList3.add(tL_privacyValueDisallowUsers);
                                            } else {
                                                z3 = z4;
                                                i4 = i9;
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                                    for (int i15 = 0; i15 < tL_inputPrivacyValueAllowUsers.users.size(); i15 = kuf.f(i15, 1, tL_inputPrivacyValueAllowUsers.users.get(i15).user_id, tL_privacyValueAllowUsers.users)) {
                                                    }
                                                    arrayList3.add(tL_privacyValueAllowUsers);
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
                                if (urbVar.I0 == Integer.MAX_VALUE) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                storyItem.pinned = z2;
                                storyItem.dialogId = mfe.h(i3).n;
                                storyItem.attachPath = mpbVar.e;
                                storyItem.firstFramePath = str;
                                storyItem.id = kfcVar.id;
                                storyItem.justUploaded = !z;
                                i8 = i + 1;
                                z4 = z;
                                i9 = i2;
                                i7 = i3;
                                ntbVar = null;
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
                        ntbVar = null;
                    }
                    boolean z5 = z4;
                    int i16 = i7;
                    if (mpbVar.w) {
                        fid fidVar = new fid();
                        fidVar.peer = kq7.w1(i16).n1(j);
                        fidVar.id.add(Integer.valueOf(i9));
                        ConnectionsManager.getInstance(i16).sendRequest(fidVar, new ipb(mpbVar, (byte) 1));
                    } else {
                        if ((i9 == 0 || z5) && storyItem != null) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.peer = kq7.w1(i16).C1(j);
                            tLObject2.story = storyItem;
                            an.h3(new jbb(mpbVar, (Object) tLObject2, (byte) 28));
                        }
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        if (messageMedia != null && storyItem.attachPath != null) {
                            if (messageMedia.document != null) {
                                hk4.I(i16).h0(storyItem.attachPath, storyItem.media.document);
                            } else {
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    hk4.I(i16).h0(storyItem.attachPath, hk4.y(photo.sizes, Integer.MAX_VALUE, false, null, false));
                                }
                            }
                        }
                        an.h3(new nya(mpbVar, j, storyItem, (byte) 6));
                        kq7.w1(i16).e4(updates.updates, updates.users, updates.chats, false, updates.date);
                    }
                } else if (tLObject instanceof q1c) {
                    mpbVar.P = (q1c) tLObject;
                } else if (tL_error != null && jl4.r(tL_error.text) && urbVar.c0 != null && (mn7Var = urbVar.d0) != null) {
                    mn7Var.a(new kpb(mpbVar, (byte) 0));
                    urbVar.d0 = null;
                    return;
                } else if (tL_error != null && !z4) {
                    an.h3(new jbb(mpbVar, tL_error, (byte) 29));
                }
                an.h3(new jpb(mpbVar, (byte) 1));
                return;
            default:
                an.h3(new pob(this.b.Q, (byte) 2));
                return;
        }
    }
}
