package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
public final class cm8 extends ma9 {
    public final Context r;
    public final gm8 s;

    public cm8(gm8 gm8Var, Context context) {
        this.s = gm8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        fm8 fm8Var = (fm8) this.s.w1.get(i - 1);
        int b = fm8Var.b() + 1;
        if (TextUtils.isEmpty(fm8Var.c) && !fm8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.w1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((fm8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(ig3.n(((TLRPC.MessagePeerVote) ((fm8) arrayList.get(i4)).b.get(i3)).peer))));
        }
        return -182734;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        if (i2 - 1 < ((fm8) this.s.w1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.w1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        gm8 gm8Var = this.s;
        TLRPC.Poll poll = gm8Var.s1;
        a77 a77Var = gm8Var.r1;
        if (view == null) {
            view = new bm8(this, this.r);
        }
        em8 em8Var = (em8) view;
        if (i == 0) {
            em8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        fm8 fm8Var = (fm8) gm8Var.w1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, fm8Var.d) && ((dm8) gm8Var.v1.get(fm8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (a77Var != null && a77Var.L2 && (message = a77Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= a77Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) a77Var.k.translatedPoll.b.get(i2);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i2++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                em8Var.a(str, arrayList, gm8Var.F0(fm8Var.d), fm8Var.a, fm8Var.a(), false);
                em8Var.setTag(2131296587, fm8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ub9 ub9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ub9 ub9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        gm8 gm8Var = this.s;
        TLRPC.Poll poll = gm8Var.s1;
        ArrayList arrayList2 = gm8Var.w1;
        a77 a77Var = gm8Var.r1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                fm8 fm8Var = (fm8) arrayList2.get(i - 1);
                ((pob) view).o(2131230874, xd6.G(fm8Var.a - fm8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        em8 em8Var = (em8) view;
        fm8 fm8Var2 = (fm8) arrayList2.get(i - 1);
        ArrayList arrayList3 = fm8Var2.b;
        byte[] bArr = fm8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((dm8) gm8Var.v1.get(fm8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (a77Var != null && a77Var.L2 && (message = a77Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= a77Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) a77Var.k.translatedPoll.b.get(i4);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i4++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                em8Var.a(str, arrayList, gm8Var.F0(bArr), fm8Var2.a, fm8Var2.a(), false);
                em8Var.setTag(2131296587, fm8Var2);
                return;
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        pob pobVar;
        gm8 gm8Var = this.s;
        View view = gm8Var.x1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    pob pobVar2 = new pob(23, context, true);
                    pobVar2.setOffsetFromImage(65);
                    vsb.h(xrb.h5, gm8Var.J0, pobVar2);
                    pobVar2.g(xrb.N6, xrb.q6);
                    pobVar = pobVar2;
                } else {
                    View bm8Var = new bm8(this, context);
                    bm8Var.setTag(-33024);
                    pobVar = bm8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                pobVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    pobVar = view;
                }
            }
        } else {
            pobVar = new PollVotesAlert$UserCell(gm8Var, context);
        }
        return new ub9(pobVar);
    }

    @Override
    public final void y(ub9 ub9Var) {
        boolean z;
        if (ub9Var.f == 0) {
            int b = ub9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) ub9Var.a;
            gm8 gm8Var = this.s;
            fm8 fm8Var = (fm8) gm8Var.w1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) fm8Var.b.get(Q);
            TLObject b2 = ef7.s1(gm8Var.a).b2(ig3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == fm8Var.b() - 1 && TextUtils.isEmpty(fm8Var.c) && !fm8Var.e) {
                z = false;
            } else {
                z = true;
            }
            de0 de0Var = pollVotesAlert$UserCell.a;
            xpa xpaVar = pollVotesAlert$UserCell.b;
            if (b2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) b2;
                pollVotesAlert$UserCell.n = null;
            } else if (b2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) b2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(xd6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(xd6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                xpaVar.l("", false);
                de0Var.setImageDrawable(null);
            } else {
                rb0 rb0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    rb0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        rb0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = jfc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = b00.f(xpaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = b00.f(xpaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                xpaVar.l(pollVotesAlert$UserCell.r, false);
                w5b w5bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = xrb.z9;
                gm8 gm8Var2 = pollVotesAlert$UserCell.F;
                qm qmVar = gm8.L1;
                xpaVar.i(w5bVar.b(user3, chat3, xrb.v0(i2, gm8Var2.J0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    de0Var.g(chat4, rb0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        de0Var.g(user4, rb0Var);
                    } else {
                        de0Var.setImageDrawable(rb0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(de0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(xpaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, gm8.L1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
