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
public final class jl9 extends FrameLayout {
    public hl9 H;
    public il9 I;
    public il9 J;
    public gl9 K;
    public final ArrayList L;
    public final ArrayList M;
    public bh7 N;
    public final h8c O;
    public int a;
    public final int b;
    public final fi7 c;
    public final TLRPC.Reaction d;
    public final bl9 e;
    public final cl9 f;
    public final el9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jl9(Context context, h8c h8cVar, int i, fi7 fi7Var, TLRPC.ReactionCount reactionCount, boolean z) {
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
        this.c = fi7Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.O = h8cVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        bl9 bl9Var = new bl9(this, context, h8cVar);
        this.e = bl9Var;
        di6 di6Var = new di6();
        bl9Var.setLayoutManager(di6Var);
        if (Build.VERSION.SDK_INT >= 29) {
            bl9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(l8c.v0(null, l8c.c6, false)));
        }
        cl9 cl9Var = new cl9(this, i, context, h8cVar, z);
        this.f = cl9Var;
        bl9Var.setAdapter(cl9Var);
        bl9Var.setOnItemClickListener(new ng9(this, (byte) 1));
        bl9Var.setOnItemLongClickListener(new jk9(this, (byte) 1));
        bl9Var.l(new dl9(this, di6Var));
        bl9Var.setVerticalScrollBarEnabled(true);
        bl9Var.setAlpha(0.0f);
        addView(bl9Var, mgf.c(-1.0f, -1));
        el9 el9Var = new el9(this, context, h8cVar);
        this.h = el9Var;
        el9Var.e(l8c.A8, l8c.c6, -1);
        el9Var.setIsSingleCell(true);
        el9Var.setItemsCount(this.a);
        addView(el9Var, mgf.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !pq7.v1(i).R3()) {
            arrayList.clear();
            arrayList.add(pm9.d(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        el9Var.setViewType(i3);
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
            pq7.v1(i).o4(tL_messages_messageReactionsList.users, false);
            pq7.v1(i).h4(tL_messages_messageReactionsList.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = tL_messages_messageReactionsList.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
                long F1 = fi7.F1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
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
                pm9 d = pm9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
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
                duration.setInterpolator(m93.f);
                duration.addUpdateListener(new f99(this, (byte) 9));
                duration.addListener(new j59(this, (byte) 6));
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
        pq7 v1 = pq7.v1(i);
        TLMethod_messages_getMessageReactionsList tLMethod_messages_getMessageReactionsList = new TLMethod_messages_getMessageReactionsList();
        fi7 fi7Var = this.c;
        tLMethod_messages_getMessageReactionsList.peer = v1.m1(fi7.E0(fi7Var.k));
        tLMethod_messages_getMessageReactionsList.id = fi7Var.i1();
        tLMethod_messages_getMessageReactionsList.limit = getLoadCount();
        tLMethod_messages_getMessageReactionsList.reaction = this.d;
        tLMethod_messages_getMessageReactionsList.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReactionsList, new uk5(this, (byte) 24), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wk9 wk9Var = (wk9) it.next();
                TLObject tLObject = wk9Var.a;
                if (wk9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && fi7.F1(messagePeerReaction.peer_id) == wk9Var.b) {
                                messagePeerReaction.date = wk9Var.c;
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
            wk9 wk9Var2 = (wk9) it2.next();
            long j = wk9Var2.b;
            TLObject tLObject2 = wk9Var2.a;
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
                tL_messagePeerReaction.date = wk9Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(fi7.F1(tL_messagePeerReaction.peer_id), arrayList3);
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
            TLRPC.InputStickerSet m1 = fi7.m1(rn.e(i, ((pm9) arrayList3.get(i2)).g));
            if (m1 != null && !hashSet.contains(Long.valueOf(m1.id))) {
                arrayList2.add(m1);
                hashSet.add(Long.valueOf(m1.id));
            }
            i2++;
        }
        if (pq7.v1(i).R3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        bh7 bh7Var = new bh7(this.b, 1, this.O, getContext(), arrayList2);
        this.N = bh7Var;
        bh7Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = cn.M(size * 50);
            bh7 bh7Var = this.N;
            if (bh7Var != null) {
                M = dg9.w(8.0f, bh7Var.getMeasuredHeight(), M);
            }
            bl9 bl9Var = this.e;
            if (bl9Var.getMeasuredHeight() != 0) {
                M = Math.min(bl9Var.getMeasuredHeight(), M);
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
