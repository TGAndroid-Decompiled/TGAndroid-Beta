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
public abstract class e9a extends FrameLayout implements nu7, bwb {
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
    public i8a H;
    public final ArrayList H0;
    public boolean H1;
    public c9a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public h7a K1;
    public final HashSet L;
    public final ArrayList L0;
    public s37 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public n8a P;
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
    public e8b S1;
    public final ArrayList T;
    public n8a T0;
    public final h7a T1;
    public boolean U;
    public boolean U0;
    public final h7a U1;
    public e8a V;
    public float V0;
    public t8a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public pm X0;
    public ValueAnimator X1;
    public t7a Y0;
    public final po Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final ewb a1;
    public Integer a2;
    public int b;
    public final y7a b0;
    public float b1;
    public int c;
    public final k91 c0;
    public float c1;
    public int d;
    public final i14[] d0;
    public final e d1;
    public int e;
    public i14 e0;
    public final byte e1;
    public int f;
    public final w7a f0;
    public final c8a f1;
    public final v7a g0;
    public int g1;
    public int h;
    public final dz8 h0;
    public boolean h1;
    public final b8a i0;
    public boolean i1;
    public final r7a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final f6a l0;
    public PorterDuffColorFilter l1;
    public final lf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final n82 o0;
    public int o1;
    public final View p0;
    public nm p1;
    public final d8a q0;
    public Rect q1;
    public int r;
    public final o8a r0;
    public View r1;
    public int s;
    public final s7a s0;
    public float s1;
    public final n17 t0;
    public n8a t1;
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

