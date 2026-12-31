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
public final class tia extends FrameLayout implements tue {
    public boolean H;
    public final ArrayList I;
    public int J;
    public final ArrayList K;
    public final SparseArray L;
    public final ArrayList M;
    public final ArrayList N;
    public final Stack O;
    private Path P;
    public ssa Q;
    public int R;
    public final int S;
    public StaticLayout T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public zg0 b;
    public StaticLayout b0;
    public int c;
    public final AtomicReference c0;
    public o6a d;
    public int d0;
    public final x96 e;
    public StaticLayout e0;
    public boolean f;
    public z77 f0;
    public final TextPaint g0;
    public int h;
    public final TextPaint h0;
    public final TextPaint i0;
    public final TextPaint j0;
    public int k0;
    public StaticLayout l0;
    public int m0;
    public ba6 n;
    public StaticLayout n0;
    public ln o0;
    public final wue p0;
    public final boolean q0;
    public final ImageReceiver r;
    public boolean s;
    public final g66 w;
    public final xg2 x;
    public sia y;

    public tia(int i, wue wueVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new x96(this);
        this.I = new ArrayList();
        this.K = new ArrayList();
        this.L = new SparseArray();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new Stack();
        this.P = new Path();
        this.R = -1;
        this.S = pm.M(10.0f);
        this.U = pm.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = pm.M(30.0f);
        this.c0 = new AtomicReference();
        this.d0 = pm.M(30.0f);
        this.m0 = pm.M(30.0f);
        this.p0 = wueVar;
        this.q0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.g0 = textPaint;
        textPaint.setTypeface(pm.o());
        textPaint.setColor(ave.u0(ave.A6, wueVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.h0 = textPaint2;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint2.setTextSize(pm.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.o0(pm.M(8.0f));
        this.w = new g66(0, wueVar);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.x = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(2);
        boolean z = rf6.a0;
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
        addView(xg2Var, g2i.d(24, 24.0f, i3, f, 44.0f, f2, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTextSize(pm.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.j0 = textPaint4;
        textPaint4.setTextSize(pm.M(13.0f));
    }

    public final void a(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("#")) {
                if (pm.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
                    trim = "http://".concat(trim);
                }
                this.I.add(SpannableString.valueOf(trim));
            }
        }
    }

    public final void b(wjc wjcVar) {
        if (!(wjcVar instanceof ilc) && !(wjcVar instanceof wkc) && !(wjcVar instanceof xkc) && !(wjcVar instanceof ykc) && !(wjcVar instanceof zkc) && !(wjcVar instanceof alc) && !(wjcVar instanceof blc) && !(wjcVar instanceof llc) && !(wjcVar instanceof tkc) && !(wjcVar instanceof dkc) && !(wjcVar instanceof mlc)) {
            if (wjcVar instanceof lkc) {
                b(((lkc) wjcVar).cover);
                return;
            } else if (wjcVar instanceof ekc) {
                d(((ekc) wjcVar).blocks);
                return;
            } else {
                return;
            }
        }
        c(wjcVar.text);
    }

    public final void c(urc urcVar) {
        if (urcVar instanceof zsc) {
            a(urcVar.url);
        } else if (urcVar instanceof yrc) {
            a(fp9.w(urcVar));
        } else if (urcVar instanceof hsc) {
            a("mailto:" + ((hsc) urcVar).email);
        } else if (urcVar instanceof wrc) {
            a("mailto:".concat(fp9.w(urcVar)));
        } else if (urcVar instanceof dsc) {
            for (int i = 0; i < urcVar.texts.size(); i++) {
                c(urcVar.texts.get(i));
            }
        } else if ((urcVar instanceof asc) || (urcVar instanceof msc) || (urcVar instanceof ysc) || (urcVar instanceof usc) || (urcVar instanceof jsc) || (urcVar instanceof vsc) || (urcVar instanceof wsc) || (urcVar instanceof nsc) || (urcVar instanceof vrc)) {
            c(urcVar.text);
        }
    }

    public final void d(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b((wjc) obj);
        }
    }

    public final void e() {
        this.e.e(true);
        this.h = -1;
        this.n = null;
        this.f = false;
        this.a = false;
        zg0 zg0Var = this.b;
        if (zg0Var != null) {
            removeCallbacks(zg0Var);
        }
        o6a o6aVar = this.d;
        if (o6aVar != null) {
            removeCallbacks(o6aVar);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        xg2 xg2Var = this.x;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        float f;
        ssa ssaVar;
        ssa ssaVar2;
        if (rf6.a0) {
            f = 8.0f;
        } else {
            f = pm.C;
        }
        int M = pm.M(f);
        e();
        this.Q.q = new ria(this, (byte) 0);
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
                        ((ssa) obj).j(i4, i2 - this.a0, sqrt, false);
                    }
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((ssa) obj2).j(i4, i2 - this.U, sqrt, false);
                }
            }
        } else {
            float f2 = 0.0f;
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                Layout layout = (Layout) arrayList3.get(i8);
                f2 += layout.getLineBottom(layout.getLineCount() - 1);
                for (ssa ssaVar3 : (List) sparseArray.get(i8)) {
                    ssaVar3.j(i4, ((i2 - this.J) - i3) + f2, sqrt, false);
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
                                ((ssa) obj3).j(ssaVar2.getBounds().centerX(), ssaVar2.getBounds().centerY(), sqrt, false);
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            ((ssa) obj4).j(ssaVar.getBounds().centerX(), ssaVar.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        Layout layout2 = (Layout) arrayList3.get(i12);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        for (ssa ssaVar4 : (List) sparseArray.get(i12)) {
                            ssaVar4.j(ssaVar4.getBounds().centerX(), ssaVar4.getBounds().centerY(), sqrt, false);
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

    public z77 getMessage() {
        return this.f0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.H();
        }
        this.o0 = pn.update(0, this, this.o0, this.n0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.J();
        }
        pn.release(this, this.o0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        tia tiaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float M;
        float f6;
        int i;
        Canvas canvas2 = canvas;
        wue wueVar = this.p0;
        if (this.q0) {
            this.i0.setColor(ave.u0(ave.u6, wueVar));
        }
        StaticLayout staticLayout = this.l0;
        int i2 = this.S;
        float f7 = 8.0f;
        if (staticLayout != null) {
            canvas2.save();
            if (rf6.a0) {
                f6 = 8.0f;
            } else {
                f6 = pm.C;
            }
            int M2 = pm.M(f6);
            if (rf6.a0) {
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
            if (rf6.a0) {
                f5 = 8.0f;
            } else {
                f5 = pm.C;
            }
            float M3 = pm.M(f5);
            if (rf6.a0) {
                StaticLayout staticLayout2 = this.l0;
                if (staticLayout2 == null) {
                    M = 0.0f;
                } else {
                    M = pm.M(4.0f) + staticLayout2.getWidth();
                }
                M3 += M;
            }
            canvas2.translate(M3, i2);
            this.T.draw(canvas2);
            canvas2.restore();
        }
        if (this.e0 != null) {
            this.j0.setColor(ave.u0(ave.A6, wueVar));
            canvas2.save();
            if (rf6.a0) {
                f4 = 8.0f;
            } else {
                f4 = pm.C;
            }
            canvas2.translate(pm.M(f4), this.d0);
            this.e0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout3 = this.V;
        TextPaint textPaint = this.h0;
        if (staticLayout3 != null) {
            textPaint.setColor(ave.u0(ave.A6, wueVar));
            canvas2.save();
            if (rf6.a0) {
                f3 = 8.0f;
            } else {
                f3 = pm.C;
            }
            canvas2.translate(pm.M(f3), this.U);
            ssa.g(this, false, textPaint.getColor(), -pm.M(2.0f), this.W, 0, this.V, this.M, canvas2, false);
            canvas2.restore();
        }
        if (this.b0 != null) {
            textPaint.setColor(ave.u0(ave.A6, wueVar));
            canvas2.save();
            if (rf6.a0) {
                f2 = 8.0f;
            } else {
                f2 = pm.C;
            }
            canvas2.translate(pm.M(f2), this.a0);
            ssa.g(this, false, textPaint.getColor(), -pm.M(2.0f), this.c0, 0, this.b0, this.N, canvas2, false);
            tiaVar = this;
            canvas2.restore();
        } else {
            tiaVar = this;
        }
        ArrayList arrayList = tiaVar.K;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(ave.u0(ave.D6, wueVar));
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StaticLayout staticLayout4 = (StaticLayout) arrayList.get(i4);
                List<ssa> list = (List) tiaVar.L.get(i4);
                if (staticLayout4.getLineCount() > 0) {
                    canvas2.save();
                    if (rf6.a0) {
                        f = 8.0f;
                    } else {
                        f = pm.C;
                    }
                    canvas2.translate(pm.M(f), tiaVar.J + i3);
                    tiaVar.P.rewind();
                    if (list != null) {
                        for (ssa ssaVar : list) {
                            Rect bounds = ssaVar.getBounds();
                            tiaVar.P.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(tiaVar.P, Region.Op.DIFFERENCE);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(tiaVar.P);
                    tiaVar.P.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((ssa) list.get(0)).e(tiaVar.P);
                    }
                    canvas2.clipPath(tiaVar.P);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        for (ssa ssaVar2 : list) {
                            ssaVar2.draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i3 += staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1);
                }
            }
            if (tiaVar.e.g(canvas2)) {
                tiaVar.invalidate();
            }
        }
        if (tiaVar.n0 != null) {
            canvas2.save();
            if (!rf6.a0) {
                f7 = pm.C;
            }
            canvas2.translate(pm.M(f7), tiaVar.m0);
            tiaVar.n0.draw(canvas2);
            pn.drawAnimatedEmojis(canvas, tiaVar.n0, tiaVar.o0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        tiaVar.w.draw(canvas2);
        if (tiaVar.s) {
            tiaVar.r.g(canvas2);
        }
        if (tiaVar.H) {
            if (rf6.a0) {
                canvas2.drawLine(0.0f, tiaVar.getMeasuredHeight() - 1, tiaVar.getMeasuredWidth() - pm.M(pm.C), tiaVar.getMeasuredHeight() - 1, ave.h0);
                return;
            }
            canvas.drawLine(pm.M(pm.C), tiaVar.getMeasuredHeight() - 1, tiaVar.getMeasuredWidth(), tiaVar.getMeasuredHeight() - 1, ave.h0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tia.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tia.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(sia siaVar) {
        this.y = siaVar;
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.g0;
            if (textPaint != null) {
                textPaint.setColor(ave.u0(ave.A6, this.p0));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
