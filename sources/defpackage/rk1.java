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
public final class rk1 extends LinearLayout {
    public static final int E = 0;
    public final int a;
    public final nk1 b;
    public final qk1 c;
    public final kd d;
    public final FrameLayout e;
    public final long f;
    public final zj1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final vk1 y;

    public rk1(vk1 vk1Var, Activity activity, int i, long j, int i2, zj1 zj1Var, cyb cybVar) {
        super(activity);
        this.y = vk1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = zj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        nk1 nk1Var = new nk1(this, activity, cybVar, vk1Var);
        this.b = nk1Var;
        qk1 qk1Var = new qk1(this, activity, i, j, i2, cybVar);
        this.c = qk1Var;
        nk1Var.setAdapter(qk1Var);
        gtc l = nk1Var.l(-2, true);
        o45 o45Var = vk1Var.d1;
        if (o45Var != null) {
            o45Var.c(nk1Var);
        }
        kd kdVar = new kd((byte) 8, activity, this);
        this.d = kdVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        l.setWrapContent(true);
        frameLayout.addView(l, l3f.e(-2, 48, 48));
        kdVar.addView(frameLayout, l3f.e(-2, -2, 49));
        addView(nk1Var, l3f.o(-1, -1));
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
                    tL_payments_getStarsTransactions.peer = oj7.s1(i3).j1(j);
                    tL_payments_getStarsTransactions.offset = this.n;
                    if (this.r.isEmpty()) {
                        i2 = 5;
                    }
                    tL_payments_getStarsTransactions.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) {
                        public final rk1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final rk1 rk1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            zj1 zj1Var;
                                            zj1 zj1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            rk1 rk1Var2 = rk1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = rk1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        oj7.s1(i6).k4(starsStatus.users, false);
                                                        oj7.s1(i6).d4(starsStatus.chats, false);
                                                        rk1Var2.s.addAll(starsStatus.history);
                                                        rk1Var2.w = starsStatus.next_offset;
                                                        rk1Var2.x[i5] = false;
                                                        rk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        m41.e0(tL_error2);
                                                    }
                                                    if (rk1Var2.a() != z4 && (zj1Var = rk1Var2.h) != null) {
                                                        zj1Var.run();
                                                    }
                                                    if (rk1Var2.b(i5) != z3) {
                                                        rk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = rk1Var2.x;
                                                    int i7 = rk1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        oj7.s1(i7).k4(starsStatus2.users, false);
                                                        oj7.s1(i7).d4(starsStatus2.chats, false);
                                                        rk1Var2.r.addAll(starsStatus2.history);
                                                        rk1Var2.n = starsStatus2.next_offset;
                                                        zArr2[i5] = false;
                                                        rk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        rk1Var2.n = null;
                                                        zArr2[i5] = false;
                                                        if (rk1Var2.y.b1) {
                                                            m41.e0(tL_error2);
                                                        }
                                                    }
                                                    if (rk1Var2.a() != z4 && (zj1Var2 = rk1Var2.h) != null) {
                                                        zj1Var2.run();
                                                    }
                                                    if (rk1Var2.b(i5) != z3) {
                                                        rk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final rk1 rk1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            zj1 zj1Var;
                                            zj1 zj1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            rk1 rk1Var22 = rk1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = rk1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        oj7.s1(i6).k4(starsStatus.users, false);
                                                        oj7.s1(i6).d4(starsStatus.chats, false);
                                                        rk1Var22.s.addAll(starsStatus.history);
                                                        rk1Var22.w = starsStatus.next_offset;
                                                        rk1Var22.x[i52] = false;
                                                        rk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        m41.e0(tL_error2);
                                                    }
                                                    if (rk1Var22.a() != z42 && (zj1Var = rk1Var22.h) != null) {
                                                        zj1Var.run();
                                                    }
                                                    if (rk1Var22.b(i52) != z32) {
                                                        rk1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = rk1Var22.x;
                                                    int i7 = rk1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        oj7.s1(i7).k4(starsStatus2.users, false);
                                                        oj7.s1(i7).d4(starsStatus2.chats, false);
                                                        rk1Var22.r.addAll(starsStatus2.history);
                                                        rk1Var22.n = starsStatus2.next_offset;
                                                        zArr2[i52] = false;
                                                        rk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        rk1Var22.n = null;
                                                        zArr2[i52] = false;
                                                        if (rk1Var22.y.b1) {
                                                            m41.e0(tL_error2);
                                                        }
                                                    }
                                                    if (rk1Var22.a() != z42 && (zj1Var2 = rk1Var22.h) != null) {
                                                        zj1Var2.run();
                                                    }
                                                    if (rk1Var22.b(i52) != z32) {
                                                        rk1Var22.e();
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
            } else if (i == 0 && this.w != null && this.y.c1) {
                zArr[i] = true;
                TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions2 = new TL_stars.TL_payments_getStarsTransactions();
                tL_payments_getStarsTransactions2.ton = false;
                tL_payments_getStarsTransactions2.peer = oj7.s1(i3).j1(j);
                tL_payments_getStarsTransactions2.offset = this.w;
                if (this.s.isEmpty()) {
                    i2 = 5;
                }
                tL_payments_getStarsTransactions2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions2, new RequestDelegate(this) {
                    public final rk1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final rk1 rk1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        zj1 zj1Var;
                                        zj1 zj1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        rk1 rk1Var22 = rk1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = rk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    oj7.s1(i6).k4(starsStatus.users, false);
                                                    oj7.s1(i6).d4(starsStatus.chats, false);
                                                    rk1Var22.s.addAll(starsStatus.history);
                                                    rk1Var22.w = starsStatus.next_offset;
                                                    rk1Var22.x[i52] = false;
                                                    rk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    m41.e0(tL_error2);
                                                }
                                                if (rk1Var22.a() != z42 && (zj1Var = rk1Var22.h) != null) {
                                                    zj1Var.run();
                                                }
                                                if (rk1Var22.b(i52) != z32) {
                                                    rk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = rk1Var22.x;
                                                int i7 = rk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    oj7.s1(i7).k4(starsStatus2.users, false);
                                                    oj7.s1(i7).d4(starsStatus2.chats, false);
                                                    rk1Var22.r.addAll(starsStatus2.history);
                                                    rk1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    rk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    rk1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (rk1Var22.y.b1) {
                                                        m41.e0(tL_error2);
                                                    }
                                                }
                                                if (rk1Var22.a() != z42 && (zj1Var2 = rk1Var22.h) != null) {
                                                    zj1Var2.run();
                                                }
                                                if (rk1Var22.b(i52) != z32) {
                                                    rk1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final rk1 rk1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        zj1 zj1Var;
                                        zj1 zj1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        rk1 rk1Var22 = rk1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = rk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    oj7.s1(i6).k4(starsStatus.users, false);
                                                    oj7.s1(i6).d4(starsStatus.chats, false);
                                                    rk1Var22.s.addAll(starsStatus.history);
                                                    rk1Var22.w = starsStatus.next_offset;
                                                    rk1Var22.x[i52] = false;
                                                    rk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    m41.e0(tL_error2);
                                                }
                                                if (rk1Var22.a() != z42 && (zj1Var = rk1Var22.h) != null) {
                                                    zj1Var.run();
                                                }
                                                if (rk1Var22.b(i52) != z32) {
                                                    rk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = rk1Var22.x;
                                                int i7 = rk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    oj7.s1(i7).k4(starsStatus2.users, false);
                                                    oj7.s1(i7).d4(starsStatus2.chats, false);
                                                    rk1Var22.r.addAll(starsStatus2.history);
                                                    rk1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    rk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    rk1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (rk1Var22.y.b1) {
                                                        m41.e0(tL_error2);
                                                    }
                                                }
                                                if (rk1Var22.a() != z42 && (zj1Var2 = rk1Var22.h) != null) {
                                                    zj1Var2.run();
                                                }
                                                if (rk1Var22.b(i52) != z32) {
                                                    rk1Var22.e();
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
            nk1 nk1Var = this.b;
            if (i < nk1Var.getViewPages().length) {
                View view = nk1Var.getViewPages()[i];
                if (view instanceof pk1) {
                    pk1 pk1Var = (pk1) view;
                    akc akcVar = pk1Var.a;
                    akcVar.h3.O(true);
                    if (akcVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < akcVar.getChildCount(); i2++) {
                            if (!(akcVar.getChildAt(i2) instanceof ro4)) {
                            }
                        }
                    }
                    pk1Var.e.run();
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
        qk1 qk1Var = this.c;
        ArrayList arrayList = qk1Var.e;
        ArrayList arrayList2 = qk1Var.e;
        int size = arrayList.size();
        nk1 nk1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = qk1Var.h(nk1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << qk1Var.h(i2);
        }
        qk1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = qk1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        nk1Var.onTouchEvent(null);
        nk1Var.setPosition(i4);
        nk1Var.J();
        nk1Var.m(false);
        this.y.s();
    }

    public gg9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof pk1)) {
            return null;
        }
        return ((pk1) currentView).a;
    }
}
