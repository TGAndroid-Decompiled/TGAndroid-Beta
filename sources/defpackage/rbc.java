package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rbc extends FrameLayout implements nv7, pb4, vxb {
    public final qbc E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final hbc K;
    public long L;
    public long M;
    public final on0 N;
    public rm0 O;
    public rm0 P;
    public float Q;
    public float R;
    public iq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final on0 a;
    public boolean a0;
    public final on0 b;
    public int b0;
    public boolean c;
    public int c0;
    public boolean d;
    public Boolean d0;
    public final int e;
    public ValueAnimator e0;
    public final long f;
    public long f0;
    public boolean g0;
    public final yxb h;
    public qmc h0;
    public Runnable i0;
    public qmc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final gw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final fbc y;

    public rbc(Activity activity, gw1 gw1Var, int i, long j, boolean z, yxb yxbVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.N = new on0(0, new yac(this), f73Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = gw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = yxbVar;
        long j2 = -j;
        this.n = bf2.p0(lj7.s1(i).M0(Long.valueOf(j2)));
        boolean x = rlc.x(lj7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        this.w = !d37.v("topics_end_reached_", j2, dlc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, h3f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, h3f.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        fbc fbcVar = new fbc(this, activity, i, new qmc(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                rbc rbcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z11 = rbcVar.r;
                        int i5 = rbcVar.e;
                        lj7 s1 = lj7.s1(i5);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i5).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z12 = rbcVar.n;
                        int i6 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rbcVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((gic) o40.h(1, arrayList)).z |= 8;
                                            }
                                            rjcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rjcVar.M();
                                        z5 = true;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z12) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z8c z8cVar3 = z8cVar2;
                        if (z5) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = io4.g(((gic) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z14 = rbcVar.n;
                        int i11 = rbcVar.e;
                        lj7 s12 = lj7.s1(i11);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i11).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i11).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z15 = rbcVar.r;
                        if (!z15) {
                            int i12 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rbcVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rjcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rjcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i15 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i16 = pbc.b;
                                gic M12 = gic.M(pbc.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new yac(this), new yac(this), yxbVar);
        this.y = fbcVar;
        fbcVar.L1(new qmc(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                rbc rbcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z11 = rbcVar.r;
                        int i5 = rbcVar.e;
                        lj7 s1 = lj7.s1(i5);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i5).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z12 = rbcVar.n;
                        int i6 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rbcVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((gic) o40.h(1, arrayList)).z |= 8;
                                            }
                                            rjcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rjcVar.M();
                                        z5 = true;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z12) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z8c z8cVar3 = z8cVar2;
                        if (z5) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = io4.g(((gic) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z14 = rbcVar.n;
                        int i11 = rbcVar.e;
                        lj7 s12 = lj7.s1(i11);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i11).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i11).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z15 = rbcVar.r;
                        if (!z15) {
                            int i12 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rbcVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rjcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rjcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i15 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i16 = pbc.b;
                                gic M12 = gic.M(pbc.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        fbcVar.setWillNotDraw(false);
        fbcVar.h3.r = false;
        fbcVar.getContext();
        wh2 wh2Var = new wh2((ViewGroup) fbcVar, (byte) 8);
        fbcVar.g3 = wh2Var;
        fbcVar.setLayoutManager(wh2Var);
        frameLayout2.addView(fbcVar, h3f.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        fbcVar.k(new gbc(this, (byte) 0));
        if (x) {
            qbc qbcVar = new qbc(i, yxbVar, activity);
            this.E = qbcVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qbcVar.c(true, false, z2);
            qbcVar.setOnClickListener(new View.OnClickListener(this) {
                public final rbc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.cbc.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(qbcVar, h3f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        hbc hbcVar = new hbc(activity, i, new qmc(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                rbc rbcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z11 = rbcVar.r;
                        int i5 = rbcVar.e;
                        lj7 s1 = lj7.s1(i5);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i5).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z12 = rbcVar.n;
                        int i6 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rbcVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((gic) o40.h(1, arrayList)).z |= 8;
                                            }
                                            rjcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rjcVar.M();
                                        z5 = true;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z12) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z8c z8cVar3 = z8cVar2;
                        if (z5) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = io4.g(((gic) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z14 = rbcVar.n;
                        int i11 = rbcVar.e;
                        lj7 s12 = lj7.s1(i11);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i11).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i11).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z15 = rbcVar.r;
                        if (!z15) {
                            int i12 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rbcVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rjcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rjcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i15 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i16 = pbc.b;
                                gic M12 = gic.M(pbc.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new yac(this), new yac(this), yxbVar);
        this.K = hbcVar;
        hbcVar.L1(new qmc(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                rbc rbcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z11 = rbcVar.r;
                        int i5 = rbcVar.e;
                        lj7 s1 = lj7.s1(i5);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i5).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z12 = rbcVar.n;
                        int i6 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rbcVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((gic) o40.h(1, arrayList)).z |= 8;
                                            }
                                            rjcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rjcVar.M();
                                        z5 = true;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z12) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z8c z8cVar3 = z8cVar2;
                        if (z5) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = io4.g(((gic) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z14 = rbcVar.n;
                        int i11 = rbcVar.e;
                        lj7 s12 = lj7.s1(i11);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i11).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i11).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z15 = rbcVar.r;
                        if (!z15) {
                            int i12 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rbcVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rjcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rjcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i15 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i16 = pbc.b;
                                gic M12 = gic.M(pbc.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        hbcVar.h3.r = false;
        hbcVar.setClipToPadding(false);
        hbcVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(hbcVar, h3f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        hbcVar.k(new gbc(this, (byte) 1));
        ImageView g = g(activity, 2131231892, new View.OnClickListener(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.cbc.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231892, new View.OnClickListener(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.cbc.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, h3f.e(44, 36, 51));
        viewGroup.addView(g2, h3f.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232367, new View.OnClickListener(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.cbc.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232367, new View.OnClickListener(this) {
            public final rbc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.cbc.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, h3f.e(44, 36, 51));
        viewGroup.addView(g4, h3f.e(64, 48, 51));
        lj7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = lj7.s1(i).a4;
        if (z && d37.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && d37.v("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.T = z3;
        if (z3) {
            i2 = 2131231894;
        } else {
            i2 = 2131231891;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.T) {
            i3 = 2131231892;
        } else {
            i3 = 2131231894;
        }
        g.setImageResource(i3);
        d(false);
        e();
        m();
        n();
    }

    public static ImageView g(Activity activity, int i, View.OnClickListener onClickListener) {
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(i);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setOnClickListener(onClickListener);
        r9f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = rv7.v5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            rv7.f(i3).b(this, i2);
            rv7.f(i3).b(this, 2);
            z8c z8cVar = lj7.s1(i3).j4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = z8cVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            z8cVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = lj7.s1(i3).j4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        rv7.f(i3).n(this, i2);
        rv7.f(i3).n(this, 2);
    }

    @Override
    public final void E(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231892);
            this.I.setImageResource(2131231891);
            SharedPreferences.Editor edit = lj7.s1(this.e).a4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void a(boolean z) {
        float f;
        if (this.U == z) {
            return;
        }
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.W) {
                this.d0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.T = !this.T;
        }
        this.U = z;
        this.W = true;
        float f2 = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new tjb(this, (byte) 13));
        this.e0.addListener(new haa((byte) 9, this, z));
        this.e0.setInterpolator(cd2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.t6));
    }

    public final void b() {
        int i = cyb.t6;
        yxb yxbVar = this.h;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(cyb.xi, yxbVar);
        int f = hp2.f(1.0f - this.V, u0, u02);
        int f2 = hp2.f(this.V, u0, u02);
        boolean z = this.a0;
        this.a0 = true;
        ImageView imageView = this.H;
        if (imageView != null && (!z || f != this.b0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.b0 = f;
        ImageView imageView2 = this.I;
        if (imageView2 != null && (!z || f2 != this.c0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.c0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.J;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.Q + this.R);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        boolean z2;
        ArrayList l = lj7.s1(this.e).j4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = lj7.w5;
            if ((intValue & 512) > 0) {
                lj7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + bm.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + bm.M(50.0f)));
            this.P.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.J) {
            canvas.clipPath(this.O.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.P.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        int i;
        int i2;
        int i3;
        on0 on0Var = this.N;
        float f = on0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView.setScaleY(bm.U1(0.4f, 1.0f, f));
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        int i5 = 8;
        if (i4 > 0) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView2.setScaleY(bm.U1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - on0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView3.setScaleY(bm.U1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView4.setScaleY(bm.U1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float U1 = bm.U1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(U1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.X1(h(nbc.c), bm.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + bm.X1(h(nbc.a), -bm.M(43.0f), 0));
    }

    public nbc getCurrentTabsPosition() {
        if (this.U) {
            return nbc.b;
        }
        if (this.T) {
            return nbc.c;
        }
        return nbc.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(nbc nbcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (nbcVar == nbc.b) {
            return this.V * f;
        }
        if ((nbcVar == nbc.a && !this.T) || (nbcVar == nbc.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                hbc hbcVar = this.K;
                if (i >= hbcVar.getChildCount()) {
                    break;
                }
                gic G = hbcVar.h3.G(RecyclerView.T(hbcVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                fbc fbcVar = this.y;
                if (i2 >= fbcVar.getChildCount()) {
                    break;
                }
                gic G2 = fbcVar.h3.G(RecyclerView.T(fbcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        z8c z8cVar = lj7.s1(this.e).j4;
        long j = this.f;
        if (!z8cVar.e(-j)) {
            z8cVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            qmc qmcVar = this.j0;
            if (qmcVar != null) {
                qmcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        qmc qmcVar2 = this.h0;
        if (qmcVar2 != null) {
            qmcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        gw1 gw1Var;
        TLRPC.Chat chat2;
        final rbc rbcVar;
        rbc rbcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final rbc rbcVar3;
        String M02;
        int i4;
        s06 s06Var;
        int i5 = this.e;
        final lj7 s1 = lj7.s1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            chat = s1.M0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i6 > 0) {
            user = s1.X1(Long.valueOf(j));
        } else {
            user = null;
        }
        gw1 gw1Var2 = this.s;
        final s06 L = s06.L(gw1Var2, view);
        if (bf2.p0(chat)) {
            long n = si3.n(tL_forumTopic.from_id);
            if (n == 0 || !bf2.A(i5, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat3 = chat;
            s06 s06Var2 = L;
            s06Var2.b(2131232102, hi6.M0(2131752048, null), new ba9(this, s06Var2, n, chat3, (byte) 16), false);
            long j2 = chat3.id;
            if (bf2.p0(chat3) && bf2.A(i5, chat3, 24)) {
                long j3 = chat3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = lj7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(n));
            s06 s06Var3 = s06Var2;
            if (X1 != null) {
                s06Var3 = s06Var2;
                if (bf2.w(2, M03)) {
                    s06Var2.b(2131232338, hi6.M0(2131753712, null), null, false);
                    c8 B = s06Var2.B();
                    B.setVisibility(8);
                    lj7 s12 = lj7.s1(i5);
                    vy5 vy5Var = new vy5(this, B, s06Var2, j2, X1, M03, (byte) 3);
                    s06Var3 = s06Var2;
                    s12.K0(M03, X1, vy5Var);
                }
            }
            rbcVar3 = this;
            r15 = 1;
            s06Var = s06Var3;
        } else {
            TLRPC.Chat chat4 = chat;
            if (!bf2.y(15, chat4) && !rlc.x(user)) {
                rbcVar = this;
                gw1Var = gw1Var2;
                chat2 = chat4;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232423;
                    i2 = 2131751411;
                } else {
                    i = 2131232303;
                    i2 = 2131751412;
                }
                int i7 = i;
                gw1Var = gw1Var2;
                chat2 = chat4;
                rbcVar = this;
                L.b(i7, hi6.M0(i2, null), new Runnable(rbcVar) {
                    public final rbc b;

                    {
                        this.b = rbcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var4 = L;
                        rbc rbcVar4 = this.b;
                        switch (b) {
                            case 0:
                                s06Var4.v();
                                s1.j4.t(-rbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rbcVar4.s);
                                return;
                            default:
                                s06Var4.v();
                                long j4 = rbcVar4.f;
                                lj7 lj7Var = s1;
                                lj7Var.w3(j4, tL_forumTopic3.id);
                                long j5 = rbcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                lj7Var.r3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                zl7.a0(rbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232808, hi6.M0(2131750664, null), new zac(rbcVar, (byte) 1), false);
                }
            }
            if (bf2.y(15, chat2) || rlc.x(user)) {
                L.b(2131232518, hi6.M0(2131751175, null), new Runnable(rbcVar) {
                    public final rbc b;

                    {
                        this.b = rbcVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        rbc rbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var4 = L;
                        switch (b) {
                            case 0:
                                s06Var4.v();
                                rbcVar4.s.presentFragment(f8c.g0(-rbcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                s06Var4.v();
                                lj7.s1(rbcVar4.e).j4.z(tL_forumTopic3.id, -rbcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                s06Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                rbc rbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rbcVar5.getContext());
                                String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = rbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = hi6.a0(null, null, 2131751457, lj7.s1(rbcVar5.e).j4.f(-rbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = hi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(hi6.M0(2131751557, null), new xp1(rbcVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = hi6.M0(2131748399, null);
                Runnable runnable = new Runnable(rbcVar) {
                    public final rbc b;

                    {
                        this.b = rbcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var4 = L;
                        rbc rbcVar4 = this.b;
                        switch (b) {
                            case 0:
                                s06Var4.v();
                                s1.j4.t(-rbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rbcVar4.s);
                                return;
                            default:
                                s06Var4.v();
                                long j4 = rbcVar4.f;
                                lj7 lj7Var = s1;
                                lj7Var.w3(j4, tL_forumTopic3.id);
                                long j5 = rbcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                lj7Var.r3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                zl7.a0(rbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                rbcVar2 = rbcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232225, M04, runnable, false);
            } else {
                rbcVar2 = rbcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = gw1Var.getCurrentAccount();
            yxb resourceProvider = gw1Var.getResourceProvider();
            long j5 = rbcVar2.f;
            ke2 ke2Var = new ke2(L, currentAccount, j5, j4, gw1Var, resourceProvider);
            s06 M = L.M();
            M.b(2131232067, hi6.M0(2131753742, null), new uo1(L, (byte) 0), false);
            gw1 gw1Var3 = gw1Var;
            M.b(2131232413, hi6.M0(2131744909, null), new ug7(L, currentAccount, j5, j4, M, gw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232268, hi6.M0(2131748019, null), new mv6(L, resourceProvider, currentAccount, ke2Var, (byte) 16), false);
            M.b(2131232116, hi6.M0(2131747559, null), new xz4(L, j5, j4, gw1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new le2(L, currentAccount, j5, j4, gw1Var3, resourceProvider), false);
            new me2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(rbcVar2.f, tL_forumTopic2.id, null)) {
                M0 = hi6.M0(2131743407, null);
                i3 = 2131232422;
            } else {
                M0 = hi6.M0(2131748025, null);
                i3 = 2131232266;
            }
            TLRPC.Chat chat5 = chat2;
            int i8 = i3;
            rbcVar3 = this;
            final s06 s06Var4 = L;
            s06Var4.b(i8, M0, new n6b((Object) rbcVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (bf2.i(i5, chat5, tL_forumTopic) && !rlc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = hi6.M0(2131745723, null);
                    i4 = 2131232416;
                } else {
                    M02 = hi6.M0(2131751998, null);
                    i4 = 2131232414;
                }
                s06Var4.b(i4, M02, new Runnable(rbcVar3) {
                    public final rbc b;

                    {
                        this.b = rbcVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        rbc rbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var42 = s06Var4;
                        switch (b) {
                            case 0:
                                s06Var42.v();
                                rbcVar4.s.presentFragment(f8c.g0(-rbcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                s06Var42.v();
                                lj7.s1(rbcVar4.e).j4.z(tL_forumTopic3.id, -rbcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                s06Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                rbc rbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rbcVar5.getContext());
                                String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = hi6.a0(null, null, 2131751457, lj7.s1(rbcVar5.e).j4.f(-rbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = hi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(hi6.M0(2131751557, null), new xp1(rbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            s06Var = s06Var4;
            if (bf2.e(i5, chat5, tL_forumTopic)) {
                s06Var4.b(2131232118, hi6.J0(1, "DeleteTopics"), new Runnable(rbcVar3) {
                    public final rbc b;

                    {
                        this.b = rbcVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        rbc rbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var42 = s06Var4;
                        switch (b) {
                            case 0:
                                s06Var42.v();
                                rbcVar4.s.presentFragment(f8c.g0(-rbcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                s06Var42.v();
                                lj7.s1(rbcVar4.e).j4.z(tL_forumTopic3.id, -rbcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                s06Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                rbc rbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rbcVar5.getContext());
                                String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = hi6.a0(null, null, 2131751457, lj7.s1(rbcVar5.e).j4.f(-rbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = hi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(hi6.M0(2131751557, null), new xp1(rbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                s06Var = s06Var4;
            }
        }
        boolean z2 = view instanceof mbc;
        yxb yxbVar = rbcVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(cyb.u0(cyb.A8, yxbVar));
            s06Var.Z(drawable);
            s06Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            s06Var.Z(cyb.Y(bm.M(16.0f), cyb.u0(cyb.X5, yxbVar)));
            s06Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int u0 = cyb.u0(cyb.X5, yxbVar);
            float f = M2;
            float f2 = M3;
            float[] fArr = new float[8];
            fArr[0] = 0.0f;
            fArr[r15] = 0.0f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(u0);
            s06Var.Z(shapeDrawable);
        }
        s06Var.c0();
        return r15;
    }

    public final void m() {
        iq1 iq1Var = this.S;
        if (iq1Var != null) {
            iq1Var.run();
        }
        f();
        float h = h(nbc.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(bm.X1(h, -bm.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = cyb.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        yxb yxbVar = this.h;
        ezb.s(imageView, i2, yxbVar, mode);
        ezb.s(this.G, i2, yxbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        fbc fbcVar = this.y;
        boolean canScrollHorizontally = fbcVar.canScrollHorizontally(-1);
        fbcVar.h3.O(true);
        if (!canScrollHorizontally) {
            fbcVar.A0(0);
        }
        hbc hbcVar = this.K;
        boolean canScrollVertically = hbcVar.canScrollVertically(-1);
        hbcVar.h3.O(true);
        if (!canScrollVertically) {
            hbcVar.A0(0);
        }
        bm.f3(new zac(this, (byte) 0));
    }

    public final void o(boolean z) {
        boolean z2;
        if (this.c && !this.d) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.b.a(z2, z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    public void setAllTopicsHidden(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        boolean z;
        this.f0 = j;
        fbc fbcVar = this.y;
        fbcVar.h3.O(true);
        fbcVar.invalidate();
        this.K.h3.O(true);
        qbc qbcVar = this.E;
        if (qbcVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            qbcVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(qmc qmcVar) {
        this.j0 = qmcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(qmc qmcVar) {
        this.h0 = qmcVar;
    }

    public void setSideMenuBackgroundDrawable(rm0 rm0Var) {
        this.O = rm0Var;
        rm0Var.s(bm.M(16.0f));
        this.O.r(bm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.Q = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.R = f;
        this.J.setTranslationY(f);
        f();
        c();
        invalidate();
    }

    public void setTabsEnabled(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (!z) {
            a(false);
        }
        o(true);
    }

    public void setTopMenuBackgroundDrawable(rm0 rm0Var) {
        this.P = rm0Var;
        rm0Var.s(bm.M(18.0f));
        this.P.r(bm.M(7.0f));
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        m();
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
