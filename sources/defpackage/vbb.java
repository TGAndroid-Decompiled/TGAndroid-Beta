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
public final class vbb extends View implements h0c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public ubb r;
    public cqc s;
    public final wbb w;

    public vbb(wbb wbbVar, Context context, boolean z) {
        super(context);
        this.w = wbbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, a73.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(p0c.u0(p0c.b5, wbbVar.h1));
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
            ((ubb) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ubb) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((ubb) arrayList.get(i)).k.H();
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
                ((ubb) arrayList.get(i)).k.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ubb ubbVar;
        cqc cqcVar;
        if (motionEvent.getAction() == 0) {
            ubb ubbVar2 = this.r;
            if (ubbVar2 != null) {
                ubbVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((ubb) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (ubb) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            ubb ubbVar3 = this.r;
            if (ubbVar3 != null) {
                ubbVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (ubbVar = this.r) != null && !ubbVar.p && ubbVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (cqcVar = this.s) != null) {
                cqcVar.a(Long.valueOf(this.r.j));
            }
            ubb ubbVar4 = this.r;
            if (ubbVar4 != null) {
                ubbVar4.q.c(false);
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
                ubb ubbVar = (ubb) arrayList.get(i);
                if (ubbVar.i) {
                    ubbVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(cqc cqcVar) {
        this.s = cqcVar;
    }

    public void setSenders(ArrayList<rbb> arrayList) {
        ArrayList arrayList2;
        gp2[] gp2VarArr;
        ?? r7;
        ?? r8;
        ubb ubbVar;
        ?? r2;
        String s;
        ArrayList<rbb> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            gp2VarArr = null;
            rbb rbbVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            ubb ubbVar2 = (ubb) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                rbb rbbVar2 = arrayList3.get(i2);
                boolean z = rbbVar2.b;
                if ((z && ubbVar2.i) || (!ubbVar2.i && !z && rbbVar2.c == ubbVar2.j)) {
                    rbbVar = arrayList3.get(i2);
                    break;
                }
            }
            if (rbbVar == null) {
                ubbVar2.k.J();
                arrayList2.remove(i);
                i--;
                ubbVar2.a = -1;
                r7.add(ubbVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            rbb rbbVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ubb ubbVar3 = (ubb) arrayList2.get(i4);
                if (ubbVar3.i) {
                    if (rbbVar3.b) {
                        ubbVar = (ubb) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!rbbVar3.b && ubbVar3.j == rbbVar3.c) {
                        ubbVar = (ubb) arrayList2.get(i4);
                        break;
                    }
                }
            }
            ubbVar = gp2VarArr;
            if (ubbVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    ubb ubbVar4 = (ubb) r7.get(i5);
                    if (ubbVar4.i) {
                        if (rbbVar3.b) {
                            ubbVar = (ubb) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!rbbVar3.b && ubbVar4.j == rbbVar3.c) {
                            ubbVar = (ubb) r7.get(i5);
                            break;
                        }
                    }
                }
                if (ubbVar != null) {
                    r7.remove(ubbVar);
                    ubbVar.k.H();
                    arrayList2.add(ubbVar);
                }
            }
            if (ubbVar == null) {
                ubbVar = new ubb(this, rbbVar3.b, rbbVar3.c);
                ubbVar.d.f(r8, 0.0f);
                arrayList2.add(ubbVar);
                ubbVar.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            vbb vbbVar = ubbVar.w;
            wbb wbbVar = vbbVar.w;
            ubbVar.a = (arrayList3.size() - r8) - i3;
            long j = rbbVar3.d;
            Paint paint = ubbVar.h;
            ubbVar.o = new dxb(fbb.V0("⭐️".concat(wi6.E(j, ',')), 0.85f, gp2VarArr), 12.0f, bm.r1("fonts/num.otf"));
            boolean z2 = vbbVar.c;
            int i6 = wbbVar.i1;
            if (z2) {
                int i7 = (int) j;
                ubbVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{bn5.b(i6, i7, 4), bn5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                ubbVar.r = fp2.f(0.5f, bn5.b(i6, i7, 4), bn5.b(i6, i7, 3));
                paint.setShader(ubbVar.f);
            } else {
                paint.setShader(null);
                ubbVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = ubbVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(ubbVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                ubbVar.v = i8;
                ubbVar.u = new dxb(String.valueOf(i8), 10.0f, bm.r1("fonts/num.otf"));
                if (i8 > 0 && ubbVar.s == null) {
                    Drawable mutate = vbbVar.getContext().getResources().getDrawable(2131231179).mutate();
                    ubbVar.s = mutate;
                    int i9 = ubbVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = vbbVar.getContext().getResources().getDrawable(2131231180).mutate();
                    ubbVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.b5, wbbVar.h1), mode));
                }
            }
            if (rbbVar3.b) {
                ubbVar.b(this.w.u1);
            } else {
                boolean z3 = rbbVar3.a;
                if (!ubbVar.i && ubbVar.p != z3) {
                    ubbVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = wi6.M0(2131744529, null);
                    } else {
                        r2 = null;
                        s = qi3.s(ubbVar.j);
                    }
                    ubbVar.n = new dxb(s, 12.0f, r2);
                    vbbVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    gp2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            gp2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = p0c.u0(p0c.b5, this.w.h1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                ubb ubbVar = (ubb) arrayList.get(i);
                if (ubbVar != null && (drawable = ubbVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        ubbVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
