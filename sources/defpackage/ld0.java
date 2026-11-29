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
public final class ld0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final z86 c = new z86(new p15(this), r53.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = 255;

    public ld0(int i, View view, int i2, int i3, float f) {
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
                kd0 kd0Var = (kd0) obj;
                if (kd0Var.c != 0 && !kd0Var.d) {
                    kd0Var.d = true;
                    kd0Var.a.I();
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
                kd0 kd0Var = (kd0) obj;
                if (kd0Var.d) {
                    kd0Var.d = false;
                    kd0Var.a.K();
                }
            }
        }
    }

    public final void c(Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && this.i != 0) {
            float f = bounds.left;
            float f2 = bounds.top;
            z86 z86Var = this.c;
            canvas.saveLayer(f, f2, f + z86Var.d.f.a, f2 + this.e, null);
            for (int size = z86Var.b.size() - 1; size >= 0; size--) {
                w86 i = z86Var.i(size);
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
                canvas.drawCircle(f6, f7, f5 + this.g, brb.Gm);
                kd0 kd0Var = (kd0) obj;
                kd0Var.a.i0(f4, f2, width, width);
                kd0Var.a.setAlpha((this.i / 255.0f) * i.c());
                kd0Var.a.h(canvas, null);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public final void d(List list, boolean z) {
        kd0 kd0Var;
        z86 z86Var = this.c;
        if (list != null && !list.isEmpty()) {
            if (!z) {
                z86Var.m(null, false);
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long n = fh3.n((TLRPC.Peer) it.next());
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        kd0Var = (kd0) obj;
                        if (kd0Var.c == n) {
                            break;
                        }
                    } else {
                        kd0Var = null;
                        break;
                    }
                }
                if (kd0Var == null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            kd0Var = (kd0) obj2;
                            if (kd0Var.c == 0) {
                                break;
                            }
                        } else {
                            kd0Var = null;
                            break;
                        }
                    }
                }
                if (kd0Var == null) {
                    kd0Var = new kd0(this, this.a);
                    arrayList2.add(kd0Var);
                }
                kd0 kd0Var2 = kd0Var;
                ImageReceiver imageReceiver = kd0Var2.a;
                rc0 rc0Var = kd0Var2.b;
                if (kd0Var2.c != n) {
                    kd0Var2.c = n;
                    TLObject c2 = ye7.t1(this.b).c2(n);
                    if (c2 != null) {
                        rc0Var.o(c2);
                        imageReceiver.U(c2, rc0Var, null);
                    } else {
                        rc0Var.j(n, "", "", null);
                        imageReceiver.f();
                    }
                }
                arrayList.add(kd0Var2);
                if (this.d && !kd0Var2.d) {
                    kd0Var2.d = true;
                    imageReceiver.I();
                }
            }
            z86Var.m(arrayList, z);
            return;
        }
        z86Var.m(null, z);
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
