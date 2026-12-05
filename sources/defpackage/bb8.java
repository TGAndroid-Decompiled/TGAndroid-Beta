package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bb8 implements nd, v51 {
    public final byte a;
    public final wc8 b;

    public bb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.L0();
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                vc8 vc8Var = wc8Var.I1;
                TLRPC.ChatFull chatFull2 = null;
                if (vc8Var.f && (storyItem = vc8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        ie6 ie6Var = ie6.N;
                        if (ie6Var != null && ie6Var.i(inputGroupCall)) {
                            ie6.N.h();
                            if (ie6.N != null) {
                                ie6.N = null;
                                rt7.f(wc8Var.w2).k(178, Long.valueOf(ie6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = vc8Var.a;
                if (storyItem2 instanceof ycb) {
                    zcb zcbVar = ((ycb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    zcbVar.getClass();
                    zcbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    wc8 wc8Var2 = vc8Var.k;
                    mdb mdbVar = wc8Var2.M1;
                    long j = wc8Var2.v1;
                    lm6 lm6Var = mdbVar.i;
                    int i2 = mdbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) lm6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = kh7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = kh7.s1(i2).N0(-j);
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
                                                if (!mdbVar.L(j)) {
                                                    lm6Var.l(j);
                                                    mdbVar.g.remove(peerStories);
                                                    mdbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j));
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
                                ak7.a0(i2).Q1(chatFull, false);
                            }
                            if (userFull != 0) {
                                ak7.a0(i2).m2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = kh7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new qcb(mdbVar, (byte) 3));
                        ydb ydbVar = mdbVar.k;
                        ydbVar.b.a.b(new vdb(ydbVar, j, storyItem2.id, (byte) 0));
                        rt7.f(i2).k(330, new Object[0]);
                        kh7.s1(i2).B();
                        mdbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    ldb ldbVar = vc8Var.b;
                    if (ldbVar != null) {
                        ldbVar.a();
                    }
                }
                wc8Var.j1();
                if (wc8Var.E1 && wc8Var.u1 == 0) {
                    ((ljb) wc8Var.K1).j();
                    return;
                }
                int i5 = wc8Var.D1;
                int i6 = wc8Var.u1;
                if (i5 >= i6) {
                    wc8Var.D1 = i6 - 1;
                } else if (i5 < 0) {
                    wc8Var.D1 = 0;
                }
                wc8Var.e1(false);
                ujb ujbVar = wc8Var.D0;
                if (ujbVar != null) {
                    ujbVar.m();
                    return;
                }
                return;
            default:
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null) {
                    pb8Var.G();
                    return;
                }
                return;
        }
    }
}
