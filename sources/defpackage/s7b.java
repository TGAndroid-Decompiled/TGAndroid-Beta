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
public final class s7b extends View implements kvb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final zm h;
    public float n;
    public r7b r;
    public mkc s;
    public final t7b w;

    public s7b(t7b t7bVar, Context context, boolean z) {
        super(context);
        this.w = t7bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new zm(this, 0L, 320L, n63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ul.M(3.0f));
        paint.setColor(svb.w0(svb.h5, t7bVar.h1));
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
            ((r7b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((r7b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((r7b) arrayList.get(i)).k.I();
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
                ((r7b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        r7b r7bVar;
        mkc mkcVar;
        if (motionEvent.getAction() == 0) {
            r7b r7bVar2 = this.r;
            if (r7bVar2 != null) {
                r7bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((r7b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (r7b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            r7b r7bVar3 = this.r;
            if (r7bVar3 != null) {
                r7bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (r7bVar = this.r) != null && !r7bVar.p && r7bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (mkcVar = this.s) != null) {
                mkcVar.a(Long.valueOf(this.r.j));
            }
            r7b r7bVar4 = this.r;
            if (r7bVar4 != null) {
                r7bVar4.q.c(false);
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
                r7b r7bVar = (r7b) arrayList.get(i);
                if (r7bVar.i) {
                    r7bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(mkc mkcVar) {
        this.s = mkcVar;
    }

    public void setSenders(ArrayList<o7b> arrayList) {
        ArrayList arrayList2;
        ro2[] ro2VarArr;
        ?? r7;
        ?? r8;
        r7b r7bVar;
        ?? r2;
        String s;
        ArrayList<o7b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            ro2VarArr = null;
            o7b o7bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            r7b r7bVar2 = (r7b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                o7b o7bVar2 = arrayList3.get(i2);
                boolean z = o7bVar2.b;
                if ((z && r7bVar2.i) || (!r7bVar2.i && !z && o7bVar2.c == r7bVar2.j)) {
                    o7bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (o7bVar == null) {
                r7bVar2.k.K();
                arrayList2.remove(i);
                i--;
                r7bVar2.a = -1;
                r7.add(r7bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            o7b o7bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                r7b r7bVar3 = (r7b) arrayList2.get(i4);
                if (r7bVar3.i) {
                    if (o7bVar3.b) {
                        r7bVar = (r7b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!o7bVar3.b && r7bVar3.j == o7bVar3.c) {
                        r7bVar = (r7b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r7bVar = ro2VarArr;
            if (r7bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    r7b r7bVar4 = (r7b) r7.get(i5);
                    if (r7bVar4.i) {
                        if (o7bVar3.b) {
                            r7bVar = (r7b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!o7bVar3.b && r7bVar4.j == o7bVar3.c) {
                            r7bVar = (r7b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (r7bVar != null) {
                    r7.remove(r7bVar);
                    r7bVar.k.I();
                    arrayList2.add(r7bVar);
                }
            }
            if (r7bVar == null) {
                r7bVar = new r7b(this, o7bVar3.b, o7bVar3.c);
                r7bVar.d.e(r8, 0.0f);
                arrayList2.add(r7bVar);
                r7bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            s7b s7bVar = r7bVar.w;
            t7b t7bVar = s7bVar.w;
            r7bVar.a = (arrayList3.size() - r8) - i3;
            long j = o7bVar3.d;
            Paint paint = r7bVar.h;
            r7bVar.o = new hsb(c7b.U0("⭐️".concat(fg6.E(j, ',')), 0.85f, ro2VarArr), 12.0f, ul.p1("fonts/num.otf"));
            boolean z2 = s7bVar.c;
            int i6 = t7bVar.i1;
            if (z2) {
                int i7 = (int) j;
                r7bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(16.0f), new int[]{nk5.b(i6, i7, 4), nk5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r7bVar.r = qo2.f(0.5f, nk5.b(i6, i7, 4), nk5.b(i6, i7, 3));
                paint.setShader(r7bVar.f);
            } else {
                paint.setShader(null);
                r7bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = r7bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(r7bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                r7bVar.v = i8;
                r7bVar.u = new hsb(String.valueOf(i8), 10.0f, ul.p1("fonts/num.otf"));
                if (i8 > 0 && r7bVar.s == null) {
                    Drawable mutate = s7bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    r7bVar.s = mutate;
                    int i9 = r7bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = s7bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    r7bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.h5, t7bVar.h1), mode));
                }
            }
            if (o7bVar3.b) {
                r7bVar.b(this.w.u1);
            } else {
                boolean z3 = o7bVar3.a;
                if (!r7bVar.i && r7bVar.p != z3) {
                    r7bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = fg6.M0(2131744647, null);
                    } else {
                        r2 = null;
                        s = ai3.s(r7bVar.j);
                    }
                    r7bVar.n = new hsb(s, 12.0f, r2);
                    s7bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    ro2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            ro2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int w0 = svb.w0(svb.h5, this.w.h1);
            this.f.setColor(w0);
            if (this.a == null || w0 != this.b) {
                this.b = w0;
                this.a = new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                r7b r7bVar = (r7b) arrayList.get(i);
                if (r7bVar != null && (drawable = r7bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        r7bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
