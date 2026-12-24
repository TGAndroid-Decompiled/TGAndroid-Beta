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
public final class pe9 extends FrameLayout {
    public ne9 E;
    public oe9 F;
    public oe9 G;
    public me9 H;
    public final ArrayList I;
    public final ArrayList J;
    public ab7 K;
    public final k0c L;
    public int a;
    public final int b;
    public final fc7 c;
    public final TLRPC.Reaction d;
    public final he9 e;
    public final ie9 f;
    public final ke9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public pe9(Context context, k0c k0cVar, int i, fc7 fc7Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(context);
        TLRPC.Reaction reaction;
        int i2;
        int i3;
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.I = arrayList;
        this.J = new ArrayList();
        this.b = i;
        this.c = fc7Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.L = k0cVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        he9 he9Var = new he9(this, context, k0cVar);
        this.e = he9Var;
        cc6 cc6Var = new cc6();
        he9Var.setLayoutManager(cc6Var);
        if (Build.VERSION.SDK_INT >= 29) {
            he9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(p0c.v0(null, p0c.c6, false)));
        }
        ie9 ie9Var = new ie9(this, i, context, k0cVar, z);
        this.f = ie9Var;
        he9Var.setAdapter(ie9Var);
        he9Var.setOnItemClickListener(new fe9(this, (byte) 0));
        he9Var.setOnItemLongClickListener(new e78(this, (byte) 29));
        he9Var.l(new je9(this, cc6Var));
        he9Var.setVerticalScrollBarEnabled(true);
        he9Var.setAlpha(0.0f);
        addView(he9Var, n6f.c(-1.0f, -1));
        ke9 ke9Var = new ke9(this, context, k0cVar);
        this.h = ke9Var;
        ke9Var.e(p0c.A8, p0c.c6, -1);
        ke9Var.setIsSingleCell(true);
        ke9Var.setItemsCount(this.a);
        addView(ke9Var, n6f.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !pk7.u1(i).P3()) {
            arrayList.clear();
            arrayList.add(vf9.d(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        ke9Var.setViewType(i3);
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
            pk7.u1(i).m4(tL_messages_messageReactionsList.users, false);
            pk7.u1(i).f4(tL_messages_messageReactionsList.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = tL_messages_messageReactionsList.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
                long F1 = fc7.F1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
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
                vf9 d = vf9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
                if (d.g != 0) {
                    hashSet.add(d);
                }
                arrayList2.add(tL_messages_messageReactionsList.reactions.get(i2));
                longSparseArray.put(F1, arrayList2);
                i2++;
            }
            if (this.d == null) {
                ArrayList arrayList3 = this.I;
                arrayList3.clear();
                arrayList3.addAll(hashSet);
                e();
            }
            Collections.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(a73.f);
                duration.addUpdateListener(new s39(this, (byte) 7));
                duration.addListener(new o29(this, (byte) 4));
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
        pk7 u1 = pk7.u1(i);
        TLMethod_messages_getMessageReactionsList tLMethod_messages_getMessageReactionsList = new TLMethod_messages_getMessageReactionsList();
        fc7 fc7Var = this.c;
        tLMethod_messages_getMessageReactionsList.peer = u1.l1(fc7.E0(fc7Var.k));
        tLMethod_messages_getMessageReactionsList.id = fc7Var.i1();
        tLMethod_messages_getMessageReactionsList.limit = getLoadCount();
        tLMethod_messages_getMessageReactionsList.reaction = this.d;
        tLMethod_messages_getMessageReactionsList.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReactionsList, new ef5(this, (byte) 24), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                be9 be9Var = (be9) it.next();
                TLObject tLObject = be9Var.a;
                if (be9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && fc7.F1(messagePeerReaction.peer_id) == be9Var.b) {
                                messagePeerReaction.date = be9Var.c;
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
            be9 be9Var2 = (be9) it2.next();
            long j = be9Var2.b;
            TLObject tLObject2 = be9Var2.a;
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
                tL_messagePeerReaction.date = be9Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(fc7.F1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 11)));
        this.f.f();
        f();
    }

    public final void e() {
        int i;
        ArrayList arrayList = this.J;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.I;
            int size = arrayList3.size();
            i = this.b;
            if (i2 >= size) {
                break;
            }
            TLRPC.InputStickerSet m1 = fc7.m1(qm.e(i, ((vf9) arrayList3.get(i2)).g));
            if (m1 != null && !hashSet.contains(Long.valueOf(m1.id))) {
                arrayList2.add(m1);
                hashSet.add(Long.valueOf(m1.id));
            }
            i2++;
        }
        if (pk7.u1(i).P3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        ab7 ab7Var = new ab7(this.b, 1, this.L, getContext(), arrayList2);
        this.K = ab7Var;
        ab7Var.L = false;
    }

    public final void f() {
        if (this.E != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = bm.M(size * 50);
            ab7 ab7Var = this.K;
            if (ab7Var != null) {
                M = nu9.w(8.0f, ab7Var.getMeasuredHeight(), M);
            }
            he9 he9Var = this.e;
            if (he9Var.getMeasuredHeight() != 0) {
                M = Math.min(he9Var.getMeasuredHeight(), M);
            }
            this.E.i(this, M);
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
