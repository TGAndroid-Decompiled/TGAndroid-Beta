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
public final class uxa extends FrameLayout implements hrd {
    public boolean H;
    public final ArrayList I;
    public int J;
    public final ArrayList K;
    public final SparseArray L;
    public final ArrayList M;
    public final ArrayList N;
    public final Stack O;
    private Path P;
    public r8b Q;
    public int R;
    public final int S;
    public StaticLayout T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public yh0 b;
    public StaticLayout b0;
    public int c;
    public final AtomicReference c0;
    public ak7 d;
    public int d0;
    public final mj6 e;
    public StaticLayout e0;
    public boolean f;
    public vh7 f0;
    public final TextPaint g0;
    public int h;
    public final TextPaint h0;
    public final TextPaint i0;
    public final TextPaint j0;
    public int k0;
    public StaticLayout l0;
    public int m0;
    public qj6 n;
    public StaticLayout n0;
    public wn o0;
    public final krd p0;
    public final boolean q0;
    public final ImageReceiver r;
    public boolean s;
    public final pf6 w;
    public final wk2 x;
    public txa y;

    public uxa(int i, krd krdVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new mj6(this);
        this.I = new ArrayList();
        this.K = new ArrayList();
        this.L = new SparseArray();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new Stack();
        this.P = new Path();
        this.R = -1;
        this.S = an.M(10.0f);
        this.U = an.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = an.M(30.0f);
        this.c0 = new AtomicReference();
        this.d0 = an.M(30.0f);
        this.m0 = an.M(30.0f);
        this.p0 = krdVar;
        this.q0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.g0 = textPaint;
        textPaint.setTypeface(an.o());
        textPaint.setColor(ord.u0(ord.A6, krdVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.h0 = textPaint2;
        textPaint.setTextSize(an.M(14.0f));
        textPaint2.setTextSize(an.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.p0(an.M(8.0f));
        this.w = new pf6(0, krdVar);
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.x = wk2Var;
        wk2Var.setVisibility(4);
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(2);
        boolean z = qo6.a0;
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
        addView(wk2Var, tzg.d(24, 24.0f, i3, f, 44.0f, f2, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTextSize(an.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.j0 = textPaint4;
        textPaint4.setTextSize(an.M(13.0f));
    }

    public final void a(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("#")) {
                if (an.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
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
            a(m2a.w(richText));
        } else if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
        } else if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(m2a.w(richText)));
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
        yh0 yh0Var = this.b;
        if (yh0Var != null) {
            removeCallbacks(yh0Var);
        }
        ak7 ak7Var = this.d;
        if (ak7Var != null) {
            removeCallbacks(ak7Var);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        wk2 wk2Var = this.x;
        if (wk2Var.getVisibility() != 0) {
            wk2Var.setVisibility(0);
        }
        wk2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        float f;
        r8b r8bVar;
        r8b r8bVar2;
        if (qo6.a0) {
            f = 8.0f;
        } else {
            f = an.C;
        }
        int M = an.M(f);
        e();
        this.Q.q = new sxa(this, (byte) 0);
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
                        ((r8b) obj).j(i4, i2 - this.a0, sqrt, false);
                    }
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((r8b) obj2).j(i4, i2 - this.U, sqrt, false);
                }
            }
        } else {
            float f2 = 0.0f;
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                Layout layout = (Layout) arrayList3.get(i8);
                f2 += layout.getLineBottom(layout.getLineCount() - 1);
                for (r8b r8bVar3 : (List) sparseArray.get(i8)) {
                    r8bVar3.j(i4, ((i2 - this.J) - i3) + f2, sqrt, false);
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
                                ((r8b) obj3).j(r8bVar2.getBounds().centerX(), r8bVar2.getBounds().centerY(), sqrt, false);
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            ((r8b) obj4).j(r8bVar.getBounds().centerX(), r8bVar.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        Layout layout2 = (Layout) arrayList3.get(i12);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        for (r8b r8bVar4 : (List) sparseArray.get(i12)) {
                            r8bVar4.j(r8bVar4.getBounds().centerX(), r8bVar4.getBounds().centerY(), sqrt, false);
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

    public vh7 getMessage() {
        return this.f0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.H();
        }
        this.o0 = ao.update(0, this, this.o0, this.n0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.J();
        }
        ao.release(this, this.o0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        uxa uxaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float M;
        float f6;
        int i;
        Canvas canvas2 = canvas;
        krd krdVar = this.p0;
        if (this.q0) {
            this.i0.setColor(ord.u0(ord.u6, krdVar));
        }
        StaticLayout staticLayout = this.l0;
        int i2 = this.S;
        float f7 = 8.0f;
        if (staticLayout != null) {
            canvas2.save();
            if (qo6.a0) {
                f6 = 8.0f;
            } else {
                f6 = an.C;
            }
            int M2 = an.M(f6);
            if (qo6.a0) {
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
            if (qo6.a0) {
                f5 = 8.0f;
            } else {
                f5 = an.C;
            }
            float M3 = an.M(f5);
            if (qo6.a0) {
                StaticLayout staticLayout2 = this.l0;
                if (staticLayout2 == null) {
                    M = 0.0f;
                } else {
                    M = an.M(4.0f) + staticLayout2.getWidth();
                }
                M3 += M;
            }
            canvas2.translate(M3, i2);
            this.T.draw(canvas2);
            canvas2.restore();
        }
        if (this.e0 != null) {
            this.j0.setColor(ord.u0(ord.A6, krdVar));
            canvas2.save();
            if (qo6.a0) {
                f4 = 8.0f;
            } else {
                f4 = an.C;
            }
            canvas2.translate(an.M(f4), this.d0);
            this.e0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout3 = this.V;
        TextPaint textPaint = this.h0;
        if (staticLayout3 != null) {
            textPaint.setColor(ord.u0(ord.A6, krdVar));
            canvas2.save();
            if (qo6.a0) {
                f3 = 8.0f;
            } else {
                f3 = an.C;
            }
            canvas2.translate(an.M(f3), this.U);
            r8b.g(this, false, textPaint.getColor(), -an.M(2.0f), this.W, 0, this.V, this.M, canvas2, false);
            canvas2.restore();
        }
        if (this.b0 != null) {
            textPaint.setColor(ord.u0(ord.A6, krdVar));
            canvas2.save();
            if (qo6.a0) {
                f2 = 8.0f;
            } else {
                f2 = an.C;
            }
            canvas2.translate(an.M(f2), this.a0);
            r8b.g(this, false, textPaint.getColor(), -an.M(2.0f), this.c0, 0, this.b0, this.N, canvas2, false);
            uxaVar = this;
            canvas2.restore();
        } else {
            uxaVar = this;
        }
        ArrayList arrayList = uxaVar.K;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(ord.u0(ord.D6, krdVar));
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StaticLayout staticLayout4 = (StaticLayout) arrayList.get(i4);
                List<r8b> list = (List) uxaVar.L.get(i4);
                if (staticLayout4.getLineCount() > 0) {
                    canvas2.save();
                    if (qo6.a0) {
                        f = 8.0f;
                    } else {
                        f = an.C;
                    }
                    canvas2.translate(an.M(f), uxaVar.J + i3);
                    uxaVar.P.rewind();
                    if (list != null) {
                        for (r8b r8bVar : list) {
                            Rect bounds = r8bVar.getBounds();
                            uxaVar.P.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(uxaVar.P, Region.Op.DIFFERENCE);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(uxaVar.P);
                    uxaVar.P.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((r8b) list.get(0)).e(uxaVar.P);
                    }
                    canvas2.clipPath(uxaVar.P);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        for (r8b r8bVar2 : list) {
                            r8bVar2.draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i3 += staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1);
                }
            }
            if (uxaVar.e.g(canvas2)) {
                uxaVar.invalidate();
            }
        }
        if (uxaVar.n0 != null) {
            canvas2.save();
            if (!qo6.a0) {
                f7 = an.C;
            }
            canvas2.translate(an.M(f7), uxaVar.m0);
            uxaVar.n0.draw(canvas2);
            ao.drawAnimatedEmojis(canvas, uxaVar.n0, uxaVar.o0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        uxaVar.w.draw(canvas2);
        if (uxaVar.s) {
            uxaVar.r.g(canvas2);
        }
        if (uxaVar.H) {
            if (qo6.a0) {
                canvas2.drawLine(0.0f, uxaVar.getMeasuredHeight() - 1, uxaVar.getMeasuredWidth() - an.M(an.C), uxaVar.getMeasuredHeight() - 1, ord.h0);
                return;
            }
            canvas.drawLine(an.M(an.C), uxaVar.getMeasuredHeight() - 1, uxaVar.getMeasuredWidth(), uxaVar.getMeasuredHeight() - 1, ord.h0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uxa.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uxa.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(txa txaVar) {
        this.y = txaVar;
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.g0;
            if (textPaint != null) {
                textPaint.setColor(ord.u0(ord.A6, this.p0));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
