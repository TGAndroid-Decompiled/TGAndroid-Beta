package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import java.util.ArrayList;
public final class ox3 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final byte d;
    public boolean e;
    public final RenderNode[] f;
    public long g;
    public final RectF h = new RectF();
    public final txb i = new Object();
    public final ArrayList j = new ArrayList();
    public int k;
    public int l;
    public Rect m;

    public ox3(boolean z) {
        byte b;
        boolean e = ml6.e(262144);
        this.a = e;
        this.c = true;
        if (!e && !z) {
            b = 8;
        } else {
            b = 1;
        }
        this.d = b;
        this.b = z;
        this.f = new RenderNode[e ? 2 : 1];
        int i = 0;
        while (true) {
            RenderNode[] renderNodeArr = this.f;
            if (i < renderNodeArr.length) {
                renderNodeArr[i] = yx1.k();
                i++;
            } else {
                return;
            }
        }
    }

    public static float a(float f, float f2) {
        float f3;
        float f4 = 0.0f;
        if (f > 0.0f) {
            f3 = (f * 0.57735f) + 0.5f;
        } else {
            f3 = 0.0f;
        }
        float f5 = f3 / f2;
        if (f5 > 0.5f) {
            f4 = (f5 - 0.5f) / 0.57735f;
        }
        return Math.max(1.0f, f4);
    }

    public final void b(Canvas canvas, int i) {
        if (canvas.isHardwareAccelerated()) {
            boolean z = this.a;
            if (!z && this.c) {
                canvas.drawRenderNode(this.f[0]);
                return;
            } else if (i == -2) {
                canvas.drawRenderNode(this.f[!z ? 1 : 0]);
                return;
            } else if (i == -4) {
                canvas.drawRenderNode(this.f[0]);
                return;
            } else if (i == -3) {
                canvas.drawRenderNode(this.f[1]);
                return;
            } else {
                return;
            }
        }
        qac.e();
    }

    public final void c(Canvas canvas, int i) {
        int i2;
        boolean z = this.a;
        if (!z && this.c) {
            i2 = 0;
        } else if (i == -2) {
            i2 = !z ? 1 : 0;
        } else if (i == -4) {
            i2 = 3;
        } else if (i == -3) {
            i2 = 1;
        } else {
            return;
        }
        for (int i3 = 0; i3 < this.k; i3++) {
            nx3 nx3Var = (nx3) this.j.get(i3);
            Rect rect = nx3Var.d;
            if (!canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom)) {
                canvas.save();
                Rect rect2 = nx3Var.d;
                canvas.translate(rect2.left, rect2.top);
                RenderNode d = d(i2, i3);
                if (!d.hasDisplayList()) {
                    this.e = true;
                }
                canvas.drawRenderNode(d);
                canvas.restore();
            }
        }
    }

    public final RenderNode d(int i, int i2) {
        mx3 mx3Var;
        nx3 nx3Var = (nx3) this.j.get(i2);
        if (this.a && (mx3Var = nx3Var.c) != null) {
            if (i == 3) {
                return mx3Var.c[0];
            }
            if (i == 0) {
                RenderNode[] renderNodeArr = mx3Var.c;
                return renderNodeArr[renderNodeArr.length - 1];
            }
            return nx3Var.b.c[0];
        }
        RenderNode[] renderNodeArr2 = nx3Var.b.c;
        return renderNodeArr2[Math.min(i, renderNodeArr2.length - 1)];
    }

    public final void e(fv5 fv5Var, int i, int i2) {
        long j;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.k;
            ArrayList arrayList = this.j;
            if (i3 < i5) {
                nx3 nx3Var = (nx3) arrayList.get(i3);
                Rect rect = nx3Var.d;
                RectF rectF = this.h;
                rectF.set(rect);
                txb txbVar = this.i;
                txbVar.a = 0L;
                txbVar.b = false;
                fv5Var.a(txbVar, rectF);
                boolean z = txbVar.b;
                if (z) {
                    j = -1;
                } else {
                    j = txbVar.a;
                }
                if (z || nx3Var.e != j || !nx3Var.a.hasDisplayList()) {
                    nx3Var.e = j;
                    if (this.m == null) {
                        nx3 nx3Var2 = (nx3) arrayList.get(i3);
                        Rect rect2 = nx3Var2.d;
                        this.m = rect2;
                        this.l = i3;
                        int width = rect2.width();
                        byte b = this.d;
                        int i6 = width / b;
                        int height = rect2.height() / b;
                        nx3Var2.a.setPosition(0, 0, i6, height);
                        RecordingCanvas beginRecording = nx3Var2.a.beginRecording(i6, height);
                        float f = 1.0f / b;
                        beginRecording.scale(f, f);
                        beginRecording.save();
                        beginRecording.translate(-rect.left, -rect.top);
                        fv5Var.e(beginRecording, rectF);
                        beginRecording.restore();
                        if (this.m != null) {
                            nx3 nx3Var3 = (nx3) arrayList.get(this.l);
                            nx3Var3.a.endRecording();
                            mx3 mx3Var = nx3Var3.b;
                            mx3 mx3Var2 = nx3Var3.c;
                            RenderNode renderNode = nx3Var3.a;
                            if (mx3Var2 != null) {
                                mx3Var2.a(renderNode);
                                mx3Var.a(mx3Var2.c[0]);
                            } else {
                                mx3Var.a(renderNode);
                            }
                            this.m = null;
                            i4++;
                        } else {
                            qac.e();
                            return;
                        }
                    } else {
                        qac.e();
                        return;
                    }
                }
                i3++;
            } else if (i4 > 0) {
                long s = i57.s(i57.s(0L, i), i2);
                int i7 = 0;
                boolean z2 = false;
                while (true) {
                    RenderNode[] renderNodeArr = this.f;
                    if (i7 >= renderNodeArr.length) {
                        break;
                    }
                    RenderNode renderNode2 = renderNodeArr[i7];
                    s = i57.s(s, renderNode2.getUniqueId());
                    for (int i8 = 0; i8 < this.k; i8++) {
                        RenderNode d = d(i7, i8);
                        Rect rect3 = ((nx3) arrayList.get(i8)).d;
                        s = i57.s(i57.s(i57.s(i57.s(i57.s(s, rect3.left), rect3.top), rect3.right), rect3.bottom), d.getUniqueId());
                    }
                    if (!renderNode2.hasDisplayList()) {
                        z2 = true;
                    }
                    i7++;
                }
                if (s != this.g || z2) {
                    this.g = s;
                    int i9 = 0;
                    while (true) {
                        RenderNode[] renderNodeArr2 = this.f;
                        if (i9 < renderNodeArr2.length) {
                            RenderNode renderNode3 = renderNodeArr2[i9];
                            renderNode3.setPosition(0, 0, i, i2);
                            RecordingCanvas beginRecording2 = renderNode3.beginRecording(i, i2);
                            for (int i10 = 0; i10 < this.k; i10++) {
                                beginRecording2.save();
                                Rect rect4 = ((nx3) arrayList.get(i10)).d;
                                beginRecording2.translate(rect4.left, rect4.top);
                                beginRecording2.drawRenderNode(d(i9, i10));
                                beginRecording2.restore();
                            }
                            renderNode3.endRecording();
                            i9++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void f(float f, float f2) {
        for (int i = 0; i < this.k; i++) {
            nx3 nx3Var = (nx3) this.j.get(i);
            nx3Var.b.b(f, f2);
            mx3 mx3Var = nx3Var.c;
            if (mx3Var != null) {
                mx3Var.b(f, f2);
            }
        }
    }

    public final void g(int i, ArrayList arrayList) {
        ArrayList arrayList2;
        this.k = i;
        while (true) {
            int i2 = this.k;
            arrayList2 = this.j;
            if (i2 <= arrayList2.size()) {
                break;
            }
            arrayList2.add(new nx3(this));
        }
        for (int i3 = 0; i3 < this.k; i3++) {
            ((nx3) arrayList2.get(i3)).a((RectF) arrayList.get(i3));
        }
    }

    public final void h(sa5 sa5Var) {
        ArrayList arrayList;
        this.k = sa5Var.b;
        while (true) {
            int i = this.k;
            arrayList = this.j;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new nx3(this));
        }
        for (int i2 = 0; i2 < this.k; i2++) {
            ((nx3) arrayList.get(i2)).a(sa5Var.c(i2));
        }
    }
}
