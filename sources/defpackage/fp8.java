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
public final class fp8 extends od9 {
    public final Context r;
    public final jp8 s;

    public fp8(jp8 jp8Var, Context context) {
        this.s = jp8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        ip8 ip8Var = (ip8) this.s.s1.get(i - 1);
        int b = ip8Var.b() + 1;
        if (TextUtils.isEmpty(ip8Var.c) && !ip8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((ip8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(uh3.n(((TLRPC.MessagePeerVote) ((ip8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((ip8) this.s.s1.get(i - 1)).b()) {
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
        jp8 jp8Var = this.s;
        TLRPC.Poll poll = jp8Var.o1;
        e97 e97Var = jp8Var.n1;
        if (view == null) {
            view = new ep8(this, this.r);
        }
        hp8 hp8Var = (hp8) view;
        if (i == 0) {
            hp8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        ip8 ip8Var = (ip8) jp8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, ip8Var.d) && ((gp8) jp8Var.r1.get(ip8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (e97Var != null && e97Var.L2 && (message = e97Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= e97Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) e97Var.k.translatedPoll.b.get(i2);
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
                hp8Var.a(str, arrayList, jp8Var.z0(ip8Var.d), ip8Var.a, ip8Var.a(), false);
                hp8Var.setTag(2131296587, ip8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ue9 ue9Var) {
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
    public final void W(int i, int i2, ue9 ue9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        jp8 jp8Var = this.s;
        TLRPC.Poll poll = jp8Var.o1;
        ArrayList arrayList2 = jp8Var.s1;
        e97 e97Var = jp8Var.n1;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ip8 ip8Var = (ip8) arrayList2.get(i - 1);
                ((dsb) view).o(2131230874, ag6.G(ip8Var.a - ip8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        hp8 hp8Var = (hp8) view;
        ip8 ip8Var2 = (ip8) arrayList2.get(i - 1);
        ArrayList arrayList3 = ip8Var2.b;
        byte[] bArr = ip8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((gp8) jp8Var.r1.get(ip8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (e97Var != null && e97Var.L2 && (message = e97Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= e97Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) e97Var.k.translatedPoll.b.get(i4);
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
                hp8Var.a(str, arrayList, jp8Var.z0(bArr), ip8Var2.a, ip8Var2.a(), false);
                hp8Var.setTag(2131296587, ip8Var2);
                return;
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        dsb dsbVar;
        jp8 jp8Var = this.s;
        View view = jp8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    dsb dsbVar2 = new dsb(23, context, true);
                    dsbVar2.setOffsetFromImage(65);
                    jwb.h(lvb.h5, jp8Var.H0, dsbVar2);
                    dsbVar2.g(lvb.N6, lvb.q6);
                    dsbVar = dsbVar2;
                } else {
                    View ep8Var = new ep8(this, context);
                    ep8Var.setTag(-33024);
                    dsbVar = ep8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                dsbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    dsbVar = view;
                }
            }
        } else {
            dsbVar = new PollVotesAlert$UserCell(jp8Var, context);
        }
        return new ue9(dsbVar);
    }

    @Override
    public final void y(ue9 ue9Var) {
        boolean z;
        if (ue9Var.f == 0) {
            int b = ue9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) ue9Var.a;
            jp8 jp8Var = this.s;
            ip8 ip8Var = (ip8) jp8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) ip8Var.b.get(Q);
            TLObject b2 = kh7.s1(jp8Var.a).b2(uh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == ip8Var.b() - 1 && TextUtils.isEmpty(ip8Var.c) && !ip8Var.e) {
                z = false;
            } else {
                z = true;
            }
            bf0 bf0Var = pollVotesAlert$UserCell.a;
            gta gtaVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(ag6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(ag6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                gtaVar.l("", false);
                bf0Var.setImageDrawable(null);
            } else {
                pc0 pc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    pc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        pc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = bjc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = a10.f(gtaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = a10.f(gtaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                gtaVar.l(pollVotesAlert$UserCell.r, false);
                i9b i9bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = lvb.z9;
                jp8 jp8Var2 = pollVotesAlert$UserCell.F;
                dn dnVar = jp8.H1;
                gtaVar.i(i9bVar.b(user3, chat3, lvb.v0(i2, jp8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    bf0Var.g(chat4, pc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        bf0Var.g(user4, pc0Var);
                    } else {
                        bf0Var.setImageDrawable(pc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(bf0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(gtaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, jp8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
