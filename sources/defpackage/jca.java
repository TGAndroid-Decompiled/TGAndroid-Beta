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
public abstract class jca extends FrameLayout implements tw7, h0c {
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
    public nba H;
    public final ArrayList H0;
    public boolean H1;
    public hca I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public maa K1;
    public final HashSet L;
    public final ArrayList L0;
    public w57 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public sba P;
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
    public qbb S1;
    public final ArrayList T;
    public sba T0;
    public final maa T1;
    public boolean U;
    public boolean U0;
    public final maa U1;
    public jba V;
    public float V0;
    public yba V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public qm X0;
    public ValueAnimator X1;
    public yaa Y0;
    public final qo Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final k0c a1;
    public Integer a2;
    public int b;
    public final dba b0;
    public float b1;
    public int c;
    public final k91 c0;
    public float c1;
    public int d;
    public final x14[] d0;
    public final e d1;
    public int e;
    public x14 e0;
    public final byte e1;
    public int f;
    public final bba f0;
    public final hba f1;
    public final aba g0;
    public int g1;
    public int h;
    public final y19 h0;
    public boolean h1;
    public final gba i0;
    public boolean i1;
    public final waa j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final k9a l0;
    public PorterDuffColorFilter l1;
    public final mf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final i82 o0;
    public int o1;
    public final View p0;
    public om p1;
    public final iba q0;
    public Rect q1;
    public int r;
    public final tba r0;
    public View r1;
    public int s;
    public final xaa s0;
    public float s1;
    public final q37 t0;
    public sba t1;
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

