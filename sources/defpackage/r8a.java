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
public abstract class r8a extends FrameLayout implements ut7, kvb {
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
    public v7a H;
    public final ArrayList H0;
    public boolean H1;
    public p8a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public t6a K1;
    public final HashSet L;
    public final ArrayList L0;
    public a37 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public a8a P;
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
    public n7b S1;
    public final ArrayList T;
    public a8a T0;
    public final t6a T1;
    public boolean U;
    public boolean U0;
    public final t6a U1;
    public r7a V;
    public float V0;
    public g8a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public jm X0;
    public ValueAnimator X1;
    public g7a Y0;
    public final io Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final nvb a1;
    public Integer a2;
    public int b;
    public final l7a b0;
    public float b1;
    public int c;
    public final e91 c0;
    public float c1;
    public int d;
    public final f14[] d0;
    public final e d1;
    public int e;
    public f14 e0;
    public final byte e1;
    public int f;
    public final j7a f0;
    public final p7a f1;
    public final i7a g0;
    public int g1;
    public int h;
    public final gy8 h0;
    public boolean h1;
    public final o7a i0;
    public boolean i1;
    public final e7a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final ku l0;
    public PorterDuffColorFilter l1;
    public final gf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final m82 o0;
    public int o1;
    public final View p0;
    public hm p1;
    public final q7a q0;
    public Rect q1;
    public int r;
    public final b8a r0;
    public View r1;
    public int s;
    public final f7a s0;
    public float s1;
    public final v07 t0;
    public a8a t1;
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

