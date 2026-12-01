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
public final class in8 extends pb9 {
    public final Context r;
    public final mn8 s;

    public in8(mn8 mn8Var, Context context) {
        this.s = mn8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        ln8 ln8Var = (ln8) this.s.s1.get(i - 1);
        int b = ln8Var.b() + 1;
        if (TextUtils.isEmpty(ln8Var.c) && !ln8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((ln8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(bh3.n(((TLRPC.MessagePeerVote) ((ln8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((ln8) this.s.s1.get(i - 1)).b()) {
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
        mn8 mn8Var = this.s;
        TLRPC.Poll poll = mn8Var.o1;
        z77 z77Var = mn8Var.n1;
        if (view == null) {
            view = new hn8(this, this.r);
        }
        kn8 kn8Var = (kn8) view;
        if (i == 0) {
            kn8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        ln8 ln8Var = (ln8) mn8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, ln8Var.d) && ((jn8) mn8Var.r1.get(ln8Var)) != null) {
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
                kn8Var.a(str, arrayList, mn8Var.z0(ln8Var.d), ln8Var.a, ln8Var.a(), false);
                kn8Var.setTag(2131296587, ln8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, zc9 zc9Var) {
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
    public final void W(int i, int i2, zc9 zc9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        mn8 mn8Var = this.s;
        TLRPC.Poll poll = mn8Var.o1;
        ArrayList arrayList2 = mn8Var.s1;
        z77 z77Var = mn8Var.n1;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ln8 ln8Var = (ln8) arrayList2.get(i - 1);
                ((xpb) view).o(2131230874, ue6.G(ln8Var.a - ln8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        kn8 kn8Var = (kn8) view;
        ln8 ln8Var2 = (ln8) arrayList2.get(i - 1);
        ArrayList arrayList3 = ln8Var2.b;
        byte[] bArr = ln8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((jn8) mn8Var.r1.get(ln8Var2)) != null) {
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
                kn8Var.a(str, arrayList, mn8Var.z0(bArr), ln8Var2.a, ln8Var2.a(), false);
                kn8Var.setTag(2131296587, ln8Var2);
                return;
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        xpb xpbVar;
        mn8 mn8Var = this.s;
        View view = mn8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    xpb xpbVar2 = new xpb(23, context, true);
                    xpbVar2.setOffsetFromImage(65);
                    cub.h(etb.h5, mn8Var.H0, xpbVar2);
                    xpbVar2.g(etb.N6, etb.q6);
                    xpbVar = xpbVar2;
                } else {
                    View hn8Var = new hn8(this, context);
                    hn8Var.setTag(-33024);
                    xpbVar = hn8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                xpbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    xpbVar = view;
                }
            }
        } else {
            xpbVar = new PollVotesAlert$UserCell(mn8Var, context);
        }
        return new zc9(xpbVar);
    }

    @Override
    public final void y(zc9 zc9Var) {
        boolean z;
        if (zc9Var.f == 0) {
            int b = zc9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) zc9Var.a;
            mn8 mn8Var = this.s;
            ln8 ln8Var = (ln8) mn8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) ln8Var.b.get(Q);
            TLObject b2 = fg7.s1(mn8Var.a).b2(bh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == ln8Var.b() - 1 && TextUtils.isEmpty(ln8Var.c) && !ln8Var.e) {
                z = false;
            } else {
                z = true;
            }
            ne0 ne0Var = pollVotesAlert$UserCell.a;
            era eraVar = pollVotesAlert$UserCell.b;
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
                eraVar.l("", false);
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
                    String r = rgc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = m00.f(eraVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = m00.f(eraVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                eraVar.l(pollVotesAlert$UserCell.r, false);
                c7b c7bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = etb.z9;
                mn8 mn8Var2 = pollVotesAlert$UserCell.F;
                pm pmVar = mn8.H1;
                eraVar.i(c7bVar.b(user3, chat3, etb.v0(i2, mn8Var2.H0), false));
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
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(eraVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, mn8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
