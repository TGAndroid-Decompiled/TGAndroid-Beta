package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class nl1 extends LinearLayout {
    public static final int H = 0;
    public final int a;
    public final jl1 b;
    public final ml1 c;
    public final ld d;
    public final FrameLayout e;
    public final long f;
    public final vk1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final rl1 y;

    public nl1(rl1 rl1Var, Activity activity, int i, long j, int i2, vk1 vk1Var, f6c f6cVar) {
        super(activity);
        this.y = rl1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = vk1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        jl1 jl1Var = new jl1(this, activity, f6cVar, rl1Var);
        this.b = jl1Var;
        ml1 ml1Var = new ml1(this, activity, i, j, i2, f6cVar);
        this.c = ml1Var;
        jl1Var.setAdapter(ml1Var);
        o3d n = jl1Var.n(-2, true);
        b95 b95Var = rl1Var.g1;
        if (b95Var != null) {
            b95Var.c(jl1Var);
        }
        ld ldVar = new ld((byte) 8, activity, this);
        this.d = ldVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        n.setWrapContent(true);
        frameLayout.addView(n, zdf.e(-2, 48, 48));
        ldVar.addView(frameLayout, zdf.e(-2, -2, 49));
        addView(jl1Var, zdf.o(-1, -1));
        c(1);
        c(0);
    }

    public final boolean a() {
        if (this.r.isEmpty() && this.s.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean b(int i) {
        boolean isEmpty;
        if (i == 1) {
            isEmpty = this.r.isEmpty();
        } else if (i == 0) {
            isEmpty = this.s.isEmpty();
        } else {
            return false;
        }
        return !isEmpty;
    }

    public final void c(final int i) {
        boolean[] zArr = this.x;
        if (!zArr[i]) {
            final boolean a = a();
            final boolean b = b(i);
            int i2 = 20;
            long j = this.f;
            int i3 = this.a;
            if (i == 1) {
                if (this.n != null) {
                    zArr[i] = true;
                    TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
                    tL_payments_getStarsTransactions.ton = true;
                    tL_payments_getStarsTransactions.peer = ep7.s1(i3).j1(j);
                    tL_payments_getStarsTransactions.offset = this.n;
                    if (this.r.isEmpty()) {
                        i2 = 5;
                    }
                    tL_payments_getStarsTransactions.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) {
                        public final nl1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final nl1 nl1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            vk1 vk1Var;
                                            vk1 vk1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            nl1 nl1Var2 = nl1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = nl1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        ep7.s1(i6).k4(starsStatus.users, false);
                                                        ep7.s1(i6).d4(starsStatus.chats, false);
                                                        nl1Var2.s.addAll(starsStatus.history);
                                                        nl1Var2.w = starsStatus.next_offset;
                                                        nl1Var2.x[i5] = false;
                                                        nl1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        d51.e0(tL_error2);
                                                    }
                                                    if (nl1Var2.a() != z4 && (vk1Var = nl1Var2.h) != null) {
                                                        vk1Var.run();
                                                    }
                                                    if (nl1Var2.b(i5) != z3) {
                                                        nl1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = nl1Var2.x;
                                                    int i7 = nl1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        ep7.s1(i7).k4(starsStatus2.users, false);
                                                        ep7.s1(i7).d4(starsStatus2.chats, false);
                                                        nl1Var2.r.addAll(starsStatus2.history);
                                                        nl1Var2.n = starsStatus2.next_offset;
                                                        zArr2[i5] = false;
                                                        nl1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        nl1Var2.n = null;
                                                        zArr2[i5] = false;
                                                        if (nl1Var2.y.e1) {
                                                            d51.e0(tL_error2);
                                                        }
                                                    }
                                                    if (nl1Var2.a() != z4 && (vk1Var2 = nl1Var2.h) != null) {
                                                        vk1Var2.run();
                                                    }
                                                    if (nl1Var2.b(i5) != z3) {
                                                        nl1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final nl1 nl1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            vk1 vk1Var;
                                            vk1 vk1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            nl1 nl1Var22 = nl1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = nl1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        ep7.s1(i6).k4(starsStatus.users, false);
                                                        ep7.s1(i6).d4(starsStatus.chats, false);
                                                        nl1Var22.s.addAll(starsStatus.history);
                                                        nl1Var22.w = starsStatus.next_offset;
                                                        nl1Var22.x[i52] = false;
                                                        nl1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        d51.e0(tL_error2);
                                                    }
                                                    if (nl1Var22.a() != z42 && (vk1Var = nl1Var22.h) != null) {
                                                        vk1Var.run();
                                                    }
                                                    if (nl1Var22.b(i52) != z32) {
                                                        nl1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = nl1Var22.x;
                                                    int i7 = nl1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        ep7.s1(i7).k4(starsStatus2.users, false);
                                                        ep7.s1(i7).d4(starsStatus2.chats, false);
                                                        nl1Var22.r.addAll(starsStatus2.history);
                                                        nl1Var22.n = starsStatus2.next_offset;
                                                        zArr2[i52] = false;
                                                        nl1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        nl1Var22.n = null;
                                                        zArr2[i52] = false;
                                                        if (nl1Var22.y.e1) {
                                                            d51.e0(tL_error2);
                                                        }
                                                    }
                                                    if (nl1Var22.a() != z42 && (vk1Var2 = nl1Var22.h) != null) {
                                                        vk1Var2.run();
                                                    }
                                                    if (nl1Var22.b(i52) != z32) {
                                                        nl1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 0 && this.w != null && this.y.f1) {
                zArr[i] = true;
                TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions2 = new TL_stars.TL_payments_getStarsTransactions();
                tL_payments_getStarsTransactions2.ton = false;
                tL_payments_getStarsTransactions2.peer = ep7.s1(i3).j1(j);
                tL_payments_getStarsTransactions2.offset = this.w;
                if (this.s.isEmpty()) {
                    i2 = 5;
                }
                tL_payments_getStarsTransactions2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions2, new RequestDelegate(this) {
                    public final nl1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final nl1 nl1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        vk1 vk1Var;
                                        vk1 vk1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        nl1 nl1Var22 = nl1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = nl1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    ep7.s1(i6).k4(starsStatus.users, false);
                                                    ep7.s1(i6).d4(starsStatus.chats, false);
                                                    nl1Var22.s.addAll(starsStatus.history);
                                                    nl1Var22.w = starsStatus.next_offset;
                                                    nl1Var22.x[i52] = false;
                                                    nl1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    d51.e0(tL_error2);
                                                }
                                                if (nl1Var22.a() != z42 && (vk1Var = nl1Var22.h) != null) {
                                                    vk1Var.run();
                                                }
                                                if (nl1Var22.b(i52) != z32) {
                                                    nl1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = nl1Var22.x;
                                                int i7 = nl1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    ep7.s1(i7).k4(starsStatus2.users, false);
                                                    ep7.s1(i7).d4(starsStatus2.chats, false);
                                                    nl1Var22.r.addAll(starsStatus2.history);
                                                    nl1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    nl1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    nl1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (nl1Var22.y.e1) {
                                                        d51.e0(tL_error2);
                                                    }
                                                }
                                                if (nl1Var22.a() != z42 && (vk1Var2 = nl1Var22.h) != null) {
                                                    vk1Var2.run();
                                                }
                                                if (nl1Var22.b(i52) != z32) {
                                                    nl1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final nl1 nl1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        vk1 vk1Var;
                                        vk1 vk1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        nl1 nl1Var22 = nl1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = nl1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    ep7.s1(i6).k4(starsStatus.users, false);
                                                    ep7.s1(i6).d4(starsStatus.chats, false);
                                                    nl1Var22.s.addAll(starsStatus.history);
                                                    nl1Var22.w = starsStatus.next_offset;
                                                    nl1Var22.x[i52] = false;
                                                    nl1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    d51.e0(tL_error2);
                                                }
                                                if (nl1Var22.a() != z42 && (vk1Var = nl1Var22.h) != null) {
                                                    vk1Var.run();
                                                }
                                                if (nl1Var22.b(i52) != z32) {
                                                    nl1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = nl1Var22.x;
                                                int i7 = nl1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    ep7.s1(i7).k4(starsStatus2.users, false);
                                                    ep7.s1(i7).d4(starsStatus2.chats, false);
                                                    nl1Var22.r.addAll(starsStatus2.history);
                                                    nl1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    nl1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    nl1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (nl1Var22.y.e1) {
                                                        d51.e0(tL_error2);
                                                    }
                                                }
                                                if (nl1Var22.a() != z42 && (vk1Var2 = nl1Var22.h) != null) {
                                                    vk1Var2.run();
                                                }
                                                if (nl1Var22.b(i52) != z32) {
                                                    nl1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            jl1 jl1Var = this.b;
            if (i < jl1Var.getViewPages().length) {
                View view = jl1Var.getViewPages()[i];
                if (view instanceof ll1) {
                    ll1 ll1Var = (ll1) view;
                    qsc qscVar = ll1Var.a;
                    qscVar.k3.O(true);
                    if (qscVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < qscVar.getChildCount(); i2++) {
                            if (!(qscVar.getChildAt(i2) instanceof js4)) {
                            }
                        }
                    }
                    ll1Var.e.run();
                    break;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void e() {
        int h;
        ml1 ml1Var = this.c;
        ArrayList arrayList = ml1Var.e;
        ArrayList arrayList2 = ml1Var.e;
        int size = arrayList.size();
        jl1 jl1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = ml1Var.h(jl1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << ml1Var.h(i2);
        }
        ml1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = ml1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        jl1Var.onTouchEvent(null);
        jl1Var.setPosition(i4);
        jl1Var.J();
        jl1Var.o(false);
        this.y.s();
    }

    public bn9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof ll1)) {
            return null;
        }
        return ((ll1) currentView).a;
    }
}
