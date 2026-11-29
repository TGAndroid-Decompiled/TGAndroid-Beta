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
public abstract class g4a extends FrameLayout implements kp7, tqb {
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
    public k3a H;
    public final ArrayList H0;
    public boolean H1;
    public e4a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public j2a K1;
    public final HashSet L;
    public final ArrayList L0;
    public j07 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public p3a P;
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
    public s2b S1;
    public final ArrayList T;
    public p3a T0;
    public final j2a T1;
    public boolean U;
    public boolean U0;
    public final j2a U1;
    public g3a V;
    public float V0;
    public v3a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public wm X0;
    public ValueAnimator X1;
    public v2a Y0;
    public final qo Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final wqb a1;
    public Integer a2;
    public int b;
    public final a3a b0;
    public float b1;
    public int c;
    public final b91 c0;
    public float c1;
    public int d;
    public final c04[] d0;
    public final e d1;
    public int e;
    public c04 e0;
    public final byte e1;
    public int f;
    public final y2a f0;
    public final e3a f1;
    public final x2a g0;
    public int g1;
    public int h;
    public final xt8 h0;
    public boolean h1;
    public final d3a i0;
    public boolean i1;
    public final t2a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final su l0;
    public PorterDuffColorFilter l1;
    public final df0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final w72 o0;
    public int o1;
    public final View p0;
    public um p1;
    public final f3a q0;
    public Rect q1;
    public int r;
    public final q3a r0;
    public View r1;
    public int s;
    public final u2a s0;
    public float s1;
    public final ey6 t0;
    public p3a t1;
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

