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
public final class g89 extends FrameLayout {
    public e89 E;
    public f89 F;
    public f89 G;
    public d89 H;
    public final ArrayList I;
    public final ArrayList J;
    public u67 K;
    public final atb L;
    public int a;
    public final int b;
    public final z77 c;
    public final TLRPC.Reaction d;
    public final y79 e;
    public final z79 f;
    public final b89 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public g89(Context context, atb atbVar, int i, z77 z77Var, TLRPC.ReactionCount reactionCount, boolean z) {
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
        this.c = z77Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.L = atbVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        y79 y79Var = new y79(this, context, atbVar);
        this.e = y79Var;
        a86 a86Var = new a86();
        y79Var.setLayoutManager(a86Var);
        if (Build.VERSION.SDK_INT >= 29) {
            y79Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(etb.w0(null, etb.i6, false)));
        }
        z79 z79Var = new z79(this, i, context, atbVar, z);
        this.f = z79Var;
        y79Var.setAdapter(z79Var);
        y79Var.setOnItemClickListener(new aj4(this, (byte) 29));
        y79Var.setOnItemLongClickListener(new s38(this, (byte) 26));
        y79Var.j(new a89(this, a86Var));
        y79Var.setVerticalScrollBarEnabled(true);
        y79Var.setAlpha(0.0f);
        addView(y79Var, vxe.c(-1.0f, -1));
        b89 b89Var = new b89(this, context, atbVar);
        this.h = b89Var;
        b89Var.e(etb.G8, etb.i6, -1);
        b89Var.setIsSingleCell(true);
        b89Var.setItemsCount(this.a);
        addView(b89Var, vxe.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !fg7.s1(i).M3()) {
            arrayList.clear();
            arrayList.add(o99.d(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        b89Var.setViewType(i3);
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
            fg7.s1(i).j4(tL_messages_messageReactionsList.users, false);
            fg7.s1(i).c4(tL_messages_messageReactionsList.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = tL_messages_messageReactionsList.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
                long B1 = z77.B1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
                LongSparseArray longSparseArray = this.r;
                ArrayList arrayList2 = (ArrayList) longSparseArray.get(B1);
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
                o99 d = o99.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
                if (d.g != 0) {
                    hashSet.add(d);
                }
                arrayList2.add(tL_messages_messageReactionsList.reactions.get(i2));
                longSparseArray.put(B1, arrayList2);
                i2++;
            }
            if (this.d == null) {
                ArrayList arrayList3 = this.I;
                arrayList3.clear();
                arrayList3.addAll(hashSet);
                e();
            }
            Collections.sort(arrayList, Comparator$CC.comparingInt(new mm((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(q53.f);
                duration.addUpdateListener(new x79(this, (byte) 0));
                duration.addListener(new ua8(this, (byte) 27));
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
        fg7 s1 = fg7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        z77 z77Var = this.c;
        tL_messages_getMessageReactionsList.peer = s1.j1(z77.B0(z77Var.k));
        tL_messages_getMessageReactionsList.id = z77Var.e1();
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new l45(this, (byte) 25), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                s79 s79Var = (s79) it.next();
                TLObject tLObject = s79Var.a;
                if (s79Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && z77.B1(messagePeerReaction.peer_id) == s79Var.b) {
                                messagePeerReaction.date = s79Var.c;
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
            s79 s79Var2 = (s79) it2.next();
            long j = s79Var2.b;
            TLObject tLObject2 = s79Var2.a;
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
                tL_messagePeerReaction.date = s79Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(z77.B1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new mm((byte) 11)));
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
            TLRPC.InputStickerSet i1 = z77.i1(vl.e(i, ((o99) arrayList3.get(i2)).g));
            if (i1 != null && !hashSet.contains(Long.valueOf(i1.id))) {
                arrayList2.add(i1);
                hashSet.add(Long.valueOf(i1.id));
            }
            i2++;
        }
        if (fg7.s1(i).M3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        u67 u67Var = new u67(this.b, 1, this.L, getContext(), arrayList2);
        this.K = u67Var;
        u67Var.L = false;
    }

    public final void f() {
        if (this.E != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = gl.M(size * 50);
            u67 u67Var = this.K;
            if (u67Var != null) {
                M = nm9.v(8.0f, u67Var.getMeasuredHeight(), M);
            }
            y79 y79Var = this.e;
            if (y79Var.getMeasuredHeight() != 0) {
                M = Math.min(y79Var.getMeasuredHeight(), M);
            }
            this.E.f(this, M);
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
