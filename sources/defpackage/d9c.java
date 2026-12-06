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
public final class d9c extends FrameLayout implements ut7, wa4, kvb {
    public final c9c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final t8c K;
    public long L;
    public long M;
    public final in0 N;
    public lm0 O;
    public lm0 P;
    public float Q;
    public float R;
    public hq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final in0 a;
    public boolean a0;
    public final in0 b;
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
    public final nvb h;
    public fkc h0;
    public Runnable i0;
    public fkc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final gw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final r8c y;

    public d9c(Activity activity, gw1 gw1Var, int i, long j, boolean z, nvb nvbVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 380L, true);
        this.b = new in0(1, this, n63Var, 380L, false);
        this.N = new in0(0, new l8c(this), n63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = gw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = nvbVar;
        long j2 = -j;
        this.n = se2.p0(qh7.s1(i).M0(Long.valueOf(j2)));
        boolean x = ijc.x(qh7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        this.w = !ez6.v("topics_end_reached_", j2, uic.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, n0f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, n0f.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        r8c r8cVar = new r8c(this, activity, i, new fkc(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                l6c l6cVar;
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
                d9c d9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z11 = d9cVar.r;
                        int i5 = d9cVar.e;
                        qh7 s1 = qh7.s1(i5);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i5).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z12 = d9cVar.n;
                        int i6 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (d9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yfc) f10.g(1, arrayList)).z |= 8;
                                            }
                                            hhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        hhcVar.M();
                                        z5 = true;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z12) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        l6c l6cVar3 = l6cVar2;
                        if (z5) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = xg4.g(((yfc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z14 = d9cVar.n;
                        int i11 = d9cVar.e;
                        qh7 s12 = qh7.s1(i11);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i11).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i11).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z15 = d9cVar.r;
                        if (!z15) {
                            int i12 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (d9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            hhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        hhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i15 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i16 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new l8c(this), new l8c(this), nvbVar);
        this.y = r8cVar;
        r8cVar.L1(new fkc(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                l6c l6cVar;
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
                d9c d9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z11 = d9cVar.r;
                        int i5 = d9cVar.e;
                        qh7 s1 = qh7.s1(i5);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i5).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z12 = d9cVar.n;
                        int i6 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (d9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yfc) f10.g(1, arrayList)).z |= 8;
                                            }
                                            hhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        hhcVar.M();
                                        z5 = true;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z12) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        l6c l6cVar3 = l6cVar2;
                        if (z5) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = xg4.g(((yfc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z14 = d9cVar.n;
                        int i11 = d9cVar.e;
                        qh7 s12 = qh7.s1(i11);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i11).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i11).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z15 = d9cVar.r;
                        if (!z15) {
                            int i12 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (d9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            hhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        hhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i15 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i16 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        r8cVar.setWillNotDraw(false);
        r8cVar.h3.r = false;
        r8cVar.getContext();
        jh2 jh2Var = new jh2((ViewGroup) r8cVar, (byte) 8);
        r8cVar.g3 = jh2Var;
        r8cVar.setLayoutManager(jh2Var);
        frameLayout2.addView(r8cVar, n0f.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        r8cVar.j(new s8c(this, (byte) 0));
        if (x) {
            c9c c9cVar = new c9c(i, nvbVar, activity);
            this.E = c9cVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c9cVar.c(true, false, z2);
            c9cVar.setOnClickListener(new View.OnClickListener(this) {
                public final d9c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.o8c.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(c9cVar, n0f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        t8c t8cVar = new t8c(activity, i, new fkc(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                l6c l6cVar;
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
                d9c d9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z11 = d9cVar.r;
                        int i5 = d9cVar.e;
                        qh7 s1 = qh7.s1(i5);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i5).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z12 = d9cVar.n;
                        int i6 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (d9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yfc) f10.g(1, arrayList)).z |= 8;
                                            }
                                            hhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        hhcVar.M();
                                        z5 = true;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z12) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        l6c l6cVar3 = l6cVar2;
                        if (z5) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = xg4.g(((yfc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z14 = d9cVar.n;
                        int i11 = d9cVar.e;
                        qh7 s12 = qh7.s1(i11);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i11).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i11).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z15 = d9cVar.r;
                        if (!z15) {
                            int i12 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (d9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            hhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        hhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i15 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i16 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new l8c(this), new l8c(this), nvbVar);
        this.K = t8cVar;
        t8cVar.L1(new fkc(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                l6c l6cVar;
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
                d9c d9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z11 = d9cVar.r;
                        int i5 = d9cVar.e;
                        qh7 s1 = qh7.s1(i5);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i5).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z12 = d9cVar.n;
                        int i6 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (d9cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        L.M(z4);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((yfc) f10.g(1, arrayList)).z |= 8;
                                            }
                                            hhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        hhcVar.M();
                                        z5 = true;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z12) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    L2.M(z7);
                                    arrayList.add(L2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        l6c l6cVar3 = l6cVar2;
                        if (z5) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = xg4.g(((yfc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z14 = d9cVar.n;
                        int i11 = d9cVar.e;
                        qh7 s12 = qh7.s1(i11);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i11).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i11).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z15 = d9cVar.r;
                        if (!z15) {
                            int i12 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (d9cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            L7.M(z10);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            hhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        hhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    L8.M(z9);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i15 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i16 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        t8cVar.h3.r = false;
        t8cVar.setClipToPadding(false);
        t8cVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(t8cVar, n0f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        t8cVar.j(new s8c(this, (byte) 1));
        ImageView g = g(activity, 2131231891, new View.OnClickListener(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.o8c.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231891, new View.OnClickListener(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.o8c.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, n0f.e(44, 36, 51));
        viewGroup.addView(g2, n0f.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232365, new View.OnClickListener(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.o8c.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232365, new View.OnClickListener(this) {
            public final d9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.o8c.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, n0f.e(44, 36, 51));
        viewGroup.addView(g4, n0f.e(64, 48, 51));
        qh7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = qh7.s1(i).a4;
        if (z && ez6.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && ez6.v("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.T = z3;
        if (z3) {
            i2 = 2131231893;
        } else {
            i2 = 2131231890;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.T) {
            i3 = 2131231891;
        } else {
            i3 = 2131231893;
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
        b7f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = yt7.v5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            yt7.f(i3).b(this, i2);
            yt7.f(i3).b(this, 2);
            l6c l6cVar = qh7.s1(i3).j4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = l6cVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            l6cVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = qh7.s1(i3).j4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        yt7.f(i3).n(this, i2);
        yt7.f(i3).n(this, 2);
    }

    @Override
    public final void J(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231891);
            this.I.setImageResource(2131231890);
            SharedPreferences.Editor edit = qh7.s1(this.e).a4.edit();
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
        ofFloat.addUpdateListener(new dxb(this, (byte) 9));
        this.e0.addListener(new m8a((byte) 9, this, z));
        this.e0.setInterpolator(uc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z6));
    }

    public final void b() {
        int i = svb.z6;
        nvb nvbVar = this.h;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.Di, nvbVar);
        int f = qo2.f(1.0f - this.V, w0, w02);
        int f2 = qo2.f(this.V, w0, w02);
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
        ArrayList l = qh7.s1(this.e).j4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = qh7.w5;
            if ((intValue & 512) > 0) {
                qh7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + ul.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + ul.M(50.0f)));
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
        in0 in0Var = this.N;
        float f = in0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(ul.T1(0.4f, 1.0f, f));
        imageView.setScaleY(ul.T1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(ul.T1(0.4f, 1.0f, f));
        imageView2.setScaleY(ul.T1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - in0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(ul.T1(0.4f, 1.0f, f2));
        imageView3.setScaleY(ul.T1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(ul.T1(0.4f, 1.0f, f2));
        imageView4.setScaleY(ul.T1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float T1 = ul.T1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(T1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - ul.M(50.0f)) - this.Q) + ul.W1(h(z8c.c), ul.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + ul.W1(h(z8c.a), -ul.M(43.0f), 0));
    }

    public z8c getCurrentTabsPosition() {
        if (this.U) {
            return z8c.b;
        }
        if (this.T) {
            return z8c.c;
        }
        return z8c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(z8c z8cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (z8cVar == z8c.b) {
            return this.V * f;
        }
        if ((z8cVar == z8c.a && !this.T) || (z8cVar == z8c.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                t8c t8cVar = this.K;
                if (i >= t8cVar.getChildCount()) {
                    break;
                }
                yfc G = t8cVar.h3.G(RecyclerView.S(t8cVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                r8c r8cVar = this.y;
                if (i2 >= r8cVar.getChildCount()) {
                    break;
                }
                yfc G2 = r8cVar.h3.G(RecyclerView.S(r8cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        l6c l6cVar = qh7.s1(this.e).j4;
        long j = this.f;
        if (!l6cVar.e(-j)) {
            l6cVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            fkc fkcVar = this.j0;
            if (fkcVar != null) {
                fkcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        fkc fkcVar2 = this.h0;
        if (fkcVar2 != null) {
            fkcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        qh7 qh7Var;
        final d9c d9cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final d9c d9cVar2;
        boolean z2;
        int i5;
        String M02;
        int i6;
        sy5 sy5Var;
        int i7 = this.e;
        qh7 s1 = qh7.s1(i7);
        long j = this.f;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i8 < 0) {
            chat = s1.M0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i8 > 0) {
            user = s1.X1(Long.valueOf(j));
        } else {
            user = null;
        }
        gw1 gw1Var = this.s;
        final sy5 L = sy5.L(gw1Var, view);
        if (se2.p0(chat)) {
            long n = ai3.n(tL_forumTopic.from_id);
            if (n == 0 || !se2.A(i7, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = chat;
            sy5 sy5Var2 = L;
            sy5Var2.b(2131232100, fg6.M0(2131752047, null), new b89(this, sy5Var2, n, chat2, (byte) 16), false);
            long j2 = chat2.id;
            if (se2.p0(chat2) && se2.A(i7, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = qh7.s1(i7).M0(Long.valueOf(j2));
            TLRPC.User X1 = qh7.s1(i7).X1(Long.valueOf(n));
            sy5 sy5Var3 = sy5Var2;
            if (X1 != null) {
                sy5Var3 = sy5Var2;
                if (se2.w(2, M03)) {
                    sy5Var2.b(2131232336, fg6.M0(2131753711, null), null, false);
                    c8 B = sy5Var2.B();
                    B.setVisibility(8);
                    qh7 s12 = qh7.s1(i7);
                    uw5 uw5Var = new uw5(this, B, sy5Var2, j2, X1, M03, (byte) 3);
                    sy5Var3 = sy5Var2;
                    s12.K0(M03, X1, uw5Var);
                }
            }
            d9cVar2 = this;
            sy5Var = sy5Var3;
        } else {
            if (!se2.y(15, chat) && !ijc.x(user)) {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                qh7Var = s1;
                d9cVar = this;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232421;
                    i2 = 2131751410;
                } else {
                    i = 2131232301;
                    i2 = 2131751411;
                }
                qh7Var = s1;
                d9cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, fg6.M0(i2, null), new zza(this, L, qh7Var, tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(2131232805, fg6.M0(2131750663, null), new m8c(d9cVar, (byte) 1), false);
                }
                i3 = 15;
            }
            if (se2.y(i3, chat) || ijc.x(user)) {
                L.b(2131232516, fg6.M0(2131751174, null), new Runnable(d9cVar) {
                    public final d9c b;

                    {
                        this.b = d9cVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        d9c d9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        sy5 sy5Var4 = L;
                        switch (b) {
                            case 0:
                                sy5Var4.v();
                                d9cVar3.s.presentFragment(r5c.f0(-d9cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                sy5Var4.v();
                                qh7.s1(d9cVar3.e).j4.z(tL_forumTopic3.id, -d9cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                sy5Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                d9c d9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(d9cVar4.getContext());
                                String J0 = fg6.J0(hashSet.size(), "DeleteTopics");
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = d9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    wdVar.U = fg6.a0(null, null, 2131751456, qh7.s1(d9cVar4.e).j4.f(-d9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    wdVar.U = fg6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(fg6.M0(2131751556, null), new wp1(d9cVar4, arrayList, j4, hashSet, ucVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new fpb((byte) 20));
                                wdVar.show();
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = gw1Var.getCurrentAccount();
            nvb resourceProvider = gw1Var.getResourceProvider();
            long j5 = d9cVar.f;
            be2 be2Var = new be2(L, currentAccount, j5, j4, gw1Var, resourceProvider);
            sy5 M = L.M();
            M.b(2131232065, fg6.M0(2131753741, null), new uo1(L, (byte) 0), false);
            M.b(2131232411, fg6.M0(2131744948, null), new bf7(L, currentAccount, j5, j4, M, gw1Var, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232266, fg6.M0(2131748052, null), new vt6(L, resourceProvider, currentAccount, be2Var, (byte) 16), false);
            M.b(2131232114, fg6.M0(2131747592, null), new fz4(L, j5, j4, gw1Var, resourceProvider, (byte) 3), false);
            M.b(0, "", new ce2(L, currentAccount, j5, j4, gw1Var, resourceProvider), false);
            new de2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = d9cVar.f;
            qh7 qh7Var2 = qh7Var;
            if (qh7Var2.p2(j6, tL_forumTopic2.id, null)) {
                M0 = fg6.M0(2131743446, null);
                i4 = 2131232420;
            } else {
                M0 = fg6.M0(2131748058, null);
                i4 = 2131232264;
            }
            int i9 = i4;
            TLRPC.Chat chat3 = chat;
            d9cVar2 = this;
            final sy5 sy5Var4 = L;
            sy5Var4.b(i9, M0, new h4b((Object) d9cVar2, (Object) qh7Var2, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (se2.i(i7, chat3, tL_forumTopic) && !ijc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = fg6.M0(2131745756, null);
                    i6 = 2131232414;
                } else {
                    M02 = fg6.M0(2131751997, null);
                    i6 = 2131232412;
                }
                i5 = 1;
                z2 = false;
                sy5Var4.b(i6, M02, new Runnable(d9cVar2) {
                    public final d9c b;

                    {
                        this.b = d9cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        d9c d9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        sy5 sy5Var42 = sy5Var4;
                        switch (b) {
                            case 0:
                                sy5Var42.v();
                                d9cVar3.s.presentFragment(r5c.f0(-d9cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                sy5Var42.v();
                                qh7.s1(d9cVar3.e).j4.z(tL_forumTopic3.id, -d9cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                sy5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                d9c d9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(d9cVar4.getContext());
                                String J0 = fg6.J0(hashSet.size(), "DeleteTopics");
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = d9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    wdVar.U = fg6.a0(null, null, 2131751456, qh7.s1(d9cVar4.e).j4.f(-d9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    wdVar.U = fg6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(fg6.M0(2131751556, null), new wp1(d9cVar4, arrayList, j42, hashSet, ucVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new fpb((byte) 20));
                                wdVar.show();
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            } else {
                z2 = false;
                i5 = 1;
            }
            sy5Var = sy5Var4;
            if (se2.e(i7, chat3, tL_forumTopic)) {
                sy5Var4.b(2131232116, fg6.J0(i5, "DeleteTopics"), new Runnable(d9cVar2) {
                    public final d9c b;

                    {
                        this.b = d9cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        d9c d9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        sy5 sy5Var42 = sy5Var4;
                        switch (b) {
                            case 0:
                                sy5Var42.v();
                                d9cVar3.s.presentFragment(r5c.f0(-d9cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                sy5Var42.v();
                                qh7.s1(d9cVar3.e).j4.z(tL_forumTopic3.id, -d9cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                sy5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                d9c d9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(d9cVar4.getContext());
                                String J0 = fg6.J0(hashSet.size(), "DeleteTopics");
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = d9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    wdVar.U = fg6.a0(null, null, 2131751456, qh7.s1(d9cVar4.e).j4.f(-d9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    wdVar.U = fg6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(fg6.M0(2131751556, null), new wp1(d9cVar4, arrayList, j42, hashSet, ucVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new fpb((byte) 20));
                                wdVar.show();
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, z2);
                sy5Var = sy5Var4;
            }
        }
        boolean z3 = view instanceof y8c;
        nvb nvbVar = d9cVar2.h;
        if (z3) {
            ?? drawable = new Drawable();
            Paint paint = new Paint(1);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(svb.w0(svb.G8, nvbVar));
            sy5Var.Z(drawable);
            sy5Var.d0(ul.M(16.0f), 0.0f);
        } else if (z) {
            sy5Var.Z(svb.b0(ul.M(16.0f), svb.w0(svb.d6, nvbVar)));
            sy5Var.Y(5);
        } else {
            int M2 = ul.M(5.0f);
            int M3 = ul.M(5.0f);
            int w0 = svb.w0(svb.d6, nvbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(w0);
            sy5Var.Z(shapeDrawable);
        }
        sy5Var.c0();
        return true;
    }

    public final void m() {
        hq1 hq1Var = this.S;
        if (hq1Var != null) {
            hq1Var.run();
        }
        f();
        float h = h(z8c.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(ul.W1(h, -ul.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = svb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        nvb nvbVar = this.h;
        qwb.s(imageView, i2, nvbVar, mode);
        qwb.s(this.G, i2, nvbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        r8c r8cVar = this.y;
        boolean canScrollHorizontally = r8cVar.canScrollHorizontally(-1);
        r8cVar.h3.O(true);
        if (!canScrollHorizontally) {
            r8cVar.z0(0);
        }
        t8c t8cVar = this.K;
        boolean canScrollVertically = t8cVar.canScrollVertically(-1);
        t8cVar.h3.O(true);
        if (!canScrollVertically) {
            t8cVar.z0(0);
        }
        ul.e3(new m8c(this, (byte) 0));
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

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        m();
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
        r8c r8cVar = this.y;
        r8cVar.h3.O(true);
        r8cVar.invalidate();
        this.K.h3.O(true);
        c9c c9cVar = this.E;
        if (c9cVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            c9cVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(fkc fkcVar) {
        this.j0 = fkcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(fkc fkcVar) {
        this.h0 = fkcVar;
    }

    public void setSideMenuBackgroundDrawable(lm0 lm0Var) {
        this.O = lm0Var;
        lm0Var.s(ul.M(16.0f));
        this.O.r(ul.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(lm0 lm0Var) {
        this.P = lm0Var;
        lm0Var.s(ul.M(18.0f));
        this.P.r(ul.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
