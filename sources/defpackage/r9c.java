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
public final class r9c extends FrameLayout implements nu7, za4, bwb {
    public final q9c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final h9c K;
    public long L;
    public long M;
    public final on0 N;
    public rm0 O;
    public rm0 P;
    public float Q;
    public float R;
    public jq1 S;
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
    public final ewb h;
    public qkc h0;
    public Runnable i0;
    public qkc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final hw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final f9c y;

    public r9c(Activity activity, hw1 hw1Var, int i, long j, boolean z, ewb ewbVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 380L, true);
        this.b = new on0(1, this, r63Var, 380L, false);
        this.N = new on0(0, new y8c(this), r63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = hw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = ewbVar;
        long j2 = -j;
        this.n = ve2.p0(li7.s1(i).M0(Long.valueOf(j2)));
        boolean x = rjc.x(li7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        this.w = !xz6.v("topics_end_reached_", j2, djc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, b1f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, b1f.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        f9c f9cVar = new f9c(this, activity, i, new qkc(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z6c z6cVar;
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
                r9c r9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rhc rhcVar = (rhc) obj2;
                        boolean z11 = r9cVar.r;
                        int i5 = r9cVar.e;
                        li7 s1 = li7.s1(i5);
                        long j8 = r9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(j8));
                        z6c z6cVar2 = li7.s1(i5).j4;
                        ArrayList l = z6cVar2.l(j9);
                        boolean z12 = r9cVar.n;
                        int i6 = l9c.b;
                        ggc L = ggc.L(l9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ggc) j10.g(1, arrayList)).z |= 8;
                                            }
                                            rhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rhcVar.M();
                                        z5 = true;
                                    }
                                    ggc L2 = ggc.L(l9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = fi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = r9cVar.f0;
                                    if (z12) {
                                        z6cVar = z6cVar2;
                                        j4 = fi3.n(tL_forumTopic.from_id);
                                    } else {
                                        z6cVar = z6cVar2;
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
                                    z6cVar2 = z6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z6c z6cVar3 = z6cVar2;
                        if (z5) {
                            rhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z6cVar3.e(j9) && r9cVar.w) {
                            ggc L3 = ggc.L(l9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            ggc L4 = ggc.L(l9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            ggc L5 = ggc.L(l9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ve2.w(15, M0)) || rjc.x(X1)) {
                                ggc L6 = ggc.L(l9c.class);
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
                        long j11 = r9cVar.f;
                        z6c z6cVar4 = li7.s1(r9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ah4.g(((ggc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z6cVar4.w(arrayList3, j12);
                        z6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rhc rhcVar2 = (rhc) obj2;
                        boolean z14 = r9cVar.n;
                        int i11 = r9cVar.e;
                        li7 s12 = li7.s1(i11);
                        long j13 = r9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = li7.s1(i11).X1(Long.valueOf(j13));
                        z6c z6cVar5 = li7.s1(i11).j4;
                        ArrayList l2 = z6cVar5.l(j14);
                        boolean z15 = r9cVar.r;
                        if (!z15) {
                            int i12 = p9c.b;
                            ggc L7 = ggc.L(p9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = p9c.b;
                                    ggc L8 = ggc.L(p9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = fi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = r9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fi3.n(tL_forumTopic2.from_id);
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
                            rhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z6cVar5.e(j14) && r9cVar.w) {
                            int i15 = p9c.b;
                            ggc L9 = ggc.L(p9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            ggc L10 = ggc.L(p9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            ggc L11 = ggc.L(p9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ve2.w(15, M02)) || rjc.x(user2)) {
                                int i16 = p9c.b;
                                ggc L12 = ggc.L(p9c.class);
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
        }, new y8c(this), new y8c(this), ewbVar);
        this.y = f9cVar;
        f9cVar.L1(new qkc(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z6c z6cVar;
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
                r9c r9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rhc rhcVar = (rhc) obj2;
                        boolean z11 = r9cVar.r;
                        int i5 = r9cVar.e;
                        li7 s1 = li7.s1(i5);
                        long j8 = r9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(j8));
                        z6c z6cVar2 = li7.s1(i5).j4;
                        ArrayList l = z6cVar2.l(j9);
                        boolean z12 = r9cVar.n;
                        int i6 = l9c.b;
                        ggc L = ggc.L(l9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ggc) j10.g(1, arrayList)).z |= 8;
                                            }
                                            rhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rhcVar.M();
                                        z5 = true;
                                    }
                                    ggc L2 = ggc.L(l9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = fi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = r9cVar.f0;
                                    if (z12) {
                                        z6cVar = z6cVar2;
                                        j4 = fi3.n(tL_forumTopic.from_id);
                                    } else {
                                        z6cVar = z6cVar2;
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
                                    z6cVar2 = z6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z6c z6cVar3 = z6cVar2;
                        if (z5) {
                            rhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z6cVar3.e(j9) && r9cVar.w) {
                            ggc L3 = ggc.L(l9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            ggc L4 = ggc.L(l9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            ggc L5 = ggc.L(l9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ve2.w(15, M0)) || rjc.x(X1)) {
                                ggc L6 = ggc.L(l9c.class);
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
                        long j11 = r9cVar.f;
                        z6c z6cVar4 = li7.s1(r9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ah4.g(((ggc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z6cVar4.w(arrayList3, j12);
                        z6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rhc rhcVar2 = (rhc) obj2;
                        boolean z14 = r9cVar.n;
                        int i11 = r9cVar.e;
                        li7 s12 = li7.s1(i11);
                        long j13 = r9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = li7.s1(i11).X1(Long.valueOf(j13));
                        z6c z6cVar5 = li7.s1(i11).j4;
                        ArrayList l2 = z6cVar5.l(j14);
                        boolean z15 = r9cVar.r;
                        if (!z15) {
                            int i12 = p9c.b;
                            ggc L7 = ggc.L(p9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = p9c.b;
                                    ggc L8 = ggc.L(p9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = fi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = r9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fi3.n(tL_forumTopic2.from_id);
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
                            rhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z6cVar5.e(j14) && r9cVar.w) {
                            int i15 = p9c.b;
                            ggc L9 = ggc.L(p9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            ggc L10 = ggc.L(p9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            ggc L11 = ggc.L(p9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ve2.w(15, M02)) || rjc.x(user2)) {
                                int i16 = p9c.b;
                                ggc L12 = ggc.L(p9c.class);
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
        f9cVar.setWillNotDraw(false);
        f9cVar.h3.r = false;
        f9cVar.getContext();
        mh2 mh2Var = new mh2((ViewGroup) f9cVar, (byte) 8);
        f9cVar.g3 = mh2Var;
        f9cVar.setLayoutManager(mh2Var);
        frameLayout2.addView(f9cVar, b1f.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        f9cVar.j(new g9c(this, (byte) 0));
        if (x) {
            q9c q9cVar = new q9c(i, ewbVar, activity);
            this.E = q9cVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            q9cVar.c(true, false, z2);
            q9cVar.setOnClickListener(new View.OnClickListener(this) {
                public final r9c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.c9c.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(q9cVar, b1f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        h9c h9cVar = new h9c(activity, i, new qkc(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z6c z6cVar;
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
                r9c r9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rhc rhcVar = (rhc) obj2;
                        boolean z11 = r9cVar.r;
                        int i5 = r9cVar.e;
                        li7 s1 = li7.s1(i5);
                        long j8 = r9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(j8));
                        z6c z6cVar2 = li7.s1(i5).j4;
                        ArrayList l = z6cVar2.l(j9);
                        boolean z12 = r9cVar.n;
                        int i6 = l9c.b;
                        ggc L = ggc.L(l9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ggc) j10.g(1, arrayList)).z |= 8;
                                            }
                                            rhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rhcVar.M();
                                        z5 = true;
                                    }
                                    ggc L2 = ggc.L(l9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = fi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = r9cVar.f0;
                                    if (z12) {
                                        z6cVar = z6cVar2;
                                        j4 = fi3.n(tL_forumTopic.from_id);
                                    } else {
                                        z6cVar = z6cVar2;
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
                                    z6cVar2 = z6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z6c z6cVar3 = z6cVar2;
                        if (z5) {
                            rhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z6cVar3.e(j9) && r9cVar.w) {
                            ggc L3 = ggc.L(l9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            ggc L4 = ggc.L(l9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            ggc L5 = ggc.L(l9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ve2.w(15, M0)) || rjc.x(X1)) {
                                ggc L6 = ggc.L(l9c.class);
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
                        long j11 = r9cVar.f;
                        z6c z6cVar4 = li7.s1(r9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ah4.g(((ggc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z6cVar4.w(arrayList3, j12);
                        z6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rhc rhcVar2 = (rhc) obj2;
                        boolean z14 = r9cVar.n;
                        int i11 = r9cVar.e;
                        li7 s12 = li7.s1(i11);
                        long j13 = r9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = li7.s1(i11).X1(Long.valueOf(j13));
                        z6c z6cVar5 = li7.s1(i11).j4;
                        ArrayList l2 = z6cVar5.l(j14);
                        boolean z15 = r9cVar.r;
                        if (!z15) {
                            int i12 = p9c.b;
                            ggc L7 = ggc.L(p9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = p9c.b;
                                    ggc L8 = ggc.L(p9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = fi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = r9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fi3.n(tL_forumTopic2.from_id);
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
                            rhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z6cVar5.e(j14) && r9cVar.w) {
                            int i15 = p9c.b;
                            ggc L9 = ggc.L(p9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            ggc L10 = ggc.L(p9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            ggc L11 = ggc.L(p9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ve2.w(15, M02)) || rjc.x(user2)) {
                                int i16 = p9c.b;
                                ggc L12 = ggc.L(p9c.class);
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
        }, new y8c(this), new y8c(this), ewbVar);
        this.K = h9cVar;
        h9cVar.L1(new qkc(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                z6c z6cVar;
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
                r9c r9cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rhc rhcVar = (rhc) obj2;
                        boolean z11 = r9cVar.r;
                        int i5 = r9cVar.e;
                        li7 s1 = li7.s1(i5);
                        long j8 = r9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(j8));
                        z6c z6cVar2 = li7.s1(i5).j4;
                        ArrayList l = z6cVar2.l(j9);
                        boolean z12 = r9cVar.n;
                        int i6 = l9c.b;
                        ggc L = ggc.L(l9c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z12;
                        if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ggc) j10.g(1, arrayList)).z |= 8;
                                            }
                                            rhcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        rhcVar.M();
                                        z5 = true;
                                    }
                                    ggc L2 = ggc.L(l9c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        L2.C = fi3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = r9cVar.f0;
                                    if (z12) {
                                        z6cVar = z6cVar2;
                                        j4 = fi3.n(tL_forumTopic.from_id);
                                    } else {
                                        z6cVar = z6cVar2;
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
                                    z6cVar2 = z6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        z6c z6cVar3 = z6cVar2;
                        if (z5) {
                            rhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z6cVar3.e(j9) && r9cVar.w) {
                            ggc L3 = ggc.L(l9c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            ggc L4 = ggc.L(l9c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            ggc L5 = ggc.L(l9c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ve2.w(15, M0)) || rjc.x(X1)) {
                                ggc L6 = ggc.L(l9c.class);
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
                        long j11 = r9cVar.f;
                        z6c z6cVar4 = li7.s1(r9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ah4.g(((ggc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z6cVar4.w(arrayList3, j12);
                        z6cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rhc rhcVar2 = (rhc) obj2;
                        boolean z14 = r9cVar.n;
                        int i11 = r9cVar.e;
                        li7 s12 = li7.s1(i11);
                        long j13 = r9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = li7.s1(i11).X1(Long.valueOf(j13));
                        z6c z6cVar5 = li7.s1(i11).j4;
                        ArrayList l2 = z6cVar5.l(j14);
                        boolean z15 = r9cVar.r;
                        if (!z15) {
                            int i12 = p9c.b;
                            ggc L7 = ggc.L(p9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z14;
                            L7.z = z15 ? 1 : 0;
                            if (r9cVar.f0 == 0) {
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
                                if (r9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            rhcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        rhcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = p9c.b;
                                    ggc L8 = ggc.L(p9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        L8.C = fi3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = r9cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fi3.n(tL_forumTopic2.from_id);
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
                            rhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z6cVar5.e(j14) && r9cVar.w) {
                            int i15 = p9c.b;
                            ggc L9 = ggc.L(p9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            ggc L10 = ggc.L(p9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            ggc L11 = ggc.L(p9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ve2.w(15, M02)) || rjc.x(user2)) {
                                int i16 = p9c.b;
                                ggc L12 = ggc.L(p9c.class);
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
        h9cVar.h3.r = false;
        h9cVar.setClipToPadding(false);
        h9cVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(h9cVar, b1f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        h9cVar.j(new g9c(this, (byte) 1));
        ImageView g = g(activity, 2131231892, new View.OnClickListener(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.c9c.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231892, new View.OnClickListener(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.c9c.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, b1f.e(44, 36, 51));
        viewGroup.addView(g2, b1f.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232367, new View.OnClickListener(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.c9c.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232367, new View.OnClickListener(this) {
            public final r9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.c9c.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, b1f.e(44, 36, 51));
        viewGroup.addView(g4, b1f.e(64, 48, 51));
        li7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = li7.s1(i).a4;
        if (z && xz6.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && xz6.v("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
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
        n7f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = ru7.v5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            ru7.f(i3).b(this, i2);
            ru7.f(i3).b(this, 2);
            z6c z6cVar = li7.s1(i3).j4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = z6cVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            z6cVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = li7.s1(i3).j4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        ru7.f(i3).n(this, i2);
        ru7.f(i3).n(this, 2);
    }

    @Override
    public final void I(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231892);
            this.I.setImageResource(2131231891);
            SharedPreferences.Editor edit = li7.s1(this.e).a4.edit();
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
        ofFloat.addUpdateListener(new pmb(this, (byte) 11));
        this.e0.addListener(new z8a((byte) 9, this, z));
        this.e0.setInterpolator(xc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.z6));
    }

    public final void b() {
        int i = jwb.z6;
        ewb ewbVar = this.h;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.Di, ewbVar);
        int f = vo2.f(1.0f - this.V, w0, w02);
        int f2 = vo2.f(this.V, w0, w02);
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
        ArrayList l = li7.s1(this.e).j4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = li7.w5;
            if ((intValue & 512) > 0) {
                li7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + am.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + am.M(50.0f)));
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
        imageView.setScaleX(am.U1(0.4f, 1.0f, f));
        imageView.setScaleY(am.U1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(am.U1(0.4f, 1.0f, f));
        imageView2.setScaleY(am.U1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - on0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(am.U1(0.4f, 1.0f, f2));
        imageView3.setScaleY(am.U1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(am.U1(0.4f, 1.0f, f2));
        imageView4.setScaleY(am.U1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float U1 = am.U1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(U1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - am.M(50.0f)) - this.Q) + am.X1(h(n9c.c), am.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + am.X1(h(n9c.a), -am.M(43.0f), 0));
    }

    public n9c getCurrentTabsPosition() {
        if (this.U) {
            return n9c.b;
        }
        if (this.T) {
            return n9c.c;
        }
        return n9c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(n9c n9cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (n9cVar == n9c.b) {
            return this.V * f;
        }
        if ((n9cVar == n9c.a && !this.T) || (n9cVar == n9c.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                h9c h9cVar = this.K;
                if (i >= h9cVar.getChildCount()) {
                    break;
                }
                ggc G = h9cVar.h3.G(RecyclerView.S(h9cVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                f9c f9cVar = this.y;
                if (i2 >= f9cVar.getChildCount()) {
                    break;
                }
                ggc G2 = f9cVar.h3.G(RecyclerView.S(f9cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        z6c z6cVar = li7.s1(this.e).j4;
        long j = this.f;
        if (!z6cVar.e(-j)) {
            z6cVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            qkc qkcVar = this.j0;
            if (qkcVar != null) {
                qkcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        qkc qkcVar2 = this.h0;
        if (qkcVar2 != null) {
            qkcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        hw1 hw1Var;
        TLRPC.Chat chat2;
        final r9c r9cVar;
        r9c r9cVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final r9c r9cVar3;
        String M02;
        int i4;
        uz5 uz5Var;
        int i5 = this.e;
        final li7 s1 = li7.s1(i5);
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
        hw1 hw1Var2 = this.s;
        final uz5 L = uz5.L(hw1Var2, view);
        if (ve2.p0(chat)) {
            long n = fi3.n(tL_forumTopic.from_id);
            if (n == 0 || !ve2.A(i5, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat3 = chat;
            uz5 uz5Var2 = L;
            uz5Var2.b(2131232102, jh6.M0(2131752048, null), new x89(this, uz5Var2, n, chat3, (byte) 16), false);
            long j2 = chat3.id;
            if (ve2.p0(chat3) && ve2.A(i5, chat3, 24)) {
                long j3 = chat3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = li7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(n));
            uz5 uz5Var3 = uz5Var2;
            if (X1 != null) {
                uz5Var3 = uz5Var2;
                if (ve2.w(2, M03)) {
                    uz5Var2.b(2131232338, jh6.M0(2131753712, null), null, false);
                    c8 B = uz5Var2.B();
                    B.setVisibility(8);
                    li7 s12 = li7.s1(i5);
                    xx5 xx5Var = new xx5(this, B, uz5Var2, j2, X1, M03, (byte) 3);
                    uz5Var3 = uz5Var2;
                    s12.K0(M03, X1, xx5Var);
                }
            }
            r9cVar3 = this;
            r15 = 1;
            uz5Var = uz5Var3;
        } else {
            TLRPC.Chat chat4 = chat;
            if (!ve2.y(15, chat4) && !rjc.x(user)) {
                r9cVar = this;
                hw1Var = hw1Var2;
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
                hw1Var = hw1Var2;
                chat2 = chat4;
                r9cVar = this;
                L.b(i7, jh6.M0(i2, null), new Runnable(r9cVar) {
                    public final r9c b;

                    {
                        this.b = r9cVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        uz5 uz5Var4 = L;
                        r9c r9cVar4 = this.b;
                        switch (b) {
                            case 0:
                                uz5Var4.v();
                                s1.j4.t(-r9cVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, r9cVar4.s);
                                return;
                            default:
                                uz5Var4.v();
                                long j4 = r9cVar4.f;
                                li7 li7Var = s1;
                                li7Var.w3(j4, tL_forumTopic3.id);
                                long j5 = r9cVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                li7Var.r3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                zk7.a0(r9cVar4.e).g2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232808, jh6.M0(2131750664, null), new z8c(r9cVar, (byte) 1), false);
                }
            }
            if (ve2.y(15, chat2) || rjc.x(user)) {
                L.b(2131232518, jh6.M0(2131751175, null), new Runnable(r9cVar) {
                    public final r9c b;

                    {
                        this.b = r9cVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        r9c r9cVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        uz5 uz5Var4 = L;
                        switch (b) {
                            case 0:
                                uz5Var4.v();
                                r9cVar4.s.presentFragment(f6c.g0(-r9cVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                uz5Var4.v();
                                li7.s1(r9cVar4.e).j4.z(tL_forumTopic3.id, -r9cVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                uz5Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                r9c r9cVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r9cVar5.getContext());
                                String J0 = jh6.J0(hashSet.size(), "DeleteTopics");
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = r9cVar5.f0;
                                if (hashSet.size() == 1) {
                                    ceVar.U = jh6.a0(null, null, 2131751457, li7.s1(r9cVar5.e).j4.f(-r9cVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    ceVar.U = jh6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(jh6.M0(2131751557, null), new yp1(r9cVar5, arrayList, j4, hashSet, ucVar));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), new xpb((byte) 21));
                                ceVar.show();
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = jh6.M0(2131748408, null);
                Runnable runnable = new Runnable(r9cVar) {
                    public final r9c b;

                    {
                        this.b = r9cVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        uz5 uz5Var4 = L;
                        r9c r9cVar4 = this.b;
                        switch (b) {
                            case 0:
                                uz5Var4.v();
                                s1.j4.t(-r9cVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, r9cVar4.s);
                                return;
                            default:
                                uz5Var4.v();
                                long j4 = r9cVar4.f;
                                li7 li7Var = s1;
                                li7Var.w3(j4, tL_forumTopic3.id);
                                long j5 = r9cVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                li7Var.r3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                zk7.a0(r9cVar4.e).g2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                r9cVar2 = r9cVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232225, M04, runnable, false);
            } else {
                r9cVar2 = r9cVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = hw1Var.getCurrentAccount();
            ewb resourceProvider = hw1Var.getResourceProvider();
            long j5 = r9cVar2.f;
            ee2 ee2Var = new ee2(L, currentAccount, j5, j4, hw1Var, resourceProvider);
            uz5 M = L.M();
            M.b(2131232067, jh6.M0(2131753742, null), new vo1(L, (byte) 0), false);
            hw1 hw1Var3 = hw1Var;
            M.b(2131232413, jh6.M0(2131744925, null), new uf7(L, currentAccount, j5, j4, M, hw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232268, jh6.M0(2131748035, null), new ou6(L, resourceProvider, currentAccount, ee2Var, (byte) 16), false);
            M.b(2131232116, jh6.M0(2131747575, null), new hz4(L, j5, j4, hw1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new fe2(L, currentAccount, j5, j4, hw1Var3, resourceProvider), false);
            new ge2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(r9cVar2.f, tL_forumTopic2.id, null)) {
                M0 = jh6.M0(2131743423, null);
                i3 = 2131232422;
            } else {
                M0 = jh6.M0(2131748041, null);
                i3 = 2131232266;
            }
            TLRPC.Chat chat5 = chat2;
            int i8 = i3;
            r9cVar3 = this;
            final uz5 uz5Var4 = L;
            uz5Var4.b(i8, M0, new y4b((Object) r9cVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (ve2.i(i5, chat5, tL_forumTopic) && !rjc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = jh6.M0(2131745739, null);
                    i4 = 2131232416;
                } else {
                    M02 = jh6.M0(2131751998, null);
                    i4 = 2131232414;
                }
                uz5Var4.b(i4, M02, new Runnable(r9cVar3) {
                    public final r9c b;

                    {
                        this.b = r9cVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        r9c r9cVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        uz5 uz5Var42 = uz5Var4;
                        switch (b) {
                            case 0:
                                uz5Var42.v();
                                r9cVar4.s.presentFragment(f6c.g0(-r9cVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                uz5Var42.v();
                                li7.s1(r9cVar4.e).j4.z(tL_forumTopic3.id, -r9cVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                uz5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                r9c r9cVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r9cVar5.getContext());
                                String J0 = jh6.J0(hashSet.size(), "DeleteTopics");
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = r9cVar5.f0;
                                if (hashSet.size() == 1) {
                                    ceVar.U = jh6.a0(null, null, 2131751457, li7.s1(r9cVar5.e).j4.f(-r9cVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    ceVar.U = jh6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(jh6.M0(2131751557, null), new yp1(r9cVar5, arrayList, j42, hashSet, ucVar));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), new xpb((byte) 21));
                                ceVar.show();
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            uz5Var = uz5Var4;
            if (ve2.e(i5, chat5, tL_forumTopic)) {
                uz5Var4.b(2131232118, jh6.J0(1, "DeleteTopics"), new Runnable(r9cVar3) {
                    public final r9c b;

                    {
                        this.b = r9cVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        r9c r9cVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        uz5 uz5Var42 = uz5Var4;
                        switch (b) {
                            case 0:
                                uz5Var42.v();
                                r9cVar4.s.presentFragment(f6c.g0(-r9cVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                uz5Var42.v();
                                li7.s1(r9cVar4.e).j4.z(tL_forumTopic3.id, -r9cVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                uz5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                r9c r9cVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r9cVar5.getContext());
                                String J0 = jh6.J0(hashSet.size(), "DeleteTopics");
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = r9cVar5.f0;
                                if (hashSet.size() == 1) {
                                    ceVar.U = jh6.a0(null, null, 2131751457, li7.s1(r9cVar5.e).j4.f(-r9cVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    ceVar.U = jh6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(jh6.M0(2131751557, null), new yp1(r9cVar5, arrayList, j42, hashSet, ucVar));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), new xpb((byte) 21));
                                ceVar.show();
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                uz5Var = uz5Var4;
            }
        }
        boolean z2 = view instanceof m9c;
        ewb ewbVar = r9cVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(jwb.w0(jwb.G8, ewbVar));
            uz5Var.Z(drawable);
            uz5Var.d0(am.M(16.0f), 0.0f);
        } else if (z) {
            uz5Var.Z(jwb.b0(am.M(16.0f), jwb.w0(jwb.d6, ewbVar)));
            uz5Var.Y(5);
        } else {
            int M2 = am.M(5.0f);
            int M3 = am.M(5.0f);
            int w0 = jwb.w0(jwb.d6, ewbVar);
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
            shapeDrawable.getPaint().setColor(w0);
            uz5Var.Z(shapeDrawable);
        }
        uz5Var.c0();
        return r15;
    }

    public final void m() {
        jq1 jq1Var = this.S;
        if (jq1Var != null) {
            jq1Var.run();
        }
        f();
        float h = h(n9c.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(am.X1(h, -am.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = jwb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        ewb ewbVar = this.h;
        hxb.s(imageView, i2, ewbVar, mode);
        hxb.s(this.G, i2, ewbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        f9c f9cVar = this.y;
        boolean canScrollHorizontally = f9cVar.canScrollHorizontally(-1);
        f9cVar.h3.O(true);
        if (!canScrollHorizontally) {
            f9cVar.z0(0);
        }
        h9c h9cVar = this.K;
        boolean canScrollVertically = h9cVar.canScrollVertically(-1);
        h9cVar.h3.O(true);
        if (!canScrollVertically) {
            h9cVar.z0(0);
        }
        am.f3(new z8c(this, (byte) 0));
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
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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
        f9c f9cVar = this.y;
        f9cVar.h3.O(true);
        f9cVar.invalidate();
        this.K.h3.O(true);
        q9c q9cVar = this.E;
        if (q9cVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            q9cVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(qkc qkcVar) {
        this.j0 = qkcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(qkc qkcVar) {
        this.h0 = qkcVar;
    }

    public void setSideMenuBackgroundDrawable(rm0 rm0Var) {
        this.O = rm0Var;
        rm0Var.s(am.M(16.0f));
        this.O.r(am.M(7.0f));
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
        rm0Var.s(am.M(18.0f));
        this.P.r(am.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
