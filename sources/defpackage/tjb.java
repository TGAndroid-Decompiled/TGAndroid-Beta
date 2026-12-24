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
public final class tjb extends View implements e8c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final io h;
    public float n;
    public sjb r;
    public kyc s;
    public final ujb w;

    public tjb(ujb ujbVar, Context context, boolean z) {
        super(context);
        this.w = ujbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new io(this, 0L, 320L, m93.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(3.0f));
        paint.setColor(l8c.u0(l8c.b5, ujbVar.k1));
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
            ((sjb) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((sjb) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((sjb) arrayList.get(i)).k.H();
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
                ((sjb) arrayList.get(i)).k.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sjb sjbVar;
        kyc kycVar;
        if (motionEvent.getAction() == 0) {
            sjb sjbVar2 = this.r;
            if (sjbVar2 != null) {
                sjbVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((sjb) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (sjb) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            sjb sjbVar3 = this.r;
            if (sjbVar3 != null) {
                sjbVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (sjbVar = this.r) != null && !sjbVar.p && sjbVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (kycVar = this.s) != null) {
                kycVar.a(Long.valueOf(this.r.j));
            }
            sjb sjbVar4 = this.r;
            if (sjbVar4 != null) {
                sjbVar4.q.c(false);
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
                sjb sjbVar = (sjb) arrayList.get(i);
                if (sjbVar.i) {
                    sjbVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(kyc kycVar) {
        this.s = kycVar;
    }

    public void setSenders(ArrayList<pjb> arrayList) {
        ArrayList arrayList2;
        pr2[] pr2VarArr;
        ?? r7;
        ?? r8;
        sjb sjbVar;
        ?? r2;
        String s;
        ArrayList<pjb> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            pr2VarArr = null;
            pjb pjbVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            sjb sjbVar2 = (sjb) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                pjb pjbVar2 = arrayList3.get(i2);
                boolean z = pjbVar2.b;
                if ((z && sjbVar2.i) || (!sjbVar2.i && !z && pjbVar2.c == sjbVar2.j)) {
                    pjbVar = arrayList3.get(i2);
                    break;
                }
            }
            if (pjbVar == null) {
                sjbVar2.k.J();
                arrayList2.remove(i);
                i--;
                sjbVar2.a = -1;
                r7.add(sjbVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            pjb pjbVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                sjb sjbVar3 = (sjb) arrayList2.get(i4);
                if (sjbVar3.i) {
                    if (pjbVar3.b) {
                        sjbVar = (sjb) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!pjbVar3.b && sjbVar3.j == pjbVar3.c) {
                        sjbVar = (sjb) arrayList2.get(i4);
                        break;
                    }
                }
            }
            sjbVar = pr2VarArr;
            if (sjbVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    sjb sjbVar4 = (sjb) r7.get(i5);
                    if (sjbVar4.i) {
                        if (pjbVar3.b) {
                            sjbVar = (sjb) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!pjbVar3.b && sjbVar4.j == pjbVar3.c) {
                            sjbVar = (sjb) r7.get(i5);
                            break;
                        }
                    }
                }
                if (sjbVar != null) {
                    r7.remove(sjbVar);
                    sjbVar.k.H();
                    arrayList2.add(sjbVar);
                }
            }
            if (sjbVar == null) {
                sjbVar = new sjb(this, pjbVar3.b, pjbVar3.c);
                sjbVar.d.f(r8, 0.0f);
                arrayList2.add(sjbVar);
                sjbVar.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            tjb tjbVar = sjbVar.w;
            ujb ujbVar = tjbVar.w;
            sjbVar.a = (arrayList3.size() - r8) - i3;
            long j = pjbVar3.d;
            Paint paint = sjbVar.h;
            sjbVar.o = new z4c(djb.c1("⭐️".concat(xo6.E(j, ',')), 0.85f, pr2VarArr), 12.0f, cn.r1("fonts/num.otf"));
            boolean z2 = tjbVar.c;
            int i6 = ujbVar.l1;
            if (z2) {
                int i7 = (int) j;
                sjbVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(16.0f), new int[]{ps5.b(i6, i7, 4), ps5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                sjbVar.r = or2.f(0.5f, ps5.b(i6, i7, 4), ps5.b(i6, i7, 3));
                paint.setShader(sjbVar.f);
            } else {
                paint.setShader(null);
                sjbVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = sjbVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(sjbVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                sjbVar.v = i8;
                sjbVar.u = new z4c(String.valueOf(i8), 10.0f, cn.r1("fonts/num.otf"));
                if (i8 > 0 && sjbVar.s == null) {
                    Drawable mutate = tjbVar.getContext().getResources().getDrawable(2131231180).mutate();
                    sjbVar.s = mutate;
                    int i9 = sjbVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = tjbVar.getContext().getResources().getDrawable(2131231181).mutate();
                    sjbVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.b5, ujbVar.k1), mode));
                }
            }
            if (pjbVar3.b) {
                sjbVar.b(this.w.x1);
            } else {
                boolean z3 = pjbVar3.a;
                if (!sjbVar.i && sjbVar.p != z3) {
                    sjbVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = xo6.M0(2131744498, null);
                    } else {
                        r2 = null;
                        s = km3.s(sjbVar.j);
                    }
                    sjbVar.n = new z4c(s, 12.0f, r2);
                    tjbVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    pr2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            pr2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = l8c.u0(l8c.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                sjb sjbVar = (sjb) arrayList.get(i);
                if (sjbVar != null && (drawable = sjbVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        sjbVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
