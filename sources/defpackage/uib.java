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
public final class uib extends View implements w6c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final io h;
    public float n;
    public tib r;
    public cxc s;
    public final vib w;

    public uib(vib vibVar, Context context, boolean z) {
        super(context);
        this.w = vibVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new io(this, 0L, 320L, k93.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(3.0f));
        paint.setColor(d7c.u0(d7c.b5, vibVar.k1));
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
            ((tib) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((tib) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((tib) arrayList.get(i)).k.H();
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
                ((tib) arrayList.get(i)).k.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tib tibVar;
        cxc cxcVar;
        if (motionEvent.getAction() == 0) {
            tib tibVar2 = this.r;
            if (tibVar2 != null) {
                tibVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((tib) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (tib) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            tib tibVar3 = this.r;
            if (tibVar3 != null) {
                tibVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (tibVar = this.r) != null && !tibVar.p && tibVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (cxcVar = this.s) != null) {
                cxcVar.a(Long.valueOf(this.r.j));
            }
            tib tibVar4 = this.r;
            if (tibVar4 != null) {
                tibVar4.q.c(false);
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
                tib tibVar = (tib) arrayList.get(i);
                if (tibVar.i) {
                    tibVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(cxc cxcVar) {
        this.s = cxcVar;
    }

    public void setSenders(ArrayList<qib> arrayList) {
        ArrayList arrayList2;
        nr2[] nr2VarArr;
        ?? r7;
        ?? r8;
        tib tibVar;
        ?? r2;
        String s;
        ArrayList<qib> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            nr2VarArr = null;
            qib qibVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            tib tibVar2 = (tib) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                qib qibVar2 = arrayList3.get(i2);
                boolean z = qibVar2.b;
                if ((z && tibVar2.i) || (!tibVar2.i && !z && qibVar2.c == tibVar2.j)) {
                    qibVar = arrayList3.get(i2);
                    break;
                }
            }
            if (qibVar == null) {
                tibVar2.k.J();
                arrayList2.remove(i);
                i--;
                tibVar2.a = -1;
                r7.add(tibVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            qib qibVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                tib tibVar3 = (tib) arrayList2.get(i4);
                if (tibVar3.i) {
                    if (qibVar3.b) {
                        tibVar = (tib) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!qibVar3.b && tibVar3.j == qibVar3.c) {
                        tibVar = (tib) arrayList2.get(i4);
                        break;
                    }
                }
            }
            tibVar = nr2VarArr;
            if (tibVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    tib tibVar4 = (tib) r7.get(i5);
                    if (tibVar4.i) {
                        if (qibVar3.b) {
                            tibVar = (tib) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!qibVar3.b && tibVar4.j == qibVar3.c) {
                            tibVar = (tib) r7.get(i5);
                            break;
                        }
                    }
                }
                if (tibVar != null) {
                    r7.remove(tibVar);
                    tibVar.k.H();
                    arrayList2.add(tibVar);
                }
            }
            if (tibVar == null) {
                tibVar = new tib(this, qibVar3.b, qibVar3.c);
                tibVar.d.f(r8, 0.0f);
                arrayList2.add(tibVar);
                tibVar.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            uib uibVar = tibVar.w;
            vib vibVar = uibVar.w;
            tibVar.a = (arrayList3.size() - r8) - i3;
            long j = qibVar3.d;
            Paint paint = tibVar.h;
            tibVar.o = new t3c(eib.c1("⭐️".concat(uo6.E(j, ',')), 0.85f, nr2VarArr), 12.0f, cn.r1("fonts/num.otf"));
            boolean z2 = uibVar.c;
            int i6 = vibVar.l1;
            if (z2) {
                int i7 = (int) j;
                tibVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(16.0f), new int[]{ls5.b(i6, i7, 4), ls5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                tibVar.r = mr2.f(0.5f, ls5.b(i6, i7, 4), ls5.b(i6, i7, 3));
                paint.setShader(tibVar.f);
            } else {
                paint.setShader(null);
                tibVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = tibVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(tibVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                tibVar.v = i8;
                tibVar.u = new t3c(String.valueOf(i8), 10.0f, cn.r1("fonts/num.otf"));
                if (i8 > 0 && tibVar.s == null) {
                    Drawable mutate = uibVar.getContext().getResources().getDrawable(2131231180).mutate();
                    tibVar.s = mutate;
                    int i9 = tibVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = uibVar.getContext().getResources().getDrawable(2131231181).mutate();
                    tibVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.b5, vibVar.k1), mode));
                }
            }
            if (qibVar3.b) {
                tibVar.b(this.w.x1);
            } else {
                boolean z3 = qibVar3.a;
                if (!tibVar.i && tibVar.p != z3) {
                    tibVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = uo6.M0(2131744501, null);
                    } else {
                        r2 = null;
                        s = im3.s(tibVar.j);
                    }
                    tibVar.n = new t3c(s, 12.0f, r2);
                    uibVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    nr2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            nr2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = d7c.u0(d7c.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                tib tibVar = (tib) arrayList.get(i);
                if (tibVar != null && (drawable = tibVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        tibVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
