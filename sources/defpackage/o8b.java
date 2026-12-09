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
public final class o8b extends View implements fwb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public n8b r;
    public glc s;
    public final p8b w;

    public o8b(p8b p8bVar, Context context, boolean z) {
        super(context);
        this.w = p8bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, t63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(nwb.w0(nwb.h5, p8bVar.h1));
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
            ((n8b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((n8b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((n8b) arrayList.get(i)).k.I();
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
                ((n8b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        n8b n8bVar;
        glc glcVar;
        if (motionEvent.getAction() == 0) {
            n8b n8bVar2 = this.r;
            if (n8bVar2 != null) {
                n8bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((n8b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (n8b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            n8b n8bVar3 = this.r;
            if (n8bVar3 != null) {
                n8bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (n8bVar = this.r) != null && !n8bVar.p && n8bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (glcVar = this.s) != null) {
                glcVar.a(Long.valueOf(this.r.j));
            }
            n8b n8bVar4 = this.r;
            if (n8bVar4 != null) {
                n8bVar4.q.c(false);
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
                n8b n8bVar = (n8b) arrayList.get(i);
                if (n8bVar.i) {
                    n8bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(glc glcVar) {
        this.s = glcVar;
    }

    public void setSenders(ArrayList<k8b> arrayList) {
        ArrayList arrayList2;
        wo2[] wo2VarArr;
        ?? r7;
        ?? r8;
        n8b n8bVar;
        ?? r2;
        String s;
        ArrayList<k8b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            wo2VarArr = null;
            k8b k8bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            n8b n8bVar2 = (n8b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                k8b k8bVar2 = arrayList3.get(i2);
                boolean z = k8bVar2.b;
                if ((z && n8bVar2.i) || (!n8bVar2.i && !z && k8bVar2.c == n8bVar2.j)) {
                    k8bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (k8bVar == null) {
                n8bVar2.k.K();
                arrayList2.remove(i);
                i--;
                n8bVar2.a = -1;
                r7.add(n8bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            k8b k8bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                n8b n8bVar3 = (n8b) arrayList2.get(i4);
                if (n8bVar3.i) {
                    if (k8bVar3.b) {
                        n8bVar = (n8b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!k8bVar3.b && n8bVar3.j == k8bVar3.c) {
                        n8bVar = (n8b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            n8bVar = wo2VarArr;
            if (n8bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    n8b n8bVar4 = (n8b) r7.get(i5);
                    if (n8bVar4.i) {
                        if (k8bVar3.b) {
                            n8bVar = (n8b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!k8bVar3.b && n8bVar4.j == k8bVar3.c) {
                            n8bVar = (n8b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (n8bVar != null) {
                    r7.remove(n8bVar);
                    n8bVar.k.I();
                    arrayList2.add(n8bVar);
                }
            }
            if (n8bVar == null) {
                n8bVar = new n8b(this, k8bVar3.b, k8bVar3.c);
                n8bVar.d.e(r8, 0.0f);
                arrayList2.add(n8bVar);
                n8bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            o8b o8bVar = n8bVar.w;
            p8b p8bVar = o8bVar.w;
            n8bVar.a = (arrayList3.size() - r8) - i3;
            long j = k8bVar3.d;
            Paint paint = n8bVar.h;
            n8bVar.o = new dtb(y7b.U0("⭐️".concat(kh6.E(j, ',')), 0.85f, wo2VarArr), 12.0f, bm.q1("fonts/num.otf"));
            boolean z2 = o8bVar.c;
            int i6 = p8bVar.i1;
            if (z2) {
                int i7 = (int) j;
                n8bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{rl5.b(i6, i7, 4), rl5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                n8bVar.r = vo2.f(0.5f, rl5.b(i6, i7, 4), rl5.b(i6, i7, 3));
                paint.setShader(n8bVar.f);
            } else {
                paint.setShader(null);
                n8bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = n8bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(n8bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                n8bVar.v = i8;
                n8bVar.u = new dtb(String.valueOf(i8), 10.0f, bm.q1("fonts/num.otf"));
                if (i8 > 0 && n8bVar.s == null) {
                    Drawable mutate = o8bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    n8bVar.s = mutate;
                    int i9 = n8bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = o8bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    n8bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.h5, p8bVar.h1), mode));
                }
            }
            if (k8bVar3.b) {
                n8bVar.b(this.w.u1);
            } else {
                boolean z3 = k8bVar3.a;
                if (!n8bVar.i && n8bVar.p != z3) {
                    n8bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = kh6.M0(2131744638, null);
                    } else {
                        r2 = null;
                        s = gi3.s(n8bVar.j);
                    }
                    n8bVar.n = new dtb(s, 12.0f, r2);
                    o8bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    wo2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            wo2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int w0 = nwb.w0(nwb.h5, this.w.h1);
            this.f.setColor(w0);
            if (this.a == null || w0 != this.b) {
                this.b = w0;
                this.a = new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                n8b n8bVar = (n8b) arrayList.get(i);
                if (n8bVar != null && (drawable = n8bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        n8bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