    public jca(org.telegram.ui.ActionBar.e r40, android.content.Context r41, boolean r42, java.lang.Integer r43, int r44, boolean r45, defpackage.k0c r46, int r47, int r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jca.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, k0c, int, int):void");
    }

    public static void C(int i, mf0 mf0Var) {
        List list;
        gu5 b;
        String str;
        if (mf0Var != null) {
            ArrayList arrayList = new ArrayList(uz6.e0(i).t0[1]);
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
                        if (document2 != null && list.contains(fc7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(uz6.e0(i).u0(5));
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
                            if (document3 != null && list.contains(fc7.W(document3, null, null))) {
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
                tsb d = os3.d(document.thumbs, p0c.g6, 0.2f, false);
                TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = gu5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && fc7.Q2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = gu5.b(document);
                    str = "36_36";
                }
                mf0Var.setLayerNum(7);
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.k(b, str, gu5.c(y, document), "36_36", d, document);
            }
        }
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
                e = o40.e(a.b, 2131232376);
                this.k1 = e;
            } else {
                e = o40.e(a.b, 2131232147);
                this.k1 = e;
            }
            e.setColorFilter(this.l1);
        }
        return this.k1;
    }

    public static ArrayList h(ArrayList arrayList, HashSet hashSet) {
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

    public static TLRPC.Document i(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = sy3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(sy3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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

    public static void r(int i) {
        boolean[] zArr = d2;
        if (!zArr[i]) {
            uz6.e0(i);
            zArr[i] = true;
            uz6.e0(i).E(5);
            uz6.e0(i).O(0, true);
            uz6.e0(i).D();
            uz6.e0(i).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            uz6.e0(i).S();
            uz6.e0(i).y();
            neb.F3.c(i, 1, new zi3(i, (byte) 1));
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

    public final void A(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jca.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        aba abaVar = this.g0;
        if (abaVar == null) {
            return;
        }
        if (this.A1) {
            abaVar.clearAnimation();
            abaVar.setVisibility(0);
            abaVar.animate().translationY(0.0f).start();
            return;
        }
        gba gbaVar = this.i0;
        if (gbaVar.getChildCount() > 0) {
            View childAt = gbaVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                abaVar.setVisibility(0);
                abaVar.setTranslationY(childAt.getY());
                return;
            }
            abaVar.setTranslationY(-bm.M(52.0f));
            return;
        }
        abaVar.setTranslationY(-bm.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = a73.g.getInterpolation(u7f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        i82 i82Var = this.o0;
        if (i82Var != null) {
            float a = u7f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            i82Var.setAlpha(a);
            i82Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            i82Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = u7f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = u7f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = u7f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = u7f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        a73 a73Var = a73.h;
        float interpolation2 = a73Var.getInterpolation(a2);
        float interpolation3 = a73Var.getInterpolation(a3);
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
        dba dbaVar = this.b0;
        dbaVar.setTranslationY(bm.M(-5.0f) * f4);
        if (i82Var != null) {
            i82Var.setTranslationY(bm.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        dbaVar.invalidateOutline();
        if (i82Var != null) {
            i82Var.setAlpha(a5);
        }
        bba bbaVar = this.f0;
        bbaVar.setAlpha(a5);
        bbaVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = bbaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(dbaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(dbaVar.getHeight(), 2.0d) + Math.pow(dbaVar.getWidth() - pivotX, 2.0d)));
        for (int i5 = 0; i5 < this.e0.b.getChildCount(); i5++) {
            View childAt = this.e0.b.getChildAt(i5);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (l()) {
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
            gba gbaVar = this.i0;
            if (i3 < gbaVar.getChildCount()) {
                View childAt2 = gbaVar.getChildAt(i3);
                if (childAt2 instanceof sba) {
                    sba sbaVar = (sba) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = bm.s(a4, (float) Math.sqrt(o40.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    sbaVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                gbaVar.invalidate();
                return;
            }
        }
    }

    public boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.Q1 - this.P1) * 30);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.z0;
        maa maaVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                bm.r(maaVar);
                bm.g3(maaVar);
            }
        } else if (i == xw7.C0) {
            bm.r(maaVar);
            bm.g3(maaVar);
        } else if (i == xw7.E1) {
            bm.r(maaVar);
            bm.g3(maaVar);
        } else if (i == xw7.D0) {
            bm.r(maaVar);
            bm.g3(maaVar);
        } else if (i == xw7.q4) {
            hn0 hn0Var = new hn0((byte) 12);
            gba gbaVar = this.i0;
            bm.e0(gbaVar, hn0Var);
            if (gbaVar != null) {
                gbaVar.invalidate();
            }
        } else if (i == xw7.M3 && ((Long) objArr[0]).longValue() == znc.h(this.W).e()) {
            bm.r(maaVar);
            bm.g3(maaVar);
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
            boolean l = l();
            byte b = this.e1;
            if (!l) {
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
        sba sbaVar = this.t1;
        if (sbaVar != null && this.u1 != null && sbaVar.E != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.E.setAlpha((int) (this.s1 * 255.0f));
            this.t1.E.setBounds(this.u1);
            this.t1.E.setColorFilter(new PorterDuffColorFilter(fp2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
            this.t1.E.draw(canvas);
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
            vu8.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jca.g(int, android.view.View):void");
    }

    public qbb getCollectionParticles() {
        qbb qbbVar = this.S1;
        if (qbbVar == null) {
            qbb qbbVar2 = new qbb(1, 8);
            this.S1 = qbbVar2;
            return qbbVar2;
        }
        return qbbVar;
    }

    public long getDialogId() {
        return znc.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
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
            int i2 = pk7.e1().getInt(l, 0);
            if (i2 <= 3) {
                pk7.e1().edit().putInt(l, i2 + 1).apply();
            }
        }
    }

    public final boolean l() {
        int i = this.a0;
        if (i != 5 && i != 10 && i != 12 && i != 15) {
            return false;
        }
        return true;
    }

    public final void m(android.view.View r14, defpackage.bn r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jca.m(android.view.View, bn):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        xw7.f(i).b(this, xw7.C0);
        xw7.f(i).b(this, xw7.z0);
        xw7.f(i).b(this, xw7.E1);
        xw7.f(i).b(this, xw7.D0);
        xw7.e().b(this, xw7.q4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            xw7.f(i).b(this, xw7.M3);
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
        xw7.f(i).n(this, xw7.C0);
        xw7.f(i).n(this, xw7.z0);
        xw7.f(i).n(this, xw7.E1);
        xw7.f(i).n(this, xw7.D0);
        xw7.e().n(this, xw7.q4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            xw7.f(i).n(this, xw7.M3);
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

    public final void q(yba ybaVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = ybaVar;
        boolean z = this.R0;
        gba gbaVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < gbaVar.getChildCount(); i++) {
                View childAt = gbaVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new laa(this, (byte) 0));
            this.W1.addListener(new o29(this, (byte) 16));
            maa maaVar = new maa(this, (byte) 0);
            op5.f = true;
            op5.e = true;
            op5.g = false;
            if (op5.d) {
                op5.d = false;
            }
            op5.c = maaVar;
            xw7.e().k(xw7.l1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            gbaVar.setLayerType(2, null);
            this.g0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            this.c0.setLayerType(2, null);
            i82 i82Var = this.o0;
            if (i82Var != null) {
                i82Var.setLayerType(2, null);
            }
            View view = this.n0;
            if (view != null) {
                view.setLayerType(2, null);
            }
            this.e0.m(true);
            D(0.0f);
            return;
        }
        f();
        D(1.0f);
    }

    public boolean s() {
        return false;
    }

    public void setAnimationsEnabled(boolean z) {
        this.Q = z;
    }

    public void setBackgroundDelegate(jba jbaVar) {
        this.V = jbaVar;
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
                bm.e0(this.i0, new hn0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    x14 x14Var = this.e0;
                    if (i < childCount) {
                        View childAt = x14Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        x14Var.b.invalidate();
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
        A(true, false, true);
    }

    public void setForUser(boolean z) {
        this.S = z;
        A(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.O = drawable;
        sba sbaVar = this.P;
        if (sbaVar != null) {
            sbaVar.f.e0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(hca hcaVar) {
        this.I = hcaVar;
    }

    public void setRecentReactions(List<vf9> list) {
        this.S0 = list;
        A(false, true, true);
    }

    public void setSaveState(int i) {
        this.a2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.L;
        hashSet.clear();
        hashSet.add(l);
        gba gbaVar = this.i0;
        if (gbaVar != null) {
            for (int i = 0; i < gbaVar.getChildCount(); i++) {
                if (gbaVar.getChildAt(i) instanceof sba) {
                    sba sbaVar = (sba) gbaVar.getChildAt(i);
                    bn bnVar = sbaVar.e;
                    if (bnVar != null) {
                        sbaVar.d(hashSet.contains(Long.valueOf(bnVar.getDocumentId())), true);
                    } else {
                        sbaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            gbaVar.invalidate();
        }
    }

    public void setSelectedReaction(vf9 vf9Var) {
        this.K.clear();
        this.K.add(vf9Var);
        gba gbaVar = this.i0;
        if (gbaVar != null) {
            for (int i = 0; i < gbaVar.getChildCount(); i++) {
                if (gbaVar.getChildAt(i) instanceof sba) {
                    sba sbaVar = (sba) gbaVar.getChildAt(i);
                    sbaVar.d(this.K.contains(sbaVar.x), true);
                }
            }
            gbaVar.invalidate();
        }
        waa waaVar = this.j0;
        if (waaVar != null) {
            for (int i2 = 0; i2 < waaVar.getChildCount(); i2++) {
                if (waaVar.getChildAt(i2) instanceof sba) {
                    sba sbaVar2 = (sba) waaVar.getChildAt(i2);
                    sbaVar2.d(this.K.contains(sbaVar2.x), true);
                }
            }
            waaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(vf9.b(str));
        }
        gba gbaVar = this.i0;
        if (gbaVar != null) {
            for (int i2 = 0; i2 < gbaVar.getChildCount(); i2++) {
                if (gbaVar.getChildAt(i2) instanceof sba) {
                    sba sbaVar = (sba) gbaVar.getChildAt(i2);
                    sbaVar.d(this.K.contains(sbaVar.x), true);
                }
            }
            gbaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        xaa xaaVar = this.s0;
        View m = xaaVar.m(i);
        int K0 = xaaVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !hqa.c()) {
            if (xaaVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            q37 q37Var = this.t0;
            q37Var.b = i3;
            q37Var.d(i, i2, false, false);
            return;
        }
        dz3 dz3Var = new dz3((byte) 4, this.i0.getContext(), this);
        dz3Var.a = i;
        dz3Var.p = i2;
        xaaVar.v0(dz3Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        maa maaVar = this.K1;
        if (maaVar != null) {
            bm.r(maaVar);
            this.K1 = null;
        }
        w57 w57Var = this.L1;
        if (w57Var != null) {
            bm.r(w57Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        tba tbaVar = this.r0;
        aba abaVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            y(false, z);
            if (abaVar != null) {
                abaVar.d(true);
                abaVar.c(false);
            }
            tbaVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (abaVar != null) {
                abaVar.f.b(2);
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
                tbaVar.E(false);
            } else if (!str.equals(this.B1)) {
                maa maaVar2 = new maa(this, (byte) 1);
                this.K1 = maaVar2;
                bm.h3(maaVar2, 120L);
            }
            this.B1 = str;
            String[] H0 = bm.H0();
            if (!Arrays.equals(H0, c2)) {
                uz6.e0(this.W).P(H0, false);
            }
            c2 = H0;
            w57 w57Var2 = new w57(this, str, z, z4, H0, (byte) 4);
            this.L1 = w57Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            bm.h3(w57Var2, j);
            if (abaVar != null) {
                abaVar.f.b(2);
                abaVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.m1 || (u0 = p0c.u0(p0c.p6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = u0;
            this.N.setColor(fp2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            qm qmVar = this.X0;
            if (qmVar != null) {
                qmVar.setColorFilter(porterDuffColorFilter);
            }
            gba gbaVar = this.i0;
            if (gbaVar != null) {
                gbaVar.invalidate();
            }
            waa waaVar = this.j0;
            if (waaVar != null) {
                waaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void v(float f) {
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.j1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0.getAlpha(), f * 0.25f);
        this.j1 = ofFloat;
        ofFloat.addUpdateListener(new laa(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(a73.f);
        this.j1.start();
    }

    public final void w(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.L;
        if (!hashSet.contains(l)) {
            hashSet.add(l);
            z2 = true;
        } else {
            hashSet.remove(l);
            z2 = false;
        }
        gba gbaVar = this.i0;
        if (gbaVar != null) {
            for (int i = 0; i < gbaVar.getChildCount(); i++) {
                if (gbaVar.getChildAt(i) instanceof sba) {
                    sba sbaVar = (sba) gbaVar.getChildAt(i);
                    bn bnVar = sbaVar.e;
                    if (bnVar != null && bnVar.getDocumentId() == l.longValue()) {
                        sbaVar.e(z2, z);
                    } else {
                        TLRPC.Document document = sbaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            sbaVar.e(z2, z);
                        }
                    }
                }
            }
            gbaVar.invalidate();
        }
    }

    public final void x(om omVar, View view) {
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

    public final void y(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        gba gbaVar = this.i0;
        gbaVar.setVisibility(0);
        waa waaVar = this.j0;
        waaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new paa(this, z, (byte) 0));
        this.G1.addListener(new cba(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(a73.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) gbaVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -bm.M(36.0f);
        } else {
            f = 0.0f;
        }
        vu8.u(animate.translationY(f).setUpdateListener(new laa(this, (byte) 2)), a73.f, 160L);
        if (this.H1 && z2) {
            waaVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(38.0f));
        } else {
            waaVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.L.remove(l);
        gba gbaVar = this.i0;
        if (gbaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < gbaVar.getChildCount(); i2++) {
                if (gbaVar.getChildAt(i2) instanceof sba) {
                    sba sbaVar = (sba) gbaVar.getChildAt(i2);
                    bn bnVar = sbaVar.e;
                    if (bnVar != null && bnVar.getDocumentId() == l.longValue()) {
                        sbaVar.f();
                    } else {
                        TLRPC.Document document = sbaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            sbaVar.f();
                        }
                    }
                    z = true;
                }
            }
            gbaVar.invalidate();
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
                iba ibaVar = this.q0;
                if (ibaVar != null) {
                    ibaVar.g(i);
                }
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(ica icaVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(sba sbaVar, vf9 vf9Var) {
    }

    public void setSelectedReactions(HashSet<vf9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((vf9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((vf9) arrayList.get(i)).g));
            }
        }
    }

    public jca(e eVar, Context context, boolean z, Integer num, int i, boolean z2, k0c k0cVar, int i2) {
        this(eVar, context, z, num, i, z2, k0cVar, i2, p0c.u0(p0c.p6, k0cVar));
    }

    public jca(e eVar, Context context, boolean z, Integer num, int i, k0c k0cVar) {
        this(eVar, context, z, num, i, true, k0cVar, 16);
    }
}