    public e9a(org.telegram.ui.ActionBar.e r44, android.content.Context r45, boolean r46, java.lang.Integer r47, int r48, boolean r49, defpackage.ewb r50, int r51, int r52) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9a.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, ewb, int, int):void");
    }

    public static void D(int i, lf0 lf0Var) {
        List list;
        vs5 b;
        String str;
        if (lf0Var != null) {
            ArrayList arrayList = new ArrayList(rx6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(ca7.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(rx6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(ca7.V(document3, null, null))) {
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
                pob d = ur3.d(document.thumbs, jwb.m6, 0.2f, false);
                TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = vs5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && ca7.L2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = vs5.b(document);
                    str = "36_36";
                }
                lf0Var.setLayerNum(7);
                lf0Var.setRoundRadius(am.M(4.0f));
                lf0Var.k(b, str, vs5.c(x, document), "36_36", d, document);
            }
        }
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return pm.f();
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
                e = j10.e(a.b, 2131232372);
                this.k1 = e;
            } else {
                e = j10.e(a.b, 2131232143);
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
        String c = ay3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(ay3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            rx6.d0(i);
            zArr[i] = true;
            rx6.d0(i).D(5);
            rx6.d0(i).N(0, true);
            rx6.d0(i).C();
            rx6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            rx6.d0(i).R();
            rx6.d0(i).x();
            abb.G3.c(i, 1, new oi3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(pm pmVar) {
        pm pmVar2;
        if (this.J && (pmVar2 = this.X0) != pmVar) {
            if (pmVar2 != null) {
                pmVar2.o(this);
            }
            this.X0 = pmVar;
            if (pmVar != null) {
                pmVar.setColorFilter(this.l1);
                this.X0.b(this);
            }
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < b8aVar.getChildCount(); i2++) {
                if (b8aVar.getChildAt(i2) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i2);
                    an anVar = n8aVar.e;
                    if (anVar != null && anVar.getDocumentId() == l.longValue()) {
                        n8aVar.f();
                    } else {
                        TLRPC.Document document = n8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            n8aVar.f();
                        }
                    }
                    z = true;
                }
            }
            b8aVar.invalidate();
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
                d8a d8aVar = this.q0;
                if (d8aVar != null) {
                    d8aVar.g(i);
                }
            }
        }
    }

    public final void B(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9a.B(boolean, boolean, boolean):void");
    }

    public final void C() {
        v7a v7aVar = this.g0;
        if (v7aVar == null) {
            return;
        }
        if (this.A1) {
            v7aVar.clearAnimation();
            v7aVar.setVisibility(0);
            v7aVar.animate().translationY(0.0f).start();
            return;
        }
        b8a b8aVar = this.i0;
        if (b8aVar.getChildCount() > 0) {
            View childAt = b8aVar.getChildAt(0);
            if (RecyclerView.S(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                v7aVar.setVisibility(0);
                v7aVar.setTranslationY(childAt.getY());
                return;
            }
            v7aVar.setTranslationY(-am.M(52.0f));
            return;
        }
        v7aVar.setTranslationY(-am.M(52.0f));
    }

    public final void E(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = r63.g.getInterpolation(i2f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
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
            float a = i2f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            n82Var.setAlpha(a);
            n82Var.setScaleX(a);
            if (!m()) {
                i2 = 1;
            }
            n82Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = i2f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = i2f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = i2f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = i2f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        r63 r63Var = r63.h;
        float interpolation2 = r63Var.getInterpolation(a2);
        float interpolation3 = r63Var.getInterpolation(a3);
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
        y7a y7aVar = this.b0;
        y7aVar.setTranslationY(am.M(-5.0f) * f4);
        if (n82Var != null) {
            n82Var.setTranslationY(am.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        y7aVar.invalidateOutline();
        if (n82Var != null) {
            n82Var.setAlpha(a5);
        }
        w7a w7aVar = this.f0;
        w7aVar.setAlpha(a5);
        w7aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = w7aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(y7aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(y7aVar.getHeight(), 2.0d) + Math.pow(y7aVar.getWidth() - pivotX, 2.0d)));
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
            float s = am.s(a4, (float) Math.sqrt(j10.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            b8a b8aVar = this.i0;
            if (i3 < b8aVar.getChildCount()) {
                View childAt2 = b8aVar.getChildAt(i3);
                if (childAt2 instanceof n8a) {
                    n8a n8aVar = (n8a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (m()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = am.s(a4, (float) Math.sqrt(j10.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    n8aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                b8aVar.invalidate();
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
        int i3 = ru7.z0;
        h7a h7aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                am.r(h7aVar);
                am.f3(h7aVar);
            }
        } else if (i == ru7.C0) {
            am.r(h7aVar);
            am.f3(h7aVar);
        } else if (i == ru7.E1) {
            am.r(h7aVar);
            am.f3(h7aVar);
        } else if (i == ru7.D0) {
            am.r(h7aVar);
            am.f3(h7aVar);
        } else if (i == ru7.n4) {
            jn0 jn0Var = new jn0((byte) 12);
            b8a b8aVar = this.i0;
            am.e0(b8aVar, jn0Var);
            if (b8aVar != null) {
                b8aVar.invalidate();
            }
        } else if (i == ru7.J3 && ((Long) objArr[0]).longValue() == djc.h(this.W).e()) {
            am.r(h7aVar);
            am.f3(h7aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        nm nmVar = this.p1;
        if (nmVar != null && (num = this.Z0) != null) {
            Rect bounds = nmVar.getBounds();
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
                measuredHeight = am.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (am.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            nm nmVar2 = this.p1;
            Rect rect = this.q1;
            int i2 = rect.left;
            Rect rect2 = this.q1;
            nmVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            nm nmVar3 = this.p1;
            nmVar3.w = alpha;
            nmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        n8a n8aVar = this.t1;
        if (n8aVar != null && this.u1 != null && n8aVar.F != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.F.setAlpha((int) (this.s1 * 255.0f));
            this.t1.F.setBounds(this.u1);
            this.t1.F.setColorFilter(new PorterDuffColorFilter(vo2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            zr8.s(animate, f, 200L);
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

    public e8b getCollectionParticles() {
        e8b e8bVar = this.S1;
        if (e8bVar == null) {
            e8b e8bVar2 = new e8b(1, 8);
            this.S1 = e8bVar2;
            return e8bVar2;
        }
        return e8bVar;
    }

    public long getDialogId() {
        return djc.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void h(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9a.h(int, android.view.View):void");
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
            String k = j10.k(sb, str, "usehint");
            int i2 = li7.e1().getInt(k, 0);
            if (i2 <= 3) {
                li7.e1().edit().putInt(k, i2 + 1).apply();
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

    public final void n(android.view.View r14, defpackage.an r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9a.n(android.view.View, an):void");
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        ru7.f(i).b(this, ru7.C0);
        ru7.f(i).b(this, ru7.z0);
        ru7.f(i).b(this, ru7.E1);
        ru7.f(i).b(this, ru7.D0);
        ru7.e().b(this, ru7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ru7.f(i).b(this, ru7.J3);
        }
        nm nmVar = this.p1;
        if (nmVar != null) {
            nmVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        ru7.f(i).n(this, ru7.C0);
        ru7.f(i).n(this, ru7.z0);
        ru7.f(i).n(this, ru7.E1);
        ru7.f(i).n(this, ru7.D0);
        ru7.e().n(this, ru7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ru7.f(i).n(this, ru7.J3);
        }
        nm nmVar = this.p1;
        if (nmVar != null) {
            nmVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / am.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = am.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(am.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(am.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (am.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void r(t8a t8aVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = t8aVar;
        boolean z = this.R0;
        b8a b8aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                View childAt = b8aVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new g7a(this, (byte) 0));
            this.W1.addListener(new w29(this, (byte) 15));
            h7a h7aVar = new h7a(this, (byte) 0);
            do5.f = true;
            do5.e = true;
            do5.g = false;
            if (do5.d) {
                do5.d = false;
            }
            do5.c = h7aVar;
            ru7.e().k(ru7.l1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            b8aVar.setLayerType(2, null);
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

    public void setBackgroundDelegate(e8a e8aVar) {
        this.V = e8aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        k91 k91Var = this.c0;
        if (!z) {
            k91Var.setVisibility(8);
        } else {
            k91Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                am.e0(this.i0, new jn0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    i14 i14Var = this.e0;
                    if (i < childCount) {
                        View childAt = i14Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        i14Var.b.invalidate();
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
        n8a n8aVar = this.P;
        if (n8aVar != null) {
            n8aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(c9a c9aVar) {
        this.I = c9aVar;
    }

    public void setRecentReactions(List<sc9> list) {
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
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                if (b8aVar.getChildAt(i) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i);
                    an anVar = n8aVar.e;
                    if (anVar != null) {
                        n8aVar.d(hashSet.contains(Long.valueOf(anVar.getDocumentId())), true);
                    } else {
                        n8aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            b8aVar.invalidate();
        }
    }

    public void setSelectedReaction(sc9 sc9Var) {
        this.K.clear();
        this.K.add(sc9Var);
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                if (b8aVar.getChildAt(i) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i);
                    n8aVar.d(this.K.contains(n8aVar.y), true);
                }
            }
            b8aVar.invalidate();
        }
        r7a r7aVar = this.j0;
        if (r7aVar != null) {
            for (int i2 = 0; i2 < r7aVar.getChildCount(); i2++) {
                if (r7aVar.getChildAt(i2) instanceof n8a) {
                    n8a n8aVar2 = (n8a) r7aVar.getChildAt(i2);
                    n8aVar2.d(this.K.contains(n8aVar2.y), true);
                }
            }
            r7aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(sc9.b(str));
        }
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i2 = 0; i2 < b8aVar.getChildCount(); i2++) {
                if (b8aVar.getChildAt(i2) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i2);
                    n8aVar.d(this.K.contains(n8aVar.y), true);
                }
            }
            b8aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        int i3;
        s7a s7aVar = this.s0;
        View m = s7aVar.m(i);
        int K0 = s7aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !uma.c()) {
            if (s7aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            n17 n17Var = this.t0;
            n17Var.b = i3;
            n17Var.d(i, i2, false, false);
            return;
        }
        my3 my3Var = new my3((byte) 4, this.i0.getContext(), this);
        my3Var.a = i;
        my3Var.p = i2;
        s7aVar.v0(my3Var);
    }

    @Override
    public final void updateColors() {
        int w0;
        try {
            if (!this.m1 || (w0 = jwb.w0(jwb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = w0;
            this.N.setColor(vo2.o(w0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            pm pmVar = this.X0;
            if (pmVar != null) {
                pmVar.setColorFilter(porterDuffColorFilter);
            }
            b8a b8aVar = this.i0;
            if (b8aVar != null) {
                b8aVar.invalidate();
            }
            r7a r7aVar = this.j0;
            if (r7aVar != null) {
                r7aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        long j;
        h7a h7aVar = this.K1;
        if (h7aVar != null) {
            am.r(h7aVar);
            this.K1 = null;
        }
        s37 s37Var = this.L1;
        if (s37Var != null) {
            am.r(s37Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        o8a o8aVar = this.r0;
        v7a v7aVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (v7aVar != null) {
                v7aVar.d(true);
                v7aVar.c(false);
            }
            o8aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (v7aVar != null) {
                v7aVar.f.b(2);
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
                o8aVar.E(false);
            } else if (!str.equals(this.B1)) {
                h7a h7aVar2 = new h7a(this, (byte) 1);
                this.K1 = h7aVar2;
                am.g3(h7aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = am.G0();
            if (!Arrays.equals(G0, c2)) {
                rx6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            s37 s37Var2 = new s37(this, str, z, z4, G0, (byte) 4);
            this.L1 = s37Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            am.g3(s37Var2, j);
            if (v7aVar != null) {
                v7aVar.f.b(2);
                v7aVar.c(z);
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
        ofFloat.addUpdateListener(new g7a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(r63.f);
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
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                if (b8aVar.getChildAt(i) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i);
                    an anVar = n8aVar.e;
                    if (anVar != null && anVar.getDocumentId() == l.longValue()) {
                        n8aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = n8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            n8aVar.e(z2, z);
                        }
                    }
                }
            }
            b8aVar.invalidate();
        }
    }

    public final void y(nm nmVar, View view) {
        int i;
        Integer num;
        if (nmVar != null && (num = nmVar.G) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.o1 = i;
        this.p1 = nmVar;
        this.r1 = view;
        if (this.J && nmVar != null) {
            nmVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        b8a b8aVar = this.i0;
        b8aVar.setVisibility(0);
        r7a r7aVar = this.j0;
        r7aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new k7a(this, z, (byte) 0));
        this.G1.addListener(new x7a(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(r63.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) b8aVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -am.M(36.0f);
        } else {
            f = 0.0f;
        }
        zr8.t(animate.translationY(f).setUpdateListener(new g7a(this, (byte) 2)), r63.f, 160L);
        if (this.H1 && z2) {
            r7aVar.setPadding(am.M(5.0f), am.M(54.0f), am.M(5.0f), am.M(38.0f));
        } else {
            r7aVar.setPadding(am.M(5.0f), am.M(54.0f), am.M(5.0f), am.M(38.0f));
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

    public void setOnRecentClearedListener(d9a d9aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void q(n8a n8aVar, sc9 sc9Var) {
    }

    public void setSelectedReactions(HashSet<sc9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((sc9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((sc9) arrayList.get(i)).g));
            }
        }
    }

    public e9a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ewb ewbVar, int i2) {
        this(eVar, context, z, num, i, z2, ewbVar, i2, jwb.w0(jwb.v6, ewbVar));
    }

    public e9a(e eVar, Context context, boolean z, Integer num, int i, ewb ewbVar) {
        this(eVar, context, z, num, i, true, ewbVar, 16);
    }
}