    public r8a(org.telegram.ui.ActionBar.e r40, android.content.Context r41, boolean r42, java.lang.Integer r43, int r44, boolean r45, defpackage.nvb r46, int r47, int r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8a.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, nvb, int, int):void");
    }

    public static void D(int i, gf0 gf0Var) {
        List list;
        sr5 b;
        String str;
        if (gf0Var != null) {
            ArrayList arrayList = new ArrayList(yw6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(k97.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(yw6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(k97.V(document3, null, null))) {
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
                xnb d = sr3.d(document.thumbs, svb.m6, 0.2f, false);
                TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = sr5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && k97.L2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = sr5.b(document);
                    str = "36_36";
                }
                gf0Var.setLayerNum(7);
                gf0Var.setRoundRadius(ul.M(4.0f));
                gf0Var.k(b, str, sr5.c(x, document), "36_36", d, document);
            }
        }
    }

    public static void c(r8a r8aVar, jm jmVar) {
        r8aVar.setBigReactionAnimatedEmoji(jmVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return jm.f();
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
                e = f10.e(a.b, 2131232370);
                this.k1 = e;
            } else {
                e = f10.e(a.b, 2131232141);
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
        String c = yx3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(yx3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            yw6.d0(i);
            zArr[i] = true;
            yw6.d0(i).D(5);
            yw6.d0(i).N(0, true);
            yw6.d0(i).C();
            yw6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            yw6.d0(i).R();
            yw6.d0(i).x();
            jab.G3.c(i, 1, new ji3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(jm jmVar) {
        jm jmVar2;
        if (this.J && (jmVar2 = this.X0) != jmVar) {
            if (jmVar2 != null) {
                jmVar2.o(this);
            }
            this.X0 = jmVar;
            if (jmVar != null) {
                jmVar.setColorFilter(this.l1);
                this.X0.b(this);
            }
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < o7aVar.getChildCount(); i2++) {
                if (o7aVar.getChildAt(i2) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i2);
                    um umVar = a8aVar.e;
                    if (umVar != null && umVar.getDocumentId() == l.longValue()) {
                        a8aVar.f();
                    } else {
                        TLRPC.Document document = a8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            a8aVar.f();
                        }
                    }
                    z = true;
                }
            }
            o7aVar.invalidate();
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
                q7a q7aVar = this.q0;
                if (q7aVar != null) {
                    q7aVar.g(i);
                }
            }
        }
    }

    public final void B(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8a.B(boolean, boolean, boolean):void");
    }

    public final void C() {
        i7a i7aVar = this.g0;
        if (i7aVar == null) {
            return;
        }
        if (this.A1) {
            i7aVar.clearAnimation();
            i7aVar.setVisibility(0);
            i7aVar.animate().translationY(0.0f).start();
            return;
        }
        o7a o7aVar = this.i0;
        if (o7aVar.getChildCount() > 0) {
            View childAt = o7aVar.getChildAt(0);
            if (RecyclerView.S(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                i7aVar.setVisibility(0);
                i7aVar.setTranslationY(childAt.getY());
                return;
            }
            i7aVar.setTranslationY(-ul.M(52.0f));
            return;
        }
        i7aVar.setTranslationY(-ul.M(52.0f));
    }

    public final void E(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = n63.g.getInterpolation(t1f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (m()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        m82 m82Var = this.o0;
        if (m82Var != null) {
            float a = t1f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            m82Var.setAlpha(a);
            m82Var.setScaleX(a);
            if (!m()) {
                i2 = 1;
            }
            m82Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = t1f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = t1f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = t1f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = t1f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        n63 n63Var = n63.h;
        float interpolation2 = n63Var.getInterpolation(a2);
        float interpolation3 = n63Var.getInterpolation(a3);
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
        l7a l7aVar = this.b0;
        l7aVar.setTranslationY(ul.M(-5.0f) * f4);
        if (m82Var != null) {
            m82Var.setTranslationY(ul.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        l7aVar.invalidateOutline();
        if (m82Var != null) {
            m82Var.setAlpha(a5);
        }
        j7a j7aVar = this.f0;
        j7aVar.setAlpha(a5);
        j7aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = j7aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(l7aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(l7aVar.getHeight(), 2.0d) + Math.pow(l7aVar.getWidth() - pivotX, 2.0d)));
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
            float s = ul.s(a4, (float) Math.sqrt(f10.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            o7a o7aVar = this.i0;
            if (i3 < o7aVar.getChildCount()) {
                View childAt2 = o7aVar.getChildAt(i3);
                if (childAt2 instanceof a8a) {
                    a8a a8aVar = (a8a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (m()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = ul.s(a4, (float) Math.sqrt(f10.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    a8aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                o7aVar.invalidate();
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
        int i3 = yt7.z0;
        t6a t6aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                ul.r(t6aVar);
                ul.e3(t6aVar);
            }
        } else if (i == yt7.C0) {
            ul.r(t6aVar);
            ul.e3(t6aVar);
        } else if (i == yt7.E1) {
            ul.r(t6aVar);
            ul.e3(t6aVar);
        } else if (i == yt7.D0) {
            ul.r(t6aVar);
            ul.e3(t6aVar);
        } else if (i == yt7.n4) {
            en0 en0Var = new en0((byte) 12);
            o7a o7aVar = this.i0;
            ul.e0(o7aVar, en0Var);
            if (o7aVar != null) {
                o7aVar.invalidate();
            }
        } else if (i == yt7.J3 && ((Long) objArr[0]).longValue() == uic.h(this.W).e()) {
            ul.r(t6aVar);
            ul.e3(t6aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        hm hmVar = this.p1;
        if (hmVar != null && (num = this.Z0) != null) {
            Rect bounds = hmVar.getBounds();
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
                measuredHeight = ul.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (ul.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            hm hmVar2 = this.p1;
            Rect rect = this.q1;
            int i2 = rect.left;
            Rect rect2 = this.q1;
            hmVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            hm hmVar3 = this.p1;
            hmVar3.w = alpha;
            hmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        a8a a8aVar = this.t1;
        if (a8aVar != null && this.u1 != null && a8aVar.F != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.F.setAlpha((int) (this.s1 * 255.0f));
            this.t1.F.setBounds(this.u1);
            this.t1.F.setColorFilter(new PorterDuffColorFilter(qo2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            er8.s(animate, f, 200L);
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

    public n7b getCollectionParticles() {
        n7b n7bVar = this.S1;
        if (n7bVar == null) {
            n7b n7bVar2 = new n7b(1, 8);
            this.S1 = n7bVar2;
            return n7bVar2;
        }
        return n7bVar;
    }

    public long getDialogId() {
        return uic.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void h(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8a.h(int, android.view.View):void");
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
            String k = f10.k(sb, str, "usehint");
            int i2 = qh7.e1().getInt(k, 0);
            if (i2 <= 3) {
                qh7.e1().edit().putInt(k, i2 + 1).apply();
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

    public final void n(android.view.View r14, defpackage.um r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8a.n(android.view.View, um):void");
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        yt7.f(i).b(this, yt7.C0);
        yt7.f(i).b(this, yt7.z0);
        yt7.f(i).b(this, yt7.E1);
        yt7.f(i).b(this, yt7.D0);
        yt7.e().b(this, yt7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            yt7.f(i).b(this, yt7.J3);
        }
        hm hmVar = this.p1;
        if (hmVar != null) {
            hmVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        yt7.f(i).n(this, yt7.C0);
        yt7.f(i).n(this, yt7.z0);
        yt7.f(i).n(this, yt7.E1);
        yt7.f(i).n(this, yt7.D0);
        yt7.e().n(this, yt7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            yt7.f(i).n(this, yt7.J3);
        }
        hm hmVar = this.p1;
        if (hmVar != null) {
            hmVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / ul.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = ul.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(ul.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(ul.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (ul.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void r(g8a g8aVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = g8aVar;
        boolean z = this.R0;
        o7a o7aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                View childAt = o7aVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new s6a(this, (byte) 0));
            this.W1.addListener(new g59(this, (byte) 13));
            t6a t6aVar = new t6a(this, (byte) 0);
            an5.f = true;
            an5.e = true;
            an5.g = false;
            if (an5.d) {
                an5.d = false;
            }
            an5.c = t6aVar;
            yt7.e().k(yt7.l1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            o7aVar.setLayerType(2, null);
            this.g0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            this.c0.setLayerType(2, null);
            m82 m82Var = this.o0;
            if (m82Var != null) {
                m82Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(r7a r7aVar) {
        this.V = r7aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        e91 e91Var = this.c0;
        if (!z) {
            e91Var.setVisibility(8);
        } else {
            e91Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                ul.e0(this.i0, new en0((byte) 26));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    f14 f14Var = this.e0;
                    if (i < childCount) {
                        View childAt = f14Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        f14Var.b.invalidate();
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
        a8a a8aVar = this.P;
        if (a8aVar != null) {
            a8aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(p8a p8aVar) {
        this.I = p8aVar;
    }

    public void setRecentReactions(List<wb9> list) {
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
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                if (o7aVar.getChildAt(i) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i);
                    um umVar = a8aVar.e;
                    if (umVar != null) {
                        a8aVar.d(hashSet.contains(Long.valueOf(umVar.getDocumentId())), true);
                    } else {
                        a8aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            o7aVar.invalidate();
        }
    }

    public void setSelectedReaction(wb9 wb9Var) {
        this.K.clear();
        this.K.add(wb9Var);
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                if (o7aVar.getChildAt(i) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i);
                    a8aVar.d(this.K.contains(a8aVar.y), true);
                }
            }
            o7aVar.invalidate();
        }
        e7a e7aVar = this.j0;
        if (e7aVar != null) {
            for (int i2 = 0; i2 < e7aVar.getChildCount(); i2++) {
                if (e7aVar.getChildAt(i2) instanceof a8a) {
                    a8a a8aVar2 = (a8a) e7aVar.getChildAt(i2);
                    a8aVar2.d(this.K.contains(a8aVar2.y), true);
                }
            }
            e7aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(wb9.b(str));
        }
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i2 = 0; i2 < o7aVar.getChildCount(); i2++) {
                if (o7aVar.getChildAt(i2) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i2);
                    a8aVar.d(this.K.contains(a8aVar.y), true);
                }
            }
            o7aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        int i3;
        f7a f7aVar = this.s0;
        View m = f7aVar.m(i);
        int K0 = f7aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !fma.c()) {
            if (f7aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            v07 v07Var = this.t0;
            v07Var.b = i3;
            v07Var.o(i, i2, false, false);
            return;
        }
        ky3 ky3Var = new ky3((byte) 4, this.i0.getContext(), this);
        ky3Var.a = i;
        ky3Var.p = i2;
        f7aVar.v0(ky3Var);
    }

    @Override
    public final void updateColors() {
        int w0;
        try {
            if (!this.m1 || (w0 = svb.w0(svb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = w0;
            this.N.setColor(qo2.o(w0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            jm jmVar = this.X0;
            if (jmVar != null) {
                jmVar.setColorFilter(porterDuffColorFilter);
            }
            o7a o7aVar = this.i0;
            if (o7aVar != null) {
                o7aVar.invalidate();
            }
            e7a e7aVar = this.j0;
            if (e7aVar != null) {
                e7aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        long j;
        t6a t6aVar = this.K1;
        if (t6aVar != null) {
            ul.r(t6aVar);
            this.K1 = null;
        }
        a37 a37Var = this.L1;
        if (a37Var != null) {
            ul.r(a37Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        b8a b8aVar = this.r0;
        i7a i7aVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (i7aVar != null) {
                i7aVar.d(true);
                i7aVar.c(false);
            }
            b8aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (i7aVar != null) {
                i7aVar.f.b(2);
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
                b8aVar.E(false);
            } else if (!str.equals(this.B1)) {
                t6a t6aVar2 = new t6a(this, (byte) 1);
                this.K1 = t6aVar2;
                ul.f3(t6aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = ul.G0();
            if (!Arrays.equals(G0, c2)) {
                yw6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            a37 a37Var2 = new a37(this, str, z, z4, G0, (byte) 4);
            this.L1 = a37Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            ul.f3(a37Var2, j);
            if (i7aVar != null) {
                i7aVar.f.b(2);
                i7aVar.c(z);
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
        ofFloat.addUpdateListener(new s6a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(n63.f);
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
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                if (o7aVar.getChildAt(i) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i);
                    um umVar = a8aVar.e;
                    if (umVar != null && umVar.getDocumentId() == l.longValue()) {
                        a8aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = a8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            a8aVar.e(z2, z);
                        }
                    }
                }
            }
            o7aVar.invalidate();
        }
    }

    public final void y(hm hmVar, View view) {
        int i;
        Integer num;
        if (hmVar != null && (num = hmVar.G) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.o1 = i;
        this.p1 = hmVar;
        this.r1 = view;
        if (this.J && hmVar != null) {
            hmVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        o7a o7aVar = this.i0;
        o7aVar.setVisibility(0);
        e7a e7aVar = this.j0;
        e7aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new w6a(this, z, (byte) 0));
        this.G1.addListener(new k7a(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(n63.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) o7aVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -ul.M(36.0f);
        } else {
            f = 0.0f;
        }
        er8.t(animate.translationY(f).setUpdateListener(new s6a(this, (byte) 2)), n63.f, 160L);
        if (this.H1 && z2) {
            e7aVar.setPadding(ul.M(5.0f), ul.M(54.0f), ul.M(5.0f), ul.M(38.0f));
        } else {
            e7aVar.setPadding(ul.M(5.0f), ul.M(54.0f), ul.M(5.0f), ul.M(38.0f));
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

    public void setOnRecentClearedListener(q8a q8aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void q(a8a a8aVar, wb9 wb9Var) {
    }

    public void setSelectedReactions(HashSet<wb9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((wb9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((wb9) arrayList.get(i)).g));
            }
        }
    }

    public r8a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, nvb nvbVar, int i2) {
        this(eVar, context, z, num, i, z2, nvbVar, i2, svb.w0(svb.v6, nvbVar));
    }

    public r8a(e eVar, Context context, boolean z, Integer num, int i, nvb nvbVar) {
        this(eVar, context, z, num, i, true, nvbVar, 16);
    }
}
