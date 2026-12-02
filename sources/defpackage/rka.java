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
public final class rka extends FrameLayout implements ptb {
    public boolean E;
    public final ArrayList F;
    public int G;
    public final ArrayList H;
    public final SparseArray I;
    public final ArrayList J;
    public final ArrayList K;
    public final Stack L;
    private Path M;
    public fva N;
    public int O;
    public final int P;
    public StaticLayout Q;
    public int R;
    public StaticLayout S;
    public final AtomicReference T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public dg0 b;
    public StaticLayout b0;
    public int c;
    public t87 c0;
    public z87 d;
    public final TextPaint d0;
    public final ka6 e;
    public final TextPaint e0;
    public boolean f;
    public final TextPaint f0;
    public final TextPaint g0;
    public int h;
    public int h0;
    public StaticLayout i0;
    public int j0;
    public StaticLayout k0;
    public km l0;
    public final stb m0;
    public oa6 n;
    public final boolean n0;
    public final ImageReceiver r;
    public boolean s;
    public final p66 w;
    public final di2 x;
    public qka y;

    public rka(int i, stb stbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new ka6(this);
        this.F = new ArrayList();
        this.H = new ArrayList();
        this.I = new SparseArray();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new Stack();
        this.M = new Path();
        this.O = -1;
        this.P = ol.M(10.0f);
        this.R = ol.M(30.0f);
        this.T = new AtomicReference();
        this.U = ol.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = ol.M(30.0f);
        this.j0 = ol.M(30.0f);
        this.m0 = stbVar;
        this.n0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.d0 = textPaint;
        textPaint.setTypeface(ol.o());
        textPaint.setColor(xtb.v0(xtb.G6, stbVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.e0 = textPaint2;
        textPaint.setTextSize(ol.M(14.0f));
        textPaint2.setTextSize(ol.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(ol.M(8.0f));
        this.w = new p66(0, stbVar);
        di2 di2Var = new di2(21, stbVar, context);
        this.x = di2Var;
        di2Var.setVisibility(4);
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(2);
        boolean z = pf6.a0;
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
        addView(di2Var, tye.d(24, 24.0f, i3, f, 44.0f, f2, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.f0 = textPaint3;
            textPaint3.setTextSize(ol.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.g0 = textPaint4;
        textPaint4.setTextSize(ol.M(13.0f));
    }

    public final void a(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("#")) {
                if (ol.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
                    trim = "http://".concat(trim);
                }
                this.F.add(SpannableString.valueOf(trim));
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
            a(rq9.w(richText));
        } else if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
        } else if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(rq9.w(richText)));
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
        dg0 dg0Var = this.b;
        if (dg0Var != null) {
            removeCallbacks(dg0Var);
        }
        z87 z87Var = this.d;
        if (z87Var != null) {
            removeCallbacks(z87Var);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        di2 di2Var = this.x;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        float f;
        fva fvaVar;
        fva fvaVar2;
        if (pf6.a0) {
            f = 8.0f;
        } else {
            f = ol.C;
        }
        int M = ol.M(f);
        e();
        this.N.q = new pka(this, (byte) 0);
        int i4 = i - M;
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        int i5 = this.O;
        SparseArray sparseArray = this.I;
        ArrayList arrayList = this.J;
        ArrayList arrayList2 = this.K;
        ArrayList arrayList3 = this.H;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ((fva) obj).k(i4, i2 - this.U, sqrt, false);
                    }
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((fva) obj2).k(i4, i2 - this.R, sqrt, false);
                }
            }
        } else {
            float f2 = 0.0f;
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                Layout layout = (Layout) arrayList3.get(i8);
                f2 += layout.getLineBottom(layout.getLineCount() - 1);
                for (fva fvaVar3 : (List) sparseArray.get(i8)) {
                    fvaVar3.k(i4, ((i2 - this.G) - i3) + f2, sqrt, false);
                }
            }
        }
        for (int i9 = 0; i9 <= 2; i9++) {
            if (i9 != this.O) {
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            int size3 = arrayList2.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                Object obj3 = arrayList2.get(i10);
                                i10++;
                                ((fva) obj3).k(fvaVar2.getBounds().centerX(), fvaVar2.getBounds().centerY(), sqrt, false);
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            ((fva) obj4).k(fvaVar.getBounds().centerX(), fvaVar.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        Layout layout2 = (Layout) arrayList3.get(i12);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        for (fva fvaVar4 : (List) sparseArray.get(i12)) {
                            fvaVar4.k(fvaVar4.getBounds().centerX(), fvaVar4.getBounds().centerY(), sqrt, false);
                        }
                    }
                }
            }
        }
        this.O = -1;
        this.N = null;
    }

    public ImageReceiver getLinkImageView() {
        return this.r;
    }

    public t87 getMessage() {
        return this.c0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.I();
        }
        this.l0 = om.update(0, this, this.l0, this.k0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.K();
        }
        om.release(this, this.l0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rka rkaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float M;
        float f6;
        int i;
        Canvas canvas2 = canvas;
        stb stbVar = this.m0;
        if (this.n0) {
            this.f0.setColor(xtb.v0(xtb.A6, stbVar));
        }
        StaticLayout staticLayout = this.i0;
        int i2 = this.P;
        float f7 = 8.0f;
        if (staticLayout != null) {
            canvas2.save();
            if (pf6.a0) {
                f6 = 8.0f;
            } else {
                f6 = ol.C;
            }
            int M2 = ol.M(f6);
            if (pf6.a0) {
                i = 0;
            } else {
                i = this.h0;
            }
            canvas2.translate(M2 + i, i2);
            this.i0.draw(canvas2);
            canvas2.restore();
        }
        if (this.Q != null) {
            canvas2.save();
            if (pf6.a0) {
                f5 = 8.0f;
            } else {
                f5 = ol.C;
            }
            float M3 = ol.M(f5);
            if (pf6.a0) {
                StaticLayout staticLayout2 = this.i0;
                if (staticLayout2 == null) {
                    M = 0.0f;
                } else {
                    M = ol.M(4.0f) + staticLayout2.getWidth();
                }
                M3 += M;
            }
            canvas2.translate(M3, i2);
            this.Q.draw(canvas2);
            canvas2.restore();
        }
        if (this.b0 != null) {
            this.g0.setColor(xtb.v0(xtb.G6, stbVar));
            canvas2.save();
            if (pf6.a0) {
                f4 = 8.0f;
            } else {
                f4 = ol.C;
            }
            canvas2.translate(ol.M(f4), this.a0);
            this.b0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout3 = this.S;
        TextPaint textPaint = this.e0;
        if (staticLayout3 != null) {
            textPaint.setColor(xtb.v0(xtb.G6, stbVar));
            canvas2.save();
            if (pf6.a0) {
                f3 = 8.0f;
            } else {
                f3 = ol.C;
            }
            canvas2.translate(ol.M(f3), this.R);
            fva.h(this, false, textPaint.getColor(), -ol.M(2.0f), this.T, 0, this.S, this.J, canvas2, false);
            canvas2.restore();
        }
        if (this.V != null) {
            textPaint.setColor(xtb.v0(xtb.G6, stbVar));
            canvas2.save();
            if (pf6.a0) {
                f2 = 8.0f;
            } else {
                f2 = ol.C;
            }
            canvas2.translate(ol.M(f2), this.U);
            fva.h(this, false, textPaint.getColor(), -ol.M(2.0f), this.W, 0, this.V, this.K, canvas2, false);
            rkaVar = this;
            canvas2.restore();
        } else {
            rkaVar = this;
        }
        ArrayList arrayList = rkaVar.H;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(xtb.v0(xtb.J6, stbVar));
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StaticLayout staticLayout4 = (StaticLayout) arrayList.get(i4);
                List<fva> list = (List) rkaVar.I.get(i4);
                if (staticLayout4.getLineCount() > 0) {
                    canvas2.save();
                    if (pf6.a0) {
                        f = 8.0f;
                    } else {
                        f = ol.C;
                    }
                    canvas2.translate(ol.M(f), rkaVar.G + i3);
                    rkaVar.M.rewind();
                    if (list != null) {
                        for (fva fvaVar : list) {
                            Rect bounds = fvaVar.getBounds();
                            rkaVar.M.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(rkaVar.M, Region.Op.DIFFERENCE);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(rkaVar.M);
                    rkaVar.M.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((fva) list.get(0)).e(rkaVar.M);
                    }
                    canvas2.clipPath(rkaVar.M);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        for (fva fvaVar2 : list) {
                            fvaVar2.draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i3 += staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1);
                }
            }
            if (rkaVar.e.g(canvas2)) {
                rkaVar.invalidate();
            }
        }
        if (rkaVar.k0 != null) {
            canvas2.save();
            if (!pf6.a0) {
                f7 = ol.C;
            }
            canvas2.translate(ol.M(f7), rkaVar.j0);
            rkaVar.k0.draw(canvas2);
            om.drawAnimatedEmojis(canvas, rkaVar.k0, rkaVar.l0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        rkaVar.w.draw(canvas2);
        if (rkaVar.s) {
            rkaVar.r.h(canvas2, null);
        }
        if (rkaVar.E) {
            if (pf6.a0) {
                canvas2.drawLine(0.0f, rkaVar.getMeasuredHeight() - 1, rkaVar.getMeasuredWidth() - ol.M(ol.C), rkaVar.getMeasuredHeight() - 1, xtb.j0);
                return;
            }
            canvas.drawLine(ol.M(ol.C), rkaVar.getMeasuredHeight() - 1, rkaVar.getMeasuredWidth(), rkaVar.getMeasuredHeight() - 1, xtb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.S != null) {
            sb.append(", ");
            sb.append(this.S.getText());
        }
        if (this.V != null) {
            sb.append(", ");
            sb.append(this.V.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        if (this.x.a.q) {
            accessibilityNodeInfo.setChecked(true);
            accessibilityNodeInfo.setCheckable(true);
        }
    }

    @Override
    public final void onMeasure(int r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rka.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rka.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(qka qkaVar) {
        this.y = qkaVar;
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.d0;
            if (textPaint != null) {
                textPaint.setColor(xtb.v0(xtb.G6, this.m0));
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
