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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dc9 extends FrameLayout {
    public bc9 H;
    public cc9 I;
    public cc9 J;
    public ac9 K;
    public final ArrayList L;
    public final ArrayList M;
    public t97 N;
    public final wie O;
    public int a;
    public final int b;
    public final xa7 c;
    public final TLRPC.Reaction d;
    public final vb9 e;
    public final wb9 f;
    public final yb9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public dc9(Context context, wie wieVar, int i, xa7 xa7Var, TLRPC.ReactionCount reactionCount, boolean z) {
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
        this.c = xa7Var;
        if (reactionCount == null) {
            reaction = null;
        } else {
            reaction = reactionCount.reaction;
        }
        this.d = reaction;
        this.O = wieVar;
        if (reactionCount == null) {
            i2 = 6;
        } else {
            i2 = reactionCount.count;
        }
        this.a = i2;
        vb9 vb9Var = new vb9(this, context, wieVar);
        this.e = vb9Var;
        tb6 tb6Var = new tb6();
        vb9Var.setLayoutManager(tb6Var);
        if (Build.VERSION.SDK_INT >= 29) {
            vb9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(aje.v0(null, aje.c6, false)));
        }
        wb9 wb9Var = new wb9(this, i, context, wieVar, z);
        this.f = wb9Var;
        vb9Var.setAdapter(wb9Var);
        vb9Var.setOnItemClickListener(new i79(this, (byte) 1));
        vb9Var.setOnItemLongClickListener(new tb9(this, (byte) 0));
        vb9Var.l(new xb9(this, tb6Var));
        vb9Var.setVerticalScrollBarEnabled(true);
        vb9Var.setAlpha(0.0f);
        addView(vb9Var, nqh.c(-1.0f, -1));
        yb9 yb9Var = new yb9(this, context, wieVar);
        this.h = yb9Var;
        yb9Var.e(aje.A8, aje.c6, -1);
        yb9Var.setIsSingleCell(true);
        yb9Var.setItemsCount(this.a);
        addView(yb9Var, nqh.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !gj7.w1(i).T3()) {
            arrayList.clear();
            arrayList.add(id9.e(reaction));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        yb9Var.setViewType(i3);
    }

    public int getLoadCount() {
        if (this.d == null) {
            return 100;
        }
        return 50;
    }

    public final void b(TLObject tLObject) {
        ArrayList arrayList;
        if (tLObject instanceof mcd) {
            mcd mcdVar = (mcd) tLObject;
            int i = this.b;
            gj7.w1(i).q4(mcdVar.users, false);
            gj7.w1(i).j4(mcdVar.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = mcdVar.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(mcdVar.reactions.get(i2));
                long G1 = xa7.G1(mcdVar.reactions.get(i2).peer_id);
                LongSparseArray longSparseArray = this.r;
                ArrayList arrayList2 = (ArrayList) longSparseArray.get(G1);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    if (((kfc) arrayList2.get(i3)).reaction == null) {
                        arrayList2.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                id9 e = id9.e(mcdVar.reactions.get(i2).reaction);
                if (e.g != 0) {
                    hashSet.add(e);
                }
                arrayList2.add(mcdVar.reactions.get(i2));
                longSparseArray.put(G1, arrayList2);
                i2++;
            }
            if (this.d == null) {
                ArrayList arrayList3 = this.L;
                arrayList3.clear();
                arrayList3.addAll(hashSet);
                e();
            }
            Collections.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(h63.f);
                duration.addUpdateListener(new py8(this, (byte) 10));
                duration.addListener(new kw8(this, (byte) 7));
                duration.start();
                f();
                this.x = true;
            }
            String str = mcdVar.next_offset;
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
        gj7 w1 = gj7.w1(i);
        ?? tLMethod = new TLMethod();
        xa7 xa7Var = this.c;
        tLMethod.peer = w1.n1(xa7.E0(xa7Var.k));
        tLMethod.id = xa7Var.j1();
        tLMethod.limit = getLoadCount();
        tLMethod.reaction = this.d;
        tLMethod.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new wj5(this, (byte) 23), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pb9 pb9Var = (pb9) it.next();
                TLObject tLObject = pb9Var.a;
                if (pb9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            kfc kfcVar = (kfc) arrayList.get(i);
                            if (kfcVar != null && kfcVar.date <= 0 && xa7.G1(kfcVar.peer_id) == pb9Var.b) {
                                kfcVar.date = pb9Var.c;
                                kfcVar.dateIsSeen = true;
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
            pb9 pb9Var2 = (pb9) it2.next();
            long j = pb9Var2.b;
            TLObject tLObject2 = pb9Var2.a;
            LongSparseArray longSparseArray = this.r;
            if (((ArrayList) longSparseArray.get(j)) == null) {
                ?? tLObject3 = new TLObject();
                tLObject3.reaction = null;
                if (tLObject2 instanceof qzc) {
                    ?? tLObject4 = new TLObject();
                    tLObject3.peer_id = tLObject4;
                    tLObject4.user_id = ((qzc) tLObject2).id;
                } else if (tLObject2 instanceof tub) {
                    ?? tLObject5 = new TLObject();
                    tLObject3.peer_id = tLObject5;
                    tLObject5.chat_id = ((tub) tLObject2).id;
                }
                tLObject3.date = pb9Var2.c;
                tLObject3.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tLObject3);
                longSparseArray.put(xa7.G1(tLObject3.peer_id), arrayList3);
                arrayList2.add(tLObject3);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 11)));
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
            x7c n1 = xa7.n1(cn.e(i, ((id9) arrayList3.get(i2)).g));
            if (n1 != null && !hashSet.contains(Long.valueOf(n1.id))) {
                arrayList2.add(n1);
                hashSet.add(Long.valueOf(n1.id));
            }
            i2++;
        }
        if (gj7.w1(i).T3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        t97 t97Var = new t97(this.b, 1, this.O, getContext(), arrayList2);
        this.N = t97Var;
        t97Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = nm.M(size * 50);
            t97 t97Var = this.N;
            if (t97Var != null) {
                M = g59.v(8.0f, t97Var.getMeasuredHeight(), M);
            }
            vb9 vb9Var = this.e;
            if (vb9Var.getMeasuredHeight() != 0) {
                M = Math.min(vb9Var.getMeasuredHeight(), M);
            }
            this.H.i(this, M);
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
