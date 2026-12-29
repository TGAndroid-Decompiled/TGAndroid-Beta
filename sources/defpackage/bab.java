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
public final class bab extends View implements rle {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final sn h;
    public float n;
    public aab r;
    public ubf s;
    public final cab w;

    public bab(cab cabVar, Context context, boolean z) {
        super(context);
        this.w = cabVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new sn(this, 0L, 320L, i63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(nm.M(3.0f));
        paint.setColor(yle.u0(yle.b5, cabVar.k1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.d;
        this.n = this.h.f(false, arrayList.size());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                break;
            }
            ((aab) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((aab) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((aab) arrayList.get(i)).k.H();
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
                ((aab) arrayList.get(i)).k.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aab aabVar;
        ubf ubfVar;
        if (motionEvent.getAction() == 0) {
            aab aabVar2 = this.r;
            if (aabVar2 != null) {
                aabVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((aab) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (aab) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            aab aabVar3 = this.r;
            if (aabVar3 != null) {
                aabVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (aabVar = this.r) != null && !aabVar.p && aabVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (ubfVar = this.s) != null) {
                ubfVar.a(Long.valueOf(this.r.j));
            }
            aab aabVar4 = this.r;
            if (aabVar4 != null) {
                aabVar4.q.c(false);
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
                aab aabVar = (aab) arrayList.get(i);
                if (aabVar.i) {
                    aabVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(ubf ubfVar) {
        this.s = ubfVar;
    }

    public void setSenders(ArrayList<x9b> arrayList) {
        ArrayList arrayList2;
        to2[] to2VarArr;
        ?? r7;
        ?? r8;
        aab aabVar;
        ?? r2;
        String s;
        ArrayList<x9b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            to2VarArr = null;
            x9b x9bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            aab aabVar2 = (aab) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                x9b x9bVar2 = arrayList3.get(i2);
                boolean z = x9bVar2.b;
                if ((z && aabVar2.i) || (!aabVar2.i && !z && x9bVar2.c == aabVar2.j)) {
                    x9bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (x9bVar == null) {
                aabVar2.k.J();
                arrayList2.remove(i);
                i--;
                aabVar2.a = -1;
                r7.add(aabVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            x9b x9bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                aab aabVar3 = (aab) arrayList2.get(i4);
                if (aabVar3.i) {
                    if (x9bVar3.b) {
                        aabVar = (aab) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!x9bVar3.b && aabVar3.j == x9bVar3.c) {
                        aabVar = (aab) arrayList2.get(i4);
                        break;
                    }
                }
            }
            aabVar = to2VarArr;
            if (aabVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    aab aabVar4 = (aab) r7.get(i5);
                    if (aabVar4.i) {
                        if (x9bVar3.b) {
                            aabVar = (aab) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!x9bVar3.b && aabVar4.j == x9bVar3.c) {
                            aabVar = (aab) r7.get(i5);
                            break;
                        }
                    }
                }
                if (aabVar != null) {
                    r7.remove(aabVar);
                    aabVar.k.H();
                    arrayList2.add(aabVar);
                }
            }
            if (aabVar == null) {
                aabVar = new aab(this, x9bVar3.b, x9bVar3.c);
                aabVar.d.f(r8, 0.0f);
                arrayList2.add(aabVar);
                aabVar.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            bab babVar = aabVar.w;
            cab cabVar = babVar.w;
            aabVar.a = (arrayList3.size() - r8) - i3;
            long j = x9bVar3.d;
            Paint paint = aabVar.h;
            aabVar.o = new mie(l9b.c1("⭐️".concat(fj6.E(j, ',')), 0.85f, to2VarArr), 12.0f, nm.r1("fonts/num.otf"));
            boolean z2 = babVar.c;
            int i6 = cabVar.l1;
            if (z2) {
                int i7 = (int) j;
                aabVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(16.0f), new int[]{tm5.b(i6, i7, 4), tm5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                aabVar.r = so2.f(0.5f, tm5.b(i6, i7, 4), tm5.b(i6, i7, 3));
                paint.setShader(aabVar.f);
            } else {
                paint.setShader(null);
                aabVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = aabVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(aabVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                aabVar.v = i8;
                aabVar.u = new mie(String.valueOf(i8), 10.0f, nm.r1("fonts/num.otf"));
                if (i8 > 0 && aabVar.s == null) {
                    Drawable mutate = babVar.getContext().getResources().getDrawable(2131231180).mutate();
                    aabVar.s = mutate;
                    int i9 = aabVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = babVar.getContext().getResources().getDrawable(2131231181).mutate();
                    aabVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.b5, cabVar.k1), mode));
                }
            }
            if (x9bVar3.b) {
                aabVar.b(this.w.x1);
            } else {
                boolean z3 = x9bVar3.a;
                if (!aabVar.i && aabVar.p != z3) {
                    aabVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = fj6.M0(2131744468, null);
                    } else {
                        r2 = null;
                        s = gj3.s(aabVar.j);
                    }
                    aabVar.n = new mie(s, 12.0f, r2);
                    babVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    to2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            to2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = yle.u0(yle.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                aab aabVar = (aab) arrayList.get(i);
                if (aabVar != null && (drawable = aabVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        aabVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