    public g4a(org.telegram.ui.ActionBar.e r40, android.content.Context r41, boolean r42, java.lang.Integer r43, int r44, boolean r45, defpackage.wqb r46, int r47, int r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, wqb, int, int):void");
    }

    public static void D(int i, df0 df0Var) {
        List list;
        ep5 b;
        String str;
        if (df0Var != null) {
            ArrayList arrayList = new ArrayList(iu6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(s67.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(iu6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(s67.V(document3, null, null))) {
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
                gjb d = sq3.d(document.thumbs, brb.m6, 0.2f, false);
                TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = ep5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && s67.K2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = ep5.b(document);
                    str = "36_36";
                }
                df0Var.setLayerNum(7);
                df0Var.setRoundRadius(hm.L(4.0f));
                df0Var.k(b, str, ep5.c(w, document), "36_36", d, document);
            }
        }
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return wm.f();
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
                e = b10.e(a.b, 2131232368);
                this.k1 = e;
            } else {
                e = b10.e(a.b, 2131232139);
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
        String c = uw3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(uw3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            iu6.d0(i);
            zArr[i] = true;
            iu6.d0(i).D(5);
            iu6.d0(i).N(0, true);
            iu6.d0(i).C();
            iu6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            iu6.d0(i).R();
            iu6.d0(i).x();
            p5b.F3.c(i, 1, new oh3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(wm wmVar) {
        wm wmVar2;
        if (this.J && (wmVar2 = this.X0) != wmVar) {
            if (wmVar2 != null) {
                wmVar2.o(this);
            }
            this.X0 = wmVar;
            if (wmVar != null) {
                wmVar.setColorFilter(this.l1);
                this.X0.b(this);
            }
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        d3a d3aVar = this.i0;
        if (d3aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < d3aVar.getChildCount(); i2++) {
                if (d3aVar.getChildAt(i2) instanceof p3a) {
                    p3a p3aVar = (p3a) d3aVar.getChildAt(i2);
                    hn hnVar = p3aVar.e;
                    if (hnVar != null && hnVar.getDocumentId() == l.longValue()) {
                        p3aVar.f();
                    } else {
                        TLRPC.Document document = p3aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            p3aVar.f();
                        }
                    }
                    z = true;
                }
            }
            d3aVar.invalidate();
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
                f3a f3aVar = this.q0;
                if (f3aVar != null) {
                    f3aVar.g(i);
                }
            }
        }
    }

    public final void B(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.B(boolean, boolean, boolean):void");
    }

    public final void C() {
        x2a x2aVar = this.g0;
        if (x2aVar == null) {
            return;
        }
        if (this.A1) {
            x2aVar.clearAnimation();
            x2aVar.setVisibility(0);
            x2aVar.animate().translationY(0.0f).start();
            return;
        }
        d3a d3aVar = this.i0;
        if (d3aVar.getChildCount() > 0) {
            View childAt = d3aVar.getChildAt(0);
            if (RecyclerView.S(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                x2aVar.setVisibility(0);
                x2aVar.setTranslationY(childAt.getY());
                return;
            }
            x2aVar.setTranslationY(-hm.L(52.0f));
            return;
        }
        x2aVar.setTranslationY(-hm.L(52.0f));
    }

    public final void E(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = r53.g.getInterpolation(owe.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (m()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        w72 w72Var = this.o0;
        if (w72Var != null) {
            float a = owe.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            w72Var.setAlpha(a);
            w72Var.setScaleX(a);
            if (!m()) {
                i2 = 1;
            }
            w72Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = owe.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = owe.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = owe.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = owe.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        r53 r53Var = r53.h;
        float interpolation2 = r53Var.getInterpolation(a2);
        float interpolation3 = r53Var.getInterpolation(a3);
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
        a3a a3aVar = this.b0;
        a3aVar.setTranslationY(hm.L(-5.0f) * f4);
        if (w72Var != null) {
            w72Var.setTranslationY(hm.L(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        a3aVar.invalidateOutline();
        if (w72Var != null) {
            w72Var.setAlpha(a5);
        }
        y2a y2aVar = this.f0;
        y2aVar.setAlpha(a5);
        y2aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = y2aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(a3aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(a3aVar.getHeight(), 2.0d) + Math.pow(a3aVar.getWidth() - pivotX, 2.0d)));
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
            float s = hm.s(a4, (float) Math.sqrt(b10.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            d3a d3aVar = this.i0;
            if (i3 < d3aVar.getChildCount()) {
                View childAt2 = d3aVar.getChildAt(i3);
                if (childAt2 instanceof p3a) {
                    p3a p3aVar = (p3a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (m()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = hm.s(a4, (float) Math.sqrt(b10.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    p3aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                d3aVar.invalidate();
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
        int i3 = op7.x0;
        j2a j2aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                hm.r(j2aVar);
                hm.c3(j2aVar);
            }
        } else if (i == op7.A0) {
            hm.r(j2aVar);
            hm.c3(j2aVar);
        } else if (i == op7.C1) {
            hm.r(j2aVar);
            hm.c3(j2aVar);
        } else if (i == op7.B0) {
            hm.r(j2aVar);
            hm.c3(j2aVar);
        } else if (i == op7.l4) {
            bn0 bn0Var = new bn0((byte) 12);
            d3a d3aVar = this.i0;
            hm.d0(d3aVar, bn0Var);
            if (d3aVar != null) {
                d3aVar.invalidate();
            }
        } else if (i == op7.H3 && ((Long) objArr[0]).longValue() == aec.h(this.W).e()) {
            hm.r(j2aVar);
            hm.c3(j2aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float f;
        float measuredHeight;
        um umVar = this.p1;
        if (umVar != null && (num = this.Z0) != null) {
            Rect bounds = umVar.getBounds();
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
            float f2 = i;
            if (scaleY > 1.5f) {
                f = (bounds.height() * 0.81f) + 1.0f;
            } else {
                f = 0.0f;
            }
            float intValue = num.intValue() + f2;
            float A = te4.A(scaleY, 1.0f, bounds.centerY(), -f);
            boolean m = m();
            byte b = this.e1;
            if (!m) {
                measuredHeight = hm.L(b);
            } else {
                measuredHeight = getMeasuredHeight() - (hm.L(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + A + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            um umVar2 = this.p1;
            Rect rect = this.q1;
            int i2 = rect.left;
            Rect rect2 = this.q1;
            umVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            um umVar3 = this.p1;
            umVar3.w = alpha;
            umVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        p3a p3aVar = this.t1;
        if (p3aVar != null && this.u1 != null && p3aVar.F != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.F.setAlpha((int) (this.s1 * 255.0f));
            this.t1.F.setBounds(this.u1);
            this.t1.F.setColorFilter(new PorterDuffColorFilter(co2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            um8.s(animate, f, 200L);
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

    public s2b getCollectionParticles() {
        s2b s2bVar = this.S1;
        if (s2bVar == null) {
            s2b s2bVar2 = new s2b(1, 8);
            this.S1 = s2bVar2;
            return s2bVar2;
        }
        return s2bVar;
    }

    public long getDialogId() {
        return aec.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void h(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.h(int, android.view.View):void");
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
            String k = b10.k(sb, str, "usehint");
            int i2 = ye7.f1().getInt(k, 0);
            if (i2 <= 3) {
                ye7.f1().edit().putInt(k, i2 + 1).apply();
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

    public final void n(android.view.View r14, defpackage.hn r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.n(android.view.View, hn):void");
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        op7.f(i).b(this, op7.A0);
        op7.f(i).b(this, op7.x0);
        op7.f(i).b(this, op7.C1);
        op7.f(i).b(this, op7.B0);
        op7.e().b(this, op7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            op7.f(i).b(this, op7.H3);
        }
        um umVar = this.p1;
        if (umVar != null) {
            umVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        op7.f(i).n(this, op7.A0);
        op7.f(i).n(this, op7.x0);
        op7.f(i).n(this, op7.C1);
        op7.f(i).n(this, op7.B0);
        op7.e().n(this, op7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            op7.f(i).n(this, op7.H3);
        }
        um umVar = this.p1;
        if (umVar != null) {
            umVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / hm.L(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = hm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(hm.L(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(hm.L(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (hm.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void r(v3a v3aVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = v3aVar;
        boolean z = this.R0;
        d3a d3aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < d3aVar.getChildCount(); i++) {
                View childAt = d3aVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new i2a(this, (byte) 0));
            this.W1.addListener(new z89(this, (byte) 9));
            j2a j2aVar = new j2a(this, (byte) 0);
            lk5.f = true;
            lk5.e = true;
            lk5.g = false;
            if (lk5.d) {
                lk5.d = false;
            }
            lk5.c = j2aVar;
            op7.e().k(op7.j1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            d3aVar.setLayerType(2, null);
            this.g0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            this.c0.setLayerType(2, null);
            w72 w72Var = this.o0;
            if (w72Var != null) {
                w72Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(g3a g3aVar) {
        this.V = g3aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        b91 b91Var = this.c0;
        if (!z) {
            b91Var.setVisibility(8);
        } else {
            b91Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                hm.d0(this.i0, new bn0((byte) 26));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    c04 c04Var = this.e0;
                    if (i < childCount) {
                        View childAt = c04Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        c04Var.b.invalidate();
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
        p3a p3aVar = this.P;
        if (p3aVar != null) {
            p3aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(e4a e4aVar) {
        this.I = e4aVar;
    }

    public void setRecentReactions(List<l79> list) {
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
        d3a d3aVar = this.i0;
        if (d3aVar != null) {
            for (int i = 0; i < d3aVar.getChildCount(); i++) {
                if (d3aVar.getChildAt(i) instanceof p3a) {
                    p3a p3aVar = (p3a) d3aVar.getChildAt(i);
                    hn hnVar = p3aVar.e;
                    if (hnVar != null) {
                        p3aVar.d(hashSet.contains(Long.valueOf(hnVar.getDocumentId())), true);
                    } else {
                        p3aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            d3aVar.invalidate();
        }
    }

    public void setSelectedReaction(l79 l79Var) {
        this.K.clear();
        this.K.add(l79Var);
        d3a d3aVar = this.i0;
        if (d3aVar != null) {
            for (int i = 0; i < d3aVar.getChildCount(); i++) {
                if (d3aVar.getChildAt(i) instanceof p3a) {
                    p3a p3aVar = (p3a) d3aVar.getChildAt(i);
                    p3aVar.d(this.K.contains(p3aVar.y), true);
                }
            }
            d3aVar.invalidate();
        }
        t2a t2aVar = this.j0;
        if (t2aVar != null) {
            for (int i2 = 0; i2 < t2aVar.getChildCount(); i2++) {
                if (t2aVar.getChildAt(i2) instanceof p3a) {
                    p3a p3aVar2 = (p3a) t2aVar.getChildAt(i2);
                    p3aVar2.d(this.K.contains(p3aVar2.y), true);
                }
            }
            t2aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(l79.b(str));
        }
        d3a d3aVar = this.i0;
        if (d3aVar != null) {
            for (int i2 = 0; i2 < d3aVar.getChildCount(); i2++) {
                if (d3aVar.getChildAt(i2) instanceof p3a) {
                    p3a p3aVar = (p3a) d3aVar.getChildAt(i2);
                    p3aVar.d(this.K.contains(p3aVar.y), true);
                }
            }
            d3aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        int i3;
        u2a u2aVar = this.s0;
        View m = u2aVar.m(i);
        int K0 = u2aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !rha.c()) {
            if (u2aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            ey6 ey6Var = this.t0;
            ey6Var.b = i3;
            ey6Var.m(i, i2, false, false);
            return;
        }
        gx3 gx3Var = new gx3((byte) 4, this.i0.getContext(), this);
        gx3Var.a = i;
        gx3Var.p = i2;
        u2aVar.v0(gx3Var);
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (!this.m1 || (v0 = brb.v0(brb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = v0;
            this.N.setColor(co2.p(v0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            wm wmVar = this.X0;
            if (wmVar != null) {
                wmVar.setColorFilter(porterDuffColorFilter);
            }
            d3a d3aVar = this.i0;
            if (d3aVar != null) {
                d3aVar.invalidate();
            }
            t2a t2aVar = this.j0;
            if (t2aVar != null) {
                t2aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        long j;
        j2a j2aVar = this.K1;
        if (j2aVar != null) {
            hm.r(j2aVar);
            this.K1 = null;
        }
        j07 j07Var = this.L1;
        if (j07Var != null) {
            hm.r(j07Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        q3a q3aVar = this.r0;
        x2a x2aVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (x2aVar != null) {
                x2aVar.d(true);
                x2aVar.c(false);
            }
            q3aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (x2aVar != null) {
                x2aVar.f.b(2);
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
                q3aVar.E(false);
            } else if (!str.equals(this.B1)) {
                j2a j2aVar2 = new j2a(this, (byte) 1);
                this.K1 = j2aVar2;
                hm.d3(j2aVar2, 120L);
            }
            this.B1 = str;
            String[] F0 = hm.F0();
            if (!Arrays.equals(F0, c2)) {
                iu6.d0(this.W).O(F0, false);
            }
            c2 = F0;
            j07 j07Var2 = new j07(this, str, z, z4, F0, (byte) 4);
            this.L1 = j07Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            hm.d3(j07Var2, j);
            if (x2aVar != null) {
                x2aVar.f.b(2);
                x2aVar.c(z);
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
        ofFloat.addUpdateListener(new i2a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(r53.f);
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
        d3a d3aVar = this.i0;
        if (d3aVar != null) {
            for (int i = 0; i < d3aVar.getChildCount(); i++) {
                if (d3aVar.getChildAt(i) instanceof p3a) {
                    p3a p3aVar = (p3a) d3aVar.getChildAt(i);
                    hn hnVar = p3aVar.e;
                    if (hnVar != null && hnVar.getDocumentId() == l.longValue()) {
                        p3aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = p3aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            p3aVar.e(z2, z);
                        }
                    }
                }
            }
            d3aVar.invalidate();
        }
    }

    public final void y(um umVar, View view) {
        int i;
        Integer num;
        if (umVar != null && (num = umVar.G) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.o1 = i;
        this.p1 = umVar;
        this.r1 = view;
        if (this.J && umVar != null) {
            umVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        d3a d3aVar = this.i0;
        d3aVar.setVisibility(0);
        t2a t2aVar = this.j0;
        t2aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new m2a(this, z, (byte) 0));
        this.G1.addListener(new z2a(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(r53.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) d3aVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -hm.L(36.0f);
        } else {
            f = 0.0f;
        }
        um8.t(animate.translationY(f).setUpdateListener(new i2a(this, (byte) 2)), r53.f, 160L);
        if (this.H1 && z2) {
            t2aVar.setPadding(hm.L(5.0f), hm.L(54.0f), hm.L(5.0f), hm.L(38.0f));
        } else {
            t2aVar.setPadding(hm.L(5.0f), hm.L(54.0f), hm.L(5.0f), hm.L(38.0f));
        }
        f();
    }

    public void l() {
    }

    public void p() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(f4a f4aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void q(p3a p3aVar, l79 l79Var) {
    }

    public void setSelectedReactions(HashSet<l79> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((l79) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((l79) arrayList.get(i)).g));
            }
        }
    }

    public g4a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wqb wqbVar, int i2) {
        this(eVar, context, z, num, i, z2, wqbVar, i2, brb.v0(brb.v6, wqbVar));
    }

    public g4a(e eVar, Context context, boolean z, Integer num, int i, wqb wqbVar) {
        this(eVar, context, z, num, i, true, wqbVar, 16);
    }
}
