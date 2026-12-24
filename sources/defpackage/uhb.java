package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_stories_deleteStories;
public final class uhb implements RequestDelegate {
    public final byte a;
    public final xhb b;

    public uhb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        dv7 dv7Var;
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
                xhb xhbVar = this.b;
                long j = xhbVar.K;
                String str = xhbVar.f;
                boolean z4 = xhbVar.b;
                hkb hkbVar = xhbVar.c;
                int i7 = xhbVar.N.a;
                zlb zlbVar = null;
                if (tLObject instanceof TLRPC.Updates) {
                    xhbVar.J = false;
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (hkbVar.b0) {
                        pk7.u1(i7).b4(updates, false);
                        bm.g3(new vhb(xhbVar, (byte) 1));
                        return;
                    }
                    int i8 = 0;
                    int i9 = 0;
                    TL_stories.StoryItem storyItem = null;
                    while (i8 < updates.updates.size()) {
                        if (updates.updates.get(i8) instanceof TL_stories.TL_updateStory) {
                            TL_stories.StoryItem storyItem2 = ((TL_stories.TL_updateStory) updates.updates.get(i8)).story;
                            storyItem2.attachPath = xhbVar.e;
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
                        if (updates.updates.get(i8) instanceof TL_update.TL_updateStoryID) {
                            TL_update.TL_updateStoryID tL_updateStoryID = (TL_update.TL_updateStoryID) updates.updates.get(i8);
                            if (storyItem == null) {
                                storyItem = new TL_stories.TL_storyItem();
                                int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                storyItem.date = currentTime;
                                int i11 = hkbVar.I0;
                                if (i11 == Integer.MAX_VALUE) {
                                    i11 = 86400;
                                }
                                storyItem.expire_date = currentTime + i11;
                                storyItem.parsedPrivacy = zlbVar;
                                ArrayList arrayList2 = hkbVar.F0;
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
                                                    i14 = pdf.c(i14, 1, tL_inputPrivacyValueDisallowUsers.users.get(i14).user_id, tL_privacyValueDisallowUsers.users);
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
                                                    for (int i15 = 0; i15 < tL_inputPrivacyValueAllowUsers.users.size(); i15 = pdf.c(i15, 1, tL_inputPrivacyValueAllowUsers.users.get(i15).user_id, tL_privacyValueAllowUsers.users)) {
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
                                if (hkbVar.I0 == Integer.MAX_VALUE) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                storyItem.pinned = z2;
                                storyItem.dialogId = znc.h(i3).n;
                                storyItem.attachPath = xhbVar.e;
                                storyItem.firstFramePath = str;
                                storyItem.id = tL_updateStoryID.id;
                                storyItem.justUploaded = !z;
                                i8 = i + 1;
                                z4 = z;
                                i9 = i2;
                                i7 = i3;
                                zlbVar = null;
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
                        zlbVar = null;
                    }
                    boolean z5 = z4;
                    int i16 = i7;
                    if (xhbVar.w) {
                        TLMethod_stories_deleteStories tLMethod_stories_deleteStories = new TLMethod_stories_deleteStories();
                        tLMethod_stories_deleteStories.peer = pk7.u1(i16).l1(j);
                        tLMethod_stories_deleteStories.id.add(Integer.valueOf(i9));
                        ConnectionsManager.getInstance(i16).sendRequest(tLMethod_stories_deleteStories, new uhb(xhbVar, (byte) 1));
                    } else {
                        if ((i9 == 0 || z5) && storyItem != null) {
                            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
                            tL_updateStory.peer = pk7.u1(i16).A1(j);
                            tL_updateStory.story = storyItem;
                            bm.g3(new c7b(xhbVar, tL_updateStory, (byte) 16));
                        }
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        if (messageMedia != null && storyItem.attachPath != null) {
                            if (messageMedia.document != null) {
                                uf4.I(i16).h0(storyItem.attachPath, storyItem.media.document);
                            } else {
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    uf4.I(i16).h0(storyItem.attachPath, uf4.y(photo.sizes, Integer.MAX_VALUE, false, null, false));
                                }
                            }
                        }
                        bm.g3(new fhb(xhbVar, j, storyItem, (byte) 1));
                        pk7.u1(i16).a4(updates.updates, updates.users, updates.chats, false, updates.date);
                    }
                } else if (tLObject instanceof TL_bots.botPreviewMedia) {
                    xhbVar.M = (TL_bots.botPreviewMedia) tLObject;
                } else if (tL_error != null && vg4.r(tL_error.text) && hkbVar.c0 != null && (dv7Var = hkbVar.d0) != null) {
                    dv7Var.a(new whb(xhbVar, (byte) 0));
                    hkbVar.d0 = null;
                    return;
                } else if (tL_error != null && !z4) {
                    bm.g3(new c7b(xhbVar, tL_error, (byte) 17));
                }
                bm.g3(new vhb(xhbVar, (byte) 1));
                return;
            default:
                bm.g3(new bhb(this.b.N, (byte) 2));
                return;
        }
    }
}
