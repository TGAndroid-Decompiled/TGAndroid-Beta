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
public final class en8 extends lb9 {
    public final Context r;
    public final in8 s;

    public en8(in8 in8Var, Context context) {
        this.s = in8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(qb9 qb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        hn8 hn8Var = (hn8) this.s.s1.get(i - 1);
        int b = hn8Var.b() + 1;
        if (TextUtils.isEmpty(hn8Var.c) && !hn8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.s1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((hn8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(bh3.n(((TLRPC.MessagePeerVote) ((hn8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((hn8) this.s.s1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        in8 in8Var = this.s;
        TLRPC.Poll poll = in8Var.o1;
        z77 z77Var = in8Var.n1;
        if (view == null) {
            view = new dn8(this, this.r);
        }
        gn8 gn8Var = (gn8) view;
        if (i == 0) {
            gn8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        hn8 hn8Var = (hn8) in8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, hn8Var.d) && ((fn8) in8Var.r1.get(hn8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (z77Var != null && z77Var.L2 && (message = z77Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= z77Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) z77Var.k.translatedPoll.b.get(i2);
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
                gn8Var.a(str, arrayList, in8Var.z0(hn8Var.d), hn8Var.a, hn8Var.a(), false);
                gn8Var.setTag(2131296587, hn8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vc9 vc9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vc9 vc9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        in8 in8Var = this.s;
        TLRPC.Poll poll = in8Var.o1;
        ArrayList arrayList2 = in8Var.s1;
        z77 z77Var = in8Var.n1;
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                hn8 hn8Var = (hn8) arrayList2.get(i - 1);
                ((spb) view).o(2131230874, ue6.G(hn8Var.a - hn8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        gn8 gn8Var = (gn8) view;
        hn8 hn8Var2 = (hn8) arrayList2.get(i - 1);
        ArrayList arrayList3 = hn8Var2.b;
        byte[] bArr = hn8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((fn8) in8Var.r1.get(hn8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (z77Var != null && z77Var.L2 && (message = z77Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= z77Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) z77Var.k.translatedPoll.b.get(i4);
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
                gn8Var.a(str, arrayList, in8Var.z0(bArr), hn8Var2.a, hn8Var2.a(), false);
                gn8Var.setTag(2131296587, hn8Var2);
                return;
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        spb spbVar;
        in8 in8Var = this.s;
        View view = in8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    spb spbVar2 = new spb(23, context, true);
                    spbVar2.setOffsetFromImage(65);
                    xtb.h(zsb.h5, in8Var.H0, spbVar2);
                    spbVar2.g(zsb.N6, zsb.q6);
                    spbVar = spbVar2;
                } else {
                    View dn8Var = new dn8(this, context);
                    dn8Var.setTag(-33024);
                    spbVar = dn8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                spbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    spbVar = view;
                }
            }
        } else {
            spbVar = new PollVotesAlert$UserCell(in8Var, context);
        }
        return new vc9(spbVar);
    }

    @Override
    public final void y(vc9 vc9Var) {
        boolean z;
        if (vc9Var.f == 0) {
            int b = vc9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) vc9Var.a;
            in8 in8Var = this.s;
            hn8 hn8Var = (hn8) in8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) hn8Var.b.get(Q);
            TLObject b2 = fg7.s1(in8Var.a).b2(bh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == hn8Var.b() - 1 && TextUtils.isEmpty(hn8Var.c) && !hn8Var.e) {
                z = false;
            } else {
                z = true;
            }
            ne0 ne0Var = pollVotesAlert$UserCell.a;
            ara araVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(ue6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(ue6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                araVar.l("", false);
                ne0Var.setImageDrawable(null);
            } else {
                bc0 bc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    bc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        bc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = lgc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = m00.f(araVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = m00.f(araVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                araVar.l(pollVotesAlert$UserCell.r, false);
                y6b y6bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = zsb.z9;
                in8 in8Var2 = pollVotesAlert$UserCell.F;
                pm pmVar = in8.H1;
                araVar.i(y6bVar.b(user3, chat3, zsb.v0(i2, in8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    ne0Var.g(chat4, bc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        ne0Var.g(user4, bc0Var);
                    } else {
                        ne0Var.setImageDrawable(bc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ne0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(araVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, in8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
