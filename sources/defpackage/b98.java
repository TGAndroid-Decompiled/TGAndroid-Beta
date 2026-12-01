package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class b98 implements ed, i51 {
    public final byte a;
    public final xa8 b;

    public b98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.J0();
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                wa8 wa8Var = xa8Var.E1;
                TLRPC.ChatFull chatFull2 = null;
                if (wa8Var.f && (storyItem = wa8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        dd6 dd6Var = dd6.N;
                        if (dd6Var != null && dd6Var.i(inputGroupCall)) {
                            dd6.N.h();
                            if (dd6.N != null) {
                                dd6.N = null;
                                nr7.f(xa8Var.s2).k(176, Long.valueOf(dd6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = wa8Var.a;
                if (storyItem2 instanceof pab) {
                    qab qabVar = ((pab) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    qabVar.getClass();
                    qabVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    xa8 xa8Var2 = wa8Var.k;
                    dbb dbbVar = xa8Var2.I1;
                    long j = xa8Var2.r1;
                    gl6 gl6Var = dbbVar.i;
                    int i2 = dbbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) gl6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = fg7.s1(i2).Y1(j);
                                if (Y1 != null) {
                                    userFull = Y1;
                                    peerStories = Y1.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    userFull = Y1;
                                    peerStories = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull N0 = fg7.s1(i2).N0(-j);
                                if (N0 != null) {
                                    chatFull = N0;
                                    peerStories = N0.stories;
                                    userFull = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = N0;
                                    peerStories = chatFull4;
                                    userFull = chatFull4;
                                }
                            }
                            if (peerStories != null) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < peerStories.stories.size()) {
                                        if (peerStories.stories.get(i4).id == storyItem2.id) {
                                            peerStories.stories.remove(i4);
                                            if (peerStories.stories.size() == 0) {
                                                if (!dbbVar.L(j)) {
                                                    gl6Var.l(j);
                                                    dbbVar.g.remove(peerStories);
                                                    dbbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
                                                    if (M0 != null) {
                                                        M0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (chatFull != null) {
                                vi7.a0(i2).P1(chatFull, false);
                            }
                            if (userFull != 0) {
                                vi7.a0(i2).l2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = fg7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new hab(dbbVar, (byte) 3));
                        obb obbVar = dbbVar.k;
                        obbVar.b.a.c(new mbb(obbVar, j, storyItem2.id, (byte) 0));
                        nr7.f(i2).k(328, new Object[0]);
                        fg7.s1(i2).B();
                        dbbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    cbb cbbVar = wa8Var.b;
                    if (cbbVar != null) {
                        cbbVar.a();
                    }
                }
                xa8Var.h1();
                if (xa8Var.A1 && xa8Var.q1 == 0) {
                    ((ehb) xa8Var.G1).j();
                    return;
                }
                int i5 = xa8Var.z1;
                int i6 = xa8Var.q1;
                if (i5 >= i6) {
                    xa8Var.z1 = i6 - 1;
                } else if (i5 < 0) {
                    xa8Var.z1 = 0;
                }
                xa8Var.c1(false);
                nhb nhbVar = xa8Var.z0;
                if (nhbVar != null) {
                    nhbVar.m();
                    return;
                }
                return;
            default:
                p98 p98Var = xa8Var.R1;
                if (p98Var != null) {
                    p98Var.H();
                    return;
                }
                return;
        }
    }
}
