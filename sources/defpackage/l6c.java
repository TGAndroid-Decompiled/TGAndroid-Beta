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
public final class l6c extends FrameLayout implements gr7, y94, ssb {
    public final k6c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final b6c K;
    public long L;
    public long M;
    public final qm0 N;
    public ul0 O;
    public ul0 P;
    public float Q;
    public float R;
    public np1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final qm0 a;
    public boolean a0;
    public final qm0 b;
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
    public final vsb h;
    public ihc h0;
    public Runnable i0;
    public ihc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final ov1 s;
    public final boolean w;
    public final FrameLayout x;
    public final z5c y;

    public l6c(Activity activity, ov1 ov1Var, int i, long j, boolean z, vsb vsbVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, true);
        this.b = new qm0(1, this, q53Var, 380L, false);
        this.N = new qm0(0, new t5c(this), q53Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = ov1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = vsbVar;
        long j2 = -j;
        this.n = ae2.p0(fg7.s1(i).M0(Long.valueOf(j2)));
        boolean x = lgc.x(fg7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        this.w = !rw6.w("topics_end_reached_", j2, yfc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, rxe.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, rxe.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        z5c z5cVar = new z5c(this, activity, i, new ihc(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s3c s3cVar;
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
                l6c l6cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lec lecVar = (lec) obj2;
                        boolean z11 = l6cVar.r;
                        int i5 = l6cVar.e;
                        fg7 s1 = fg7.s1(i5);
                        long j8 = l6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i5).X1(Long.valueOf(j8));
                        s3c s3cVar2 = fg7.s1(i5).h4;
                        ArrayList l = s3cVar2.l(j9);
                        boolean z12 = l6cVar.n;
                        int i6 = f6c.b;
                        cdc K = cdc.K(f6c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (l6cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cdc) m00.g(1, arrayList)).z |= 8;
                                            }
                                            lecVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lecVar.M();
                                        z5 = true;
                                    }
                                    cdc K2 = cdc.K(f6c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = bh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = l6cVar.f0;
                                    if (z12) {
                                        s3cVar = s3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s3cVar = s3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s3cVar2 = s3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s3c s3cVar3 = s3cVar2;
                        if (z5) {
                            lecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s3cVar3.e(j9) && l6cVar.w) {
                            cdc K3 = cdc.K(f6c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            cdc K4 = cdc.K(f6c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            cdc K5 = cdc.K(f6c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ae2.w(15, M0)) || lgc.x(X1)) {
                                cdc K6 = cdc.K(f6c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = l6cVar.f;
                        s3c s3cVar4 = fg7.s1(l6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = nf4.g(((cdc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s3cVar4.w(arrayList3, j12);
                        s3cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lec lecVar2 = (lec) obj2;
                        boolean z14 = l6cVar.n;
                        int i11 = l6cVar.e;
                        fg7 s12 = fg7.s1(i11);
                        long j13 = l6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i11).X1(Long.valueOf(j13));
                        s3c s3cVar5 = fg7.s1(i11).h4;
                        ArrayList l2 = s3cVar5.l(j14);
                        boolean z15 = l6cVar.r;
                        if (!z15) {
                            int i12 = j6c.b;
                            cdc K7 = cdc.K(j6c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (l6cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lecVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lecVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = j6c.b;
                                    cdc K8 = cdc.K(j6c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = bh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = l6cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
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
                            lecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s3cVar5.e(j14) && l6cVar.w) {
                            int i15 = j6c.b;
                            cdc K9 = cdc.K(j6c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            cdc K10 = cdc.K(j6c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            cdc K11 = cdc.K(j6c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ae2.w(15, M02)) || lgc.x(user2)) {
                                int i16 = j6c.b;
                                cdc K12 = cdc.K(j6c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new t5c(this), new t5c(this), vsbVar);
        this.y = z5cVar;
        z5cVar.K1(new ihc(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s3c s3cVar;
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
                l6c l6cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lec lecVar = (lec) obj2;
                        boolean z11 = l6cVar.r;
                        int i5 = l6cVar.e;
                        fg7 s1 = fg7.s1(i5);
                        long j8 = l6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i5).X1(Long.valueOf(j8));
                        s3c s3cVar2 = fg7.s1(i5).h4;
                        ArrayList l = s3cVar2.l(j9);
                        boolean z12 = l6cVar.n;
                        int i6 = f6c.b;
                        cdc K = cdc.K(f6c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (l6cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cdc) m00.g(1, arrayList)).z |= 8;
                                            }
                                            lecVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lecVar.M();
                                        z5 = true;
                                    }
                                    cdc K2 = cdc.K(f6c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = bh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = l6cVar.f0;
                                    if (z12) {
                                        s3cVar = s3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s3cVar = s3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s3cVar2 = s3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s3c s3cVar3 = s3cVar2;
                        if (z5) {
                            lecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s3cVar3.e(j9) && l6cVar.w) {
                            cdc K3 = cdc.K(f6c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            cdc K4 = cdc.K(f6c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            cdc K5 = cdc.K(f6c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ae2.w(15, M0)) || lgc.x(X1)) {
                                cdc K6 = cdc.K(f6c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = l6cVar.f;
                        s3c s3cVar4 = fg7.s1(l6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = nf4.g(((cdc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s3cVar4.w(arrayList3, j12);
                        s3cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lec lecVar2 = (lec) obj2;
                        boolean z14 = l6cVar.n;
                        int i11 = l6cVar.e;
                        fg7 s12 = fg7.s1(i11);
                        long j13 = l6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i11).X1(Long.valueOf(j13));
                        s3c s3cVar5 = fg7.s1(i11).h4;
                        ArrayList l2 = s3cVar5.l(j14);
                        boolean z15 = l6cVar.r;
                        if (!z15) {
                            int i12 = j6c.b;
                            cdc K7 = cdc.K(j6c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (l6cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lecVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lecVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = j6c.b;
                                    cdc K8 = cdc.K(j6c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = bh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = l6cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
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
                            lecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s3cVar5.e(j14) && l6cVar.w) {
                            int i15 = j6c.b;
                            cdc K9 = cdc.K(j6c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            cdc K10 = cdc.K(j6c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            cdc K11 = cdc.K(j6c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ae2.w(15, M02)) || lgc.x(user2)) {
                                int i16 = j6c.b;
                                cdc K12 = cdc.K(j6c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        z5cVar.setWillNotDraw(false);
        z5cVar.g3.r = false;
        z5cVar.getContext();
        rg2 rg2Var = new rg2((ViewGroup) z5cVar, (byte) 8);
        z5cVar.f3 = rg2Var;
        z5cVar.setLayoutManager(rg2Var);
        frameLayout2.addView(z5cVar, rxe.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        z5cVar.j(new a6c(this, (byte) 0));
        if (x) {
            k6c k6cVar = new k6c(i, vsbVar, activity);
            this.E = k6cVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            k6cVar.c(true, false, z2);
            k6cVar.setOnClickListener(new View.OnClickListener(this) {
                public final l6c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.w5c.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(k6cVar, rxe.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        b6c b6cVar = new b6c(activity, i, new ihc(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s3c s3cVar;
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
                l6c l6cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lec lecVar = (lec) obj2;
                        boolean z11 = l6cVar.r;
                        int i5 = l6cVar.e;
                        fg7 s1 = fg7.s1(i5);
                        long j8 = l6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i5).X1(Long.valueOf(j8));
                        s3c s3cVar2 = fg7.s1(i5).h4;
                        ArrayList l = s3cVar2.l(j9);
                        boolean z12 = l6cVar.n;
                        int i6 = f6c.b;
                        cdc K = cdc.K(f6c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (l6cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cdc) m00.g(1, arrayList)).z |= 8;
                                            }
                                            lecVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lecVar.M();
                                        z5 = true;
                                    }
                                    cdc K2 = cdc.K(f6c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = bh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = l6cVar.f0;
                                    if (z12) {
                                        s3cVar = s3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s3cVar = s3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s3cVar2 = s3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s3c s3cVar3 = s3cVar2;
                        if (z5) {
                            lecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s3cVar3.e(j9) && l6cVar.w) {
                            cdc K3 = cdc.K(f6c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            cdc K4 = cdc.K(f6c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            cdc K5 = cdc.K(f6c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ae2.w(15, M0)) || lgc.x(X1)) {
                                cdc K6 = cdc.K(f6c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = l6cVar.f;
                        s3c s3cVar4 = fg7.s1(l6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = nf4.g(((cdc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s3cVar4.w(arrayList3, j12);
                        s3cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lec lecVar2 = (lec) obj2;
                        boolean z14 = l6cVar.n;
                        int i11 = l6cVar.e;
                        fg7 s12 = fg7.s1(i11);
                        long j13 = l6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i11).X1(Long.valueOf(j13));
                        s3c s3cVar5 = fg7.s1(i11).h4;
                        ArrayList l2 = s3cVar5.l(j14);
                        boolean z15 = l6cVar.r;
                        if (!z15) {
                            int i12 = j6c.b;
                            cdc K7 = cdc.K(j6c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (l6cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lecVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lecVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = j6c.b;
                                    cdc K8 = cdc.K(j6c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = bh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = l6cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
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
                            lecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s3cVar5.e(j14) && l6cVar.w) {
                            int i15 = j6c.b;
                            cdc K9 = cdc.K(j6c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            cdc K10 = cdc.K(j6c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            cdc K11 = cdc.K(j6c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ae2.w(15, M02)) || lgc.x(user2)) {
                                int i16 = j6c.b;
                                cdc K12 = cdc.K(j6c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new t5c(this), new t5c(this), vsbVar);
        this.K = b6cVar;
        b6cVar.K1(new ihc(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s3c s3cVar;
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
                l6c l6cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lec lecVar = (lec) obj2;
                        boolean z11 = l6cVar.r;
                        int i5 = l6cVar.e;
                        fg7 s1 = fg7.s1(i5);
                        long j8 = l6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i5).X1(Long.valueOf(j8));
                        s3c s3cVar2 = fg7.s1(i5).h4;
                        ArrayList l = s3cVar2.l(j9);
                        boolean z12 = l6cVar.n;
                        int i6 = f6c.b;
                        cdc K = cdc.K(f6c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (l6cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((cdc) m00.g(1, arrayList)).z |= 8;
                                            }
                                            lecVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        lecVar.M();
                                        z5 = true;
                                    }
                                    cdc K2 = cdc.K(f6c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = bh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = l6cVar.f0;
                                    if (z12) {
                                        s3cVar = s3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s3cVar = s3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s3cVar2 = s3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s3c s3cVar3 = s3cVar2;
                        if (z5) {
                            lecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s3cVar3.e(j9) && l6cVar.w) {
                            cdc K3 = cdc.K(f6c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            cdc K4 = cdc.K(f6c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            cdc K5 = cdc.K(f6c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && ae2.w(15, M0)) || lgc.x(X1)) {
                                cdc K6 = cdc.K(f6c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = l6cVar.f;
                        s3c s3cVar4 = fg7.s1(l6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = nf4.g(((cdc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s3cVar4.w(arrayList3, j12);
                        s3cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lec lecVar2 = (lec) obj2;
                        boolean z14 = l6cVar.n;
                        int i11 = l6cVar.e;
                        fg7 s12 = fg7.s1(i11);
                        long j13 = l6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i11).X1(Long.valueOf(j13));
                        s3c s3cVar5 = fg7.s1(i11).h4;
                        ArrayList l2 = s3cVar5.l(j14);
                        boolean z15 = l6cVar.r;
                        if (!z15) {
                            int i12 = j6c.b;
                            cdc K7 = cdc.K(j6c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (l6cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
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
                                if (l6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            lecVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        lecVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = j6c.b;
                                    cdc K8 = cdc.K(j6c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = bh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = l6cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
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
                            lecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s3cVar5.e(j14) && l6cVar.w) {
                            int i15 = j6c.b;
                            cdc K9 = cdc.K(j6c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            cdc K10 = cdc.K(j6c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            cdc K11 = cdc.K(j6c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && ae2.w(15, M02)) || lgc.x(user2)) {
                                int i16 = j6c.b;
                                cdc K12 = cdc.K(j6c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        b6cVar.g3.r = false;
        b6cVar.setClipToPadding(false);
        b6cVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(b6cVar, rxe.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        b6cVar.j(new a6c(this, (byte) 1));
        ImageView g = g(activity, 2131231891, new View.OnClickListener(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.w5c.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231891, new View.OnClickListener(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.w5c.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, rxe.e(44, 36, 51));
        viewGroup.addView(g2, rxe.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232365, new View.OnClickListener(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.w5c.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232365, new View.OnClickListener(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.w5c.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, rxe.e(44, 36, 51));
        viewGroup.addView(g4, rxe.e(64, 48, 51));
        fg7.s1(i).h4.n(3, j2, false);
        SharedPreferences sharedPreferences = fg7.s1(i).Y3;
        if (z && rw6.w("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && rw6.w("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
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
        c4f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = kr7.t5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            kr7.f(i3).b(this, i2);
            kr7.f(i3).b(this, 2);
            s3c s3cVar = fg7.s1(i3).h4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = s3cVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            s3cVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = fg7.s1(i3).h4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        kr7.f(i3).n(this, i2);
        kr7.f(i3).n(this, 2);
    }

    @Override
    public final void D(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231891);
            this.I.setImageResource(2131231890);
            SharedPreferences.Editor edit = fg7.s1(this.e).Y3.edit();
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
        ofFloat.addUpdateListener(new v1c(this, (byte) 5));
        this.e0.addListener(new z5a((byte) 9, this, z));
        this.e0.setInterpolator(cc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.z6));
    }

    public final void b() {
        int i = zsb.z6;
        vsb vsbVar = this.h;
        int v0 = zsb.v0(i, vsbVar);
        int v02 = zsb.v0(zsb.Fi, vsbVar);
        int f = yn2.f(1.0f - this.V, v0, v02);
        int f2 = yn2.f(this.V, v0, v02);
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
        ArrayList l = fg7.s1(this.e).h4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.t5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = fg7.s5;
            if ((intValue & 512) > 0) {
                fg7.s1(this.e).h4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + gl.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + gl.M(50.0f)));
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
        qm0 qm0Var = this.N;
        float f = qm0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(gl.S1(0.4f, 1.0f, f));
        imageView.setScaleY(gl.S1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(gl.S1(0.4f, 1.0f, f));
        imageView2.setScaleY(gl.S1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - qm0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(gl.S1(0.4f, 1.0f, f2));
        imageView3.setScaleY(gl.S1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(gl.S1(0.4f, 1.0f, f2));
        imageView4.setScaleY(gl.S1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float S1 = gl.S1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(S1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - gl.M(50.0f)) - this.Q) + gl.V1(h(h6c.c), gl.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + gl.V1(h(h6c.a), -gl.M(43.0f), 0));
    }

    public h6c getCurrentTabsPosition() {
        if (this.U) {
            return h6c.b;
        }
        if (this.T) {
            return h6c.c;
        }
        return h6c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(h6c h6cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (h6cVar == h6c.b) {
            return this.V * f;
        }
        if ((h6cVar == h6c.a && !this.T) || (h6cVar == h6c.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                b6c b6cVar = this.K;
                if (i >= b6cVar.getChildCount()) {
                    break;
                }
                cdc G = b6cVar.g3.G(RecyclerView.S(b6cVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                z5c z5cVar = this.y;
                if (i2 >= z5cVar.getChildCount()) {
                    break;
                }
                cdc G2 = z5cVar.g3.G(RecyclerView.S(z5cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        s3c s3cVar = fg7.s1(this.e).h4;
        long j = this.f;
        if (!s3cVar.e(-j)) {
            s3cVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            ihc ihcVar = this.j0;
            if (ihcVar != null) {
                ihcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        ihc ihcVar2 = this.h0;
        if (ihcVar2 != null) {
            ihcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        fg7 fg7Var;
        final l6c l6cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final l6c l6cVar2;
        boolean z2;
        int i5;
        String M02;
        int i6;
        hx5 hx5Var;
        int i7 = this.e;
        fg7 s1 = fg7.s1(i7);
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
        ov1 ov1Var = this.s;
        final hx5 L = hx5.L(ov1Var, view);
        if (ae2.p0(chat)) {
            long n = bh3.n(tL_forumTopic.from_id);
            if (n == 0 || !ae2.A(i7, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = chat;
            hx5 hx5Var2 = L;
            hx5Var2.b(2131232100, ue6.M0(2131752046, null), new m59(this, hx5Var2, n, chat2, (byte) 16), false);
            long j2 = chat2.id;
            if (ae2.p0(chat2) && ae2.A(i7, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = fg7.s1(i7).M0(Long.valueOf(j2));
            TLRPC.User X1 = fg7.s1(i7).X1(Long.valueOf(n));
            hx5 hx5Var3 = hx5Var2;
            if (X1 != null) {
                hx5Var3 = hx5Var2;
                if (ae2.w(2, M03)) {
                    hx5Var2.b(2131232336, ue6.M0(2131753711, null), null, false);
                    a8 B = hx5Var2.B();
                    B.setVisibility(8);
                    fg7 s12 = fg7.s1(i7);
                    lv5 lv5Var = new lv5(this, B, hx5Var2, j2, X1, M03, (byte) 3);
                    hx5Var3 = hx5Var2;
                    s12.K0(M03, X1, lv5Var);
                }
            }
            l6cVar2 = this;
            hx5Var = hx5Var3;
        } else {
            if (!ae2.y(15, chat) && !lgc.x(user)) {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                fg7Var = s1;
                l6cVar = this;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232421;
                    i2 = 2131751409;
                } else {
                    i = 2131232301;
                    i2 = 2131751410;
                }
                fg7Var = s1;
                l6cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, ue6.M0(i2, null), new dxa(this, L, fg7Var, tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(2131232800, ue6.M0(2131750662, null), new u5c(l6cVar, (byte) 1), false);
                }
                i3 = 15;
            }
            if (ae2.y(i3, chat) || lgc.x(user)) {
                L.b(2131232511, ue6.M0(2131751173, null), new Runnable(l6cVar) {
                    public final l6c b;

                    {
                        this.b = l6cVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        l6c l6cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        hx5 hx5Var4 = L;
                        switch (b) {
                            case 0:
                                hx5Var4.v();
                                l6cVar3.s.presentFragment(y2c.e0(-l6cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                hx5Var4.v();
                                fg7.s1(l6cVar3.e).h4.z(tL_forumTopic3.id, -l6cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                hx5Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                l6c l6cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l6cVar4.getContext());
                                String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = l6cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = ue6.a0(null, null, 2131751455, fg7.s1(l6cVar4.e).h4.f(-l6cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = ue6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new cp1(l6cVar4, arrayList, j4, hashSet, jcVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new nmb((byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    xtb.X(textView, zsb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = ov1Var.getCurrentAccount();
            vsb resourceProvider = ov1Var.getResourceProvider();
            long j5 = l6cVar.f;
            jd2 jd2Var = new jd2(L, currentAccount, j5, j4, ov1Var, resourceProvider);
            hx5 M = L.M();
            M.b(2131232065, ue6.M0(2131753741, null), new jo1(L, (byte) 0), false);
            M.b(2131232411, ue6.M0(2131744995, null), new rd7(L, currentAccount, j5, j4, M, ov1Var, resourceProvider), false);
            a8 B2 = M.B();
            M.b(2131232266, ue6.M0(2131748054, null), new ks6(L, resourceProvider, currentAccount, jd2Var, (byte) 16), false);
            M.b(2131232114, ue6.M0(2131747636, null), new vx4(L, j5, j4, ov1Var, resourceProvider, (byte) 3), false);
            M.b(0, "", new kd2(L, currentAccount, j5, j4, ov1Var, resourceProvider), false);
            new ld2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = l6cVar.f;
            fg7 fg7Var2 = fg7Var;
            if (fg7Var2.p2(j6, tL_forumTopic2.id, null)) {
                M0 = ue6.M0(2131743496, null);
                i4 = 2131232420;
            } else {
                M0 = ue6.M0(2131748060, null);
                i4 = 2131232264;
            }
            int i9 = i4;
            TLRPC.Chat chat3 = chat;
            l6cVar2 = this;
            final hx5 hx5Var4 = L;
            hx5Var4.b(i9, M0, new p1b(l6cVar2, fg7Var2, tL_forumTopic, L, M, (byte) 7), false);
            if (ae2.i(i7, chat3, tL_forumTopic) && !lgc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = ue6.M0(2131745803, null);
                    i6 = 2131232414;
                } else {
                    M02 = ue6.M0(2131751996, null);
                    i6 = 2131232412;
                }
                i5 = 1;
                z2 = false;
                hx5Var4.b(i6, M02, new Runnable(l6cVar2) {
                    public final l6c b;

                    {
                        this.b = l6cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        l6c l6cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        hx5 hx5Var42 = hx5Var4;
                        switch (b) {
                            case 0:
                                hx5Var42.v();
                                l6cVar3.s.presentFragment(y2c.e0(-l6cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                hx5Var42.v();
                                fg7.s1(l6cVar3.e).h4.z(tL_forumTopic3.id, -l6cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                hx5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                l6c l6cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l6cVar4.getContext());
                                String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = l6cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = ue6.a0(null, null, 2131751455, fg7.s1(l6cVar4.e).h4.f(-l6cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = ue6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new cp1(l6cVar4, arrayList, j42, hashSet, jcVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new nmb((byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    xtb.X(textView, zsb.q7, null);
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
            hx5Var = hx5Var4;
            if (ae2.e(i7, chat3, tL_forumTopic)) {
                hx5Var4.b(2131232116, ue6.J0(i5, "DeleteTopics"), new Runnable(l6cVar2) {
                    public final l6c b;

                    {
                        this.b = l6cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        l6c l6cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        hx5 hx5Var42 = hx5Var4;
                        switch (b) {
                            case 0:
                                hx5Var42.v();
                                l6cVar3.s.presentFragment(y2c.e0(-l6cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                hx5Var42.v();
                                fg7.s1(l6cVar3.e).h4.z(tL_forumTopic3.id, -l6cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                hx5Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                l6c l6cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l6cVar4.getContext());
                                String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = l6cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = ue6.a0(null, null, 2131751455, fg7.s1(l6cVar4.e).h4.f(-l6cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = ue6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new cp1(l6cVar4, arrayList, j42, hashSet, jcVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new nmb((byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    xtb.X(textView, zsb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, z2);
                hx5Var = hx5Var4;
            }
        }
        boolean z3 = view instanceof g6c;
        vsb vsbVar = l6cVar2.h;
        if (z3) {
            ?? drawable = new Drawable();
            Paint paint = new Paint(1);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(zsb.v0(zsb.G8, vsbVar));
            hx5Var.Z(drawable);
            hx5Var.d0(gl.M(16.0f), 0.0f);
        } else if (z) {
            hx5Var.Z(zsb.b0(gl.M(16.0f), zsb.v0(zsb.d6, vsbVar)));
            hx5Var.Y(5);
        } else {
            int M2 = gl.M(5.0f);
            int M3 = gl.M(5.0f);
            int v0 = zsb.v0(zsb.d6, vsbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            hx5Var.Z(shapeDrawable);
        }
        hx5Var.c0();
        return true;
    }

    public final void m() {
        np1 np1Var = this.S;
        if (np1Var != null) {
            np1Var.run();
        }
        f();
        float h = h(h6c.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(gl.V1(h, -gl.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = zsb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        vsb vsbVar = this.h;
        xtb.s(imageView, i2, vsbVar, mode);
        xtb.s(this.G, i2, vsbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        z5c z5cVar = this.y;
        boolean canScrollHorizontally = z5cVar.canScrollHorizontally(-1);
        z5cVar.g3.O(true);
        if (!canScrollHorizontally) {
            z5cVar.z0(0);
        }
        b6c b6cVar = this.K;
        boolean canScrollVertically = b6cVar.canScrollVertically(-1);
        b6cVar.g3.O(true);
        if (!canScrollVertically) {
            b6cVar.z0(0);
        }
        gl.d3(new u5c(this, (byte) 0));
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
        z5c z5cVar = this.y;
        z5cVar.g3.O(true);
        z5cVar.invalidate();
        this.K.g3.O(true);
        k6c k6cVar = this.E;
        if (k6cVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            k6cVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(ihc ihcVar) {
        this.j0 = ihcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(ihc ihcVar) {
        this.h0 = ihcVar;
    }

    public void setSideMenuBackgroundDrawable(ul0 ul0Var) {
        this.O = ul0Var;
        ul0Var.s(gl.M(16.0f));
        this.O.r(gl.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(ul0 ul0Var) {
        this.P = ul0Var;
        ul0Var.s(gl.M(18.0f));
        this.P.r(gl.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        m();
    }
}
