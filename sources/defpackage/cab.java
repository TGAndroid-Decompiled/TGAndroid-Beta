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
public final class cab extends View implements zxb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public bab r;
    public cnc s;
    public final dab w;

    public cab(dab dabVar, Context context, boolean z) {
        super(context);
        this.w = dabVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, f73.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(gyb.u0(gyb.b5, dabVar.h1));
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
            ((bab) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((bab) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((bab) arrayList.get(i)).k.I();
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
                ((bab) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bab babVar;
        cnc cncVar;
        if (motionEvent.getAction() == 0) {
            bab babVar2 = this.r;
            if (babVar2 != null) {
                babVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((bab) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (bab) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            bab babVar3 = this.r;
            if (babVar3 != null) {
                babVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (babVar = this.r) != null && !babVar.p && babVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (cncVar = this.s) != null) {
                cncVar.a(Long.valueOf(this.r.j));
            }
            bab babVar4 = this.r;
            if (babVar4 != null) {
                babVar4.q.c(false);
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
                bab babVar = (bab) arrayList.get(i);
                if (babVar.i) {
                    babVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(cnc cncVar) {
        this.s = cncVar;
    }

    public void setSenders(ArrayList<y9b> arrayList) {
        ArrayList arrayList2;
        ip2[] ip2VarArr;
        ?? r7;
        ?? r8;
        bab babVar;
        ?? r2;
        String s;
        ArrayList<y9b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            ip2VarArr = null;
            y9b y9bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            bab babVar2 = (bab) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                y9b y9bVar2 = arrayList3.get(i2);
                boolean z = y9bVar2.b;
                if ((z && babVar2.i) || (!babVar2.i && !z && y9bVar2.c == babVar2.j)) {
                    y9bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (y9bVar == null) {
                babVar2.k.K();
                arrayList2.remove(i);
                i--;
                babVar2.a = -1;
                r7.add(babVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            y9b y9bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                bab babVar3 = (bab) arrayList2.get(i4);
                if (babVar3.i) {
                    if (y9bVar3.b) {
                        babVar = (bab) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!y9bVar3.b && babVar3.j == y9bVar3.c) {
                        babVar = (bab) arrayList2.get(i4);
                        break;
                    }
                }
            }
            babVar = ip2VarArr;
            if (babVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    bab babVar4 = (bab) r7.get(i5);
                    if (babVar4.i) {
                        if (y9bVar3.b) {
                            babVar = (bab) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!y9bVar3.b && babVar4.j == y9bVar3.c) {
                            babVar = (bab) r7.get(i5);
                            break;
                        }
                    }
                }
                if (babVar != null) {
                    r7.remove(babVar);
                    babVar.k.I();
                    arrayList2.add(babVar);
                }
            }
            if (babVar == null) {
                babVar = new bab(this, y9bVar3.b, y9bVar3.c);
                babVar.d.e(r8, 0.0f);
                arrayList2.add(babVar);
                babVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            cab cabVar = babVar.w;
            dab dabVar = cabVar.w;
            babVar.a = (arrayList3.size() - r8) - i3;
            long j = y9bVar3.d;
            Paint paint = babVar.h;
            babVar.o = new xub(m9b.V0("⭐️".concat(ki6.E(j, ',')), 0.85f, ip2VarArr), 12.0f, bm.q1("fonts/num.otf"));
            boolean z2 = cabVar.c;
            int i6 = dabVar.i1;
            if (z2) {
                int i7 = (int) j;
                babVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{qm5.b(i6, i7, 4), qm5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                babVar.r = hp2.f(0.5f, qm5.b(i6, i7, 4), qm5.b(i6, i7, 3));
                paint.setShader(babVar.f);
            } else {
                paint.setShader(null);
                babVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = babVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(babVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                babVar.v = i8;
                babVar.u = new xub(String.valueOf(i8), 10.0f, bm.q1("fonts/num.otf"));
                if (i8 > 0 && babVar.s == null) {
                    Drawable mutate = cabVar.getContext().getResources().getDrawable(2131231179).mutate();
                    babVar.s = mutate;
                    int i9 = babVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = cabVar.getContext().getResources().getDrawable(2131231180).mutate();
                    babVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.b5, dabVar.h1), mode));
                }
            }
            if (y9bVar3.b) {
                babVar.b(this.w.u1);
            } else {
                boolean z3 = y9bVar3.a;
                if (!babVar.i && babVar.p != z3) {
                    babVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ki6.M0(2131744608, null);
                    } else {
                        r2 = null;
                        s = si3.s(babVar.j);
                    }
                    babVar.n = new xub(s, 12.0f, r2);
                    cabVar.invalidate();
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
            int u0 = gyb.u0(gyb.b5, this.w.h1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                bab babVar = (bab) arrayList.get(i);
                if (babVar != null && (drawable = babVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        babVar.t.setColorFilter(porterDuffColorFilter);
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
