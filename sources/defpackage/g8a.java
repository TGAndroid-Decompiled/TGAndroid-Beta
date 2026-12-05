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
public abstract class g8a extends FrameLayout implements nt7, evb {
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
    public k7a H;
    public final ArrayList H0;
    public boolean H1;
    public e8a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public j6a K1;
    public final HashSet L;
    public final ArrayList L0;
    public u27 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public p7a P;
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
    public e7b S1;
    public final ArrayList T;
    public p7a T0;
    public final j6a T1;
    public boolean U;
    public boolean U0;
    public final j6a U1;
    public g7a V;
    public float V0;
    public v7a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public em X0;
    public ValueAnimator X1;
    public v6a Y0;
    public final co Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final hvb a1;
    public Integer a2;
    public int b;
    public final a7a b0;
    public float b1;
    public int c;
    public final z81 c0;
    public float c1;
    public int d;
    public final b14[] d0;
    public final e d1;
    public int e;
    public b14 e0;
    public final byte e1;
    public int f;
    public final y6a f0;
    public final e7a f1;
    public final x6a g0;
    public int g1;
    public int h;
    public final yx8 h0;
    public boolean h1;
    public final d7a i0;
    public boolean i1;
    public final t6a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final fu l0;
    public PorterDuffColorFilter l1;
    public final bf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final h82 o0;
    public int o1;
    public final View p0;
    public cm p1;
    public final f7a q0;
    public Rect q1;
    public int r;
    public final q7a r0;
    public View r1;
    public int s;
    public final u6a s0;
    public float s1;
    public final p07 t0;
    public p7a t1;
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

