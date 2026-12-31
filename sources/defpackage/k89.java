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
public final class k89 extends FrameLayout {
    public i89 H;
    public j89 I;
    public j89 J;
    public h89 K;
    public final ArrayList L;
    public final ArrayList M;
    public y67 N;
    public final wue O;
    public int a;
    public final int b;
    public final z77 c;
    public final qqc d;
    public final u98 e;
    public final f89 f;
    public final xi4 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public k89(Context context, wue wueVar, int i, z77 z77Var, rqc rqcVar, boolean z) {
        super(context);
        qqc qqcVar;
        int i2;
        int i3;
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.L = arrayList;
        this.M = new ArrayList();
        this.b = i;
        this.c = z77Var;
        if (rqcVar == null) {
            qqcVar = null;
        } else {
            qqcVar = rqcVar.reaction;
        }
        this.d = qqcVar;
        this.O = wueVar;
        if (rqcVar == null) {
            i2 = 6;
        } else {
            i2 = rqcVar.count;
        }
        this.a = i2;
        u98 u98Var = new u98(this, context, wueVar, (byte) 1);
        this.e = u98Var;
        l86 l86Var = new l86();
        u98Var.setLayoutManager(l86Var);
        if (Build.VERSION.SDK_INT >= 29) {
            u98Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(ave.v0(null, ave.c6, false)));
        }
        f89 f89Var = new f89(this, i, context, wueVar, z);
        this.f = f89Var;
        u98Var.setAdapter(f89Var);
        u98Var.setOnItemClickListener(new t39(this, (byte) 1));
        u98Var.setOnItemLongClickListener(new s09(this, (byte) 6));
        u98Var.l(new ak1(this, l86Var, (byte) 11));
        u98Var.setVerticalScrollBarEnabled(true);
        u98Var.setAlpha(0.0f);
        addView(u98Var, g2i.c(-1.0f, -1));
        xi4 xi4Var = new xi4(this, context, wueVar);
        this.h = xi4Var;
        xi4Var.e(ave.A8, ave.c6, -1);
        xi4Var.setIsSingleCell(true);
        xi4Var.setItemsCount(this.a);
        addView(xi4Var, g2i.c(-1.0f, -1));
        if (qqcVar != null && (qqcVar instanceof uqc) && !gg7.w1(i).R3()) {
            arrayList.clear();
            arrayList.add(p99.e(qqcVar));
            e();
        }
        if (arrayList.isEmpty()) {
            i3 = 16;
        } else {
            i3 = 23;
        }
        xi4Var.setViewType(i3);
    }

    public static int a(k89 k89Var) {
        return k89Var.getLoadCount();
    }

    public int getLoadCount() {
        if (this.d == null) {
            return 100;
        }
        return 50;
    }

    public final void b(TLObject tLObject) {
        ArrayList arrayList;
        if (tLObject instanceof nnd) {
            nnd nndVar = (nnd) tLObject;
            int i = this.b;
            gg7.w1(i).o4(nndVar.users, false);
            gg7.w1(i).h4(nndVar.chats, false);
            HashSet hashSet = new HashSet();
            int i2 = 0;
            while (true) {
                int size = nndVar.reactions.size();
                arrayList = this.n;
                if (i2 >= size) {
                    break;
                }
                arrayList.add(nndVar.reactions.get(i2));
                long G1 = z77.G1(nndVar.reactions.get(i2).peer_id);
                LongSparseArray longSparseArray = this.r;
                ArrayList arrayList2 = (ArrayList) longSparseArray.get(G1);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    if (((rgc) arrayList2.get(i3)).reaction == null) {
                        arrayList2.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                p99 e = p99.e(nndVar.reactions.get(i2).reaction);
                if (e.g != 0) {
                    hashSet.add(e);
                }
                arrayList2.add(nndVar.reactions.get(i2));
                longSparseArray.put(G1, arrayList2);
                i2++;
            }
            if (this.d == null) {
                ArrayList arrayList3 = this.L;
                arrayList3.clear();
                arrayList3.addAll(hashSet);
                e();
            }
            Collections.sort(arrayList, Comparator$CC.comparingInt(new vn((byte) 12)));
            this.f.f();
            if (!this.x) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.setInterpolator(t43.f);
                duration.addUpdateListener(new gv8(this, (byte) 10));
                duration.addListener(new bt8(this, (byte) 7));
                duration.start();
                f();
                this.x = true;
            }
            String str = nndVar.next_offset;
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
        gg7 w1 = gg7.w1(i);
        ?? tLMethod = new TLMethod();
        z77 z77Var = this.c;
        tLMethod.peer = w1.n1(z77.E0(z77Var.k));
        tLMethod.id = z77Var.j1();
        tLMethod.limit = getLoadCount();
        tLMethod.reaction = this.d;
        tLMethod.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zg5(this, (byte) 23), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a89 a89Var = (a89) it.next();
                TLObject tLObject = a89Var.a;
                if (a89Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            rgc rgcVar = (rgc) arrayList.get(i);
                            if (rgcVar != null && rgcVar.date <= 0 && z77.G1(rgcVar.peer_id) == a89Var.b) {
                                rgcVar.date = a89Var.c;
                                rgcVar.dateIsSeen = true;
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
            a89 a89Var2 = (a89) it2.next();
            long j = a89Var2.b;
            TLObject tLObject2 = a89Var2.a;
            LongSparseArray longSparseArray = this.r;
            if (((ArrayList) longSparseArray.get(j)) == null) {
                ?? tLObject3 = new TLObject();
                tLObject3.reaction = null;
                if (tLObject2 instanceof s8d) {
                    ?? tLObject4 = new TLObject();
                    tLObject3.peer_id = tLObject4;
                    tLObject4.user_id = ((s8d) tLObject2).id;
                } else if (tLObject2 instanceof iqb) {
                    ?? tLObject5 = new TLObject();
                    tLObject3.peer_id = tLObject5;
                    tLObject5.chat_id = ((iqb) tLObject2).id;
                }
                tLObject3.date = a89Var2.c;
                tLObject3.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(tLObject3);
                longSparseArray.put(z77.G1(tLObject3.peer_id), arrayList3);
                arrayList2.add(tLObject3);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$CC.comparingInt(new vn((byte) 11)));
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
            q6c o1 = z77.o1(en.e(i, ((p99) arrayList3.get(i2)).g));
            if (o1 != null && !hashSet.contains(Long.valueOf(o1.id))) {
                arrayList2.add(o1);
                hashSet.add(Long.valueOf(o1.id));
            }
            i2++;
        }
        if (gg7.w1(i).R3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        y67 y67Var = new y67(this.b, 1, this.O, getContext(), arrayList2);
        this.N = y67Var;
        y67Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = pm.M(size * 50);
            y67 y67Var = this.N;
            if (y67Var != null) {
                M = dd8.v(8.0f, y67Var.getMeasuredHeight(), M);
            }
            u98 u98Var = this.e;
            if (u98Var.getMeasuredHeight() != 0) {
                M = Math.min(u98Var.getMeasuredHeight(), M);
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
