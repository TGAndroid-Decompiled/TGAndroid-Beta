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
public final class vc0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final fa6 c = new fa6(new m25(this), q53.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = 255;

    public vc0(int i, View view, int i2, int i3, float f) {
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
                uc0 uc0Var = (uc0) obj;
                if (uc0Var.c != 0 && !uc0Var.d) {
                    uc0Var.d = true;
                    uc0Var.a.I();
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
                uc0 uc0Var = (uc0) obj;
                if (uc0Var.d) {
                    uc0Var.d = false;
                    uc0Var.a.K();
                }
            }
        }
    }

    public final void c(Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && this.i != 0) {
            float f = bounds.left;
            float f2 = bounds.top;
            fa6 fa6Var = this.c;
            canvas.saveLayer(f, f2, f + fa6Var.d.f.a, f2 + this.e, null);
            for (int size = fa6Var.b.size() - 1; size >= 0; size--) {
                ca6 i = fa6Var.i(size);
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
                canvas.drawCircle(f6, f7, f5 + this.g, ctb.Gm);
                uc0 uc0Var = (uc0) obj;
                uc0Var.a.i0(f4, f2, width, width);
                uc0Var.a.setAlpha((this.i / 255.0f) * i.c());
                uc0Var.a.h(canvas, null);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public final void d(List list, boolean z) {
        uc0 uc0Var;
        fa6 fa6Var = this.c;
        if (list != null && !list.isEmpty()) {
            if (!z) {
                fa6Var.m(null, false);
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long n = bh3.n((TLRPC.Peer) it.next());
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        uc0Var = (uc0) obj;
                        if (uc0Var.c == n) {
                            break;
                        }
                    } else {
                        uc0Var = null;
                        break;
                    }
                }
                if (uc0Var == null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            uc0Var = (uc0) obj2;
                            if (uc0Var.c == 0) {
                                break;
                            }
                        } else {
                            uc0Var = null;
                            break;
                        }
                    }
                }
                if (uc0Var == null) {
                    uc0Var = new uc0(this, this.a);
                    arrayList2.add(uc0Var);
                }
                uc0 uc0Var2 = uc0Var;
                ImageReceiver imageReceiver = uc0Var2.a;
                bc0 bc0Var = uc0Var2.b;
                if (uc0Var2.c != n) {
                    uc0Var2.c = n;
                    TLObject b2 = fg7.s1(this.b).b2(n);
                    if (b2 != null) {
                        bc0Var.o(b2);
                        imageReceiver.U(b2, bc0Var, null);
                    } else {
                        bc0Var.j(n, "", "", null);
                        imageReceiver.f();
                    }
                }
                arrayList.add(uc0Var2);
                if (this.d && !uc0Var2.d) {
                    uc0Var2.d = true;
                    imageReceiver.I();
                }
            }
            fa6Var.m(arrayList, z);
            return;
        }
        fa6Var.m(null, z);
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
