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
public final class gj1 extends LinearLayout {
    public static final int y = 0;
    public final int a;
    public final cj1 b;
    public final fj1 c;
    public final zc d;
    public final long e;
    public final pi1 f;
    public String h;
    public final ArrayList n;
    public final ArrayList r;
    public String s;
    public final boolean[] w;
    public final kj1 x;

    public gj1(kj1 kj1Var, Activity activity, int i, long j, int i2, pi1 pi1Var, trb trbVar) {
        super(activity);
        this.x = kj1Var;
        this.h = "";
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.s = "";
        this.w = new boolean[]{false, false};
        this.a = i;
        this.e = j;
        this.f = pi1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        cj1 cj1Var = new cj1(this, activity, trbVar, kj1Var);
        this.b = cj1Var;
        fj1 fj1Var = new fj1(this, activity, i, j, i2, trbVar);
        this.c = fj1Var;
        cj1Var.setAdapter(fj1Var);
        tmc l = cj1Var.l(-2, true);
        n05 n05Var = kj1Var.d1;
        if (n05Var != null) {
            n05Var.c(cj1Var);
        }
        zc zcVar = new zc((byte) 8, activity, this);
        this.d = zcVar;
        zcVar.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        zcVar.addView(l, rwe.e(-1, 48, 48));
        addView(cj1Var, rwe.o(-1, -1));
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
            kj1 kj1Var = this.x;
            int i3 = this.a;
            if (i == 1) {
                if (this.h != null && kj1Var.b1) {
                    zArr[i] = true;
                    TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
                    tL_payments_getStarsTransactions.ton = true;
                    tL_payments_getStarsTransactions.peer = ef7.s1(i3).j1(j);
                    tL_payments_getStarsTransactions.offset = this.h;
                    if (this.n.isEmpty()) {
                        i2 = 5;
                    }
                    tL_payments_getStarsTransactions.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) {
                        public final gj1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final gj1 gj1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            pi1 pi1Var;
                                            pi1 pi1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            gj1 gj1Var2 = gj1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = gj1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        ef7.s1(i6).j4(starsStatus.users, false);
                                                        ef7.s1(i6).c4(starsStatus.chats, false);
                                                        gj1Var2.r.addAll(starsStatus.history);
                                                        gj1Var2.s = starsStatus.next_offset;
                                                        gj1Var2.w[i5] = false;
                                                        gj1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        e31.e0(tL_error2);
                                                    }
                                                    if (gj1Var2.a() != z4 && (pi1Var = gj1Var2.f) != null) {
                                                        pi1Var.run();
                                                    }
                                                    if (gj1Var2.b(i5) != z3) {
                                                        gj1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    int i7 = gj1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        ef7.s1(i7).j4(starsStatus2.users, false);
                                                        ef7.s1(i7).c4(starsStatus2.chats, false);
                                                        gj1Var2.n.addAll(starsStatus2.history);
                                                        gj1Var2.h = starsStatus2.next_offset;
                                                        gj1Var2.w[i5] = false;
                                                        gj1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        e31.e0(tL_error2);
                                                    }
                                                    if (gj1Var2.a() != z4 && (pi1Var2 = gj1Var2.f) != null) {
                                                        pi1Var2.run();
                                                    }
                                                    if (gj1Var2.b(i5) != z3) {
                                                        gj1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final gj1 gj1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            pi1 pi1Var;
                                            pi1 pi1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            gj1 gj1Var22 = gj1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = gj1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        ef7.s1(i6).j4(starsStatus.users, false);
                                                        ef7.s1(i6).c4(starsStatus.chats, false);
                                                        gj1Var22.r.addAll(starsStatus.history);
                                                        gj1Var22.s = starsStatus.next_offset;
                                                        gj1Var22.w[i52] = false;
                                                        gj1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        e31.e0(tL_error2);
                                                    }
                                                    if (gj1Var22.a() != z42 && (pi1Var = gj1Var22.f) != null) {
                                                        pi1Var.run();
                                                    }
                                                    if (gj1Var22.b(i52) != z32) {
                                                        gj1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    int i7 = gj1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        ef7.s1(i7).j4(starsStatus2.users, false);
                                                        ef7.s1(i7).c4(starsStatus2.chats, false);
                                                        gj1Var22.n.addAll(starsStatus2.history);
                                                        gj1Var22.h = starsStatus2.next_offset;
                                                        gj1Var22.w[i52] = false;
                                                        gj1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        e31.e0(tL_error2);
                                                    }
                                                    if (gj1Var22.a() != z42 && (pi1Var2 = gj1Var22.f) != null) {
                                                        pi1Var2.run();
                                                    }
                                                    if (gj1Var22.b(i52) != z32) {
                                                        gj1Var22.e();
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
            } else if (i == 0 && this.s != null && kj1Var.c1) {
                zArr[i] = true;
                TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions2 = new TL_stars.TL_payments_getStarsTransactions();
                tL_payments_getStarsTransactions2.ton = false;
                tL_payments_getStarsTransactions2.peer = ef7.s1(i3).j1(j);
                tL_payments_getStarsTransactions2.offset = this.s;
                if (this.r.isEmpty()) {
                    i2 = 5;
                }
                tL_payments_getStarsTransactions2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tL_payments_getStarsTransactions2, new RequestDelegate(this) {
                    public final gj1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final gj1 gj1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        pi1 pi1Var;
                                        pi1 pi1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        gj1 gj1Var22 = gj1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = gj1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    ef7.s1(i6).j4(starsStatus.users, false);
                                                    ef7.s1(i6).c4(starsStatus.chats, false);
                                                    gj1Var22.r.addAll(starsStatus.history);
                                                    gj1Var22.s = starsStatus.next_offset;
                                                    gj1Var22.w[i52] = false;
                                                    gj1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    e31.e0(tL_error2);
                                                }
                                                if (gj1Var22.a() != z42 && (pi1Var = gj1Var22.f) != null) {
                                                    pi1Var.run();
                                                }
                                                if (gj1Var22.b(i52) != z32) {
                                                    gj1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                int i7 = gj1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    ef7.s1(i7).j4(starsStatus2.users, false);
                                                    ef7.s1(i7).c4(starsStatus2.chats, false);
                                                    gj1Var22.n.addAll(starsStatus2.history);
                                                    gj1Var22.h = starsStatus2.next_offset;
                                                    gj1Var22.w[i52] = false;
                                                    gj1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    e31.e0(tL_error2);
                                                }
                                                if (gj1Var22.a() != z42 && (pi1Var2 = gj1Var22.f) != null) {
                                                    pi1Var2.run();
                                                }
                                                if (gj1Var22.b(i52) != z32) {
                                                    gj1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final gj1 gj1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        pi1 pi1Var;
                                        pi1 pi1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        gj1 gj1Var22 = gj1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = gj1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    ef7.s1(i6).j4(starsStatus.users, false);
                                                    ef7.s1(i6).c4(starsStatus.chats, false);
                                                    gj1Var22.r.addAll(starsStatus.history);
                                                    gj1Var22.s = starsStatus.next_offset;
                                                    gj1Var22.w[i52] = false;
                                                    gj1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    e31.e0(tL_error2);
                                                }
                                                if (gj1Var22.a() != z42 && (pi1Var = gj1Var22.f) != null) {
                                                    pi1Var.run();
                                                }
                                                if (gj1Var22.b(i52) != z32) {
                                                    gj1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                int i7 = gj1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    ef7.s1(i7).j4(starsStatus2.users, false);
                                                    ef7.s1(i7).c4(starsStatus2.chats, false);
                                                    gj1Var22.n.addAll(starsStatus2.history);
                                                    gj1Var22.h = starsStatus2.next_offset;
                                                    gj1Var22.w[i52] = false;
                                                    gj1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    e31.e0(tL_error2);
                                                }
                                                if (gj1Var22.a() != z42 && (pi1Var2 = gj1Var22.f) != null) {
                                                    pi1Var2.run();
                                                }
                                                if (gj1Var22.b(i52) != z32) {
                                                    gj1Var22.e();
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
            cj1 cj1Var = this.b;
            if (i < cj1Var.getViewPages().length) {
                View view = cj1Var.getViewPages()[i];
                if (view instanceof ej1) {
                    ej1 ej1Var = (ej1) view;
                    odc odcVar = ej1Var.a;
                    odcVar.g3.O(true);
                    if (odcVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < odcVar.getChildCount(); i2++) {
                            if (!(odcVar.getChildAt(i2) instanceof ul4)) {
                            }
                        }
                    }
                    ej1Var.e.run();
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
        fj1 fj1Var = this.c;
        ArrayList arrayList = fj1Var.e;
        ArrayList arrayList2 = fj1Var.e;
        int size = arrayList.size();
        cj1 cj1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = fj1Var.h(cj1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << fj1Var.h(i2);
        }
        fj1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = fj1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        cj1Var.onTouchEvent(null);
        cj1Var.setPosition(i4);
        cj1Var.K();
        cj1Var.m(false);
        this.x.s();
    }

    public ra9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof ej1)) {
            return null;
        }
        return ((ej1) currentView).a;
    }
}
