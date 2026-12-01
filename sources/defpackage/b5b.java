package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class b5b extends View implements vsb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final lm h;
    public float n;
    public a5b r;
    public shc s;
    public final c5b w;

    public b5b(c5b c5bVar, Context context, boolean z) {
        super(context);
        this.w = c5bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new lm(this, 0L, 320L, q53.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(3.0f));
        paint.setColor(ctb.v0(ctb.h5, c5bVar.h1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.d;
        this.n = this.h.e(false, arrayList.size());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                break;
            }
            ((a5b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((a5b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((a5b) arrayList.get(i)).k.I();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((a5b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a5b a5bVar;
        shc shcVar;
        if (motionEvent.getAction() == 0) {
            a5b a5bVar2 = this.r;
            if (a5bVar2 != null) {
                a5bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((a5b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (a5b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            a5b a5bVar3 = this.r;
            if (a5bVar3 != null) {
                a5bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (a5bVar = this.r) != null && !a5bVar.p && a5bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (shcVar = this.s) != null) {
                shcVar.a(Long.valueOf(this.r.j));
            }
            a5b a5bVar4 = this.r;
            if (a5bVar4 != null) {
                a5bVar4.q.c(false);
            }
            this.r = null;
        }
        if (this.r == null) {
            return false;
        }
        return true;
    }

    public void setMyPrivacy(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                a5b a5bVar = (a5b) arrayList.get(i);
                if (a5bVar.i) {
                    a5bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(shc shcVar) {
        this.s = shcVar;
    }

    public void setSenders(ArrayList<x4b> arrayList) {
        ArrayList arrayList2;
        zn2[] zn2VarArr;
        ?? r7;
        ?? r8;
        a5b a5bVar;
        ?? r2;
        String s;
        ArrayList<x4b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            zn2VarArr = null;
            x4b x4bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            a5b a5bVar2 = (a5b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                x4b x4bVar2 = arrayList3.get(i2);
                boolean z = x4bVar2.b;
                if ((z && a5bVar2.i) || (!a5bVar2.i && !z && x4bVar2.c == a5bVar2.j)) {
                    x4bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (x4bVar == null) {
                a5bVar2.k.K();
                arrayList2.remove(i);
                i--;
                a5bVar2.a = -1;
                r7.add(a5bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            x4b x4bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                a5b a5bVar3 = (a5b) arrayList2.get(i4);
                if (a5bVar3.i) {
                    if (x4bVar3.b) {
                        a5bVar = (a5b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!x4bVar3.b && a5bVar3.j == x4bVar3.c) {
                        a5bVar = (a5b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            a5bVar = zn2VarArr;
            if (a5bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    a5b a5bVar4 = (a5b) r7.get(i5);
                    if (a5bVar4.i) {
                        if (x4bVar3.b) {
                            a5bVar = (a5b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!x4bVar3.b && a5bVar4.j == x4bVar3.c) {
                            a5bVar = (a5b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (a5bVar != null) {
                    r7.remove(a5bVar);
                    a5bVar.k.I();
                    arrayList2.add(a5bVar);
                }
            }
            if (a5bVar == null) {
                a5bVar = new a5b(this, x4bVar3.b, x4bVar3.c);
                a5bVar.d.e(r8, 0.0f);
                arrayList2.add(a5bVar);
                a5bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            b5b b5bVar = a5bVar.w;
            c5b c5bVar = b5bVar.w;
            a5bVar.a = (arrayList3.size() - r8) - i3;
            long j = x4bVar3.d;
            Paint paint = a5bVar.h;
            a5bVar.o = new spb(l4b.T0("⭐️".concat(ve6.E(j, ',')), 0.85f, zn2VarArr), 12.0f, gl.o1("fonts/num.otf"));
            boolean z2 = b5bVar.c;
            int i6 = c5bVar.i1;
            if (z2) {
                int i7 = (int) j;
                a5bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(16.0f), new int[]{ej5.b(i6, i7, 4), ej5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                a5bVar.r = yn2.f(0.5f, ej5.b(i6, i7, 4), ej5.b(i6, i7, 3));
                paint.setShader(a5bVar.f);
            } else {
                paint.setShader(null);
                a5bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = a5bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(a5bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                a5bVar.v = i8;
                a5bVar.u = new spb(String.valueOf(i8), 10.0f, gl.o1("fonts/num.otf"));
                if (i8 > 0 && a5bVar.s == null) {
                    Drawable mutate = b5bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    a5bVar.s = mutate;
                    int i9 = a5bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = b5bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    a5bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.h5, c5bVar.h1), mode));
                }
            }
            if (x4bVar3.b) {
                a5bVar.b(this.w.u1);
            } else {
                boolean z3 = x4bVar3.a;
                if (!a5bVar.i && a5bVar.p != z3) {
                    a5bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ve6.M0(2131744697, null);
                    } else {
                        r2 = null;
                        s = bh3.s(a5bVar.j);
                    }
                    a5bVar.n = new spb(s, 12.0f, r2);
                    b5bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    zn2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            zn2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = ctb.v0(ctb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                a5b a5bVar = (a5b) arrayList.get(i);
                if (a5bVar != null && (drawable = a5bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        a5bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
