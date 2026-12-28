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
public final class kna extends FrameLayout implements tie {
    public boolean H;
    public final ArrayList I;
    public int J;
    public final ArrayList K;
    public final SparseArray L;
    public final ArrayList M;
    public final ArrayList N;
    public final Stack O;
    private Path P;
    public pxa Q;
    public int R;
    public final int S;
    public StaticLayout T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public fh0 b;
    public StaticLayout b0;
    public int c;
    public final AtomicReference c0;
    public uaa d;
    public int d0;
    public final hd6 e;
    public StaticLayout e0;
    public boolean f;
    public xa7 f0;
    public final TextPaint g0;
    public int h;
    public final TextPaint h0;
    public final TextPaint i0;
    public final TextPaint j0;
    public int k0;
    public StaticLayout l0;
    public int m0;
    public ld6 n;
    public StaticLayout n0;
    public jn o0;
    public final wie p0;
    public final boolean q0;
    public final ImageReceiver r;
    public boolean s;
    public final n96 w;
    public final ji2 x;
    public jna y;

    public kna(int i, wie wieVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new hd6(this);
        this.I = new ArrayList();
        this.K = new ArrayList();
        this.L = new SparseArray();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new Stack();
        this.P = new Path();
        this.R = -1;
        this.S = nm.M(10.0f);
        this.U = nm.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = nm.M(30.0f);
        this.c0 = new AtomicReference();
        this.d0 = nm.M(30.0f);
        this.m0 = nm.M(30.0f);
        this.p0 = wieVar;
        this.q0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.g0 = textPaint;
        textPaint.setTypeface(nm.o());
        textPaint.setColor(aje.u0(aje.A6, wieVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.h0 = textPaint2;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint2.setTextSize(nm.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.o0(nm.M(8.0f));
        this.w = new n96(0, wieVar);
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.x = ji2Var;
        ji2Var.setVisibility(4);
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(2);
        boolean z = ki6.a0;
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
        addView(ji2Var, nqh.d(24, 24.0f, i3, f, 44.0f, f2, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTextSize(nm.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.j0 = textPaint4;
        textPaint4.setTextSize(nm.M(13.0f));
    }

    public final void a(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("#")) {
                if (nm.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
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
            a(ft9.w(richText));
        } else if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
        } else if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(ft9.w(richText)));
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
        fh0 fh0Var = this.b;
        if (fh0Var != null) {
            removeCallbacks(fh0Var);
        }
        uaa uaaVar = this.d;
        if (uaaVar != null) {
            removeCallbacks(uaaVar);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        ji2 ji2Var = this.x;
        if (ji2Var.getVisibility() != 0) {
            ji2Var.setVisibility(0);
        }
        ji2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        float f;
        pxa pxaVar;
        pxa pxaVar2;
        if (ki6.a0) {
            f = 8.0f;
        } else {
            f = nm.C;
        }
        int M = nm.M(f);
        e();
        this.Q.q = new ina(this, (byte) 0);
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
                        ((pxa) obj).j(i4, i2 - this.a0, sqrt, false);
                    }
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((pxa) obj2).j(i4, i2 - this.U, sqrt, false);
                }
            }
        } else {
            float f2 = 0.0f;
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                Layout layout = (Layout) arrayList3.get(i8);
                f2 += layout.getLineBottom(layout.getLineCount() - 1);
                for (pxa pxaVar3 : (List) sparseArray.get(i8)) {
                    pxaVar3.j(i4, ((i2 - this.J) - i3) + f2, sqrt, false);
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
                                ((pxa) obj3).j(pxaVar2.getBounds().centerX(), pxaVar2.getBounds().centerY(), sqrt, false);
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            ((pxa) obj4).j(pxaVar.getBounds().centerX(), pxaVar.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        Layout layout2 = (Layout) arrayList3.get(i12);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        for (pxa pxaVar4 : (List) sparseArray.get(i12)) {
                            pxaVar4.j(pxaVar4.getBounds().centerX(), pxaVar4.getBounds().centerY(), sqrt, false);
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

    public xa7 getMessage() {
        return this.f0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.H();
        }
        this.o0 = nn.update(0, this, this.o0, this.n0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.J();
        }
        nn.release(this, this.o0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kna knaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float M;
        float f6;
        int i;
        Canvas canvas2 = canvas;
        wie wieVar = this.p0;
        if (this.q0) {
            this.i0.setColor(aje.u0(aje.u6, wieVar));
        }
        StaticLayout staticLayout = this.l0;
        int i2 = this.S;
        float f7 = 8.0f;
        if (staticLayout != null) {
            canvas2.save();
            if (ki6.a0) {
                f6 = 8.0f;
            } else {
                f6 = nm.C;
            }
            int M2 = nm.M(f6);
            if (ki6.a0) {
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
            if (ki6.a0) {
                f5 = 8.0f;
            } else {
                f5 = nm.C;
            }
            float M3 = nm.M(f5);
            if (ki6.a0) {
                StaticLayout staticLayout2 = this.l0;
                if (staticLayout2 == null) {
                    M = 0.0f;
                } else {
                    M = nm.M(4.0f) + staticLayout2.getWidth();
                }
                M3 += M;
            }
            canvas2.translate(M3, i2);
            this.T.draw(canvas2);
            canvas2.restore();
        }
        if (this.e0 != null) {
            this.j0.setColor(aje.u0(aje.A6, wieVar));
            canvas2.save();
            if (ki6.a0) {
                f4 = 8.0f;
            } else {
                f4 = nm.C;
            }
            canvas2.translate(nm.M(f4), this.d0);
            this.e0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout3 = this.V;
        TextPaint textPaint = this.h0;
        if (staticLayout3 != null) {
            textPaint.setColor(aje.u0(aje.A6, wieVar));
            canvas2.save();
            if (ki6.a0) {
                f3 = 8.0f;
            } else {
                f3 = nm.C;
            }
            canvas2.translate(nm.M(f3), this.U);
            pxa.g(this, false, textPaint.getColor(), -nm.M(2.0f), this.W, 0, this.V, this.M, canvas2, false);
            canvas2.restore();
        }
        if (this.b0 != null) {
            textPaint.setColor(aje.u0(aje.A6, wieVar));
            canvas2.save();
            if (ki6.a0) {
                f2 = 8.0f;
            } else {
                f2 = nm.C;
            }
            canvas2.translate(nm.M(f2), this.a0);
            pxa.g(this, false, textPaint.getColor(), -nm.M(2.0f), this.c0, 0, this.b0, this.N, canvas2, false);
            knaVar = this;
            canvas2.restore();
        } else {
            knaVar = this;
        }
        ArrayList arrayList = knaVar.K;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(aje.u0(aje.D6, wieVar));
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StaticLayout staticLayout4 = (StaticLayout) arrayList.get(i4);
                List<pxa> list = (List) knaVar.L.get(i4);
                if (staticLayout4.getLineCount() > 0) {
                    canvas2.save();
                    if (ki6.a0) {
                        f = 8.0f;
                    } else {
                        f = nm.C;
                    }
                    canvas2.translate(nm.M(f), knaVar.J + i3);
                    knaVar.P.rewind();
                    if (list != null) {
                        for (pxa pxaVar : list) {
                            Rect bounds = pxaVar.getBounds();
                            knaVar.P.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(knaVar.P, Region.Op.DIFFERENCE);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(knaVar.P);
                    knaVar.P.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((pxa) list.get(0)).e(knaVar.P);
                    }
                    canvas2.clipPath(knaVar.P);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        for (pxa pxaVar2 : list) {
                            pxaVar2.draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i3 += staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1);
                }
            }
            if (knaVar.e.g(canvas2)) {
                knaVar.invalidate();
            }
        }
        if (knaVar.n0 != null) {
            canvas2.save();
            if (!ki6.a0) {
                f7 = nm.C;
            }
            canvas2.translate(nm.M(f7), knaVar.m0);
            knaVar.n0.draw(canvas2);
            nn.drawAnimatedEmojis(canvas, knaVar.n0, knaVar.o0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        knaVar.w.draw(canvas2);
        if (knaVar.s) {
            knaVar.r.g(canvas2);
        }
        if (knaVar.H) {
            if (ki6.a0) {
                canvas2.drawLine(0.0f, knaVar.getMeasuredHeight() - 1, knaVar.getMeasuredWidth() - nm.M(nm.C), knaVar.getMeasuredHeight() - 1, aje.h0);
                return;
            }
            canvas.drawLine(nm.M(nm.C), knaVar.getMeasuredHeight() - 1, knaVar.getMeasuredWidth(), knaVar.getMeasuredHeight() - 1, aje.h0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kna.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kna.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(jna jnaVar) {
        this.y = jnaVar;
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.g0;
            if (textPaint != null) {
                textPaint.setColor(aje.u0(aje.A6, this.p0));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
