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
public final class aab extends View implements xxb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public z9b r;
    public zmc s;
    public final bab w;

    public aab(bab babVar, Context context, boolean z) {
        super(context);
        this.w = babVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, f73.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(eyb.u0(eyb.b5, babVar.h1));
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
            ((z9b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((z9b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((z9b) arrayList.get(i)).k.I();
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
                ((z9b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z9b z9bVar;
        zmc zmcVar;
        if (motionEvent.getAction() == 0) {
            z9b z9bVar2 = this.r;
            if (z9bVar2 != null) {
                z9bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((z9b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (z9b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            z9b z9bVar3 = this.r;
            if (z9bVar3 != null) {
                z9bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (z9bVar = this.r) != null && !z9bVar.p && z9bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (zmcVar = this.s) != null) {
                zmcVar.a(Long.valueOf(this.r.j));
            }
            z9b z9bVar4 = this.r;
            if (z9bVar4 != null) {
                z9bVar4.q.c(false);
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
                z9b z9bVar = (z9b) arrayList.get(i);
                if (z9bVar.i) {
                    z9bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(zmc zmcVar) {
        this.s = zmcVar;
    }

    public void setSenders(ArrayList<w9b> arrayList) {
        ArrayList arrayList2;
        ip2[] ip2VarArr;
        ?? r7;
        ?? r8;
        z9b z9bVar;
        ?? r2;
        String s;
        ArrayList<w9b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            ip2VarArr = null;
            w9b w9bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            z9b z9bVar2 = (z9b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                w9b w9bVar2 = arrayList3.get(i2);
                boolean z = w9bVar2.b;
                if ((z && z9bVar2.i) || (!z9bVar2.i && !z && w9bVar2.c == z9bVar2.j)) {
                    w9bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (w9bVar == null) {
                z9bVar2.k.K();
                arrayList2.remove(i);
                i--;
                z9bVar2.a = -1;
                r7.add(z9bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            w9b w9bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                z9b z9bVar3 = (z9b) arrayList2.get(i4);
                if (z9bVar3.i) {
                    if (w9bVar3.b) {
                        z9bVar = (z9b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!w9bVar3.b && z9bVar3.j == w9bVar3.c) {
                        z9bVar = (z9b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            z9bVar = ip2VarArr;
            if (z9bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    z9b z9bVar4 = (z9b) r7.get(i5);
                    if (z9bVar4.i) {
                        if (w9bVar3.b) {
                            z9bVar = (z9b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!w9bVar3.b && z9bVar4.j == w9bVar3.c) {
                            z9bVar = (z9b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (z9bVar != null) {
                    r7.remove(z9bVar);
                    z9bVar.k.I();
                    arrayList2.add(z9bVar);
                }
            }
            if (z9bVar == null) {
                z9bVar = new z9b(this, w9bVar3.b, w9bVar3.c);
                z9bVar.d.e(r8, 0.0f);
                arrayList2.add(z9bVar);
                z9bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            aab aabVar = z9bVar.w;
            bab babVar = aabVar.w;
            z9bVar.a = (arrayList3.size() - r8) - i3;
            long j = w9bVar3.d;
            Paint paint = z9bVar.h;
            z9bVar.o = new vub(k9b.V0("⭐️".concat(ii6.E(j, ',')), 0.85f, ip2VarArr), 12.0f, bm.q1("fonts/num.otf"));
            boolean z2 = aabVar.c;
            int i6 = babVar.i1;
            if (z2) {
                int i7 = (int) j;
                z9bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{om5.b(i6, i7, 4), om5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z9bVar.r = hp2.f(0.5f, om5.b(i6, i7, 4), om5.b(i6, i7, 3));
                paint.setShader(z9bVar.f);
            } else {
                paint.setShader(null);
                z9bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = z9bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(z9bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                z9bVar.v = i8;
                z9bVar.u = new vub(String.valueOf(i8), 10.0f, bm.q1("fonts/num.otf"));
                if (i8 > 0 && z9bVar.s == null) {
                    Drawable mutate = aabVar.getContext().getResources().getDrawable(2131231179).mutate();
                    z9bVar.s = mutate;
                    int i9 = z9bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = aabVar.getContext().getResources().getDrawable(2131231180).mutate();
                    z9bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(eyb.u0(eyb.b5, babVar.h1), mode));
                }
            }
            if (w9bVar3.b) {
                z9bVar.b(this.w.u1);
            } else {
                boolean z3 = w9bVar3.a;
                if (!z9bVar.i && z9bVar.p != z3) {
                    z9bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ii6.M0(2131744608, null);
                    } else {
                        r2 = null;
                        s = si3.s(z9bVar.j);
                    }
                    z9bVar.n = new vub(s, 12.0f, r2);
                    aabVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    ip2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            ip2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = eyb.u0(eyb.b5, this.w.h1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                z9b z9bVar = (z9b) arrayList.get(i);
                if (z9bVar != null && (drawable = z9bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        z9bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
