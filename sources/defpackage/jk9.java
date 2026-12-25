package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getMessageReactionsList;
public final class jk9 extends FrameLayout {
    public hk9 H;
    public ik9 I;
    public ik9 J;
    public gk9 K;
    public final ArrayList L;
    public final ArrayList M;
    public mg7 N;
    public final z6c O;
    public int a;
    public final int b;
    public final qh7 c;
    public final TLRPC.Reaction d;
    public final bk9 e;
    public final ck9 f;
    public final ek9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jk9(Context context, z6c z6cVar, int i, qh7 qh7Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(context);
        TLRPC.Reaction reaction;
        int i2;
        int i3;
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.L = arrayList;
        this.M = new ArrayList();
        this.b = i;
        this.c = qh7Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.O = z6cVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        bk9 bk9Var = new bk9(this, context, z6cVar);
        this.e = bk9Var;
        bi6 bi6Var = new bi6();
        bk9Var.setLayoutManager(bi6Var);
        if (Build.VERSION.SDK_INT >= 29) {
            bk9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(d7c.v0(null, d7c.c6, false)));
        }
        ck9 ck9Var = new ck9(this, i, context, z6cVar, z);
        this.f = ck9Var;
        bk9Var.setAdapter(ck9Var);
        bk9Var.setOnItemClickListener(new nf9(this, (byte) 1));
        bk9Var.setOnItemLongClickListener(new zj9(this, (byte) 0));
        bk9Var.l(new dk9(this, bi6Var));
        bk9Var.setVerticalScrollBarEnabled(true);
        bk9Var.setAlpha(0.0f);
        addView(bk9Var, eff.c(-1.0f, -1));
        ek9 ek9Var = new ek9(this, context, z6cVar);
        this.h = ek9Var;
        ek9Var.e(d7c.A8, d7c.c6, -1);
        ek9Var.setIsSingleCell(true);
        ek9Var.setItemsCount(this.a);
        addView(ek9Var, eff.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !cq7.w1(i).S3()) {
            arrayList.clear();
            arrayList.add(pl9.d(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        ek9Var.setViewType(i3);
    }

    public int getLoadCount() {
        if (this.d == null) {
            return 100;
        }
        return 50;
    }

    public final void b(TLObject tLObject) {
        ArrayList arrayList;
        if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
            TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
            int i = this.b;
            cq7.w1(i).p4(tL_messages_messageReactionsList.users, false);
            cq7.w1(i).i4(tL_messages_messageReactionsList.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = tL_messages_messageReactionsList.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
                long F1 = qh7.F1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
                LongSparseArray longSparseArray = this.r;
                ArrayList arrayList2 = (ArrayList) longSparseArray.get(F1);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    if (((TLRPC.MessagePeerReaction) arrayList2.get(i3)).reaction == null) {
                        arrayList2.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                pl9 d = pl9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
                if (d.g != 0) {
                    hashSet.add(d);
                }
                arrayList2.add(tL_messages_messageReactionsList.reactions.get(i2));
                longSparseArray.put(F1, arrayList2);
                i2++;
            }
            if (this.d == null) {
                ArrayList arrayList3 = this.L;
                arrayList3.clear();
                arrayList3.addAll(hashSet);
                e();
            }
            Collections.sort(arrayList, Comparator$CC.comparingInt(new jo((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(k93.f);
                duration.addUpdateListener(new j69(this, (byte) 10));
                duration.addListener(new k49(this, (byte) 6));
                duration.start();
                f();
                this.x = true;
            }
            String str = tL_messages_messageReactionsList.next_offset;
            this.s = str;
            if (str == null) {
                this.y = false;
            }
            this.w = false;
            return;
        }
        this.w = false;
    }

    public final void c() {
        this.w = true;
        int i = this.b;
        cq7 w1 = cq7.w1(i);
        TLMethod_messages_getMessageReactionsList tLMethod_messages_getMessageReactionsList = new TLMethod_messages_getMessageReactionsList();
        qh7 qh7Var = this.c;
        tLMethod_messages_getMessageReactionsList.peer = w1.n1(qh7.E0(qh7Var.k));
        tLMethod_messages_getMessageReactionsList.id = qh7Var.i1();
        tLMethod_messages_getMessageReactionsList.limit = getLoadCount();
        tLMethod_messages_getMessageReactionsList.reaction = this.d;
        tLMethod_messages_getMessageReactionsList.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReactionsList, new qk5(this, (byte) 24), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                vj9 vj9Var = (vj9) it.next();
                TLObject tLObject = vj9Var.a;
                if (vj9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && qh7.F1(messagePeerReaction.peer_id) == vj9Var.b) {
                                messagePeerReaction.date = vj9Var.c;
                                messagePeerReaction.dateIsSeen = true;
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            vj9 vj9Var2 = (vj9) it2.next();
            long j = vj9Var2.b;
            TLObject tLObject2 = vj9Var2.a;
            LongSparseArray longSparseArray = this.r;
            if (((ArrayList) longSparseArray.get(j)) == null) {
                TLRPC.TL_messagePeerReaction tL_messagePeerReaction = new TLRPC.TL_messagePeerReaction();
                tL_messagePeerReaction.reaction = null;
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    tL_messagePeerReaction.peer_id = tL_peerUser;
                    tL_peerUser.user_id = ((TLRPC.User) tLObject2).id;
                } else if (tLObject2 instanceof TLRPC.Chat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    tL_messagePeerReaction.peer_id = tL_peerChat;
                    tL_peerChat.chat_id = ((TLRPC.Chat) tLObject2).id;
                }
                tL_messagePeerReaction.date = vj9Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(qh7.F1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new jo((byte) 11)));
        this.f.f();
        f();
    }

    public final void e() {
        int i;
        ArrayList arrayList = this.M;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.L;
            int size = arrayList3.size();
            i = this.b;
            if (i2 >= size) {
                break;
            }
            TLRPC.InputStickerSet m1 = qh7.m1(rn.e(i, ((pl9) arrayList3.get(i2)).g));
            if (m1 != null && !hashSet.contains(Long.valueOf(m1.id))) {
                arrayList2.add(m1);
                hashSet.add(Long.valueOf(m1.id));
            }
            i2++;
        }
        if (cq7.w1(i).S3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        mg7 mg7Var = new mg7(this.b, 1, this.O, getContext(), arrayList2);
        this.N = mg7Var;
        mg7Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = cn.M(size * 50);
            mg7 mg7Var = this.N;
            if (mg7Var != null) {
                M = hd9.v(8.0f, mg7Var.getMeasuredHeight(), M);
            }
            bk9 bk9Var = this.e;
            if (bk9Var.getMeasuredHeight() != 0) {
                M = Math.min(bk9Var.getMeasuredHeight(), M);
            }
            this.H.k(this, M);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.x && !this.w) {
            c();
        }
    }

    public void setPredictiveCount(int i) {
        this.a = i;
        this.h.setItemsCount(i);
    }
}
