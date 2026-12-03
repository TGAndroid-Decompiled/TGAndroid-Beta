package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fk1 extends LinearLayout {
    public static final int y = 0;
    public final int a;
    public final bk1 b;
    public final ek1 c;
    public final gd d;
    public final long e;
    public final oj1 f;
    public String h;
    public final ArrayList n;
    public final ArrayList r;
    public String s;
    public final boolean[] w;
    public final jk1 x;

    public fk1(jk1 jk1Var, Activity activity, int i, long j, int i2, oj1 oj1Var, rtb rtbVar) {
        super(activity);
        this.x = jk1Var;
        this.h = "";
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.s = "";
        this.w = new boolean[]{false, false};
        this.a = i;
        this.e = j;
        this.f = oj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        bk1 bk1Var = new bk1(this, activity, rtbVar, jk1Var);
        this.b = bk1Var;
        ek1 ek1Var = new ek1(this, activity, i, j, i2, rtbVar);
        this.c = ek1Var;
        bk1Var.setAdapter(ek1Var);
        uoc k = bk1Var.k(-2, true);
        d25 d25Var = jk1Var.d1;
        if (d25Var != null) {
            d25Var.c(bk1Var);
        }
        gd gdVar = new gd((byte) 8, activity, this);
        this.d = gdVar;
        gdVar.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        gdVar.addView(k, sye.e(-1, 48, 48));
        addView(bk1Var, sye.o(-1, -1));
        c(1);
        c(0);
    }

    public final boolean a() {
        if (this.n.isEmpty() && this.r.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean b(int i) {
        boolean isEmpty;
        if (i == 1) {
            isEmpty = this.n.isEmpty();
        } else if (i == 0) {
            isEmpty = this.r.isEmpty();
        } else {
            return false;
        }
        return !isEmpty;
    }

    public final void c(final int i) {
        boolean[] zArr = this.w;
        if (!zArr[i]) {
            final boolean a = a();
            final boolean b = b(i);
            int i2 = 20;
            long j = this.e;
            jk1 jk1Var = this.x;
            int i3 = this.a;
            if (i == 1) {
                if (this.h != null && jk1Var.b1) {
                    zArr[i] = true;
                    TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
                    tL_payments_getStarsTransactions.ton = true;
                    tL_payments_getStarsTransactions.peer = yg7.s1(i3).j1(j);
                    tL_payments_getStarsTransactions.offset = this.h;
                    if (this.n.isEmpty()) {
                        i2 = 5;
                    }
                    tL_payments_getStarsTransactions.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) {
                        public final fk1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final fk1 fk1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    ol.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            oj1 oj1Var;
                                            oj1 oj1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            fk1 fk1Var2 = fk1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = fk1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        yg7.s1(i6).i4(starsStatus.users, false);
                                                        yg7.s1(i6).b4(starsStatus.chats, false);
                                                        fk1Var2.r.addAll(starsStatus.history);
                                                        fk1Var2.s = starsStatus.next_offset;
                                                        fk1Var2.w[i5] = false;
                                                        fk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        b41.e0(tL_error2);
                                                    }
                                                    if (fk1Var2.a() != z4 && (oj1Var = fk1Var2.f) != null) {
                                                        oj1Var.run();
                                                    }
                                                    if (fk1Var2.b(i5) != z3) {
                                                        fk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    int i7 = fk1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        yg7.s1(i7).i4(starsStatus2.users, false);
                                                        yg7.s1(i7).b4(starsStatus2.chats, false);
                                                        fk1Var2.n.addAll(starsStatus2.history);
                                                        fk1Var2.h = starsStatus2.next_offset;
                                                        fk1Var2.w[i5] = false;
                                                        fk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        b41.e0(tL_error2);
                                                    }
                                                    if (fk1Var2.a() != z4 && (oj1Var2 = fk1Var2.f) != null) {
                                                        oj1Var2.run();
                                                    }
                                                    if (fk1Var2.b(i5) != z3) {
                                                        fk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final fk1 fk1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    ol.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            oj1 oj1Var;
                                            oj1 oj1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            fk1 fk1Var22 = fk1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = fk1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        yg7.s1(i6).i4(starsStatus.users, false);
                                                        yg7.s1(i6).b4(starsStatus.chats, false);
                                                        fk1Var22.r.addAll(starsStatus.history);
                                                        fk1Var22.s = starsStatus.next_offset;
                                                        fk1Var22.w[i52] = false;
                                                        fk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        b41.e0(tL_error2);
                                                    }
                                                    if (fk1Var22.a() != z42 && (oj1Var = fk1Var22.f) != null) {
                                                        oj1Var.run();
                                                    }
                                                    if (fk1Var22.b(i52) != z32) {
                                                        fk1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    int i7 = fk1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        yg7.s1(i7).i4(starsStatus2.users, false);
                                                        yg7.s1(i7).b4(starsStatus2.chats, false);
                                                        fk1Var22.n.addAll(starsStatus2.history);
                                                        fk1Var22.h = starsStatus2.next_offset;
                                                        fk1Var22.w[i52] = false;
                                                        fk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        b41.e0(tL_error2);
                                                    }
                                                    if (fk1Var22.a() != z42 && (oj1Var2 = fk1Var22.f) != null) {
                                                        oj1Var2.run();
                                                    }
                                                    if (fk1Var22.b(i52) != z32) {
                                                        fk1Var22.e();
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
            } else if (i == 0 && this.s != null && jk1Var.c1) {
                zArr[i] = true;
                TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions2 = new TL_stars.TL_payments_getStarsTransactions();
                tL_payments_getStarsTransactions2.ton = false;
                tL_payments_getStarsTransactions2.peer = yg7.s1(i3).j1(j);
                tL_payments_getStarsTransactions2.offset = this.s;
                if (this.r.isEmpty()) {
                    i2 = 5;
                }
                tL_payments_getStarsTransactions2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions2, new RequestDelegate(this) {
                    public final fk1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final fk1 fk1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        oj1 oj1Var;
                                        oj1 oj1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        fk1 fk1Var22 = fk1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = fk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    yg7.s1(i6).i4(starsStatus.users, false);
                                                    yg7.s1(i6).b4(starsStatus.chats, false);
                                                    fk1Var22.r.addAll(starsStatus.history);
                                                    fk1Var22.s = starsStatus.next_offset;
                                                    fk1Var22.w[i52] = false;
                                                    fk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    b41.e0(tL_error2);
                                                }
                                                if (fk1Var22.a() != z42 && (oj1Var = fk1Var22.f) != null) {
                                                    oj1Var.run();
                                                }
                                                if (fk1Var22.b(i52) != z32) {
                                                    fk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                int i7 = fk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    yg7.s1(i7).i4(starsStatus2.users, false);
                                                    yg7.s1(i7).b4(starsStatus2.chats, false);
                                                    fk1Var22.n.addAll(starsStatus2.history);
                                                    fk1Var22.h = starsStatus2.next_offset;
                                                    fk1Var22.w[i52] = false;
                                                    fk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    b41.e0(tL_error2);
                                                }
                                                if (fk1Var22.a() != z42 && (oj1Var2 = fk1Var22.f) != null) {
                                                    oj1Var2.run();
                                                }
                                                if (fk1Var22.b(i52) != z32) {
                                                    fk1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final fk1 fk1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        oj1 oj1Var;
                                        oj1 oj1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        fk1 fk1Var22 = fk1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = fk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    yg7.s1(i6).i4(starsStatus.users, false);
                                                    yg7.s1(i6).b4(starsStatus.chats, false);
                                                    fk1Var22.r.addAll(starsStatus.history);
                                                    fk1Var22.s = starsStatus.next_offset;
                                                    fk1Var22.w[i52] = false;
                                                    fk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    b41.e0(tL_error2);
                                                }
                                                if (fk1Var22.a() != z42 && (oj1Var = fk1Var22.f) != null) {
                                                    oj1Var.run();
                                                }
                                                if (fk1Var22.b(i52) != z32) {
                                                    fk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                int i7 = fk1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    yg7.s1(i7).i4(starsStatus2.users, false);
                                                    yg7.s1(i7).b4(starsStatus2.chats, false);
                                                    fk1Var22.n.addAll(starsStatus2.history);
                                                    fk1Var22.h = starsStatus2.next_offset;
                                                    fk1Var22.w[i52] = false;
                                                    fk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    b41.e0(tL_error2);
                                                }
                                                if (fk1Var22.a() != z42 && (oj1Var2 = fk1Var22.f) != null) {
                                                    oj1Var2.run();
                                                }
                                                if (fk1Var22.b(i52) != z32) {
                                                    fk1Var22.e();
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
            bk1 bk1Var = this.b;
            if (i < bk1Var.getViewPages().length) {
                View view = bk1Var.getViewPages()[i];
                if (view instanceof dk1) {
                    dk1 dk1Var = (dk1) view;
                    pfc pfcVar = dk1Var.a;
                    pfcVar.g3.O(true);
                    if (pfcVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < pfcVar.getChildCount(); i2++) {
                            if (!(pfcVar.getChildAt(i2) instanceof kn4)) {
                            }
                        }
                    }
                    dk1Var.e.run();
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
        ek1 ek1Var = this.c;
        ArrayList arrayList = ek1Var.e;
        ArrayList arrayList2 = ek1Var.e;
        int size = arrayList.size();
        bk1 bk1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = ek1Var.h(bk1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << ek1Var.h(i2);
        }
        ek1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = ek1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        bk1Var.onTouchEvent(null);
        bk1Var.setPosition(i4);
        bk1Var.I();
        bk1Var.l(false);
        this.x.s();
    }

    public lc9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof dk1)) {
            return null;
        }
        return ((dk1) currentView).a;
    }
}
