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
public final class ff0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final hk6 c = new hk6(new ew6(this), m93.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = 255;

    public ff0(int i, View view, int i2, int i3, float f) {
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
                ef0 ef0Var = (ef0) obj;
                if (ef0Var.c != 0 && !ef0Var.d) {
                    ef0Var.d = true;
                    ef0Var.a.H();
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
                ef0 ef0Var = (ef0) obj;
                if (ef0Var.d) {
                    ef0Var.d = false;
                    ef0Var.a.J();
                }
            }
        }
    }

    public final void c(Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && this.i != 0) {
            float f = bounds.left;
            float f2 = bounds.top;
            hk6 hk6Var = this.c;
            canvas.saveLayer(f, f2, f + hk6Var.d.f.a, f2 + this.e, null);
            for (int size = hk6Var.b.size() - 1; size >= 0; size--) {
                ek6 g = hk6Var.g(size);
                RectF b = g.b();
                Object obj = g.a;
                float f3 = g.f.a;
                float c = g.c();
                float width = b.width() - f3;
                float f4 = f + b.left + f3;
                float f5 = width / 2.0f;
                float f6 = f4 + f5;
                float f7 = f2 + f5;
                canvas.save();
                canvas.scale(c, c, f6, f7);
                canvas.drawCircle(f6, f7, f5 + this.g, l8c.ym);
                ef0 ef0Var = (ef0) obj;
                ef0Var.a.h0(f4, f2, width, width);
                ef0Var.a.setAlpha((this.i / 255.0f) * g.c());
                ef0Var.a.g(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public final void d(List list, boolean z) {
        ef0 ef0Var;
        hk6 hk6Var = this.c;
        if (list != null && !list.isEmpty()) {
            if (!z) {
                hk6Var.m(null, false);
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long n = km3.n((TLRPC.Peer) it.next());
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        ef0Var = (ef0) obj;
                        if (ef0Var.c == n) {
                            break;
                        }
                    } else {
                        ef0Var = null;
                        break;
                    }
                }
                if (ef0Var == null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            ef0Var = (ef0) obj2;
                            if (ef0Var.c == 0) {
                                break;
                            }
                        } else {
                            ef0Var = null;
                            break;
                        }
                    }
                }
                if (ef0Var == null) {
                    ef0Var = new ef0(this, this.a);
                    arrayList2.add(ef0Var);
                }
                ef0 ef0Var2 = ef0Var;
                ImageReceiver imageReceiver = ef0Var2.a;
                le0 le0Var = ef0Var2.b;
                if (ef0Var2.c != n) {
                    ef0Var2.c = n;
                    TLObject e2 = pq7.v1(this.b).e2(n);
                    if (e2 != null) {
                        le0Var.o(e2);
                        imageReceiver.T(e2, le0Var, null);
                    } else {
                        le0Var.j(n, "", "", null);
                        imageReceiver.f();
                    }
                }
                arrayList.add(ef0Var2);
                if (this.d && !ef0Var2.d) {
                    ef0Var2.d = true;
                    imageReceiver.H();
                }
            }
            hk6Var.m(arrayList, z);
            return;
        }
        hk6Var.m(null, z);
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
