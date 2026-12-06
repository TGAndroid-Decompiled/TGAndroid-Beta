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
public final class pa9 extends FrameLayout {
    public na9 E;
    public oa9 F;
    public oa9 G;
    public ma9 H;
    public final ArrayList I;
    public final ArrayList J;
    public f87 K;
    public final nvb L;
    public int a;
    public final int b;
    public final k97 c;
    public final TLRPC.Reaction d;
    public final ha9 e;
    public final ia9 f;
    public final ka9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public pa9(Context context, nvb nvbVar, int i, k97 k97Var, TLRPC.ReactionCount reactionCount, boolean z) {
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
        this.c = k97Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.L = nvbVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        ha9 ha9Var = new ha9(this, context, nvbVar);
        this.e = ha9Var;
        l96 l96Var = new l96();
        ha9Var.setLayoutManager(l96Var);
        if (Build.VERSION.SDK_INT >= 29) {
            ha9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(svb.x0(null, svb.i6, false)));
        }
        ia9 ia9Var = new ia9(this, i, context, nvbVar, z);
        this.f = ia9Var;
        ha9Var.setAdapter(ia9Var);
        ha9Var.setOnItemClickListener(new hk4(this, (byte) 29));
        ha9Var.setOnItemLongClickListener(new z58(this, (byte) 26));
        ha9Var.j(new ja9(this, l96Var));
        ha9Var.setVerticalScrollBarEnabled(true);
        ha9Var.setAlpha(0.0f);
        addView(ha9Var, n0f.c(-1.0f, -1));
        ka9 ka9Var = new ka9(this, context, nvbVar);
        this.h = ka9Var;
        ka9Var.e(svb.G8, svb.i6, -1);
        ka9Var.setIsSingleCell(true);
        ka9Var.setItemsCount(this.a);
        addView(ka9Var, n0f.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !qh7.s1(i).N3()) {
            arrayList.clear();
            arrayList.add(wb9.d(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        ka9Var.setViewType(i3);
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
            qh7.s1(i).k4(tL_messages_messageReactionsList.users, false);
            qh7.s1(i).d4(tL_messages_messageReactionsList.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = tL_messages_messageReactionsList.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(tL_messages_messageReactionsList.reactions.get(i2));
                long C1 = k97.C1(tL_messages_messageReactionsList.reactions.get(i2).peer_id);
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
                wb9 d = wb9.d(tL_messages_messageReactionsList.reactions.get(i2).reaction);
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
            Collections.sort(arrayList, Comparator$CC.comparingInt(new an((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(n63.f);
                duration.addUpdateListener(new n49(this, (byte) 4));
                duration.addListener(new g59(this, (byte) 1));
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
        qh7 s1 = qh7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        k97 k97Var = this.c;
        tL_messages_getMessageReactionsList.peer = s1.j1(k97.B0(k97Var.k));
        tL_messages_getMessageReactionsList.id = k97Var.f1();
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new v55(this, (byte) 26), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ca9 ca9Var = (ca9) it.next();
                TLObject tLObject = ca9Var.a;
                if (ca9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            TLRPC.MessagePeerReaction messagePeerReaction = (TLRPC.MessagePeerReaction) arrayList.get(i);
                            if (messagePeerReaction != null && messagePeerReaction.date <= 0 && k97.C1(messagePeerReaction.peer_id) == ca9Var.b) {
                                messagePeerReaction.date = ca9Var.c;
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
            ca9 ca9Var2 = (ca9) it2.next();
            long j = ca9Var2.b;
            TLObject tLObject2 = ca9Var2.a;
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
                tL_messagePeerReaction.date = ca9Var2.c;
                tL_messagePeerReaction.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tL_messagePeerReaction);
                longSparseArray.put(k97.C1(tL_messagePeerReaction.peer_id), arrayList3);
                arrayList2.add(tL_messagePeerReaction);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new an((byte) 11)));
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
            TLRPC.InputStickerSet j1 = k97.j1(jm.e(i, ((wb9) arrayList3.get(i2)).g));
            if (j1 != null && !hashSet.contains(Long.valueOf(j1.id))) {
                arrayList2.add(j1);
                hashSet.add(Long.valueOf(j1.id));
            }
            i2++;
        }
        if (qh7.s1(i).N3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        f87 f87Var = new f87(this.b, 1, this.L, getContext(), arrayList2);
        this.K = f87Var;
        f87Var.L = false;
    }

    public final void f() {
        if (this.E != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = ul.M(size * 50);
            f87 f87Var = this.K;
            if (f87Var != null) {
                M = to9.w(8.0f, f87Var.getMeasuredHeight(), M);
            }
            ha9 ha9Var = this.e;
            if (ha9Var.getMeasuredHeight() != 0) {
                M = Math.min(ha9Var.getMeasuredHeight(), M);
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
