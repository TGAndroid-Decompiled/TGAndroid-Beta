package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;
public final class mwa extends FrameLayout implements c6c {
    public boolean H;
    public final ArrayList I;
    public int J;
    public final ArrayList K;
    public final SparseArray L;
    public final ArrayList M;
    public final ArrayList N;
    public final Stack O;
    private Path P;
    public b7b Q;
    public int R;
    public final int S;
    public StaticLayout T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public ah0 b;
    public StaticLayout b0;
    public int c;
    public final AtomicReference c0;
    public zi7 d;
    public int d0;
    public final ji6 e;
    public StaticLayout e0;
    public boolean f;
    public ug7 f0;
    public final TextPaint g0;
    public int h;
    public final TextPaint h0;
    public final TextPaint i0;
    public final TextPaint j0;
    public int k0;
    public StaticLayout l0;
    public int m0;
    public ni6 n;
    public StaticLayout n0;
    public ym o0;
    public final f6c p0;
    public final boolean q0;
    public final ImageReceiver r;
    public boolean s;
    public final oe6 w;
    public final ck2 x;
    public lwa y;

    public mwa(int i, f6c f6cVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new ji6(this);
        this.I = new ArrayList();
        this.K = new ArrayList();
        this.L = new SparseArray();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new Stack();
        this.P = new Path();
        this.R = -1;
        this.S = cm.M(10.0f);
        this.U = cm.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = cm.M(30.0f);
        this.c0 = new AtomicReference();
        this.d0 = cm.M(30.0f);
        this.m0 = cm.M(30.0f);
        this.p0 = f6cVar;
        this.q0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.g0 = textPaint;
        textPaint.setTypeface(cm.o());
        textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.h0 = textPaint2;
        textPaint.setTextSize(cm.M(14.0f));
        textPaint2.setTextSize(cm.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.p0(cm.M(8.0f));
        this.w = new oe6(0, f6cVar);
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.x = ck2Var;
        ck2Var.setVisibility(4);
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(2);
        boolean z = on6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i3 = i2 | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        if (z) {
            f2 = 44.0f;
        } else {
            f2 = 0.0f;
        }
        addView(ck2Var, zdf.d(24, 24.0f, i3, f, 44.0f, f2, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTextSize(cm.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.j0 = textPaint4;
        textPaint4.setTextSize(cm.M(13.0f));
    }

    public final void a(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("#")) {
                if (cm.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
                    trim = "http://".concat(trim);
                }
                this.I.add(SpannableString.valueOf(trim));
            }
        }
    }

    public final void b(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c((TL_iv.PageBlock) obj);
        }
    }

    public final void c(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            if (pageBlock instanceof TL_iv.pageBlockCover) {
                c(((TL_iv.pageBlockCover) pageBlock).cover);
                return;
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                b(((TL_iv.pageBlockBlockquoteBlocks) pageBlock).blocks);
                return;
            } else {
                return;
            }
        }
        d(pageBlock.text);
    }

