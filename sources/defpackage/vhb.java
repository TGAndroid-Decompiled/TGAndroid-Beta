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
public final class vhb extends View implements c6c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final hn h;
    public float n;
    public uhb r;
    public yvc s;
    public final whb w;

    public vhb(whb whbVar, Context context, boolean z) {
        super(context);
        this.w = whbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new hn(this, 0L, 320L, i83.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cm.M(3.0f));
        paint.setColor(j6c.u0(j6c.b5, whbVar.k1));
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
            ((uhb) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((uhb) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((uhb) arrayList.get(i)).k.H();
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
                ((uhb) arrayList.get(i)).k.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uhb uhbVar;
        yvc yvcVar;
        if (motionEvent.getAction() == 0) {
            uhb uhbVar2 = this.r;
            if (uhbVar2 != null) {
                uhbVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((uhb) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (uhb) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            uhb uhbVar3 = this.r;
            if (uhbVar3 != null) {
                uhbVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (uhbVar = this.r) != null && !uhbVar.p && uhbVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (yvcVar = this.s) != null) {
                yvcVar.a(Long.valueOf(this.r.j));
            }
            uhb uhbVar4 = this.r;
            if (uhbVar4 != null) {
                uhbVar4.q.c(false);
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
                uhb uhbVar = (uhb) arrayList.get(i);
                if (uhbVar.i) {
                    uhbVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(yvc yvcVar) {
        this.s = yvcVar;
    }

    public void setSenders(ArrayList<rhb> arrayList) {
        ArrayList arrayList2;
        mq2[] mq2VarArr;
        ?? r7;
        ?? r8;
        uhb uhbVar;
        ?? r2;
        String s;
        ArrayList<rhb> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            mq2VarArr = null;
            rhb rhbVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            uhb uhbVar2 = (uhb) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                rhb rhbVar2 = arrayList3.get(i2);
                boolean z = rhbVar2.b;
                if ((z && uhbVar2.i) || (!uhbVar2.i && !z && rhbVar2.c == uhbVar2.j)) {
                    rhbVar = arrayList3.get(i2);
                    break;
                }
            }
            if (rhbVar == null) {
                uhbVar2.k.J();
                arrayList2.remove(i);
                i--;
                uhbVar2.a = -1;
                r7.add(uhbVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            rhb rhbVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                uhb uhbVar3 = (uhb) arrayList2.get(i4);
                if (uhbVar3.i) {
                    if (rhbVar3.b) {
                        uhbVar = (uhb) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!rhbVar3.b && uhbVar3.j == rhbVar3.c) {
                        uhbVar = (uhb) arrayList2.get(i4);
                        break;
                    }
                }
            }
            uhbVar = mq2VarArr;
            if (uhbVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    uhb uhbVar4 = (uhb) r7.get(i5);
                    if (uhbVar4.i) {
                        if (rhbVar3.b) {
                            uhbVar = (uhb) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!rhbVar3.b && uhbVar4.j == rhbVar3.c) {
                            uhbVar = (uhb) r7.get(i5);
                            break;
                        }
                    }
                }
                if (uhbVar != null) {
                    r7.remove(uhbVar);
                    uhbVar.k.H();
                    arrayList2.add(uhbVar);
                }
            }
            if (uhbVar == null) {
                uhbVar = new uhb(this, rhbVar3.b, rhbVar3.c);
                uhbVar.d.e(r8, 0.0f);
                arrayList2.add(uhbVar);
                uhbVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            vhb vhbVar = uhbVar.w;
            whb whbVar = vhbVar.w;
            uhbVar.a = (arrayList3.size() - r8) - i3;
            long j = rhbVar3.d;
            Paint paint = uhbVar.h;
            uhbVar.o = new y2c(fhb.c1("⭐️".concat(on6.E(j, ',')), 0.85f, mq2VarArr), 12.0f, cm.q1("fonts/num.otf"));
            boolean z2 = vhbVar.c;
            int i6 = whbVar.l1;
            if (z2) {
                int i7 = (int) j;
                uhbVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(16.0f), new int[]{ir5.b(i6, i7, 4), ir5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                uhbVar.r = lq2.f(0.5f, ir5.b(i6, i7, 4), ir5.b(i6, i7, 3));
                paint.setShader(uhbVar.f);
            } else {
                paint.setShader(null);
                uhbVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = uhbVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(uhbVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                uhbVar.v = i8;
                uhbVar.u = new y2c(String.valueOf(i8), 10.0f, cm.q1("fonts/num.otf"));
                if (i8 > 0 && uhbVar.s == null) {
                    Drawable mutate = vhbVar.getContext().getResources().getDrawable(2131231179).mutate();
                    uhbVar.s = mutate;
                    int i9 = uhbVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = vhbVar.getContext().getResources().getDrawable(2131231180).mutate();
                    uhbVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.b5, whbVar.k1), mode));
                }
            }
            if (rhbVar3.b) {
                uhbVar.b(this.w.x1);
            } else {
                boolean z3 = rhbVar3.a;
                if (!uhbVar.i && uhbVar.p != z3) {
                    uhbVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = on6.M0(2131744572, null);
                    } else {
                        r2 = null;
                        s = gl3.s(uhbVar.j);
                    }
                    uhbVar.n = new y2c(s, 12.0f, r2);
                    vhbVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    mq2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            mq2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = j6c.u0(j6c.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                uhb uhbVar = (uhb) arrayList.get(i);
                if (uhbVar != null && (drawable = uhbVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        uhbVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
