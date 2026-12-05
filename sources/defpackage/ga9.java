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
public final class ga9 extends FrameLayout {
    public ea9 E;
    public fa9 F;
    public fa9 G;
    public da9 H;
    public final ArrayList I;
    public final ArrayList J;
    public z77 K;
    public final hvb L;
    public int a;
    public final int b;
    public final e97 c;
    public final TLRPC.Reaction d;
    public final y99 e;
    public final z99 f;
    public final ba9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ga9(Context context, hvb hvbVar, int i, e97 e97Var, TLRPC.ReactionCount reactionCount, boolean z) {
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
        this.c = e97Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.L = hvbVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        y99 y99Var = new y99(this, context, hvbVar);
        this.e = y99Var;
        g96 g96Var = new g96();
        y99Var.setLayoutManager(g96Var);
        if (Build.VERSION.SDK_INT >= 29) {
            y99Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(lvb.w0(null, lvb.i6, false)));
        }
        z99 z99Var = new z99(this, i, context, hvbVar, z);
        this.f = z99Var;
        y99Var.setAdapter(z99Var);
        y99Var.setOnItemClickListener(new fk4(this, (byte) 29));
        y99Var.setOnItemLongClickListener(new r58(this, (byte) 26));
        y99Var.j(new aa9(this, g96Var));
        y99Var.setVerticalScrollBarEnabled(true);
        y99Var.setAlpha(0.0f);
        addView(y99Var, j0f.c(-1.0f, -1));
        ba9 ba9Var = new ba9(this, context, hvbVar);
        this.h = ba9Var;
        ba9Var.e(lvb.G8, lvb.i6, -1);
        ba9Var.setIsSingleCell(true);
        ba9Var.setItemsCount(this.a);
        addView(ba9Var, j0f.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !kh7.s1(i).N3()) {
            arrayList.clear();
            arrayList.add(nb9.d(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        ba9Var.setViewType(i3);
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
            kh7.s1(i).k4(tL_messages_messageReactionsList.users, false);
            kh7.s1(i).d4(tL_messages_messageReactionsList.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = tL_messages_messageReactionsList.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
                long C1 = e97.C1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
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
                nb9 d = nb9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
                if (d.g != 0) {
                    hashSet.add(d);
                }
                arrayList2.add(tL_messages_messageReactionsList.reactions.get(i2));
                longSparseArray.put(C1, arrayList2);
                i2++;
            }
            if (this.d == null) {
                ArrayList arrayList3 = this.I;
                arrayList3.clear();
                arrayList3.addAll(hashSet);
                e();
            }
            Collections.sort(arrayList, Comparator$CC.comparingInt(new vm((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(j63.f);
                duration.addUpdateListener(new e49(this, (byte) 4));
                duration.addListener(new x49(this, (byte) 1));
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
        kh7 s1 = kh7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        e97 e97Var = this.c;
        tL_messages_getMessageReactionsList.peer = s1.j1(e97.B0(e97Var.k));
        tL_messages_getMessageReactionsList.id = e97Var.f1();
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new p55(this, (byte) 27), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                t99 t99Var = (t99) it.next();
                TLObject tLObject = t99Var.a;
                if (t99Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && e97.C1(messagePeerReaction.peer_id) == t99Var.b) {
                                messagePeerReaction.date = t99Var.c;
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
            t99 t99Var2 = (t99) it2.next();
            long j = t99Var2.b;
            TLObject tLObject2 = t99Var2.a;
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
                tL_messagePeerReaction.date = t99Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(e97.C1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new vm((byte) 11)));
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
            TLRPC.InputStickerSet j1 = e97.j1(em.e(i, ((nb9) arrayList3.get(i2)).g));
            if (j1 != null && !hashSet.contains(Long.valueOf(j1.id))) {
                arrayList2.add(j1);
                hashSet.add(Long.valueOf(j1.id));
            }
            i2++;
        }
        if (kh7.s1(i).N3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        z77 z77Var = new z77(this.b, 1, this.L, getContext(), arrayList2);
        this.K = z77Var;
        z77Var.L = false;
    }

    public final void f() {
        if (this.E != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = pl.M(size * 50);
            z77 z77Var = this.K;
            if (z77Var != null) {
                M = io9.v(8.0f, z77Var.getMeasuredHeight(), M);
            }
            y99 y99Var = this.e;
            if (y99Var.getMeasuredHeight() != 0) {
                M = Math.min(y99Var.getMeasuredHeight(), M);
            }
            this.E.e(this, M);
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
