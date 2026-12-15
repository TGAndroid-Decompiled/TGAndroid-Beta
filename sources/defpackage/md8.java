package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class md8 implements vd, i61 {
    public final byte a;
    public final hf8 b;

    public md8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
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
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                gf8 gf8Var = hf8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (gf8Var.f && (storyItem = gf8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        sg6 sg6Var = sg6.N;
                        if (sg6Var != null && sg6Var.i(inputGroupCall)) {
                            sg6.N.h();
                            if (sg6.N != null) {
                                sg6.N = null;
                                uv7.f(hf8Var.d2).k(178, Long.valueOf(sg6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = gf8Var.a;
                if (storyItem2 instanceof qfb) {
                    rfb rfbVar = ((qfb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    rfbVar.getClass();
                    rfbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    hf8 hf8Var2 = gf8Var.k;
                    egb egbVar = hf8Var2.t1;
                    long j = hf8Var2.c1;
                    wo6 wo6Var = egbVar.i;
                    int i2 = egbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) wo6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = oj7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = oj7.s1(i2).N0(-j);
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
                                                if (!egbVar.L(j)) {
                                                    wo6Var.l(j);
                                                    egbVar.g.remove(peerStories);
                                                    egbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j));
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
                                cm7.a0(i2).S1(chatFull, false);
                            }
                            if (userFull != 0) {
                                cm7.a0(i2).p2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = oj7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new ifb(egbVar, (byte) 3));
                        pgb pgbVar = egbVar.k;
                        pgbVar.b.a.b(new ngb(pgbVar, j, storyItem2.id, (byte) 0));
                        uv7.f(i2).k(330, new Object[0]);
                        oj7.s1(i2).B();
                        egbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    dgb dgbVar = gf8Var.b;
                    if (dgbVar != null) {
                        dgbVar.a();
                    }
                }
                hf8Var.b1();
                if (hf8Var.l1 && hf8Var.b1 == 0) {
                    ((jmb) hf8Var.r1).j();
                    return;
                }
                int i5 = hf8Var.k1;
                int i6 = hf8Var.b1;
                if (i5 >= i6) {
                    hf8Var.k1 = i6 - 1;
                } else if (i5 < 0) {
                    hf8Var.k1 = 0;
                }
                hf8Var.W0(false);
                smb smbVar = hf8Var.k0;
                if (smbVar != null) {
                    smbVar.m();
                    return;
                }
                return;
            default:
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null) {
                    ae8Var.H();
                    return;
                }
                return;
        }
    }
}
