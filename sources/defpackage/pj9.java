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
public final class pj9 extends FrameLayout {
    public nj9 H;
    public oj9 I;
    public oj9 J;
    public mj9 K;
    public final ArrayList L;
    public final ArrayList M;
    public of7 N;
    public final f6c O;
    public int a;
    public final int b;
    public final ug7 c;
    public final TLRPC.Reaction d;
    public final hj9 e;
    public final ij9 f;
    public final kj9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public pj9(Context context, f6c f6cVar, int i, ug7 ug7Var, TLRPC.ReactionCount reactionCount, boolean z) {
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
        this.c = ug7Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.O = f6cVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        hj9 hj9Var = new hj9(this, context, f6cVar);
        this.e = hj9Var;
        ug6 ug6Var = new ug6();
        hj9Var.setLayoutManager(ug6Var);
        if (Build.VERSION.SDK_INT >= 29) {
            hj9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(j6c.v0(null, j6c.c6, false)));
        }
        ij9 ij9Var = new ij9(this, i, context, f6cVar, z);
        this.f = ij9Var;
        hj9Var.setAdapter(ij9Var);
        hj9Var.setOnItemClickListener(new fj9(this, (byte) 0));
        hj9Var.setOnItemLongClickListener(new td8(this, (byte) 28));
        hj9Var.l(new jj9(this, ug6Var));
        hj9Var.setVerticalScrollBarEnabled(true);
        hj9Var.setAlpha(0.0f);
        addView(hj9Var, zdf.c(-1.0f, -1));
        kj9 kj9Var = new kj9(this, context, f6cVar);
        this.h = kj9Var;
        kj9Var.e(j6c.A8, j6c.c6, -1);
        kj9Var.setIsSingleCell(true);
        kj9Var.setItemsCount(this.a);
        addView(kj9Var, zdf.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !ep7.s1(i).N3()) {
            arrayList.clear();
            arrayList.add(vk9.d(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        kj9Var.setViewType(i3);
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
            ep7.s1(i).k4(tL_messages_messageReactionsList.users, false);
            ep7.s1(i).d4(tL_messages_messageReactionsList.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = tL_messages_messageReactionsList.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
                long C1 = ug7.C1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
                LongSparseArray longSparseArray = this.r;
                ArrayList arrayList2 = (ArrayList) longSparseArray.get(C1);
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
                vk9 d = vk9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
                if (d.g != 0) {
                    hashSet.add(d);
                }
                arrayList2.add(tL_messages_messageReactionsList.reactions.get(i2));
                longSparseArray.put(C1, arrayList2);
                i2++;
            }
            if (this.d == null) {
                ArrayList arrayList3 = this.L;
                arrayList3.clear();
                arrayList3.addAll(hashSet);
                e();
            }
            Collections.sort(arrayList, Comparator$CC.comparingInt(new in((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(i83.f);
                duration.addUpdateListener(new v79(this, (byte) 8));
                duration.addListener(new t79(this, (byte) 4));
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
        ep7 s1 = ep7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        ug7 ug7Var = this.c;
        tL_messages_getMessageReactionsList.peer = s1.j1(ug7.B0(ug7Var.k));
        tL_messages_getMessageReactionsList.id = ug7Var.f1();
        tL_messages_getMessageReactionsList.limit = getLoadCount();
        TLRPC.Reaction reaction = this.d;
        tL_messages_getMessageReactionsList.reaction = reaction;
        String str = this.s;
        tL_messages_getMessageReactionsList.offset = str;
        if (reaction != null) {
            tL_messages_getMessageReactionsList.flags |= 1;
        }
        if (str != null) {
            tL_messages_getMessageReactionsList.flags |= 2;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new ic5(this, (byte) 26), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bj9 bj9Var = (bj9) it.next();
                TLObject tLObject = bj9Var.a;
                if (bj9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && ug7.C1(messagePeerReaction.peer_id) == bj9Var.b) {
                                messagePeerReaction.date = bj9Var.c;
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
            bj9 bj9Var2 = (bj9) it2.next();
            long j = bj9Var2.b;
            TLObject tLObject2 = bj9Var2.a;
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
                tL_messagePeerReaction.date = bj9Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(ug7.C1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new in((byte) 11)));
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
            TLRPC.InputStickerSet j1 = ug7.j1(rm.e(i, ((vk9) arrayList3.get(i2)).g));
            if (j1 != null && !hashSet.contains(Long.valueOf(j1.id))) {
                arrayList2.add(j1);
                hashSet.add(Long.valueOf(j1.id));
            }
            i2++;
        }
        if (ep7.s1(i).N3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        of7 of7Var = new of7(this.b, 1, this.O, getContext(), arrayList2);
        this.N = of7Var;
        of7Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = cm.M(size * 50);
            of7 of7Var = this.N;
            if (of7Var != null) {
                M = le9.w(8.0f, of7Var.getMeasuredHeight(), M);
            }
            hj9 hj9Var = this.e;
            if (hj9Var.getMeasuredHeight() != 0) {
                M = Math.min(hj9Var.getMeasuredHeight(), M);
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
