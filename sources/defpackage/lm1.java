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
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
public final class lm1 extends LinearLayout {
    public static final int H = 0;
    public final int a;
    public final hm1 b;
    public final km1 c;
    public final me d;
    public final FrameLayout e;
    public final long f;
    public final ul1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final pm1 y;

    public lm1(pm1 pm1Var, Activity activity, int i, long j, int i2, ul1 ul1Var, h8c h8cVar) {
        super(activity);
        this.y = pm1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = ul1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        hm1 hm1Var = new hm1(this, activity, h8cVar, pm1Var);
        this.b = hm1Var;
        km1 km1Var = new km1(this, activity, i, j, i2, h8cVar);
        this.c = km1Var;
        hm1Var.setAdapter(km1Var);
        y5d m = hm1Var.m(-2, true);
        ka5 ka5Var = pm1Var.g1;
        if (ka5Var != null) {
            ka5Var.c(hm1Var);
        }
        me meVar = new me((byte) 8, activity, this);
        this.d = meVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        m.setWrapContent(true);
        frameLayout.addView(m, mgf.e(-2, 48, 48));
        meVar.addView(frameLayout, mgf.e(-2, -2, 49));
        addView(hm1Var, mgf.o(-1, -1));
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
                    TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
                    tLMethod_payments_getStarsTransactions.ton = true;
                    tLMethod_payments_getStarsTransactions.peer = pq7.v1(i3).m1(j);
                    tLMethod_payments_getStarsTransactions.offset = this.n;
                    if (this.r.isEmpty()) {
                        i2 = 5;
                    }
                    tLMethod_payments_getStarsTransactions.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_getStarsTransactions, new RequestDelegate(this) {
                        public final lm1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final lm1 lm1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            ul1 ul1Var;
                                            ul1 ul1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            lm1 lm1Var2 = lm1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = lm1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        pq7.v1(i6).o4(starsStatus.users, false);
                                                        pq7.v1(i6).h4(starsStatus.chats, false);
                                                        lm1Var2.s.addAll(starsStatus.history);
                                                        lm1Var2.w = starsStatus.next_offset;
                                                        lm1Var2.x[i5] = false;
                                                        lm1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        d61.e0(tL_error2);
                                                    }
                                                    if (lm1Var2.a() != z4 && (ul1Var = lm1Var2.h) != null) {
                                                        ul1Var.run();
                                                    }
                                                    if (lm1Var2.b(i5) != z3) {
                                                        lm1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = lm1Var2.x;
                                                    int i7 = lm1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        pq7.v1(i7).o4(starsStatus2.users, false);
                                                        pq7.v1(i7).h4(starsStatus2.chats, false);
                                                        lm1Var2.r.addAll(starsStatus2.history);
                                                        lm1Var2.n = starsStatus2.next_offset;
                                                        zArr2[i5] = false;
                                                        lm1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        lm1Var2.n = null;
                                                        zArr2[i5] = false;
                                                        if (lm1Var2.y.e1) {
                                                            d61.e0(tL_error2);
                                                        }
                                                    }
                                                    if (lm1Var2.a() != z4 && (ul1Var2 = lm1Var2.h) != null) {
                                                        ul1Var2.run();
                                                    }
                                                    if (lm1Var2.b(i5) != z3) {
                                                        lm1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final lm1 lm1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            ul1 ul1Var;
                                            ul1 ul1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            lm1 lm1Var22 = lm1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = lm1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        pq7.v1(i6).o4(starsStatus.users, false);
                                                        pq7.v1(i6).h4(starsStatus.chats, false);
                                                        lm1Var22.s.addAll(starsStatus.history);
                                                        lm1Var22.w = starsStatus.next_offset;
                                                        lm1Var22.x[i52] = false;
                                                        lm1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        d61.e0(tL_error2);
                                                    }
                                                    if (lm1Var22.a() != z42 && (ul1Var = lm1Var22.h) != null) {
                                                        ul1Var.run();
                                                    }
                                                    if (lm1Var22.b(i52) != z32) {
                                                        lm1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = lm1Var22.x;
                                                    int i7 = lm1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        pq7.v1(i7).o4(starsStatus2.users, false);
                                                        pq7.v1(i7).h4(starsStatus2.chats, false);
                                                        lm1Var22.r.addAll(starsStatus2.history);
                                                        lm1Var22.n = starsStatus2.next_offset;
                                                        zArr2[i52] = false;
                                                        lm1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        lm1Var22.n = null;
                                                        zArr2[i52] = false;
                                                        if (lm1Var22.y.e1) {
                                                            d61.e0(tL_error2);
                                                        }
                                                    }
                                                    if (lm1Var22.a() != z42 && (ul1Var2 = lm1Var22.h) != null) {
                                                        ul1Var2.run();
                                                    }
                                                    if (lm1Var22.b(i52) != z32) {
                                                        lm1Var22.e();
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
                TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions2 = new TLMethod_payments_getStarsTransactions();
                tLMethod_payments_getStarsTransactions2.ton = false;
                tLMethod_payments_getStarsTransactions2.peer = pq7.v1(i3).m1(j);
                tLMethod_payments_getStarsTransactions2.offset = this.w;
                if (this.s.isEmpty()) {
                    i2 = 5;
                }
                tLMethod_payments_getStarsTransactions2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_getStarsTransactions2, new RequestDelegate(this) {
                    public final lm1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final lm1 lm1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        ul1 ul1Var;
                                        ul1 ul1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        lm1 lm1Var22 = lm1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = lm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    pq7.v1(i6).o4(starsStatus.users, false);
                                                    pq7.v1(i6).h4(starsStatus.chats, false);
                                                    lm1Var22.s.addAll(starsStatus.history);
                                                    lm1Var22.w = starsStatus.next_offset;
                                                    lm1Var22.x[i52] = false;
                                                    lm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    d61.e0(tL_error2);
                                                }
                                                if (lm1Var22.a() != z42 && (ul1Var = lm1Var22.h) != null) {
                                                    ul1Var.run();
                                                }
                                                if (lm1Var22.b(i52) != z32) {
                                                    lm1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = lm1Var22.x;
                                                int i7 = lm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    pq7.v1(i7).o4(starsStatus2.users, false);
                                                    pq7.v1(i7).h4(starsStatus2.chats, false);
                                                    lm1Var22.r.addAll(starsStatus2.history);
                                                    lm1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    lm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    lm1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (lm1Var22.y.e1) {
                                                        d61.e0(tL_error2);
                                                    }
                                                }
                                                if (lm1Var22.a() != z42 && (ul1Var2 = lm1Var22.h) != null) {
                                                    ul1Var2.run();
                                                }
                                                if (lm1Var22.b(i52) != z32) {
                                                    lm1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final lm1 lm1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        ul1 ul1Var;
                                        ul1 ul1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        lm1 lm1Var22 = lm1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = lm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    pq7.v1(i6).o4(starsStatus.users, false);
                                                    pq7.v1(i6).h4(starsStatus.chats, false);
                                                    lm1Var22.s.addAll(starsStatus.history);
                                                    lm1Var22.w = starsStatus.next_offset;
                                                    lm1Var22.x[i52] = false;
                                                    lm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    d61.e0(tL_error2);
                                                }
                                                if (lm1Var22.a() != z42 && (ul1Var = lm1Var22.h) != null) {
                                                    ul1Var.run();
                                                }
                                                if (lm1Var22.b(i52) != z32) {
                                                    lm1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = lm1Var22.x;
                                                int i7 = lm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    pq7.v1(i7).o4(starsStatus2.users, false);
                                                    pq7.v1(i7).h4(starsStatus2.chats, false);
                                                    lm1Var22.r.addAll(starsStatus2.history);
                                                    lm1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    lm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    lm1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (lm1Var22.y.e1) {
                                                        d61.e0(tL_error2);
                                                    }
                                                }
                                                if (lm1Var22.a() != z42 && (ul1Var2 = lm1Var22.h) != null) {
                                                    ul1Var2.run();
                                                }
                                                if (lm1Var22.b(i52) != z32) {
                                                    lm1Var22.e();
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
            hm1 hm1Var = this.b;
            if (i < hm1Var.getViewPages().length) {
                View view = hm1Var.getViewPages()[i];
                if (view instanceof jm1) {
                    jm1 jm1Var = (jm1) view;
                    yuc yucVar = jm1Var.a;
                    yucVar.j3.O(true);
                    if (yucVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < yucVar.getChildCount(); i2++) {
                            if (!(yucVar.getChildAt(i2) instanceof pt4)) {
                            }
                        }
                    }
                    jm1Var.e.run();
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
        km1 km1Var = this.c;
        ArrayList arrayList = km1Var.e;
        ArrayList arrayList2 = km1Var.e;
        int size = arrayList.size();
        hm1 hm1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = km1Var.h(hm1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << km1Var.h(i2);
        }
        km1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = km1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        hm1Var.onTouchEvent(null);
        hm1Var.setPosition(i4);
        hm1Var.J();
        hm1Var.n(false);
        this.y.s();
    }

    public uo9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof jm1)) {
            return null;
        }
        return ((jm1) currentView).a;
    }
}