    public g8a(org.telegram.ui.ActionBar.e r40, android.content.Context r41, boolean r42, java.lang.Integer r43, int r44, boolean r45, defpackage.hvb r46, int r47, int r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8a.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, hvb, int, int):void");
    }

    public static void D(int i, bf0 bf0Var) {
        List list;
        lr5 b;
        String str;
        if (bf0Var != null) {
            ArrayList arrayList = new ArrayList(sw6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(e97.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(sw6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(e97.V(document3, null, null))) {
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
                pnb d = nr3.d(document.thumbs, lvb.m6, 0.2f, false);
                TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = lr5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && e97.L2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = lr5.b(document);
                    str = "36_36";
                }
                bf0Var.setLayerNum(7);
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.k(b, str, lr5.c(x, document), "36_36", d, document);
            }
        }
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return em.f();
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
                e = a10.e(a.b, 2131232370);
                this.k1 = e;
            } else {
                e = a10.e(a.b, 2131232141);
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
        String c = ux3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(ux3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            sw6.d0(i);
            zArr[i] = true;
            sw6.d0(i).D(5);
            sw6.d0(i).N(0, true);
            sw6.d0(i).C();
            sw6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            sw6.d0(i).R();
            sw6.d0(i).x();
            aab.F3.c(i, 1, new di3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(em emVar) {
        em emVar2;
        if (this.J && (emVar2 = this.X0) != emVar) {
            if (emVar2 != null) {
                emVar2.o(this);
            }
            this.X0 = emVar;
            if (emVar != null) {
                emVar.setColorFilter(this.l1);
                this.X0.b(this);
            }
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        d7a d7aVar = this.i0;
        if (d7aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < d7aVar.getChildCount(); i2++) {
                if (d7aVar.getChildAt(i2) instanceof p7a) {
                    p7a p7aVar = (p7a) d7aVar.getChildAt(i2);
                    pm pmVar = p7aVar.e;
                    if (pmVar != null && pmVar.getDocumentId() == l.longValue()) {
                        p7aVar.f();
                    } else {
                        TLRPC.Document document = p7aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            p7aVar.f();
                        }
                    }
                    z = true;
                }
            }
            d7aVar.invalidate();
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
                f7a f7aVar = this.q0;
                if (f7aVar != null) {
                    f7aVar.g(i);
                }
            }
        }
    }

    public final void B(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8a.B(boolean, boolean, boolean):void");
    }

    public final void C() {
        x6a x6aVar = this.g0;
        if (x6aVar == null) {
            return;
        }
        if (this.A1) {
            x6aVar.clearAnimation();
            x6aVar.setVisibility(0);
            x6aVar.animate().translationY(0.0f).start();
            return;
        }
        d7a d7aVar = this.i0;
        if (d7aVar.getChildCount() > 0) {
            View childAt = d7aVar.getChildAt(0);
            if (RecyclerView.S(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                x6aVar.setVisibility(0);
                x6aVar.setTranslationY(childAt.getY());
                return;
            }
            x6aVar.setTranslationY(-pl.M(52.0f));
            return;
        }
        x6aVar.setTranslationY(-pl.M(52.0f));
    }

    public final void E(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = j63.g.getInterpolation(p1f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (m()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        h82 h82Var = this.o0;
        if (h82Var != null) {
            float a = p1f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            h82Var.setAlpha(a);
            h82Var.setScaleX(a);
            if (!m()) {
                i2 = 1;
            }
            h82Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = p1f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = p1f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = p1f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = p1f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        j63 j63Var = j63.h;
        float interpolation2 = j63Var.getInterpolation(a2);
        float interpolation3 = j63Var.getInterpolation(a3);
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
        a7a a7aVar = this.b0;
        a7aVar.setTranslationY(pl.M(-5.0f) * f4);
        if (h82Var != null) {
            h82Var.setTranslationY(pl.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        a7aVar.invalidateOutline();
        if (h82Var != null) {
            h82Var.setAlpha(a5);
        }
        y6a y6aVar = this.f0;
        y6aVar.setAlpha(a5);
        y6aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = y6aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(a7aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(a7aVar.getHeight(), 2.0d) + Math.pow(a7aVar.getWidth() - pivotX, 2.0d)));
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
            float s = pl.s(a4, (float) Math.sqrt(a10.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            d7a d7aVar = this.i0;
            if (i3 < d7aVar.getChildCount()) {
                View childAt2 = d7aVar.getChildAt(i3);
                if (childAt2 instanceof p7a) {
                    p7a p7aVar = (p7a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (m()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = pl.s(a4, (float) Math.sqrt(a10.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    p7aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                d7aVar.invalidate();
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
        int i3 = rt7.z0;
        j6a j6aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                pl.r(j6aVar);
                pl.e3(j6aVar);
            }
        } else if (i == rt7.C0) {
            pl.r(j6aVar);
            pl.e3(j6aVar);
        } else if (i == rt7.E1) {
            pl.r(j6aVar);
            pl.e3(j6aVar);
        } else if (i == rt7.D0) {
            pl.r(j6aVar);
            pl.e3(j6aVar);
        } else if (i == rt7.n4) {
            zm0 zm0Var = new zm0((byte) 12);
            d7a d7aVar = this.i0;
            pl.e0(d7aVar, zm0Var);
            if (d7aVar != null) {
                d7aVar.invalidate();
            }
        } else if (i == rt7.J3 && ((Long) objArr[0]).longValue() == nic.h(this.W).e()) {
            pl.r(j6aVar);
            pl.e3(j6aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        cm cmVar = this.p1;
        if (cmVar != null && (num = this.Z0) != null) {
            Rect bounds = cmVar.getBounds();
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
                measuredHeight = pl.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (pl.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            cm cmVar2 = this.p1;
            Rect rect = this.q1;
            int i2 = rect.left;
            Rect rect2 = this.q1;
            cmVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            cm cmVar3 = this.p1;
            cmVar3.w = alpha;
            cmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        p7a p7aVar = this.t1;
        if (p7aVar != null && this.u1 != null && p7aVar.F != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.F.setAlpha((int) (this.s1 * 255.0f));
            this.t1.F.setBounds(this.u1);
            this.t1.F.setColorFilter(new PorterDuffColorFilter(mo2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            xq8.s(animate, f, 200L);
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

    public e7b getCollectionParticles() {
        e7b e7bVar = this.S1;
        if (e7bVar == null) {
            e7b e7bVar2 = new e7b(1, 8);
            this.S1 = e7bVar2;
            return e7bVar2;
        }
        return e7bVar;
    }

    public long getDialogId() {
        return nic.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void h(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8a.h(int, android.view.View):void");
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
            String k = a10.k(sb, str, "usehint");
            int i2 = kh7.e1().getInt(k, 0);
            if (i2 <= 3) {
                kh7.e1().edit().putInt(k, i2 + 1).apply();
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

    public final void n(android.view.View r14, defpackage.pm r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8a.n(android.view.View, pm):void");
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        rt7.f(i).b(this, rt7.C0);
        rt7.f(i).b(this, rt7.z0);
        rt7.f(i).b(this, rt7.E1);
        rt7.f(i).b(this, rt7.D0);
        rt7.e().b(this, rt7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            rt7.f(i).b(this, rt7.J3);
        }
        cm cmVar = this.p1;
        if (cmVar != null) {
            cmVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        rt7.f(i).n(this, rt7.C0);
        rt7.f(i).n(this, rt7.z0);
        rt7.f(i).n(this, rt7.E1);
        rt7.f(i).n(this, rt7.D0);
        rt7.e().n(this, rt7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            rt7.f(i).n(this, rt7.J3);
        }
        cm cmVar = this.p1;
        if (cmVar != null) {
            cmVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / pl.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = pl.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(pl.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(pl.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (pl.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void r(v7a v7aVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = v7aVar;
        boolean z = this.R0;
        d7a d7aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < d7aVar.getChildCount(); i++) {
                View childAt = d7aVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new i6a(this, (byte) 0));
            this.W1.addListener(new x49(this, (byte) 13));
            j6a j6aVar = new j6a(this, (byte) 0);
            um5.f = true;
            um5.e = true;
            um5.g = false;
            if (um5.d) {
                um5.d = false;
            }
            um5.c = j6aVar;
            rt7.e().k(rt7.l1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            d7aVar.setLayerType(2, null);
            this.g0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            this.c0.setLayerType(2, null);
            h82 h82Var = this.o0;
            if (h82Var != null) {
                h82Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(g7a g7aVar) {
        this.V = g7aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        z81 z81Var = this.c0;
        if (!z) {
            z81Var.setVisibility(8);
        } else {
            z81Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                pl.e0(this.i0, new zm0((byte) 26));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    b14 b14Var = this.e0;
                    if (i < childCount) {
                        View childAt = b14Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        b14Var.b.invalidate();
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
        p7a p7aVar = this.P;
        if (p7aVar != null) {
            p7aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(e8a e8aVar) {
        this.I = e8aVar;
    }

    public void setRecentReactions(List<nb9> list) {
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
        d7a d7aVar = this.i0;
        if (d7aVar != null) {
            for (int i = 0; i < d7aVar.getChildCount(); i++) {
                if (d7aVar.getChildAt(i) instanceof p7a) {
                    p7a p7aVar = (p7a) d7aVar.getChildAt(i);
                    pm pmVar = p7aVar.e;
                    if (pmVar != null) {
                        p7aVar.d(hashSet.contains(Long.valueOf(pmVar.getDocumentId())), true);
                    } else {
                        p7aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            d7aVar.invalidate();
        }
    }

    public void setSelectedReaction(nb9 nb9Var) {
        this.K.clear();
        this.K.add(nb9Var);
        d7a d7aVar = this.i0;
        if (d7aVar != null) {
            for (int i = 0; i < d7aVar.getChildCount(); i++) {
                if (d7aVar.getChildAt(i) instanceof p7a) {
                    p7a p7aVar = (p7a) d7aVar.getChildAt(i);
                    p7aVar.d(this.K.contains(p7aVar.y), true);
                }
            }
            d7aVar.invalidate();
        }
        t6a t6aVar = this.j0;
        if (t6aVar != null) {
            for (int i2 = 0; i2 < t6aVar.getChildCount(); i2++) {
                if (t6aVar.getChildAt(i2) instanceof p7a) {
                    p7a p7aVar2 = (p7a) t6aVar.getChildAt(i2);
                    p7aVar2.d(this.K.contains(p7aVar2.y), true);
                }
            }
            t6aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(nb9.b(str));
        }
        d7a d7aVar = this.i0;
        if (d7aVar != null) {
            for (int i2 = 0; i2 < d7aVar.getChildCount(); i2++) {
                if (d7aVar.getChildAt(i2) instanceof p7a) {
                    p7a p7aVar = (p7a) d7aVar.getChildAt(i2);
                    p7aVar.d(this.K.contains(p7aVar.y), true);
                }
            }
            d7aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        int i3;
        u6a u6aVar = this.s0;
        View m = u6aVar.m(i);
        int K0 = u6aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !tla.c()) {
            if (u6aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            p07 p07Var = this.t0;
            p07Var.b = i3;
            p07Var.n(i, i2, false, false);
            return;
        }
        gy3 gy3Var = new gy3((byte) 4, this.i0.getContext(), this);
        gy3Var.a = i;
        gy3Var.p = i2;
        u6aVar.v0(gy3Var);
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (!this.m1 || (v0 = lvb.v0(lvb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = v0;
            this.N.setColor(mo2.o(v0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            em emVar = this.X0;
            if (emVar != null) {
                emVar.setColorFilter(porterDuffColorFilter);
            }
            d7a d7aVar = this.i0;
            if (d7aVar != null) {
                d7aVar.invalidate();
            }
            t6a t6aVar = this.j0;
            if (t6aVar != null) {
                t6aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        long j;
        j6a j6aVar = this.K1;
        if (j6aVar != null) {
            pl.r(j6aVar);
            this.K1 = null;
        }
        u27 u27Var = this.L1;
        if (u27Var != null) {
            pl.r(u27Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        q7a q7aVar = this.r0;
        x6a x6aVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (x6aVar != null) {
                x6aVar.d(true);
                x6aVar.c(false);
            }
            q7aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (x6aVar != null) {
                x6aVar.f.b(2);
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
                q7aVar.E(false);
            } else if (!str.equals(this.B1)) {
                j6a j6aVar2 = new j6a(this, (byte) 1);
                this.K1 = j6aVar2;
                pl.f3(j6aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = pl.G0();
            if (!Arrays.equals(G0, c2)) {
                sw6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            u27 u27Var2 = new u27(this, str, z, z4, G0, (byte) 4);
            this.L1 = u27Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            pl.f3(u27Var2, j);
            if (x6aVar != null) {
                x6aVar.f.b(2);
                x6aVar.c(z);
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
        ofFloat.addUpdateListener(new i6a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(j63.f);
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
        d7a d7aVar = this.i0;
        if (d7aVar != null) {
            for (int i = 0; i < d7aVar.getChildCount(); i++) {
                if (d7aVar.getChildAt(i) instanceof p7a) {
                    p7a p7aVar = (p7a) d7aVar.getChildAt(i);
                    pm pmVar = p7aVar.e;
                    if (pmVar != null && pmVar.getDocumentId() == l.longValue()) {
                        p7aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = p7aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            p7aVar.e(z2, z);
                        }
                    }
                }
            }
            d7aVar.invalidate();
        }
    }

    public final void y(cm cmVar, View view) {
        int i;
        Integer num;
        if (cmVar != null && (num = cmVar.G) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.o1 = i;
        this.p1 = cmVar;
        this.r1 = view;
        if (this.J && cmVar != null) {
            cmVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        d7a d7aVar = this.i0;
        d7aVar.setVisibility(0);
        t6a t6aVar = this.j0;
        t6aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new m6a(this, z, (byte) 0));
        this.G1.addListener(new z6a(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(j63.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) d7aVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -pl.M(36.0f);
        } else {
            f = 0.0f;
        }
        xq8.t(animate.translationY(f).setUpdateListener(new i6a(this, (byte) 2)), j63.f, 160L);
        if (this.H1 && z2) {
            t6aVar.setPadding(pl.M(5.0f), pl.M(54.0f), pl.M(5.0f), pl.M(38.0f));
        } else {
            t6aVar.setPadding(pl.M(5.0f), pl.M(54.0f), pl.M(5.0f), pl.M(38.0f));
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

    public void setOnRecentClearedListener(f8a f8aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void q(p7a p7aVar, nb9 nb9Var) {
    }

    public void setSelectedReactions(HashSet<nb9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((nb9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((nb9) arrayList.get(i)).g));
            }
        }
    }

    public g8a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, hvb hvbVar, int i2) {
        this(eVar, context, z, num, i, z2, hvbVar, i2, lvb.v0(lvb.v6, hvbVar));
    }

    public g8a(e eVar, Context context, boolean z, Integer num, int i, hvb hvbVar) {
        this(eVar, context, z, num, i, true, hvbVar, 16);
    }
}
