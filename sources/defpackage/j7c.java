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
public final class j7c extends FrameLayout implements as7, ta4, ptb {
    public final i7c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final z6c K;
    public long L;
    public long M;
    public final cn0 N;
    public gm0 O;
    public gm0 P;
    public float Q;
    public float R;
    public aq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final cn0 a;
    public boolean a0;
    public final cn0 b;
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
    public final stb h;
    public jic h0;
    public Runnable i0;
    public jic j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final bw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final x6c y;

    public j7c(Activity activity, bw1 bw1Var, int i, long j, boolean z, stb stbVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 380L, true);
        this.b = new cn0(1, this, j63Var, 380L, false);
        this.N = new cn0(0, new r6c(this), j63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = bw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = stbVar;
        long j2 = -j;
        this.n = ne2.p0(zg7.s1(i).M0(Long.valueOf(j2)));
        boolean x = mhc.x(zg7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        this.w = !ny6.v("topics_end_reached_", j2, ygc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, tye.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, tye.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        x6c x6cVar = new x6c(this, activity, i, new jic(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                q4c q4cVar;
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
                j7c j7cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z11 = j7cVar.r;
                        int i5 = j7cVar.e;
                        zg7 s1 = zg7.s1(i5);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = zg7.s1(i5).X1(Long.valueOf(j8));
                        q4c q4cVar2 = zg7.s1(i5).h4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z12 = j7cVar.n;
                        int i6 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cec) z00.g(1, arrayList)).z |= 8;
                                            }
                                            lfcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lfcVar.M();
                                        z5 = true;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z12) {
                                        q4cVar = q4cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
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
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        q4c q4cVar3 = q4cVar2;
                        if (z5) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ne2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = zg7.s1(j7cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jg4.g(((cec) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z14 = j7cVar.n;
                        int i11 = j7cVar.e;
                        zg7 s12 = zg7.s1(i11);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = zg7.s1(i11).X1(Long.valueOf(j13));
                        q4c q4cVar5 = zg7.s1(i11).h4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z15 = j7cVar.r;
                        if (!z15) {
                            int i12 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lfcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lfcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i15 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ne2.w(15, M02)) || mhc.x(user2)) {
                                int i16 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        }, new r6c(this), new r6c(this), stbVar);
        this.y = x6cVar;
        x6cVar.L1(new jic(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                q4c q4cVar;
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
                j7c j7cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z11 = j7cVar.r;
                        int i5 = j7cVar.e;
                        zg7 s1 = zg7.s1(i5);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = zg7.s1(i5).X1(Long.valueOf(j8));
                        q4c q4cVar2 = zg7.s1(i5).h4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z12 = j7cVar.n;
                        int i6 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cec) z00.g(1, arrayList)).z |= 8;
                                            }
                                            lfcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lfcVar.M();
                                        z5 = true;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z12) {
                                        q4cVar = q4cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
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
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        q4c q4cVar3 = q4cVar2;
                        if (z5) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ne2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = zg7.s1(j7cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jg4.g(((cec) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z14 = j7cVar.n;
                        int i11 = j7cVar.e;
                        zg7 s12 = zg7.s1(i11);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = zg7.s1(i11).X1(Long.valueOf(j13));
                        q4c q4cVar5 = zg7.s1(i11).h4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z15 = j7cVar.r;
                        if (!z15) {
                            int i12 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lfcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lfcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i15 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ne2.w(15, M02)) || mhc.x(user2)) {
                                int i16 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        x6cVar.setWillNotDraw(false);
        x6cVar.g3.r = false;
        x6cVar.getContext();
        eh2 eh2Var = new eh2((ViewGroup) x6cVar, (byte) 8);
        x6cVar.f3 = eh2Var;
        x6cVar.setLayoutManager(eh2Var);
        frameLayout2.addView(x6cVar, tye.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        x6cVar.j(new y6c(this, (byte) 0));
        if (x) {
            i7c i7cVar = new i7c(i, stbVar, activity);
            this.E = i7cVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i7cVar.c(true, false, z2);
            i7cVar.setOnClickListener(new View.OnClickListener(this) {
                public final j7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.u6c.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(i7cVar, tye.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        z6c z6cVar = new z6c(activity, i, new jic(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                q4c q4cVar;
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
                j7c j7cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z11 = j7cVar.r;
                        int i5 = j7cVar.e;
                        zg7 s1 = zg7.s1(i5);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = zg7.s1(i5).X1(Long.valueOf(j8));
                        q4c q4cVar2 = zg7.s1(i5).h4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z12 = j7cVar.n;
                        int i6 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cec) z00.g(1, arrayList)).z |= 8;
                                            }
                                            lfcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lfcVar.M();
                                        z5 = true;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z12) {
                                        q4cVar = q4cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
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
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        q4c q4cVar3 = q4cVar2;
                        if (z5) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ne2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = zg7.s1(j7cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jg4.g(((cec) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z14 = j7cVar.n;
                        int i11 = j7cVar.e;
                        zg7 s12 = zg7.s1(i11);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = zg7.s1(i11).X1(Long.valueOf(j13));
                        q4c q4cVar5 = zg7.s1(i11).h4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z15 = j7cVar.r;
                        if (!z15) {
                            int i12 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lfcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lfcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i15 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ne2.w(15, M02)) || mhc.x(user2)) {
                                int i16 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        }, new r6c(this), new r6c(this), stbVar);
        this.K = z6cVar;
        z6cVar.L1(new jic(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                q4c q4cVar;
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
                j7c j7cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z11 = j7cVar.r;
                        int i5 = j7cVar.e;
                        zg7 s1 = zg7.s1(i5);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = zg7.s1(i5).X1(Long.valueOf(j8));
                        q4c q4cVar2 = zg7.s1(i5).h4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z12 = j7cVar.n;
                        int i6 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cec) z00.g(1, arrayList)).z |= 8;
                                            }
                                            lfcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lfcVar.M();
                                        z5 = true;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = uh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z12) {
                                        q4cVar = q4cVar2;
                                        j4 = uh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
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
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        q4c q4cVar3 = q4cVar2;
                        if (z5) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ne2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = zg7.s1(j7cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = jg4.g(((cec) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z14 = j7cVar.n;
                        int i11 = j7cVar.e;
                        zg7 s12 = zg7.s1(i11);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = zg7.s1(i11).X1(Long.valueOf(j13));
                        q4c q4cVar5 = zg7.s1(i11).h4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z15 = j7cVar.r;
                        if (!z15) {
                            int i12 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (j7cVar.f0 == 0) {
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lfcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lfcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = uh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = uh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i15 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ne2.w(15, M02)) || mhc.x(user2)) {
                                int i16 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        z6cVar.g3.r = false;
        z6cVar.setClipToPadding(false);
        z6cVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(z6cVar, tye.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        z6cVar.j(new y6c(this, (byte) 1));
        ImageView g = g(activity, 2131231891, new View.OnClickListener(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.u6c.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231891, new View.OnClickListener(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.u6c.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, tye.e(44, 36, 51));
        viewGroup.addView(g2, tye.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232365, new View.OnClickListener(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.u6c.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232365, new View.OnClickListener(this) {
            public final j7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.u6c.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, tye.e(44, 36, 51));
        viewGroup.addView(g4, tye.e(64, 48, 51));
        zg7.s1(i).h4.n(3, j2, false);
        SharedPreferences sharedPreferences = zg7.s1(i).Y3;
        if (z && ny6.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && ny6.v("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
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
        e5f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = es7.t5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            es7.f(i3).b(this, i2);
            es7.f(i3).b(this, 2);
            q4c q4cVar = zg7.s1(i3).h4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = q4cVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            q4cVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = zg7.s1(i3).h4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        es7.f(i3).n(this, i2);
        es7.f(i3).n(this, 2);
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        m();
    }

    @Override
    public final void G(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231891);
            this.I.setImageResource(2131231890);
            SharedPreferences.Editor edit = zg7.s1(this.e).Y3.edit();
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
        ofFloat.addUpdateListener(new t2c(this, (byte) 5));
        this.e0.addListener(new t6a((byte) 9, this, z));
        this.e0.setInterpolator(pc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z6));
    }

    public final void b() {
        int i = xtb.z6;
        stb stbVar = this.h;
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(xtb.Fi, stbVar);
        int f = lo2.f(1.0f - this.V, v0, v02);
        int f2 = lo2.f(this.V, v0, v02);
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
        ArrayList l = zg7.s1(this.e).h4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.t5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = zg7.s5;
            if ((intValue & 512) > 0) {
                zg7.s1(this.e).h4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + ol.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + ol.M(50.0f)));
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
        cn0 cn0Var = this.N;
        float f = cn0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(ol.S1(0.4f, 1.0f, f));
        imageView.setScaleY(ol.S1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(ol.S1(0.4f, 1.0f, f));
        imageView2.setScaleY(ol.S1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - cn0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(ol.S1(0.4f, 1.0f, f2));
        imageView3.setScaleY(ol.S1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(ol.S1(0.4f, 1.0f, f2));
        imageView4.setScaleY(ol.S1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float S1 = ol.S1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(S1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - ol.M(50.0f)) - this.Q) + ol.V1(h(f7c.c), ol.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + ol.V1(h(f7c.a), -ol.M(43.0f), 0));
    }

    public f7c getCurrentTabsPosition() {
        if (this.U) {
            return f7c.b;
        }
        if (this.T) {
            return f7c.c;
        }
        return f7c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(f7c f7cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (f7cVar == f7c.b) {
            return this.V * f;
        }
        if ((f7cVar == f7c.a && !this.T) || (f7cVar == f7c.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                z6c z6cVar = this.K;
                if (i >= z6cVar.getChildCount()) {
                    break;
                }
                cec G = z6cVar.g3.G(RecyclerView.S(z6cVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                x6c x6cVar = this.y;
                if (i2 >= x6cVar.getChildCount()) {
                    break;
                }
                cec G2 = x6cVar.g3.G(RecyclerView.S(x6cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        q4c q4cVar = zg7.s1(this.e).h4;
        long j = this.f;
        if (!q4cVar.e(-j)) {
            q4cVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            jic jicVar = this.j0;
            if (jicVar != null) {
                jicVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        jic jicVar2 = this.h0;
        if (jicVar2 != null) {
            jicVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        zg7 zg7Var;
        final j7c j7cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final j7c j7cVar2;
        boolean z2;
        int i5;
        String M02;
        int i6;
        cy5 cy5Var;
        int i7 = this.e;
        zg7 s1 = zg7.s1(i7);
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
        bw1 bw1Var = this.s;
        final cy5 L = cy5.L(bw1Var, view);
        if (ne2.p0(chat)) {
            long n = uh3.n(tL_forumTopic.from_id);
            if (n == 0 || !ne2.A(i7, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = chat;
            cy5 cy5Var2 = L;
            cy5Var2.b(2131232100, pf6.M0(2131752046, null), new j69(this, cy5Var2, n, chat2, (byte) 16), false);
            long j2 = chat2.id;
            if (ne2.p0(chat2) && ne2.A(i7, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = zg7.s1(i7).M0(Long.valueOf(j2));
            TLRPC.User X1 = zg7.s1(i7).X1(Long.valueOf(n));
            cy5 cy5Var3 = cy5Var2;
            if (X1 != null) {
                cy5Var3 = cy5Var2;
                if (ne2.w(2, M03)) {
                    cy5Var2.b(2131232336, pf6.M0(2131753711, null), null, false);
                    a8 B = cy5Var2.B();
                    B.setVisibility(8);
                    zg7 s12 = zg7.s1(i7);
                    gw5 gw5Var = new gw5(this, B, cy5Var2, j2, X1, M03, (byte) 3);
                    cy5Var3 = cy5Var2;
                    s12.K0(M03, X1, gw5Var);
                }
            }
            j7cVar2 = this;
            cy5Var = cy5Var3;
        } else {
            if (!ne2.y(15, chat) && !mhc.x(user)) {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                zg7Var = s1;
                j7cVar = this;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232421;
                    i2 = 2131751409;
                } else {
                    i = 2131232301;
                    i2 = 2131751410;
                }
                zg7Var = s1;
                j7cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, pf6.M0(i2, null), new aya(this, L, zg7Var, tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(2131232801, pf6.M0(2131750662, null), new s6c(j7cVar, (byte) 1), false);
                }
                i3 = 15;
            }
            if (ne2.y(i3, chat) || mhc.x(user)) {
                L.b(2131232512, pf6.M0(2131751173, null), new Runnable(j7cVar) {
                    public final j7c b;

                    {
                        this.b = j7cVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        j7c j7cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        cy5 cy5Var4 = L;
                        switch (b) {
                            case 0:
                                cy5Var4.v();
                                j7cVar3.s.presentFragment(w3c.f0(-j7cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                cy5Var4.v();
                                zg7.s1(j7cVar3.e).h4.z(tL_forumTopic3.id, -j7cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                cy5Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                rc rcVar = new rc((byte) 10);
                                j7c j7cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j7cVar4.getContext());
                                String J0 = pf6.J0(hashSet.size(), "DeleteTopics");
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = j7cVar4.f0;
                                if (hashSet.size() == 1) {
                                    pdVar.U = pf6.a0(null, null, 2131751455, zg7.s1(j7cVar4.e).h4.f(-j7cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    pdVar.U = pf6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new pp1(j7cVar4, arrayList, j4, hashSet, rcVar));
                                alertDialog$Builder.g(pf6.M0(2131752562, null), new knb((byte) 14));
                                pdVar.show();
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = bw1Var.getCurrentAccount();
            stb resourceProvider = bw1Var.getResourceProvider();
            long j5 = j7cVar.f;
            wd2 wd2Var = new wd2(L, currentAccount, j5, j4, bw1Var, resourceProvider);
            cy5 M = L.M();
            M.b(2131232065, pf6.M0(2131753741, null), new wo1(L, (byte) 0), false);
            M.b(2131232411, pf6.M0(2131744990, null), new ke7(L, currentAccount, j5, j4, M, bw1Var, resourceProvider), false);
            a8 B2 = M.B();
            M.b(2131232266, pf6.M0(2131748051, null), new et6(L, resourceProvider, currentAccount, wd2Var, (byte) 16), false);
            M.b(2131232114, pf6.M0(2131747631, null), new qy4(L, j5, j4, bw1Var, resourceProvider, (byte) 3), false);
            M.b(0, "", new xd2(L, currentAccount, j5, j4, bw1Var, resourceProvider), false);
            new yd2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = j7cVar.f;
            zg7 zg7Var2 = zg7Var;
            if (zg7Var2.p2(j6, tL_forumTopic2.id, null)) {
                M0 = pf6.M0(2131743490, null);
                i4 = 2131232420;
            } else {
                M0 = pf6.M0(2131748057, null);
                i4 = 2131232264;
            }
            int i9 = i4;
            TLRPC.Chat chat3 = chat;
            j7cVar2 = this;
            final cy5 cy5Var4 = L;
            cy5Var4.b(i9, M0, new m2b(j7cVar2, zg7Var2, tL_forumTopic, L, M, (byte) 7), false);
            if (ne2.i(i7, chat3, tL_forumTopic) && !mhc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = pf6.M0(2131745798, null);
                    i6 = 2131232414;
                } else {
                    M02 = pf6.M0(2131751996, null);
                    i6 = 2131232412;
                }
                i5 = 1;
                z2 = false;
                cy5Var4.b(i6, M02, new Runnable(j7cVar2) {
                    public final j7c b;

                    {
                        this.b = j7cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        j7c j7cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        cy5 cy5Var42 = cy5Var4;
                        switch (b) {
                            case 0:
                                cy5Var42.v();
                                j7cVar3.s.presentFragment(w3c.f0(-j7cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                cy5Var42.v();
                                zg7.s1(j7cVar3.e).h4.z(tL_forumTopic3.id, -j7cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                cy5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                rc rcVar = new rc((byte) 10);
                                j7c j7cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j7cVar4.getContext());
                                String J0 = pf6.J0(hashSet.size(), "DeleteTopics");
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = j7cVar4.f0;
                                if (hashSet.size() == 1) {
                                    pdVar.U = pf6.a0(null, null, 2131751455, zg7.s1(j7cVar4.e).h4.f(-j7cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    pdVar.U = pf6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new pp1(j7cVar4, arrayList, j42, hashSet, rcVar));
                                alertDialog$Builder.g(pf6.M0(2131752562, null), new knb((byte) 14));
                                pdVar.show();
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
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
            cy5Var = cy5Var4;
            if (ne2.e(i7, chat3, tL_forumTopic)) {
                cy5Var4.b(2131232116, pf6.J0(i5, "DeleteTopics"), new Runnable(j7cVar2) {
                    public final j7c b;

                    {
                        this.b = j7cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        j7c j7cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        cy5 cy5Var42 = cy5Var4;
                        switch (b) {
                            case 0:
                                cy5Var42.v();
                                j7cVar3.s.presentFragment(w3c.f0(-j7cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                cy5Var42.v();
                                zg7.s1(j7cVar3.e).h4.z(tL_forumTopic3.id, -j7cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                cy5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                rc rcVar = new rc((byte) 10);
                                j7c j7cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j7cVar4.getContext());
                                String J0 = pf6.J0(hashSet.size(), "DeleteTopics");
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = j7cVar4.f0;
                                if (hashSet.size() == 1) {
                                    pdVar.U = pf6.a0(null, null, 2131751455, zg7.s1(j7cVar4.e).h4.f(-j7cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    pdVar.U = pf6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new pp1(j7cVar4, arrayList, j42, hashSet, rcVar));
                                alertDialog$Builder.g(pf6.M0(2131752562, null), new knb((byte) 14));
                                pdVar.show();
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, z2);
                cy5Var = cy5Var4;
            }
        }
        boolean z3 = view instanceof e7c;
        stb stbVar = j7cVar2.h;
        if (z3) {
            ?? drawable = new Drawable();
            Paint paint = new Paint(1);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(xtb.v0(xtb.G8, stbVar));
            cy5Var.Z(drawable);
            cy5Var.d0(ol.M(16.0f), 0.0f);
        } else if (z) {
            cy5Var.Z(xtb.b0(ol.M(16.0f), xtb.v0(xtb.d6, stbVar)));
            cy5Var.Y(5);
        } else {
            int M2 = ol.M(5.0f);
            int M3 = ol.M(5.0f);
            int v0 = xtb.v0(xtb.d6, stbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            cy5Var.Z(shapeDrawable);
        }
        cy5Var.c0();
        return true;
    }

    public final void m() {
        aq1 aq1Var = this.S;
        if (aq1Var != null) {
            aq1Var.run();
        }
        f();
        float h = h(f7c.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(ol.V1(h, -ol.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = xtb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        stb stbVar = this.h;
        vub.s(imageView, i2, stbVar, mode);
        vub.s(this.G, i2, stbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        x6c x6cVar = this.y;
        boolean canScrollHorizontally = x6cVar.canScrollHorizontally(-1);
        x6cVar.g3.O(true);
        if (!canScrollHorizontally) {
            x6cVar.z0(0);
        }
        z6c z6cVar = this.K;
        boolean canScrollVertically = z6cVar.canScrollVertically(-1);
        z6cVar.g3.O(true);
        if (!canScrollVertically) {
            z6cVar.z0(0);
        }
        ol.d3(new s6c(this, (byte) 0));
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
        x6c x6cVar = this.y;
        x6cVar.g3.O(true);
        x6cVar.invalidate();
        this.K.g3.O(true);
        i7c i7cVar = this.E;
        if (i7cVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            i7cVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(jic jicVar) {
        this.j0 = jicVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(jic jicVar) {
        this.h0 = jicVar;
    }

    public void setSideMenuBackgroundDrawable(gm0 gm0Var) {
        this.O = gm0Var;
        gm0Var.s(ol.M(16.0f));
        this.O.r(ol.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(gm0 gm0Var) {
        this.P = gm0Var;
        gm0Var.s(ol.M(18.0f));
        this.P.r(ol.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
