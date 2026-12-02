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
public final class c5b extends View implements xsb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final lm h;
    public float n;
    public b5b r;
    public vhc s;
    public final d5b w;

    public c5b(d5b d5bVar, Context context, boolean z) {
        super(context);
        this.w = d5bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new lm(this, 0L, 320L, q53.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(3.0f));
        paint.setColor(etb.v0(etb.h5, d5bVar.h1));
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
            ((b5b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((b5b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((b5b) arrayList.get(i)).k.I();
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
                ((b5b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b5b b5bVar;
        vhc vhcVar;
        if (motionEvent.getAction() == 0) {
            b5b b5bVar2 = this.r;
            if (b5bVar2 != null) {
                b5bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((b5b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (b5b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            b5b b5bVar3 = this.r;
            if (b5bVar3 != null) {
                b5bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (b5bVar = this.r) != null && !b5bVar.p && b5bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (vhcVar = this.s) != null) {
                vhcVar.a(Long.valueOf(this.r.j));
            }
            b5b b5bVar4 = this.r;
            if (b5bVar4 != null) {
                b5bVar4.q.c(false);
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
                b5b b5bVar = (b5b) arrayList.get(i);
                if (b5bVar.i) {
                    b5bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(vhc vhcVar) {
        this.s = vhcVar;
    }

    public void setSenders(ArrayList<y4b> arrayList) {
        ArrayList arrayList2;
        zn2[] zn2VarArr;
        ?? r7;
        ?? r8;
        b5b b5bVar;
        ?? r2;
        String s;
        ArrayList<y4b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            zn2VarArr = null;
            y4b y4bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            b5b b5bVar2 = (b5b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                y4b y4bVar2 = arrayList3.get(i2);
                boolean z = y4bVar2.b;
                if ((z && b5bVar2.i) || (!b5bVar2.i && !z && y4bVar2.c == b5bVar2.j)) {
                    y4bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (y4bVar == null) {
                b5bVar2.k.K();
                arrayList2.remove(i);
                i--;
                b5bVar2.a = -1;
                r7.add(b5bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            y4b y4bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                b5b b5bVar3 = (b5b) arrayList2.get(i4);
                if (b5bVar3.i) {
                    if (y4bVar3.b) {
                        b5bVar = (b5b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!y4bVar3.b && b5bVar3.j == y4bVar3.c) {
                        b5bVar = (b5b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            b5bVar = zn2VarArr;
            if (b5bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    b5b b5bVar4 = (b5b) r7.get(i5);
                    if (b5bVar4.i) {
                        if (y4bVar3.b) {
                            b5bVar = (b5b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!y4bVar3.b && b5bVar4.j == y4bVar3.c) {
                            b5bVar = (b5b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (b5bVar != null) {
                    r7.remove(b5bVar);
                    b5bVar.k.I();
                    arrayList2.add(b5bVar);
                }
            }
            if (b5bVar == null) {
                b5bVar = new b5b(this, y4bVar3.b, y4bVar3.c);
                b5bVar.d.e(r8, 0.0f);
                arrayList2.add(b5bVar);
                b5bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            c5b c5bVar = b5bVar.w;
            d5b d5bVar = c5bVar.w;
            b5bVar.a = (arrayList3.size() - r8) - i3;
            long j = y4bVar3.d;
            Paint paint = b5bVar.h;
            b5bVar.o = new upb(m4b.U0("⭐️".concat(ue6.E(j, ',')), 0.85f, zn2VarArr), 12.0f, gl.o1("fonts/num.otf"));
            boolean z2 = c5bVar.c;
            int i6 = d5bVar.i1;
            if (z2) {
                int i7 = (int) j;
                b5bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(16.0f), new int[]{dj5.b(i6, i7, 4), dj5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                b5bVar.r = yn2.f(0.5f, dj5.b(i6, i7, 4), dj5.b(i6, i7, 3));
                paint.setShader(b5bVar.f);
            } else {
                paint.setShader(null);
                b5bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = b5bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(b5bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                b5bVar.v = i8;
                b5bVar.u = new upb(String.valueOf(i8), 10.0f, gl.o1("fonts/num.otf"));
                if (i8 > 0 && b5bVar.s == null) {
                    Drawable mutate = c5bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    b5bVar.s = mutate;
                    int i9 = b5bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = c5bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    b5bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.h5, d5bVar.h1), mode));
                }
            }
            if (y4bVar3.b) {
                b5bVar.b(this.w.u1);
            } else {
                boolean z3 = y4bVar3.a;
                if (!b5bVar.i && b5bVar.p != z3) {
                    b5bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ue6.M0(2131744692, null);
                    } else {
                        r2 = null;
                        s = bh3.s(b5bVar.j);
                    }
                    b5bVar.n = new upb(s, 12.0f, r2);
                    c5bVar.invalidate();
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
            int v0 = etb.v0(etb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                b5b b5bVar = (b5b) arrayList.get(i);
                if (b5bVar != null && (drawable = b5bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        b5bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
