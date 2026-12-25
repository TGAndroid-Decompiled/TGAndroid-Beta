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
public final class jm1 extends LinearLayout {
    public static final int H = 0;
    public final int a;
    public final fm1 b;
    public final im1 c;
    public final me d;
    public final FrameLayout e;
    public final long f;
    public final sl1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final nm1 y;

    public jm1(nm1 nm1Var, Activity activity, int i, long j, int i2, sl1 sl1Var, z6c z6cVar) {
        super(activity);
        this.y = nm1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = sl1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        fm1 fm1Var = new fm1(this, activity, z6cVar, nm1Var);
        this.b = fm1Var;
        im1 im1Var = new im1(this, activity, i, j, i2, z6cVar);
        this.c = im1Var;
        fm1Var.setAdapter(im1Var);
        n4d m = fm1Var.m(-2, true);
        ia5 ia5Var = nm1Var.g1;
        if (ia5Var != null) {
            ia5Var.c(fm1Var);
        }
        me meVar = new me((byte) 8, activity, this);
        this.d = meVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        m.setWrapContent(true);
        frameLayout.addView(m, eff.e(-2, 48, 48));
        meVar.addView(frameLayout, eff.e(-2, -2, 49));
        addView(fm1Var, eff.o(-1, -1));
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
                    tLMethod_payments_getStarsTransactions.peer = cq7.w1(i3).n1(j);
                    tLMethod_payments_getStarsTransactions.offset = this.n;
                    if (this.r.isEmpty()) {
                        i2 = 5;
                    }
                    tLMethod_payments_getStarsTransactions.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_getStarsTransactions, new RequestDelegate(this) {
                        public final jm1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final jm1 jm1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            sl1 sl1Var;
                                            sl1 sl1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            jm1 jm1Var2 = jm1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = jm1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        cq7.w1(i6).p4(starsStatus.users, false);
                                                        cq7.w1(i6).i4(starsStatus.chats, false);
                                                        jm1Var2.s.addAll(starsStatus.history);
                                                        jm1Var2.w = starsStatus.next_offset;
                                                        jm1Var2.x[i5] = false;
                                                        jm1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        b61.e0(tL_error2);
                                                    }
                                                    if (jm1Var2.a() != z4 && (sl1Var = jm1Var2.h) != null) {
                                                        sl1Var.run();
                                                    }
                                                    if (jm1Var2.b(i5) != z3) {
                                                        jm1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = jm1Var2.x;
                                                    int i7 = jm1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        cq7.w1(i7).p4(starsStatus2.users, false);
                                                        cq7.w1(i7).i4(starsStatus2.chats, false);
                                                        jm1Var2.r.addAll(starsStatus2.history);
                                                        jm1Var2.n = starsStatus2.next_offset;
                                                        zArr2[i5] = false;
                                                        jm1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        jm1Var2.n = null;
                                                        zArr2[i5] = false;
                                                        if (jm1Var2.y.e1) {
                                                            b61.e0(tL_error2);
                                                        }
                                                    }
                                                    if (jm1Var2.a() != z4 && (sl1Var2 = jm1Var2.h) != null) {
                                                        sl1Var2.run();
                                                    }
                                                    if (jm1Var2.b(i5) != z3) {
                                                        jm1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final jm1 jm1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            sl1 sl1Var;
                                            sl1 sl1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            jm1 jm1Var22 = jm1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = jm1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        cq7.w1(i6).p4(starsStatus.users, false);
                                                        cq7.w1(i6).i4(starsStatus.chats, false);
                                                        jm1Var22.s.addAll(starsStatus.history);
                                                        jm1Var22.w = starsStatus.next_offset;
                                                        jm1Var22.x[i52] = false;
                                                        jm1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        b61.e0(tL_error2);
                                                    }
                                                    if (jm1Var22.a() != z42 && (sl1Var = jm1Var22.h) != null) {
                                                        sl1Var.run();
                                                    }
                                                    if (jm1Var22.b(i52) != z32) {
                                                        jm1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = jm1Var22.x;
                                                    int i7 = jm1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        cq7.w1(i7).p4(starsStatus2.users, false);
                                                        cq7.w1(i7).i4(starsStatus2.chats, false);
                                                        jm1Var22.r.addAll(starsStatus2.history);
                                                        jm1Var22.n = starsStatus2.next_offset;
                                                        zArr2[i52] = false;
                                                        jm1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        jm1Var22.n = null;
                                                        zArr2[i52] = false;
                                                        if (jm1Var22.y.e1) {
                                                            b61.e0(tL_error2);
                                                        }
                                                    }
                                                    if (jm1Var22.a() != z42 && (sl1Var2 = jm1Var22.h) != null) {
                                                        sl1Var2.run();
                                                    }
                                                    if (jm1Var22.b(i52) != z32) {
                                                        jm1Var22.e();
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
                tLMethod_payments_getStarsTransactions2.peer = cq7.w1(i3).n1(j);
                tLMethod_payments_getStarsTransactions2.offset = this.w;
                if (this.s.isEmpty()) {
                    i2 = 5;
                }
                tLMethod_payments_getStarsTransactions2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_getStarsTransactions2, new RequestDelegate(this) {
                    public final jm1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final jm1 jm1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        sl1 sl1Var;
                                        sl1 sl1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        jm1 jm1Var22 = jm1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = jm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    cq7.w1(i6).p4(starsStatus.users, false);
                                                    cq7.w1(i6).i4(starsStatus.chats, false);
                                                    jm1Var22.s.addAll(starsStatus.history);
                                                    jm1Var22.w = starsStatus.next_offset;
                                                    jm1Var22.x[i52] = false;
                                                    jm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    b61.e0(tL_error2);
                                                }
                                                if (jm1Var22.a() != z42 && (sl1Var = jm1Var22.h) != null) {
                                                    sl1Var.run();
                                                }
                                                if (jm1Var22.b(i52) != z32) {
                                                    jm1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = jm1Var22.x;
                                                int i7 = jm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    cq7.w1(i7).p4(starsStatus2.users, false);
                                                    cq7.w1(i7).i4(starsStatus2.chats, false);
                                                    jm1Var22.r.addAll(starsStatus2.history);
                                                    jm1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    jm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    jm1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (jm1Var22.y.e1) {
                                                        b61.e0(tL_error2);
                                                    }
                                                }
                                                if (jm1Var22.a() != z42 && (sl1Var2 = jm1Var22.h) != null) {
                                                    sl1Var2.run();
                                                }
                                                if (jm1Var22.b(i52) != z32) {
                                                    jm1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final jm1 jm1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        sl1 sl1Var;
                                        sl1 sl1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        jm1 jm1Var22 = jm1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = jm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    cq7.w1(i6).p4(starsStatus.users, false);
                                                    cq7.w1(i6).i4(starsStatus.chats, false);
                                                    jm1Var22.s.addAll(starsStatus.history);
                                                    jm1Var22.w = starsStatus.next_offset;
                                                    jm1Var22.x[i52] = false;
                                                    jm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    b61.e0(tL_error2);
                                                }
                                                if (jm1Var22.a() != z42 && (sl1Var = jm1Var22.h) != null) {
                                                    sl1Var.run();
                                                }
                                                if (jm1Var22.b(i52) != z32) {
                                                    jm1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = jm1Var22.x;
                                                int i7 = jm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    cq7.w1(i7).p4(starsStatus2.users, false);
                                                    cq7.w1(i7).i4(starsStatus2.chats, false);
                                                    jm1Var22.r.addAll(starsStatus2.history);
                                                    jm1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    jm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    jm1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (jm1Var22.y.e1) {
                                                        b61.e0(tL_error2);
                                                    }
                                                }
                                                if (jm1Var22.a() != z42 && (sl1Var2 = jm1Var22.h) != null) {
                                                    sl1Var2.run();
                                                }
                                                if (jm1Var22.b(i52) != z32) {
                                                    jm1Var22.e();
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
            fm1 fm1Var = this.b;
            if (i < fm1Var.getViewPages().length) {
                View view = fm1Var.getViewPages()[i];
                if (view instanceof hm1) {
                    hm1 hm1Var = (hm1) view;
                    ptc ptcVar = hm1Var.a;
                    ptcVar.j3.O(true);
                    if (ptcVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < ptcVar.getChildCount(); i2++) {
                            if (!(ptcVar.getChildAt(i2) instanceof nt4)) {
                            }
                        }
                    }
                    hm1Var.e.run();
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
        im1 im1Var = this.c;
        ArrayList arrayList = im1Var.e;
        ArrayList arrayList2 = im1Var.e;
        int size = arrayList.size();
        fm1 fm1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = im1Var.h(fm1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << im1Var.h(i2);
        }
        im1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = im1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        fm1Var.onTouchEvent(null);
        fm1Var.setPosition(i4);
        fm1Var.J();
        fm1Var.n(false);
        this.y.s();
    }

    public un9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof hm1)) {
            return null;
        }
        return ((hm1) currentView).a;
    }
}
