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
public final class v5b extends View implements ptb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final um h;
    public float n;
    public u5b r;
    public qic s;
    public final w5b w;

    public v5b(w5b w5bVar, Context context, boolean z) {
        super(context);
        this.w = w5bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new um(this, 0L, 320L, k63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pl.M(3.0f));
        paint.setColor(wtb.v0(wtb.h5, w5bVar.h1));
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
            ((u5b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((u5b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((u5b) arrayList.get(i)).k.I();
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
                ((u5b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u5b u5bVar;
        qic qicVar;
        if (motionEvent.getAction() == 0) {
            u5b u5bVar2 = this.r;
            if (u5bVar2 != null) {
                u5bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((u5b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (u5b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            u5b u5bVar3 = this.r;
            if (u5bVar3 != null) {
                u5bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (u5bVar = this.r) != null && !u5bVar.p && u5bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (qicVar = this.s) != null) {
                qicVar.a(Long.valueOf(this.r.j));
            }
            u5b u5bVar4 = this.r;
            if (u5bVar4 != null) {
                u5bVar4.q.c(false);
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
                u5b u5bVar = (u5b) arrayList.get(i);
                if (u5bVar.i) {
                    u5bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(qic qicVar) {
        this.s = qicVar;
    }

    public void setSenders(ArrayList<r5b> arrayList) {
        ArrayList arrayList2;
        no2[] no2VarArr;
        ?? r7;
        ?? r8;
        u5b u5bVar;
        ?? r2;
        String s;
        ArrayList<r5b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            no2VarArr = null;
            r5b r5bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            u5b u5bVar2 = (u5b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                r5b r5bVar2 = arrayList3.get(i2);
                boolean z = r5bVar2.b;
                if ((z && u5bVar2.i) || (!u5bVar2.i && !z && r5bVar2.c == u5bVar2.j)) {
                    r5bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (r5bVar == null) {
                u5bVar2.k.K();
                arrayList2.remove(i);
                i--;
                u5bVar2.a = -1;
                r7.add(u5bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            r5b r5bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                u5b u5bVar3 = (u5b) arrayList2.get(i4);
                if (u5bVar3.i) {
                    if (r5bVar3.b) {
                        u5bVar = (u5b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!r5bVar3.b && u5bVar3.j == r5bVar3.c) {
                        u5bVar = (u5b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            u5bVar = no2VarArr;
            if (u5bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    u5b u5bVar4 = (u5b) r7.get(i5);
                    if (u5bVar4.i) {
                        if (r5bVar3.b) {
                            u5bVar = (u5b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!r5bVar3.b && u5bVar4.j == r5bVar3.c) {
                            u5bVar = (u5b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (u5bVar != null) {
                    r7.remove(u5bVar);
                    u5bVar.k.I();
                    arrayList2.add(u5bVar);
                }
            }
            if (u5bVar == null) {
                u5bVar = new u5b(this, r5bVar3.b, r5bVar3.c);
                u5bVar.d.e(r8, 0.0f);
                arrayList2.add(u5bVar);
                u5bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            v5b v5bVar = u5bVar.w;
            w5b w5bVar = v5bVar.w;
            u5bVar.a = (arrayList3.size() - r8) - i3;
            long j = r5bVar3.d;
            Paint paint = u5bVar.h;
            u5bVar.o = new nqb(f5b.U0("⭐️".concat(qf6.E(j, ',')), 0.85f, no2VarArr), 12.0f, pl.p1("fonts/num.otf"));
            boolean z2 = v5bVar.c;
            int i6 = w5bVar.i1;
            if (z2) {
                int i7 = (int) j;
                u5bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(16.0f), new int[]{zj5.b(i6, i7, 4), zj5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                u5bVar.r = mo2.f(0.5f, zj5.b(i6, i7, 4), zj5.b(i6, i7, 3));
                paint.setShader(u5bVar.f);
            } else {
                paint.setShader(null);
                u5bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = u5bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(u5bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                u5bVar.v = i8;
                u5bVar.u = new nqb(String.valueOf(i8), 10.0f, pl.p1("fonts/num.otf"));
                if (i8 > 0 && u5bVar.s == null) {
                    Drawable mutate = v5bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    u5bVar.s = mutate;
                    int i9 = u5bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = v5bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    u5bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.h5, w5bVar.h1), mode));
                }
            }
            if (r5bVar3.b) {
                u5bVar.b(this.w.u1);
            } else {
                boolean z3 = r5bVar3.a;
                if (!u5bVar.i && u5bVar.p != z3) {
                    u5bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = qf6.M0(2131744688, null);
                    } else {
                        r2 = null;
                        s = vh3.s(u5bVar.j);
                    }
                    u5bVar.n = new nqb(s, 12.0f, r2);
                    v5bVar.invalidate();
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
            int v0 = wtb.v0(wtb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                u5b u5bVar = (u5b) arrayList.get(i);
                if (u5bVar != null && (drawable = u5bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        u5bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
