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
public final class vk1 extends LinearLayout {
    public static final int H = 0;
    public final int a;
    public final rk1 b;
    public final uk1 c;
    public final ie d;
    public final FrameLayout e;
    public final long f;
    public final ek1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final zk1 y;

    public vk1(zk1 zk1Var, Activity activity, int i, long j, int i2, ek1 ek1Var, ule uleVar) {
        super(activity);
        this.y = zk1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = ek1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        rk1 rk1Var = new rk1(this, activity, uleVar, zk1Var);
        this.b = rk1Var;
        uk1 uk1Var = new uk1(this, activity, i, j, i2, uleVar);
        this.c = uk1Var;
        rk1Var.setAdapter(uk1Var);
        pjf l = rk1Var.l(-2, true);
        d65 d65Var = zk1Var.g1;
        if (d65Var != null) {
            d65Var.c(rk1Var);
        }
        ie ieVar = new ie((byte) 9, activity, this);
        this.d = ieVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        l.setWrapContent(true);
        frameLayout.addView(l, euh.e(-2, 48, 48));
        ieVar.addView(frameLayout, euh.e(-2, -2, 49));
        addView(rk1Var, euh.o(-1, -1));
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
                    tLMethod.peer = mk7.w1(i3).n1(j);
                    tLMethod.offset = this.n;
                    if (this.r.isEmpty()) {
                        i2 = 5;
                    }
                    tLMethod.limit = i2;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate(this) {
                        public final vk1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (r5) {
                                case 0:
                                    final vk1 vk1Var = this.b;
                                    final int i4 = i;
                                    final boolean z = a;
                                    final boolean z2 = b;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            ek1 ek1Var;
                                            ek1 ek1Var2;
                                            byte b2 = r7;
                                            boolean z3 = z2;
                                            boolean z4 = z;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i5 = i4;
                                            TLObject tLObject2 = tLObject;
                                            vk1 vk1Var2 = vk1Var;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = vk1Var2.a;
                                                    if (tLObject2 instanceof ajd) {
                                                        ajd ajdVar = (ajd) tLObject2;
                                                        mk7.w1(i6).o4(ajdVar.users, false);
                                                        mk7.w1(i6).h4(ajdVar.chats, false);
                                                        vk1Var2.s.addAll(ajdVar.history);
                                                        vk1Var2.w = ajdVar.next_offset;
                                                        vk1Var2.x[i5] = false;
                                                        vk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        v41.e0(tL_error2);
                                                    }
                                                    if (vk1Var2.a() != z4 && (ek1Var = vk1Var2.h) != null) {
                                                        ek1Var.run();
                                                    }
                                                    if (vk1Var2.b(i5) != z3) {
                                                        vk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = vk1Var2.x;
                                                    int i7 = vk1Var2.a;
                                                    if (tLObject2 instanceof ajd) {
                                                        ajd ajdVar2 = (ajd) tLObject2;
                                                        mk7.w1(i7).o4(ajdVar2.users, false);
                                                        mk7.w1(i7).h4(ajdVar2.chats, false);
                                                        vk1Var2.r.addAll(ajdVar2.history);
                                                        vk1Var2.n = ajdVar2.next_offset;
                                                        zArr2[i5] = false;
                                                        vk1Var2.d();
                                                    } else if (tL_error2 != null) {
                                                        vk1Var2.n = null;
                                                        zArr2[i5] = false;
                                                        if (vk1Var2.y.e1) {
                                                            v41.e0(tL_error2);
                                                        }
                                                    }
                                                    if (vk1Var2.a() != z4 && (ek1Var2 = vk1Var2.h) != null) {
                                                        ek1Var2.run();
                                                    }
                                                    if (vk1Var2.b(i5) != z3) {
                                                        vk1Var2.e();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    final vk1 vk1Var2 = this.b;
                                    final int i5 = i;
                                    final boolean z3 = a;
                                    final boolean z4 = b;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            ek1 ek1Var;
                                            ek1 ek1Var2;
                                            byte b2 = r7;
                                            boolean z32 = z4;
                                            boolean z42 = z3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            int i52 = i5;
                                            TLObject tLObject2 = tLObject;
                                            vk1 vk1Var22 = vk1Var2;
                                            switch (b2) {
                                                case 0:
                                                    int i6 = vk1Var22.a;
                                                    if (tLObject2 instanceof ajd) {
                                                        ajd ajdVar = (ajd) tLObject2;
                                                        mk7.w1(i6).o4(ajdVar.users, false);
                                                        mk7.w1(i6).h4(ajdVar.chats, false);
                                                        vk1Var22.s.addAll(ajdVar.history);
                                                        vk1Var22.w = ajdVar.next_offset;
                                                        vk1Var22.x[i52] = false;
                                                        vk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        v41.e0(tL_error2);
                                                    }
                                                    if (vk1Var22.a() != z42 && (ek1Var = vk1Var22.h) != null) {
                                                        ek1Var.run();
                                                    }
                                                    if (vk1Var22.b(i52) != z32) {
                                                        vk1Var22.e();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    boolean[] zArr2 = vk1Var22.x;
                                                    int i7 = vk1Var22.a;
                                                    if (tLObject2 instanceof ajd) {
                                                        ajd ajdVar2 = (ajd) tLObject2;
                                                        mk7.w1(i7).o4(ajdVar2.users, false);
                                                        mk7.w1(i7).h4(ajdVar2.chats, false);
                                                        vk1Var22.r.addAll(ajdVar2.history);
                                                        vk1Var22.n = ajdVar2.next_offset;
                                                        zArr2[i52] = false;
                                                        vk1Var22.d();
                                                    } else if (tL_error2 != null) {
                                                        vk1Var22.n = null;
                                                        zArr2[i52] = false;
                                                        if (vk1Var22.y.e1) {
                                                            v41.e0(tL_error2);
                                                        }
                                                    }
                                                    if (vk1Var22.a() != z42 && (ek1Var2 = vk1Var22.h) != null) {
                                                        ek1Var2.run();
                                                    }
                                                    if (vk1Var22.b(i52) != z32) {
                                                        vk1Var22.e();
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
                tLMethod2.peer = mk7.w1(i3).n1(j);
                tLMethod2.offset = this.w;
                if (this.s.isEmpty()) {
                    i2 = 5;
                }
                tLMethod2.limit = i2;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod2, new RequestDelegate(this) {
                    public final vk1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                final vk1 vk1Var = this.b;
                                final int i4 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        ek1 ek1Var;
                                        ek1 ek1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z2;
                                        boolean z42 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i4;
                                        TLObject tLObject2 = tLObject;
                                        vk1 vk1Var22 = vk1Var;
                                        switch (b2) {
                                            case 0:
                                                int i6 = vk1Var22.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar = (ajd) tLObject2;
                                                    mk7.w1(i6).o4(ajdVar.users, false);
                                                    mk7.w1(i6).h4(ajdVar.chats, false);
                                                    vk1Var22.s.addAll(ajdVar.history);
                                                    vk1Var22.w = ajdVar.next_offset;
                                                    vk1Var22.x[i52] = false;
                                                    vk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    v41.e0(tL_error2);
                                                }
                                                if (vk1Var22.a() != z42 && (ek1Var = vk1Var22.h) != null) {
                                                    ek1Var.run();
                                                }
                                                if (vk1Var22.b(i52) != z32) {
                                                    vk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = vk1Var22.x;
                                                int i7 = vk1Var22.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar2 = (ajd) tLObject2;
                                                    mk7.w1(i7).o4(ajdVar2.users, false);
                                                    mk7.w1(i7).h4(ajdVar2.chats, false);
                                                    vk1Var22.r.addAll(ajdVar2.history);
                                                    vk1Var22.n = ajdVar2.next_offset;
                                                    zArr2[i52] = false;
                                                    vk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    vk1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (vk1Var22.y.e1) {
                                                        v41.e0(tL_error2);
                                                    }
                                                }
                                                if (vk1Var22.a() != z42 && (ek1Var2 = vk1Var22.h) != null) {
                                                    ek1Var2.run();
                                                }
                                                if (vk1Var22.b(i52) != z32) {
                                                    vk1Var22.e();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final vk1 vk1Var2 = this.b;
                                final int i5 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        ek1 ek1Var;
                                        ek1 ek1Var2;
                                        byte b2 = r7;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i52 = i5;
                                        TLObject tLObject2 = tLObject;
                                        vk1 vk1Var22 = vk1Var2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = vk1Var22.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar = (ajd) tLObject2;
                                                    mk7.w1(i6).o4(ajdVar.users, false);
                                                    mk7.w1(i6).h4(ajdVar.chats, false);
                                                    vk1Var22.s.addAll(ajdVar.history);
                                                    vk1Var22.w = ajdVar.next_offset;
                                                    vk1Var22.x[i52] = false;
                                                    vk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    v41.e0(tL_error2);
                                                }
                                                if (vk1Var22.a() != z42 && (ek1Var = vk1Var22.h) != null) {
                                                    ek1Var.run();
                                                }
                                                if (vk1Var22.b(i52) != z32) {
                                                    vk1Var22.e();
                                                    return;
                                                }
                                                return;
                                            default:
                                                boolean[] zArr2 = vk1Var22.x;
                                                int i7 = vk1Var22.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar2 = (ajd) tLObject2;
                                                    mk7.w1(i7).o4(ajdVar2.users, false);
                                                    mk7.w1(i7).h4(ajdVar2.chats, false);
                                                    vk1Var22.r.addAll(ajdVar2.history);
                                                    vk1Var22.n = ajdVar2.next_offset;
                                                    zArr2[i52] = false;
                                                    vk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    vk1Var22.n = null;
                                                    zArr2[i52] = false;
                                                    if (vk1Var22.y.e1) {
                                                        v41.e0(tL_error2);
                                                    }
                                                }
                                                if (vk1Var22.a() != z42 && (ek1Var2 = vk1Var22.h) != null) {
                                                    ek1Var2.run();
                                                }
                                                if (vk1Var22.b(i52) != z32) {
                                                    vk1Var22.e();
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
            rk1 rk1Var = this.b;
            if (i < rk1Var.getViewPages().length) {
                View view = rk1Var.getViewPages()[i];
                if (view instanceof tk1) {
                    tk1 tk1Var = (tk1) view;
                    l8f l8fVar = tk1Var.a;
                    l8fVar.j3.O(true);
                    if (l8fVar.canScrollVertically(1)) {
                        for (int i2 = 0; i2 < l8fVar.getChildCount(); i2++) {
                            if (!(l8fVar.getChildAt(i2) instanceof lp4)) {
                            }
                        }
                    }
                    tk1Var.e.run();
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
        uk1 uk1Var = this.c;
        ArrayList arrayList = uk1Var.e;
        ArrayList arrayList2 = uk1Var.e;
        int size = arrayList.size();
        rk1 rk1Var = this.b;
        if (size == 0) {
            h = -1;
        } else {
            h = uk1Var.h(rk1Var.getCurrentPosition());
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << uk1Var.h(i2);
        }
        uk1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = uk1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        rk1Var.onTouchEvent(null);
        rk1Var.setPosition(i4);
        rk1Var.J();
        rk1Var.n(false);
        this.y.s();
    }

    public ch9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof tk1)) {
            return null;
        }
        return ((tk1) currentView).a;
    }
}
