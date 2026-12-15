package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jd8 implements vd, i61 {
    public final byte a;
    public final ef8 b;

    public jd8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override
    public final void g(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void o(de deVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                df8 df8Var = ef8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (df8Var.f && (storyItem = df8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        pg6 pg6Var = pg6.N;
                        if (pg6Var != null && pg6Var.i(inputGroupCall)) {
                            pg6.N.h();
                            if (pg6.N != null) {
                                pg6.N = null;
                                rv7.f(ef8Var.d2).k(178, Long.valueOf(pg6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = df8Var.a;
                if (storyItem2 instanceof nfb) {
                    ofb ofbVar = ((nfb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    ofbVar.getClass();
                    ofbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ef8 ef8Var2 = df8Var.k;
                    bgb bgbVar = ef8Var2.t1;
                    long j = ef8Var2.c1;
                    to6 to6Var = bgbVar.i;
                    int i2 = bgbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) to6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = lj7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = lj7.s1(i2).N0(-j);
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
                                                if (!bgbVar.L(j)) {
                                                    to6Var.l(j);
                                                    bgbVar.g.remove(peerStories);
                                                    bgbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-j));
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
                                zl7.a0(i2).S1(chatFull, false);
                            }
                            if (userFull != 0) {
                                zl7.a0(i2).p2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = lj7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new ffb(bgbVar, (byte) 3));
                        mgb mgbVar = bgbVar.k;
                        mgbVar.b.a.b(new kgb(mgbVar, j, storyItem2.id, (byte) 0));
                        rv7.f(i2).k(330, new Object[0]);
                        lj7.s1(i2).B();
                        bgbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    agb agbVar = df8Var.b;
                    if (agbVar != null) {
                        agbVar.a();
                    }
                }
                ef8Var.b1();
                if (ef8Var.l1 && ef8Var.b1 == 0) {
                    ((emb) ef8Var.r1).j();
                    return;
                }
                int i5 = ef8Var.k1;
                int i6 = ef8Var.b1;
                if (i5 >= i6) {
                    ef8Var.k1 = i6 - 1;
                } else if (i5 < 0) {
                    ef8Var.k1 = 0;
                }
                ef8Var.W0(false);
                nmb nmbVar = ef8Var.k0;
                if (nmbVar != null) {
                    nmbVar.m();
                    return;
                }
                return;
            default:
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null) {
                    xd8Var.H();
                    return;
                }
                return;
        }
    }
}
