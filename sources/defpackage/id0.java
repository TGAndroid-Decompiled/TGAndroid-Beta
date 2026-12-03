package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class id0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final ya6 c = new ya6(new uu2(this), j63.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = 255;

    public id0(int i, View view, int i2, int i3, float f) {
        this.b = i;
        this.a = view;
        this.e = i2;
        this.f = i3;
        this.g = f;
    }

    public final void a() {
        if (!this.d) {
            this.d = true;
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hd0 hd0Var = (hd0) obj;
                if (hd0Var.c != 0 && !hd0Var.d) {
                    hd0Var.d = true;
                    hd0Var.a.I();
                }
            }
        }
    }

    public final void b() {
        if (this.d) {
            this.d = false;
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hd0 hd0Var = (hd0) obj;
                if (hd0Var.d) {
                    hd0Var.d = false;
                    hd0Var.a.K();
                }
            }
        }
    }

    public final void c(Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && this.i != 0) {
            float f = bounds.left;
            float f2 = bounds.top;
            ya6 ya6Var = this.c;
            canvas.saveLayer(f, f2, f + ya6Var.d.f.a, f2 + this.e, null);
            for (int size = ya6Var.b.size() - 1; size >= 0; size--) {
                va6 i = ya6Var.i(size);
                RectF b = i.b();
                Object obj = i.a;
                float f3 = i.f.a;
                float c = i.c();
                float width = b.width() - f3;
                float f4 = f + b.left + f3;
                float f5 = width / 2.0f;
                float f6 = f4 + f5;
                float f7 = f2 + f5;
                canvas.save();
                canvas.scale(c, c, f6, f7);
                canvas.drawCircle(f6, f7, f5 + this.g, wtb.Gm);
                hd0 hd0Var = (hd0) obj;
                hd0Var.a.i0(f4, f2, width, width);
                hd0Var.a.setAlpha((this.i / 255.0f) * i.c());
                hd0Var.a.h(canvas, null);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public final void d(List list, boolean z) {
        hd0 hd0Var;
        ya6 ya6Var = this.c;
        if (list != null && !list.isEmpty()) {
            if (!z) {
                ya6Var.m(null, false);
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long n = uh3.n((TLRPC.Peer) it.next());
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        hd0Var = (hd0) obj;
                        if (hd0Var.c == n) {
                            break;
                        }
                    } else {
                        hd0Var = null;
                        break;
                    }
                }
                if (hd0Var == null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            hd0Var = (hd0) obj2;
                            if (hd0Var.c == 0) {
                                break;
                            }
                        } else {
                            hd0Var = null;
                            break;
                        }
                    }
                }
                if (hd0Var == null) {
                    hd0Var = new hd0(this, this.a);
                    arrayList2.add(hd0Var);
                }
                hd0 hd0Var2 = hd0Var;
                ImageReceiver imageReceiver = hd0Var2.a;
                oc0 oc0Var = hd0Var2.b;
                if (hd0Var2.c != n) {
                    hd0Var2.c = n;
                    TLObject b2 = yg7.s1(this.b).b2(n);
                    if (b2 != null) {
                        oc0Var.o(b2);
                        imageReceiver.U(b2, oc0Var, null);
                    } else {
                        oc0Var.j(n, "", "", null);
                        imageReceiver.f();
                    }
                }
                arrayList.add(hd0Var2);
                if (this.d && !hd0Var2.d) {
                    hd0Var2.d = true;
                    imageReceiver.I();
                }
            }
            ya6Var.m(arrayList, z);
            return;
        }
        ya6Var.m(null, z);
    }

    @Override
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    @Override
    public final int getAlpha() {
        return this.i;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void setAlpha(int i) {
        this.i = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
