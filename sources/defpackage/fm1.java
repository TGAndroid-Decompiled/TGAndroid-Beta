package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fm1 extends LinearLayout {
    public static final int H = 0;
    public final int a;
    public final bm1 b;
    public final em1 c;
    public final me d;
    public final FrameLayout e;
    public final long f;
    public final ol1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final jm1 y;

    public fm1(jm1 jm1Var, Activity activity, int i, long j, int i2, ol1 ol1Var, krd krdVar) {
        super(activity);
        this.y = jm1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = ol1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        bm1 bm1Var = new bm1(this, activity, krdVar, jm1Var);
        this.b = bm1Var;
        em1 em1Var = new em1(this, activity, i, j, i2, krdVar);
        this.c = em1Var;
        bm1Var.setAdapter(em1Var);
        epe k = bm1Var.k(-2, true);
        ea5 ea5Var = jm1Var.g1;
        if (ea5Var != null) {
            ea5Var.c(bm1Var);
        }
        me meVar = new me((byte) 8, activity, this);
        this.d = meVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        k.setWrapContent(true);
        frameLayout.addView(k, tzg.e(-2, 48, 48));
        meVar.addView(frameLayout, tzg.e(-2, -2, 49));
        addView(bm1Var, tzg.o(-1, -1));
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
                    ?? tLMethod = new TLMethod();
                    tLMethod.ton = true;
                    tLMethod.peer = kq7.w1(i3).n1(j);
                    tLMethod.offset = this.n;
                    if (this.r.isEmpty()) {
                        i2 = 5;
                    }
                    tLMethod.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate(this) {
                        public final fm1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final fm1 fm1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    an.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            ol1 ol1Var;
                                            ol1 ol1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            fm1 fm1Var2 = fm1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = fm1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        kq7.w1(i6).q4(starsStatus.users, false);
                                                        kq7.w1(i6).j4(starsStatus.chats, false);
                                                        fm1Var2.s.addAll(starsStatus.history);
                                                        fm1Var2.w = starsStatus.next_offset;
                                                        fm1Var2.x[i5] = false;
                                                        fm1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        x51.e0(tL_error2);
                                                    }
                                                    if (fm1Var2.a() != z4 && (ol1Var = fm1Var2.h) != null) {
                                                        ol1Var.run();
                                                    }
                                                    if (fm1Var2.b(i5) != z3) {
                                                        fm1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = fm1Var2.x;
                                                    int i7 = fm1Var2.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        kq7.w1(i7).q4(starsStatus2.users, false);
                                                        kq7.w1(i7).j4(starsStatus2.chats, false);
                                                        fm1Var2.r.addAll(starsStatus2.history);
                                                        fm1Var2.n = starsStatus2.next_offset;
                                                        zArr2[i5] = false;
                                                        fm1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        fm1Var2.n = null;
                                                        zArr2[i5] = false;
                                                        if (fm1Var2.y.e1) {
                                                            x51.e0(tL_error2);
                                                        }
                                                    }
                                                    if (fm1Var2.a() != z4 && (ol1Var2 = fm1Var2.h) != null) {
                                                        ol1Var2.run();
                                                    }
                                                    if (fm1Var2.b(i5) != z3) {
                                                        fm1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final fm1 fm1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    an.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            ol1 ol1Var;
                                            ol1 ol1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            fm1 fm1Var22 = fm1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = fm1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                        kq7.w1(i6).q4(starsStatus.users, false);
                                                        kq7.w1(i6).j4(starsStatus.chats, false);
                                                        fm1Var22.s.addAll(starsStatus.history);
                                                        fm1Var22.w = starsStatus.next_offset;
                                                        fm1Var22.x[i52] = false;
                                                        fm1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        x51.e0(tL_error2);
                                                    }
                                                    if (fm1Var22.a() != z42 && (ol1Var = fm1Var22.h) != null) {
                                                        ol1Var.run();
                                                    }
                                                    if (fm1Var22.b(i52) != z32) {
                                                        fm1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = fm1Var22.x;
                                                    int i7 = fm1Var22.a;
                                                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                        TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                        kq7.w1(i7).q4(starsStatus2.users, false);
                                                        kq7.w1(i7).j4(starsStatus2.chats, false);
                                                        fm1Var22.r.addAll(starsStatus2.history);
                                                        fm1Var22.n = starsStatus2.next_offset;
                                                        zArr2[i52] = false;
                                                        fm1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        fm1Var22.n = null;
                                                        zArr2[i52] = false;
                                                        if (fm1Var22.y.e1) {
                                                            x51.e0(tL_error2);
                                                        }
                                                    }
                                                    if (fm1Var22.a() != z42 && (ol1Var2 = fm1Var22.h) != null) {
                                                        ol1Var2.run();
                                                    }
                                                    if (fm1Var22.b(i52) != z32) {
                                                        fm1Var22.e();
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
                ?? tLMethod2 = new TLMethod();
                tLMethod2.ton = false;
                tLMethod2.peer = kq7.w1(i3).n1(j);
                tLMethod2.offset = this.w;
                if (this.s.isEmpty()) {
                    i2 = 5;
                }
                tLMethod2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod2, new RequestDelegate(this) {
                    public final fm1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final fm1 fm1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        ol1 ol1Var;
                                        ol1 ol1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        fm1 fm1Var22 = fm1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = fm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    kq7.w1(i6).q4(starsStatus.users, false);
                                                    kq7.w1(i6).j4(starsStatus.chats, false);
                                                    fm1Var22.s.addAll(starsStatus.history);
                                                    fm1Var22.w = starsStatus.next_offset;
                                                    fm1Var22.x[i52] = false;
                                                    fm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    x51.e0(tL_error2);
                                                }
                                                if (fm1Var22.a() != z42 && (ol1Var = fm1Var22.h) != null) {
                                                    ol1Var.run();
                                                }
                                                if (fm1Var22.b(i52) != z32) {
                                                    fm1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = fm1Var22.x;
                                                int i7 = fm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    kq7.w1(i7).q4(starsStatus2.users, false);
                                                    kq7.w1(i7).j4(starsStatus2.chats, false);
                                                    fm1Var22.r.addAll(starsStatus2.history);
                                                    fm1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    fm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    fm1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (fm1Var22.y.e1) {
                                                        x51.e0(tL_error2);
                                                    }
                                                }
                                                if (fm1Var22.a() != z42 && (ol1Var2 = fm1Var22.h) != null) {
                                                    ol1Var2.run();
                                                }
                                                if (fm1Var22.b(i52) != z32) {
                                                    fm1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final fm1 fm1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        ol1 ol1Var;
                                        ol1 ol1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        fm1 fm1Var22 = fm1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = fm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                                                    kq7.w1(i6).q4(starsStatus.users, false);
                                                    kq7.w1(i6).j4(starsStatus.chats, false);
                                                    fm1Var22.s.addAll(starsStatus.history);
                                                    fm1Var22.w = starsStatus.next_offset;
                                                    fm1Var22.x[i52] = false;
                                                    fm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    x51.e0(tL_error2);
                                                }
                                                if (fm1Var22.a() != z42 && (ol1Var = fm1Var22.h) != null) {
                                                    ol1Var.run();
                                                }
                                                if (fm1Var22.b(i52) != z32) {
                                                    fm1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = fm1Var22.x;
                                                int i7 = fm1Var22.a;
                                                if (tLObject2 instanceof TL_stars.StarsStatus) {
                                                    TL_stars.StarsStatus starsStatus2 = (TL_stars.StarsStatus) tLObject2;
                                                    kq7.w1(i7).q4(starsStatus2.users, false);
                                                    kq7.w1(i7).j4(starsStatus2.chats, false);
                                                    fm1Var22.r.addAll(starsStatus2.history);
                                                    fm1Var22.n = starsStatus2.next_offset;
                                                    zArr2[i52] = false;
                                                    fm1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    fm1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (fm1Var22.y.e1) {
                                                        x51.e0(tL_error2);
                                                    }
                                                }
                                                if (fm1Var22.a() != z42 && (ol1Var2 = fm1Var22.h) != null) {
                                                    ol1Var2.run();
                                                }
                                                if (fm1Var22.b(i52) != z32) {
                                                    fm1Var22.e();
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
            bm1 bm1Var = this.b;
            if (i < bm1Var.getViewPages().length) {
                View view = bm1Var.getViewPages()[i];
                if (view instanceof dm1) {
                    dm1 dm1Var = (dm1) view;
                    cee ceeVar = dm1Var.a;
                    ceeVar.j3.O(true);
                    if (ceeVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < ceeVar.getChildCount(); i2++) {
                            if (!(ceeVar.getChildAt(i2) instanceof it4)) {
                            }
                        }
                    }
                    dm1Var.e.run();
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
        em1 em1Var = this.c;
        ArrayList arrayList = em1Var.e;
        ArrayList arrayList2 = em1Var.e;
        int size = arrayList.size();
        bm1 bm1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = em1Var.h(bm1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << em1Var.h(i2);
        }
        em1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = em1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        bm1Var.onTouchEvent(null);
        bm1Var.setPosition(i4);
        bm1Var.J();
        bm1Var.m(false);
        this.y.s();
    }

    public oo9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof dm1)) {
            return null;
        }
        return ((dm1) currentView).a;
    }
}
