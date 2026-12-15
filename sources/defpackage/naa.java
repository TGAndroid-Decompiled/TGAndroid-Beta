package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public abstract class naa extends FrameLayout implements ov7, xxb {
    public static String[] c2;
    public final SparseIntArray A0;
    public boolean A1;
    public final ArrayList B0;
    public String B1;
    public final ArrayList C0;
    public ArrayList C1;
    public boolean D0;
    public ArrayList D1;
    public int E;
    public final ArrayList E0;
    public ArrayList E1;
    public int F;
    public final ArrayList F0;
    public ArrayList F1;
    public int G;
    public final ArrayList G0;
    public ValueAnimator G1;
    public q9a H;
    public final ArrayList H0;
    public boolean H1;
    public laa I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public p8a K1;
    public final HashSet L;
    public final ArrayList L0;
    public s47 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public v9a P;
    public boolean P0;
    public int P1;
    public boolean Q;
    public Integer Q0;
    public int Q1;
    public boolean R;
    public boolean R0;
    public long R1;
    public boolean S;
    public List S0;
    public v9b S1;
    public final ArrayList T;
    public v9a T0;
    public final p8a T1;
    public boolean U;
    public boolean U0;
    public final p8a U1;
    public m9a V;
    public float V0;
    public baa V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public qm X0;
    public ValueAnimator X1;
    public b9a Y0;
    public final qo Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final ayb a1;
    public Integer a2;
    public int b;
    public final g9a b0;
    public float b1;
    public int c;
    public final n91 c0;
    public float c1;
    public int d;
    public final y14[] d0;
    public final e d1;
    public int e;
    public y14 e0;
    public final byte e1;
    public int f;
    public final e9a f0;
    public final k9a f1;
    public final d9a g0;
    public int g1;
    public int h;
    public final k09 h0;
    public boolean h1;
    public final j9a i0;
    public boolean i1;
    public final z8a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final n7a l0;
    public PorterDuffColorFilter l1;
    public final mf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final n82 o0;
    public int o1;
    public final View p0;
    public om p1;
    public final l9a q0;
    public Rect q1;
    public int r;
    public final w9a r0;
    public View r1;
    public int s;
    public final a9a s0;
    public float s1;
    public final l27 t0;
    public v9a t1;
    public final View u0;
    public Rect u1;
    public int v0;
    public final OvershootInterpolator v1;
    public int w;
    public final ArrayList w0;
    public ValueAnimator w1;
    public int x;
    public final SparseIntArray x0;
    public boolean x1;
    public int y;
    public final SparseIntArray y0;
    public boolean y1;
    public final SparseIntArray z0;
    public boolean z1;
    public static final List b2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] d2 = new boolean[4];
    public static final HashMap e2 = new HashMap();

    public naa(org.telegram.ui.ActionBar.e r41, android.content.Context r42, boolean r43, java.lang.Integer r44, int r45, boolean r46, defpackage.ayb r47, int r48, int r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.naa.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, ayb, int, int):void");
    }

    public static void D(int i, mf0 mf0Var) {
        List list;
        tt5 b;
        String str;
        if (mf0Var != null) {
            ArrayList arrayList = new ArrayList(qy6.d0(i).t0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = b2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(bb7.V(document2, null, null))) {
                            int i4 = round - 1;
                            if (round <= 0) {
                                round = i4;
                                document = document2;
                                break;
                            }
                            round = i4;
                            document = document2;
                        }
                        i3++;
                    }
                }
                if (document != null && round <= 0) {
                    break;
                }
                i2++;
            }
            if (document == null || round > 0) {
                ArrayList arrayList3 = new ArrayList(qy6.d0(i).t0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(bb7.V(document3, null, null))) {
                                int i7 = round - 1;
                                if (round <= 0) {
                                    round = i7;
                                    document = document3;
                                    break;
                                }
                                round = i7;
                                document = document3;
                            }
                            i6++;
                        }
                    }
                    if (document != null && round <= 0) {
                        break;
                    }
                }
            }
            if (document != null) {
                lqb d = ls3.d(document.thumbs, eyb.g6, 0.2f, false);
                TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = tt5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && bb7.M2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = tt5.b(document);
                    str = "36_36";
                }
                mf0Var.setLayerNum(7);
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.k(b, str, tt5.c(x, document), "36_36", d, document);
            }
        }
    }

    public static void c(naa naaVar, qm qmVar) {
        naaVar.setBigReactionAnimatedEmoji(qmVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return qm.f();
            }
            if (i2 != 3 && i2 != 4) {
                i = 2;
                if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10 && i2 != 2) {
                    return 3;
                }
            }
        }
        return i;
    }

    public Drawable getPremiumStar() {
        Drawable e;
        if (this.k1 == null) {
            int i = this.a0;
            if (i != 5 && i != 9 && i != 10 && i != 7) {
                e = o40.e(a.b, 2131232372);
                this.k1 = e;
            } else {
                e = o40.e(a.b, 2131232143);
                this.k1 = e;
            }
            e.setColorFilter(this.l1);
        }
        return this.k1;
    }

    public static ArrayList i(ArrayList arrayList, HashSet hashSet) {
        if (hashSet == null) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (document == null || hashSet.contains(Long.valueOf(document.id))) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public static TLRPC.Document j(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = ry3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(ry3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
                    j = tL_messages_stickerSet.packs.get(i).documents.get(0).longValue();
                    break;
                }
                i++;
            } else {
                j = 0;
                break;
            }
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void s(int i) {
        boolean[] zArr = d2;
        if (!zArr[i]) {
            qy6.d0(i);
            zArr[i] = true;
            qy6.d0(i).D(5);
            qy6.d0(i).N(0, true);
            qy6.d0(i).C();
            qy6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            qy6.d0(i).R();
            qy6.d0(i).x();
            rcb.G3.c(i, 1, new bj3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(qm qmVar) {
        qm qmVar2;
        if (this.J && (qmVar2 = this.X0) != qmVar) {
            if (qmVar2 != null) {
                qmVar2.o(this);
            }
            this.X0 = qmVar;
            if (qmVar != null) {
                qmVar.setColorFilter(this.l1);
                this.X0.b(this);
            }
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < j9aVar.getChildCount(); i2++) {
                if (j9aVar.getChildAt(i2) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i2);
                    bn bnVar = v9aVar.e;
                    if (bnVar != null && bnVar.getDocumentId() == l.longValue()) {
                        v9aVar.f();
                    } else {
                        TLRPC.Document document = v9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            v9aVar.f();
                        }
                    }
                    z = true;
                }
            }
            j9aVar.invalidate();
            if (!z) {
                while (true) {
                    ArrayList arrayList = this.w0;
                    if (i < arrayList.size()) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (longValue == (l.longValue() * 13) + 62425 || longValue == (l.longValue() * 13) + 3212) {
                            break;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
                l9a l9aVar = this.q0;
                if (l9aVar != null) {
                    l9aVar.g(i);
                }
            }
        }
    }

    public final void B(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.naa.B(boolean, boolean, boolean):void");
    }

    public final void C() {
        d9a d9aVar = this.g0;
        if (d9aVar == null) {
            return;
        }
        if (this.A1) {
            d9aVar.clearAnimation();
            d9aVar.setVisibility(0);
            d9aVar.animate().translationY(0.0f).start();
            return;
        }
        j9a j9aVar = this.i0;
        if (j9aVar.getChildCount() > 0) {
            View childAt = j9aVar.getChildAt(0);
            if (RecyclerView.T(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                d9aVar.setVisibility(0);
                d9aVar.setTranslationY(childAt.getY());
                return;
            }
            d9aVar.setTranslationY(-bm.M(52.0f));
            return;
        }
        d9aVar.setTranslationY(-bm.M(52.0f));
    }

    public final void E(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = f73.g.getInterpolation(o4f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (m()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        n82 n82Var = this.o0;
        if (n82Var != null) {
            float a = o4f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            n82Var.setAlpha(a);
            n82Var.setScaleX(a);
            if (!m()) {
                i2 = 1;
            }
            n82Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = o4f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = o4f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = o4f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = o4f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        f73 f73Var = f73.h;
        float interpolation2 = f73Var.getInterpolation(a2);
        float interpolation3 = f73Var.getInterpolation(a3);
        this.c0.setAlpha(a5);
        this.g0.setAlpha(a5);
        int i3 = 0;
        for (int i4 = 0; i4 < this.e0.b.getChildCount(); i4++) {
            this.e0.b.getChildAt(i4).setAlpha(a5);
        }
        if (this.p1 != null) {
            invalidate();
        }
        float f4 = 1.0f - a5;
        g9a g9aVar = this.b0;
        g9aVar.setTranslationY(bm.M(-5.0f) * f4);
        if (n82Var != null) {
            n82Var.setTranslationY(bm.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        g9aVar.invalidateOutline();
        if (n82Var != null) {
            n82Var.setAlpha(a5);
        }
        e9a e9aVar = this.f0;
        e9aVar.setAlpha(a5);
        e9aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = e9aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(g9aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(g9aVar.getHeight(), 2.0d) + Math.pow(g9aVar.getWidth() - pivotX, 2.0d)));
        for (int i5 = 0; i5 < this.e0.b.getChildCount(); i5++) {
            View childAt = this.e0.b.getChildAt(i5);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (m()) {
                height = getMeasuredHeight() - height;
            }
            float s = bm.s(a4, (float) Math.sqrt(o40.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            j9a j9aVar = this.i0;
            if (i3 < j9aVar.getChildCount()) {
                View childAt2 = j9aVar.getChildAt(i3);
                if (childAt2 instanceof v9a) {
                    v9a v9aVar = (v9a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (m()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = bm.s(a4, (float) Math.sqrt(o40.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    v9aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                j9aVar.invalidate();
                return;
            }
        }
    }

    public boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.Q1 - this.P1) * 30);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.z0;
        p8a p8aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                bm.r(p8aVar);
                bm.f3(p8aVar);
            }
        } else if (i == sv7.C0) {
            bm.r(p8aVar);
            bm.f3(p8aVar);
        } else if (i == sv7.E1) {
            bm.r(p8aVar);
            bm.f3(p8aVar);
        } else if (i == sv7.D0) {
            bm.r(p8aVar);
            bm.f3(p8aVar);
        } else if (i == sv7.n4) {
            jn0 jn0Var = new jn0((byte) 12);
            j9a j9aVar = this.i0;
            bm.e0(j9aVar, jn0Var);
            if (j9aVar != null) {
                j9aVar.invalidate();
            }
        } else if (i == sv7.J3 && ((Long) objArr[0]).longValue() == glc.h(this.W).e()) {
            bm.r(p8aVar);
            bm.f3(p8aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        om omVar = this.p1;
        if (omVar != null && (num = this.Z0) != null) {
            Rect bounds = omVar.getBounds();
            View view = this.r1;
            if (view == null) {
                scaleY = 1.0f;
            } else {
                scaleY = view.getScaleY();
            }
            int alpha = this.p1.getAlpha();
            View view2 = this.r1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.p1.w = (int) (Math.pow(this.b0.getAlpha(), 0.25d) * alpha * this.n1);
            if (this.q1 == null) {
                this.q1 = new Rect();
            }
            if (scaleY > 1.0f && scaleY < 1.5f) {
                i = 2;
            } else {
                i = 0;
            }
            float f = i;
            View view3 = this.r1;
            if (view3 == null) {
                pivotY = 0.0f;
            } else {
                pivotY = view3.getPivotY();
            }
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - pivotY);
            boolean m = m();
            byte b = this.e1;
            if (!m) {
                measuredHeight = bm.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (bm.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            om omVar2 = this.p1;
            Rect rect = this.q1;
            int i2 = rect.left;
            Rect rect2 = this.q1;
            omVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            om omVar3 = this.p1;
            omVar3.w = alpha;
            omVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        v9a v9aVar = this.t1;
        if (v9aVar != null && this.u1 != null && v9aVar.F != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.F.setAlpha((int) (this.s1 * 255.0f));
            this.t1.F.setBounds(this.u1);
            this.t1.F.setColorFilter(new PorterDuffColorFilter(hp2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
            this.t1.F.draw(canvas);
            canvas.restore();
        }
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.Q1 - this.P1) * 25) + d() + 16;
    }

    public final void f() {
        View view;
        float f;
        if (this.H1) {
            view = this.j0;
        } else {
            view = this.i0;
        }
        boolean canScrollVertically = view.canScrollVertically(1);
        if (canScrollVertically != this.x1) {
            this.x1 = canScrollVertically;
            ViewPropertyAnimator animate = this.p0.animate();
            if (canScrollVertically) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            dt8.t(animate, f, 200L);
        }
    }

    public final boolean g() {
        if (!this.U) {
            ValueAnimator valueAnimator = this.W1;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public v9b getCollectionParticles() {
        v9b v9bVar = this.S1;
        if (v9bVar == null) {
            v9b v9bVar2 = new v9b(1, 8);
            this.S1 = v9bVar2;
            return v9bVar2;
        }
        return v9bVar;
    }

    public long getDialogId() {
        return glc.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void h(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.naa.h(int, android.view.View):void");
    }

    public final void k() {
        String str;
        int i = this.a0;
        if (i != 2) {
            StringBuilder sb = new StringBuilder("emoji");
            if (i != 0 && i != 12 && i != 9 && i != 10) {
                str = "reaction";
            } else {
                str = "status";
            }
            String l = o40.l(sb, str, "usehint");
            int i2 = mj7.e1().getInt(l, 0);
            if (i2 <= 3) {
                mj7.e1().edit().putInt(l, i2 + 1).apply();
            }
        }
    }

    public final boolean m() {
        int i = this.a0;
        if (i != 5 && i != 10 && i != 12 && i != 15) {
            return false;
        }
        return true;
    }

    public final void n(android.view.View r14, defpackage.bn r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.naa.n(android.view.View, bn):void");
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        sv7.f(i).b(this, sv7.C0);
        sv7.f(i).b(this, sv7.z0);
        sv7.f(i).b(this, sv7.E1);
        sv7.f(i).b(this, sv7.D0);
        sv7.e().b(this, sv7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            sv7.f(i).b(this, sv7.J3);
        }
        om omVar = this.p1;
        if (omVar != null) {
            omVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        sv7.f(i).n(this, sv7.C0);
        sv7.f(i).n(this, sv7.z0);
        sv7.f(i).n(this, sv7.E1);
        sv7.f(i).n(this, sv7.D0);
        sv7.e().n(this, sv7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            sv7.f(i).n(this, sv7.J3);
        }
        om omVar = this.p1;
        if (omVar != null) {
            omVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / bm.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = bm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(bm.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(bm.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (bm.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void r(baa baaVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = baaVar;
        boolean z = this.R0;
        j9a j9aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                View childAt = j9aVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W1 = null;
        }
        ValueAnimator valueAnimator2 = this.X1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.X1 = null;
        }
        int i2 = this.a0;
        if (i2 != 3 && i2 != 4 && i2 != 6) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W1 = ofFloat;
            ofFloat.addUpdateListener(new o8a(this, (byte) 0));
            this.W1.addListener(new a19(this, (byte) 16));
            p8a p8aVar = new p8a(this, (byte) 0);
            bp5.f = true;
            bp5.e = true;
            bp5.g = false;
            if (bp5.d) {
                bp5.d = false;
            }
            bp5.c = p8aVar;
            sv7.e().k(sv7.l1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            j9aVar.setLayerType(2, null);
            this.g0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            this.c0.setLayerType(2, null);
            n82 n82Var = this.o0;
            if (n82Var != null) {
                n82Var.setLayerType(2, null);
            }
            View view = this.n0;
            if (view != null) {
                view.setLayerType(2, null);
            }
            this.e0.m(true);
            E(0.0f);
            return;
        }
        f();
        E(1.0f);
    }

    public void setAnimationsEnabled(boolean z) {
        this.Q = z;
    }

    public void setBackgroundDelegate(m9a m9aVar) {
        this.V = m9aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        n91 n91Var = this.c0;
        if (!z) {
            n91Var.setVisibility(8);
        } else {
            n91Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                bm.e0(this.i0, new jn0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    y14 y14Var = this.e0;
                    if (i < childCount) {
                        View childAt = y14Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        y14Var.b.invalidate();
                        return;
                    }
                }
            }
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.P0 = true;
        this.Q0 = Integer.valueOf(i);
        B(true, false, true);
    }

    public void setForUser(boolean z) {
        this.S = z;
        B(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.O = drawable;
        v9a v9aVar = this.P;
        if (v9aVar != null) {
            v9aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(laa laaVar) {
        this.I = laaVar;
    }

    public void setRecentReactions(List<yd9> list) {
        this.S0 = list;
        B(false, true, true);
    }

    public void setSaveState(int i) {
        this.a2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.L;
        hashSet.clear();
        hashSet.add(l);
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                if (j9aVar.getChildAt(i) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i);
                    bn bnVar = v9aVar.e;
                    if (bnVar != null) {
                        v9aVar.d(hashSet.contains(Long.valueOf(bnVar.getDocumentId())), true);
                    } else {
                        v9aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            j9aVar.invalidate();
        }
    }

    public void setSelectedReaction(yd9 yd9Var) {
        this.K.clear();
        this.K.add(yd9Var);
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                if (j9aVar.getChildAt(i) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i);
                    v9aVar.d(this.K.contains(v9aVar.y), true);
                }
            }
            j9aVar.invalidate();
        }
        z8a z8aVar = this.j0;
        if (z8aVar != null) {
            for (int i2 = 0; i2 < z8aVar.getChildCount(); i2++) {
                if (z8aVar.getChildAt(i2) instanceof v9a) {
                    v9a v9aVar2 = (v9a) z8aVar.getChildAt(i2);
                    v9aVar2.d(this.K.contains(v9aVar2.y), true);
                }
            }
            z8aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(yd9.b(str));
        }
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i2 = 0; i2 < j9aVar.getChildCount(); i2++) {
                if (j9aVar.getChildAt(i2) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i2);
                    v9aVar.d(this.K.contains(v9aVar.y), true);
                }
            }
            j9aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        int i3;
        a9a a9aVar = this.s0;
        View m = a9aVar.m(i);
        int K0 = a9aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !hoa.c()) {
            if (a9aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            l27 l27Var = this.t0;
            l27Var.b = i3;
            l27Var.d(i, i2, false, false);
            return;
        }
        dz3 dz3Var = new dz3((byte) 4, this.i0.getContext(), this);
        dz3Var.a = i;
        dz3Var.p = i2;
        a9aVar.v0(dz3Var);
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.m1 || (u0 = eyb.u0(eyb.p6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = u0;
            this.N.setColor(hp2.o(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            qm qmVar = this.X0;
            if (qmVar != null) {
                qmVar.setColorFilter(porterDuffColorFilter);
            }
            j9a j9aVar = this.i0;
            if (j9aVar != null) {
                j9aVar.invalidate();
            }
            z8a z8aVar = this.j0;
            if (z8aVar != null) {
                z8aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        long j;
        p8a p8aVar = this.K1;
        if (p8aVar != null) {
            bm.r(p8aVar);
            this.K1 = null;
        }
        s47 s47Var = this.L1;
        if (s47Var != null) {
            bm.r(s47Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        w9a w9aVar = this.r0;
        d9a d9aVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (d9aVar != null) {
                d9aVar.d(true);
                d9aVar.c(false);
            }
            w9aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (d9aVar != null) {
                d9aVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                w9aVar.E(false);
            } else if (!str.equals(this.B1)) {
                p8a p8aVar2 = new p8a(this, (byte) 1);
                this.K1 = p8aVar2;
                bm.g3(p8aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = bm.G0();
            if (!Arrays.equals(G0, c2)) {
                qy6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            s47 s47Var2 = new s47(this, str, z, z4, G0, (byte) 4);
            this.L1 = s47Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            bm.g3(s47Var2, j);
            if (d9aVar != null) {
                d9aVar.f.b(2);
                d9aVar.c(z);
            }
        }
        C();
    }

    public final void w(float f) {
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.j1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0.getAlpha(), f * 0.25f);
        this.j1 = ofFloat;
        ofFloat.addUpdateListener(new o8a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(f73.f);
        this.j1.start();
    }

    public final void x(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.L;
        if (!hashSet.contains(l)) {
            hashSet.add(l);
            z2 = true;
        } else {
            hashSet.remove(l);
            z2 = false;
        }
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                if (j9aVar.getChildAt(i) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i);
                    bn bnVar = v9aVar.e;
                    if (bnVar != null && bnVar.getDocumentId() == l.longValue()) {
                        v9aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = v9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            v9aVar.e(z2, z);
                        }
                    }
                }
            }
            j9aVar.invalidate();
        }
    }

    public final void y(om omVar, View view) {
        int i;
        Integer num;
        if (omVar != null && (num = omVar.G) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.o1 = i;
        this.p1 = omVar;
        this.r1 = view;
        if (this.J && omVar != null) {
            omVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        j9a j9aVar = this.i0;
        j9aVar.setVisibility(0);
        z8a z8aVar = this.j0;
        z8aVar.setVisibility(0);
        ValueAnimator valueAnimator = this.G1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.J1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.J1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G1 = ofFloat;
        ofFloat.addUpdateListener(new s8a(this, z, (byte) 0));
        this.G1.addListener(new f9a(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(f73.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) j9aVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -bm.M(36.0f);
        } else {
            f = 0.0f;
        }
        dt8.u(animate.translationY(f).setUpdateListener(new o8a(this, (byte) 2)), f73.f, 160L);
        if (this.H1 && z2) {
            z8aVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(38.0f));
        } else {
            z8aVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(38.0f));
        }
        f();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void l() {
    }

    public void p() {
    }

    public void setOnRecentClearedListener(maa maaVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void q(v9a v9aVar, yd9 yd9Var) {
    }

    public void setSelectedReactions(HashSet<yd9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((yd9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((yd9) arrayList.get(i)).g));
            }
        }
    }

    public naa(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ayb aybVar, int i2) {
        this(eVar, context, z, num, i, z2, aybVar, i2, eyb.u0(eyb.p6, aybVar));
    }

    public naa(e eVar, Context context, boolean z, Integer num, int i, ayb aybVar) {
        this(eVar, context, z, num, i, true, aybVar, 16);
    }
}
