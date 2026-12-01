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
public final class hn8 extends ob9 {
    public final Context r;
    public final ln8 s;

    public hn8(ln8 ln8Var, Context context) {
        this.s = ln8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        kn8 kn8Var = (kn8) this.s.s1.get(i - 1);
        int b = kn8Var.b() + 1;
        if (TextUtils.isEmpty(kn8Var.c) && !kn8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((kn8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(bh3.n(((TLRPC.MessagePeerVote) ((kn8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((kn8) this.s.s1.get(i - 1)).b()) {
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
        ln8 ln8Var = this.s;
        TLRPC.Poll poll = ln8Var.o1;
        a87 a87Var = ln8Var.n1;
        if (view == null) {
            view = new gn8(this, this.r);
        }
        jn8 jn8Var = (jn8) view;
        if (i == 0) {
            jn8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        kn8 kn8Var = (kn8) ln8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, kn8Var.d) && ((in8) ln8Var.r1.get(kn8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (a87Var != null && a87Var.L2 && (message = a87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= a87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) a87Var.k.translatedPoll.b.get(i2);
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
                jn8Var.a(str, arrayList, ln8Var.z0(kn8Var.d), kn8Var.a, kn8Var.a(), false);
                jn8Var.setTag(2131296587, kn8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, yc9 yc9Var) {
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
    public final void W(int i, int i2, yc9 yc9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        ln8 ln8Var = this.s;
        TLRPC.Poll poll = ln8Var.o1;
        ArrayList arrayList2 = ln8Var.s1;
        a87 a87Var = ln8Var.n1;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                kn8 kn8Var = (kn8) arrayList2.get(i - 1);
                ((vpb) view).o(2131230874, ve6.G(kn8Var.a - kn8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        jn8 jn8Var = (jn8) view;
        kn8 kn8Var2 = (kn8) arrayList2.get(i - 1);
        ArrayList arrayList3 = kn8Var2.b;
        byte[] bArr = kn8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((in8) ln8Var.r1.get(kn8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (a87Var != null && a87Var.L2 && (message = a87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= a87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) a87Var.k.translatedPoll.b.get(i4);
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
                jn8Var.a(str, arrayList, ln8Var.z0(bArr), kn8Var2.a, kn8Var2.a(), false);
                jn8Var.setTag(2131296587, kn8Var2);
                return;
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        vpb vpbVar;
        ln8 ln8Var = this.s;
        View view = ln8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    vpb vpbVar2 = new vpb(23, context, true);
                    vpbVar2.setOffsetFromImage(65);
                    aub.h(ctb.h5, ln8Var.H0, vpbVar2);
                    vpbVar2.g(ctb.N6, ctb.q6);
                    vpbVar = vpbVar2;
                } else {
                    View gn8Var = new gn8(this, context);
                    gn8Var.setTag(-33024);
                    vpbVar = gn8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                vpbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    vpbVar = view;
                }
            }
        } else {
            vpbVar = new PollVotesAlert$UserCell(ln8Var, context);
        }
        return new yc9(vpbVar);
    }

    @Override
    public final void y(yc9 yc9Var) {
        boolean z;
        if (yc9Var.f == 0) {
            int b = yc9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) yc9Var.a;
            ln8 ln8Var = this.s;
            kn8 kn8Var = (kn8) ln8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) kn8Var.b.get(Q);
            TLObject b2 = fg7.s1(ln8Var.a).b2(bh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == kn8Var.b() - 1 && TextUtils.isEmpty(kn8Var.c) && !kn8Var.e) {
                z = false;
            } else {
                z = true;
            }
            ne0 ne0Var = pollVotesAlert$UserCell.a;
            dra draVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(ve6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(ve6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                draVar.l("", false);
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
                    String r = ogc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = m00.f(draVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = m00.f(draVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                draVar.l(pollVotesAlert$UserCell.r, false);
                b7b b7bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = ctb.z9;
                ln8 ln8Var2 = pollVotesAlert$UserCell.F;
                pm pmVar = ln8.H1;
                draVar.i(b7bVar.b(user3, chat3, ctb.v0(i2, ln8Var2.H0), false));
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
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(draVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, ln8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