    public final void d(TL_iv.RichText richText) {
        if (richText instanceof TL_iv.textUrl) {
            a(richText.url);
        } else if (richText instanceof TL_iv.textAutoUrl) {
            a(d1a.w(richText));
        } else if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
        } else if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(d1a.w(richText)));
        } else if (richText instanceof TL_iv.textConcat) {
            for (int i = 0; i < richText.texts.size(); i++) {
                d(richText.texts.get(i));
            }
        } else if ((richText instanceof TL_iv.textBold) || (richText instanceof TL_iv.textItalic) || (richText instanceof TL_iv.textUnderline) || (richText instanceof TL_iv.textStrike) || (richText instanceof TL_iv.textFixed) || (richText instanceof TL_iv.textSubscript) || (richText instanceof TL_iv.textSuperscript) || (richText instanceof TL_iv.textMarked) || (richText instanceof TL_iv.textAnchor)) {
            d(richText.text);
        }
    }

    public final void e() {
        this.e.e(true);
        this.h = -1;
        this.n = null;
        this.f = false;
        this.a = false;
        ah0 ah0Var = this.b;
        if (ah0Var != null) {
            removeCallbacks(ah0Var);
        }
        zi7 zi7Var = this.d;
        if (zi7Var != null) {
            removeCallbacks(zi7Var);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        ck2 ck2Var = this.x;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        float f;
        b7b b7bVar;
        b7b b7bVar2;
        if (on6.a0) {
            f = 8.0f;
        } else {
            f = cm.C;
        }
        int M = cm.M(f);
        e();
        this.Q.q = new kwa(this, (byte) 0);
        int i4 = i - M;
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        int i5 = this.R;
        SparseArray sparseArray = this.L;
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        ArrayList arrayList3 = this.K;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ((b7b) obj).j(i4, i2 - this.a0, sqrt, false);
                    }
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((b7b) obj2).j(i4, i2 - this.U, sqrt, false);
                }
            }
        } else {
            float f2 = 0.0f;
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                Layout layout = (Layout) arrayList3.get(i8);
                f2 += layout.getLineBottom(layout.getLineCount() - 1);
                for (b7b b7bVar3 : (List) sparseArray.get(i8)) {
                    b7bVar3.j(i4, ((i2 - this.J) - i3) + f2, sqrt, false);
                }
            }
        }
        for (int i9 = 0; i9 <= 2; i9++) {
            if (i9 != this.R) {
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            int size3 = arrayList2.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                Object obj3 = arrayList2.get(i10);
                                i10++;
                                ((b7b) obj3).j(b7bVar2.getBounds().centerX(), b7bVar2.getBounds().centerY(), sqrt, false);
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            ((b7b) obj4).j(b7bVar.getBounds().centerX(), b7bVar.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        Layout layout2 = (Layout) arrayList3.get(i12);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        for (b7b b7bVar4 : (List) sparseArray.get(i12)) {
                            b7bVar4.j(b7bVar4.getBounds().centerX(), b7bVar4.getBounds().centerY(), sqrt, false);
                        }
                    }
                }
            }
        }
        this.R = -1;
        this.Q = null;
    }

    public ImageReceiver getLinkImageView() {
        return this.r;
    }

    public ug7 getMessage() {
        return this.f0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.H();
        }
        this.o0 = cn.update(0, this, this.o0, this.n0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.J();
        }
        cn.release(this, this.o0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mwa mwaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float M;
        float f6;
        int i;
        Canvas canvas2 = canvas;
        f6c f6cVar = this.p0;
        if (this.q0) {
            this.i0.setColor(j6c.u0(j6c.u6, f6cVar));
        }
        StaticLayout staticLayout = this.l0;
        int i2 = this.S;
        float f7 = 8.0f;
        if (staticLayout != null) {
            canvas2.save();
            if (on6.a0) {
                f6 = 8.0f;
            } else {
                f6 = cm.C;
            }
            int M2 = cm.M(f6);
            if (on6.a0) {
                i = 0;
            } else {
                i = this.k0;
            }
            canvas2.translate(M2 + i, i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        }
        if (this.T != null) {
            canvas2.save();
            if (on6.a0) {
                f5 = 8.0f;
            } else {
                f5 = cm.C;
            }
            float M3 = cm.M(f5);
            if (on6.a0) {
                StaticLayout staticLayout2 = this.l0;
                if (staticLayout2 == null) {
                    M = 0.0f;
                } else {
                    M = cm.M(4.0f) + staticLayout2.getWidth();
                }
                M3 += M;
            }
            canvas2.translate(M3, i2);
            this.T.draw(canvas2);
            canvas2.restore();
        }
        if (this.e0 != null) {
            this.j0.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas2.save();
            if (on6.a0) {
                f4 = 8.0f;
            } else {
                f4 = cm.C;
            }
            canvas2.translate(cm.M(f4), this.d0);
            this.e0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout3 = this.V;
        TextPaint textPaint = this.h0;
        if (staticLayout3 != null) {
            textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas2.save();
            if (on6.a0) {
                f3 = 8.0f;
            } else {
                f3 = cm.C;
            }
            canvas2.translate(cm.M(f3), this.U);
            b7b.g(this, false, textPaint.getColor(), -cm.M(2.0f), this.W, 0, this.V, this.M, canvas2, false);
            canvas2.restore();
        }
        if (this.b0 != null) {
            textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas2.save();
            if (on6.a0) {
                f2 = 8.0f;
            } else {
                f2 = cm.C;
            }
            canvas2.translate(cm.M(f2), this.a0);
            b7b.g(this, false, textPaint.getColor(), -cm.M(2.0f), this.c0, 0, this.b0, this.N, canvas2, false);
            mwaVar = this;
            canvas2.restore();
        } else {
            mwaVar = this;
        }
        ArrayList arrayList = mwaVar.K;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(j6c.u0(j6c.D6, f6cVar));
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StaticLayout staticLayout4 = (StaticLayout) arrayList.get(i4);
                List<b7b> list = (List) mwaVar.L.get(i4);
                if (staticLayout4.getLineCount() > 0) {
                    canvas2.save();
                    if (on6.a0) {
                        f = 8.0f;
                    } else {
                        f = cm.C;
                    }
                    canvas2.translate(cm.M(f), mwaVar.J + i3);
                    mwaVar.P.rewind();
                    if (list != null) {
                        for (b7b b7bVar : list) {
                            Rect bounds = b7bVar.getBounds();
                            mwaVar.P.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(mwaVar.P, Region.Op.DIFFERENCE);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(mwaVar.P);
                    mwaVar.P.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((b7b) list.get(0)).e(mwaVar.P);
                    }
                    canvas2.clipPath(mwaVar.P);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        for (b7b b7bVar2 : list) {
                            b7bVar2.draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i3 += staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1);
                }
            }
            if (mwaVar.e.g(canvas2)) {
                mwaVar.invalidate();
            }
        }
        if (mwaVar.n0 != null) {
            canvas2.save();
            if (!on6.a0) {
                f7 = cm.C;
            }
            canvas2.translate(cm.M(f7), mwaVar.m0);
            mwaVar.n0.draw(canvas2);
            cn.drawAnimatedEmojis(canvas, mwaVar.n0, mwaVar.o0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        mwaVar.w.draw(canvas2);
        if (mwaVar.s) {
            mwaVar.r.g(canvas2);
        }
        if (mwaVar.H) {
            if (on6.a0) {
                canvas2.drawLine(0.0f, mwaVar.getMeasuredHeight() - 1, mwaVar.getMeasuredWidth() - cm.M(cm.C), mwaVar.getMeasuredHeight() - 1, j6c.h0);
                return;
            }
            canvas.drawLine(cm.M(cm.C), mwaVar.getMeasuredHeight() - 1, mwaVar.getMeasuredWidth(), mwaVar.getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.V != null) {
            sb.append(", ");
            sb.append(this.V.getText());
        }
        if (this.b0 != null) {
            sb.append(", ");
            sb.append(this.b0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        if (this.x.a.q) {
            accessibilityNodeInfo.setChecked(true);
            accessibilityNodeInfo.setCheckable(true);
        }
    }

    @Override
    public final void onMeasure(int r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mwa.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mwa.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(lwa lwaVar) {
        this.y = lwaVar;
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.g0;
            if (textPaint != null) {
                textPaint.setColor(j6c.u0(j6c.A6, this.p0));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
