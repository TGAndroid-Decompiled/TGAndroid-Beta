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
public final class uk1 extends LinearLayout {
    public static final int H = 0;
    public final int a;
    public final qk1 b;
    public final tk1 c;
    public final ie d;
    public final FrameLayout e;
    public final long f;
    public final dk1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final yk1 y;

    public uk1(yk1 yk1Var, Activity activity, int i, long j, int i2, dk1 dk1Var, wie wieVar) {
        super(activity);
        this.y = yk1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = dk1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        qk1 qk1Var = new qk1(this, activity, wieVar, yk1Var);
        this.b = qk1Var;
        tk1 tk1Var = new tk1(this, activity, i, j, i2, wieVar);
        this.c = tk1Var;
        qk1Var.setAdapter(tk1Var);
        sff l = qk1Var.l(-2, true);
        c65 c65Var = yk1Var.g1;
        if (c65Var != null) {
            c65Var.c(qk1Var);
        }
        ie ieVar = new ie((byte) 9, activity, this);
        this.d = ieVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        l.setWrapContent(true);
        frameLayout.addView(l, nqh.e(-2, 48, 48));
        ieVar.addView(frameLayout, nqh.e(-2, -2, 49));
        addView(qk1Var, nqh.o(-1, -1));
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
                    tLMethod.peer = gj7.w1(i3).n1(j);
                    tLMethod.offset = this.n;
                    if (this.r.isEmpty()) {
                        i2 = 5;
                    }
                    tLMethod.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate(this) {
                        public final uk1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final uk1 uk1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            dk1 dk1Var;
                                            dk1 dk1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            uk1 uk1Var2 = uk1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = uk1Var2.a;
                                                    if (tLObject2 instanceof ggd) {
                                                        ggd ggdVar = (ggd) tLObject2;
                                                        gj7.w1(i6).q4(ggdVar.users, false);
                                                        gj7.w1(i6).j4(ggdVar.chats, false);
                                                        uk1Var2.s.addAll(ggdVar.history);
                                                        uk1Var2.w = ggdVar.next_offset;
                                                        uk1Var2.x[i5] = false;
                                                        uk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        u41.e0(tL_error2);
                                                    }
                                                    if (uk1Var2.a() != z4 && (dk1Var = uk1Var2.h) != null) {
                                                        dk1Var.run();
                                                    }
                                                    if (uk1Var2.b(i5) != z3) {
                                                        uk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = uk1Var2.x;
                                                    int i7 = uk1Var2.a;
                                                    if (tLObject2 instanceof ggd) {
                                                        ggd ggdVar2 = (ggd) tLObject2;
                                                        gj7.w1(i7).q4(ggdVar2.users, false);
                                                        gj7.w1(i7).j4(ggdVar2.chats, false);
                                                        uk1Var2.r.addAll(ggdVar2.history);
                                                        uk1Var2.n = ggdVar2.next_offset;
                                                        zArr2[i5] = false;
                                                        uk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        uk1Var2.n = null;
                                                        zArr2[i5] = false;
                                                        if (uk1Var2.y.e1) {
                                                            u41.e0(tL_error2);
                                                        }
                                                    }
                                                    if (uk1Var2.a() != z4 && (dk1Var2 = uk1Var2.h) != null) {
                                                        dk1Var2.run();
                                                    }
                                                    if (uk1Var2.b(i5) != z3) {
                                                        uk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final uk1 uk1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            dk1 dk1Var;
                                            dk1 dk1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            uk1 uk1Var22 = uk1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = uk1Var22.a;
                                                    if (tLObject2 instanceof ggd) {
                                                        ggd ggdVar = (ggd) tLObject2;
                                                        gj7.w1(i6).q4(ggdVar.users, false);
                                                        gj7.w1(i6).j4(ggdVar.chats, false);
                                                        uk1Var22.s.addAll(ggdVar.history);
                                                        uk1Var22.w = ggdVar.next_offset;
                                                        uk1Var22.x[i52] = false;
                                                        uk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        u41.e0(tL_error2);
                                                    }
                                                    if (uk1Var22.a() != z42 && (dk1Var = uk1Var22.h) != null) {
                                                        dk1Var.run();
                                                    }
                                                    if (uk1Var22.b(i52) != z32) {
                                                        uk1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = uk1Var22.x;
                                                    int i7 = uk1Var22.a;
                                                    if (tLObject2 instanceof ggd) {
                                                        ggd ggdVar2 = (ggd) tLObject2;
                                                        gj7.w1(i7).q4(ggdVar2.users, false);
                                                        gj7.w1(i7).j4(ggdVar2.chats, false);
                                                        uk1Var22.r.addAll(ggdVar2.history);
                                                        uk1Var22.n = ggdVar2.next_offset;
                                                        zArr2[i52] = false;
                                                        uk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        uk1Var22.n = null;
                                                        zArr2[i52] = false;
                                                        if (uk1Var22.y.e1) {
                                                            u41.e0(tL_error2);
                                                        }
                                                    }
                                                    if (uk1Var22.a() != z42 && (dk1Var2 = uk1Var22.h) != null) {
                                                        dk1Var2.run();
                                                    }
                                                    if (uk1Var22.b(i52) != z32) {
                                                        uk1Var22.e();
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
                tLMethod2.peer = gj7.w1(i3).n1(j);
                tLMethod2.offset = this.w;
                if (this.s.isEmpty()) {
                    i2 = 5;
                }
                tLMethod2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod2, new RequestDelegate(this) {
                    public final uk1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final uk1 uk1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        dk1 dk1Var;
                                        dk1 dk1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        uk1 uk1Var22 = uk1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = uk1Var22.a;
                                                if (tLObject2 instanceof ggd) {
                                                    ggd ggdVar = (ggd) tLObject2;
                                                    gj7.w1(i6).q4(ggdVar.users, false);
                                                    gj7.w1(i6).j4(ggdVar.chats, false);
                                                    uk1Var22.s.addAll(ggdVar.history);
                                                    uk1Var22.w = ggdVar.next_offset;
                                                    uk1Var22.x[i52] = false;
                                                    uk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    u41.e0(tL_error2);
                                                }
                                                if (uk1Var22.a() != z42 && (dk1Var = uk1Var22.h) != null) {
                                                    dk1Var.run();
                                                }
                                                if (uk1Var22.b(i52) != z32) {
                                                    uk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = uk1Var22.x;
                                                int i7 = uk1Var22.a;
                                                if (tLObject2 instanceof ggd) {
                                                    ggd ggdVar2 = (ggd) tLObject2;
                                                    gj7.w1(i7).q4(ggdVar2.users, false);
                                                    gj7.w1(i7).j4(ggdVar2.chats, false);
                                                    uk1Var22.r.addAll(ggdVar2.history);
                                                    uk1Var22.n = ggdVar2.next_offset;
                                                    zArr2[i52] = false;
                                                    uk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    uk1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (uk1Var22.y.e1) {
                                                        u41.e0(tL_error2);
                                                    }
                                                }
                                                if (uk1Var22.a() != z42 && (dk1Var2 = uk1Var22.h) != null) {
                                                    dk1Var2.run();
                                                }
                                                if (uk1Var22.b(i52) != z32) {
                                                    uk1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final uk1 uk1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        dk1 dk1Var;
                                        dk1 dk1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        uk1 uk1Var22 = uk1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = uk1Var22.a;
                                                if (tLObject2 instanceof ggd) {
                                                    ggd ggdVar = (ggd) tLObject2;
                                                    gj7.w1(i6).q4(ggdVar.users, false);
                                                    gj7.w1(i6).j4(ggdVar.chats, false);
                                                    uk1Var22.s.addAll(ggdVar.history);
                                                    uk1Var22.w = ggdVar.next_offset;
                                                    uk1Var22.x[i52] = false;
                                                    uk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    u41.e0(tL_error2);
                                                }
                                                if (uk1Var22.a() != z42 && (dk1Var = uk1Var22.h) != null) {
                                                    dk1Var.run();
                                                }
                                                if (uk1Var22.b(i52) != z32) {
                                                    uk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = uk1Var22.x;
                                                int i7 = uk1Var22.a;
                                                if (tLObject2 instanceof ggd) {
                                                    ggd ggdVar2 = (ggd) tLObject2;
                                                    gj7.w1(i7).q4(ggdVar2.users, false);
                                                    gj7.w1(i7).j4(ggdVar2.chats, false);
                                                    uk1Var22.r.addAll(ggdVar2.history);
                                                    uk1Var22.n = ggdVar2.next_offset;
                                                    zArr2[i52] = false;
                                                    uk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    uk1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (uk1Var22.y.e1) {
                                                        u41.e0(tL_error2);
                                                    }
                                                }
                                                if (uk1Var22.a() != z42 && (dk1Var2 = uk1Var22.h) != null) {
                                                    dk1Var2.run();
                                                }
                                                if (uk1Var22.b(i52) != z32) {
                                                    uk1Var22.e();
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
            qk1 qk1Var = this.b;
            if (i < qk1Var.getViewPages().length) {
                View view = qk1Var.getViewPages()[i];
                if (view instanceof sk1) {
                    sk1 sk1Var = (sk1) view;
                    t4f t4fVar = sk1Var.a;
                    t4fVar.j3.O(true);
                    if (t4fVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < t4fVar.getChildCount(); i2++) {
                            if (!(t4fVar.getChildAt(i2) instanceof kp4)) {
                            }
                        }
                    }
                    sk1Var.e.run();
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
        tk1 tk1Var = this.c;
        ArrayList arrayList = tk1Var.e;
        ArrayList arrayList2 = tk1Var.e;
        int size = arrayList.size();
        qk1 qk1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = tk1Var.h(qk1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << tk1Var.h(i2);
        }
        tk1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = tk1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        qk1Var.onTouchEvent(null);
        qk1Var.setPosition(i4);
        qk1Var.J();
        qk1Var.n(false);
        this.y.s();
    }

    public kf9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof sk1)) {
            return null;
        }
        return ((sk1) currentView).a;
    }
}
