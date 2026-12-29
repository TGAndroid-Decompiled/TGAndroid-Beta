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
public final class ke0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final ae6 c = new ae6(new oag(this), i63.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = 255;

    public ke0(int i, View view, int i2, int i3, float f) {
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
                je0 je0Var = (je0) obj;
                if (je0Var.c != 0 && !je0Var.d) {
                    je0Var.d = true;
                    je0Var.a.H();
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
                je0 je0Var = (je0) obj;
                if (je0Var.d) {
                    je0Var.d = false;
                    je0Var.a.J();
                }
            }
        }
    }

    public final void c(Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && this.i != 0) {
            float f = bounds.left;
            float f2 = bounds.top;
            ae6 ae6Var = this.c;
            canvas.saveLayer(f, f2, f + ae6Var.d.f.a, f2 + this.e, null);
            for (int size = ae6Var.b.size() - 1; size >= 0; size--) {
                xd6 g = ae6Var.g(size);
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
                canvas.drawCircle(f6, f7, f5 + this.g, yle.ym);
                je0 je0Var = (je0) obj;
                je0Var.a.g0(f4, f2, width, width);
                je0Var.a.setAlpha((this.i / 255.0f) * g.c());
                je0Var.a.g(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public final void d(List list, boolean z) {
        je0 je0Var;
        ae6 ae6Var = this.c;
        if (list != null && !list.isEmpty()) {
            if (!z) {
                ae6Var.m(null, false);
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long n = gj3.n((ukc) it.next());
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        je0Var = (je0) obj;
                        if (je0Var.c == n) {
                            break;
                        }
                    } else {
                        je0Var = null;
                        break;
                    }
                }
                if (je0Var == null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            je0Var = (je0) obj2;
                            if (je0Var.c == 0) {
                                break;
                            }
                        } else {
                            je0Var = null;
                            break;
                        }
                    }
                }
                if (je0Var == null) {
                    je0Var = new je0(this, this.a);
                    arrayList2.add(je0Var);
                }
                je0 je0Var2 = je0Var;
                ImageReceiver imageReceiver = je0Var2.a;
                sd0 sd0Var = je0Var2.b;
                if (je0Var2.c != n) {
                    je0Var2.c = n;
                    TLObject f2 = mk7.w1(this.b).f2(n);
                    if (f2 != null) {
                        sd0Var.q(f2);
                        imageReceiver.S(f2, sd0Var, null);
                    } else {
                        sd0Var.j(n, "", "", null);
                        imageReceiver.f();
                    }
                }
                arrayList.add(je0Var2);
                if (this.d && !je0Var2.d) {
                    je0Var2.d = true;
                    imageReceiver.H();
                }
            }
            ae6Var.m(arrayList, z);
            return;
        }
        ae6Var.m(null, z);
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
