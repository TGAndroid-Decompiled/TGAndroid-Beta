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
public final class j7b extends View implements evb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final um h;
    public float n;
    public i7b r;
    public fkc s;
    public final k7b w;

    public j7b(k7b k7bVar, Context context, boolean z) {
        super(context);
        this.w = k7bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new um(this, 0L, 320L, j63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pl.M(3.0f));
        paint.setColor(lvb.v0(lvb.h5, k7bVar.h1));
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
            ((i7b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((i7b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((i7b) arrayList.get(i)).k.I();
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
                ((i7b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i7b i7bVar;
        fkc fkcVar;
        if (motionEvent.getAction() == 0) {
            i7b i7bVar2 = this.r;
            if (i7bVar2 != null) {
                i7bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((i7b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (i7b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            i7b i7bVar3 = this.r;
            if (i7bVar3 != null) {
                i7bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (i7bVar = this.r) != null && !i7bVar.p && i7bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (fkcVar = this.s) != null) {
                fkcVar.a(Long.valueOf(this.r.j));
            }
            i7b i7bVar4 = this.r;
            if (i7bVar4 != null) {
                i7bVar4.q.c(false);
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
                i7b i7bVar = (i7b) arrayList.get(i);
                if (i7bVar.i) {
                    i7bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(fkc fkcVar) {
        this.s = fkcVar;
    }

    public void setSenders(ArrayList<f7b> arrayList) {
        ArrayList arrayList2;
        no2[] no2VarArr;
        ?? r7;
        ?? r8;
        i7b i7bVar;
        ?? r2;
        String s;
        ArrayList<f7b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            no2VarArr = null;
            f7b f7bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            i7b i7bVar2 = (i7b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                f7b f7bVar2 = arrayList3.get(i2);
                boolean z = f7bVar2.b;
                if ((z && i7bVar2.i) || (!i7bVar2.i && !z && f7bVar2.c == i7bVar2.j)) {
                    f7bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (f7bVar == null) {
                i7bVar2.k.K();
                arrayList2.remove(i);
                i--;
                i7bVar2.a = -1;
                r7.add(i7bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            f7b f7bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                i7b i7bVar3 = (i7b) arrayList2.get(i4);
                if (i7bVar3.i) {
                    if (f7bVar3.b) {
                        i7bVar = (i7b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!f7bVar3.b && i7bVar3.j == f7bVar3.c) {
                        i7bVar = (i7b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            i7bVar = no2VarArr;
            if (i7bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    i7b i7bVar4 = (i7b) r7.get(i5);
                    if (i7bVar4.i) {
                        if (f7bVar3.b) {
                            i7bVar = (i7b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!f7bVar3.b && i7bVar4.j == f7bVar3.c) {
                            i7bVar = (i7b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (i7bVar != null) {
                    r7.remove(i7bVar);
                    i7bVar.k.I();
                    arrayList2.add(i7bVar);
                }
            }
            if (i7bVar == null) {
                i7bVar = new i7b(this, f7bVar3.b, f7bVar3.c);
                i7bVar.d.e(r8, 0.0f);
                arrayList2.add(i7bVar);
                i7bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            j7b j7bVar = i7bVar.w;
            k7b k7bVar = j7bVar.w;
            i7bVar.a = (arrayList3.size() - r8) - i3;
            long j = f7bVar3.d;
            Paint paint = i7bVar.h;
            i7bVar.o = new asb(t6b.U0("⭐️".concat(ag6.E(j, ',')), 0.85f, no2VarArr), 12.0f, pl.p1("fonts/num.otf"));
            boolean z2 = j7bVar.c;
            int i6 = k7bVar.i1;
            if (z2) {
                int i7 = (int) j;
                i7bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(16.0f), new int[]{hk5.b(i6, i7, 4), hk5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                i7bVar.r = mo2.f(0.5f, hk5.b(i6, i7, 4), hk5.b(i6, i7, 3));
                paint.setShader(i7bVar.f);
            } else {
                paint.setShader(null);
                i7bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = i7bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(i7bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                i7bVar.v = i8;
                i7bVar.u = new asb(String.valueOf(i8), 10.0f, pl.p1("fonts/num.otf"));
                if (i8 > 0 && i7bVar.s == null) {
                    Drawable mutate = j7bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    i7bVar.s = mutate;
                    int i9 = i7bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = j7bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    i7bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.h5, k7bVar.h1), mode));
                }
            }
            if (f7bVar3.b) {
                i7bVar.b(this.w.u1);
            } else {
                boolean z3 = f7bVar3.a;
                if (!i7bVar.i && i7bVar.p != z3) {
                    i7bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ag6.M0(2131744646, null);
                    } else {
                        r2 = null;
                        s = uh3.s(i7bVar.j);
                    }
                    i7bVar.n = new asb(s, 12.0f, r2);
                    j7bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    no2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            no2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = lvb.v0(lvb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                i7b i7bVar = (i7b) arrayList.get(i);
                if (i7bVar != null && (drawable = i7bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        i7bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
