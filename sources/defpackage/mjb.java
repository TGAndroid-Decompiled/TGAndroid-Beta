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
public final class mjb extends View implements hrd {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final go h;
    public float n;
    public ljb r;
    public qhe s;
    public final njb w;

    public mjb(njb njbVar, Context context, boolean z) {
        super(context);
        this.w = njbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new go(this, 0L, 320L, d93.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(an.M(3.0f));
        paint.setColor(ord.u0(ord.b5, njbVar.k1));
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
            ((ljb) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ljb) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((ljb) arrayList.get(i)).k.H();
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
                ((ljb) arrayList.get(i)).k.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ljb ljbVar;
        qhe qheVar;
        if (motionEvent.getAction() == 0) {
            ljb ljbVar2 = this.r;
            if (ljbVar2 != null) {
                ljbVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((ljb) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (ljb) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            ljb ljbVar3 = this.r;
            if (ljbVar3 != null) {
                ljbVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (ljbVar = this.r) != null && !ljbVar.p && ljbVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (qheVar = this.s) != null) {
                qheVar.a(Long.valueOf(this.r.j));
            }
            ljb ljbVar4 = this.r;
            if (ljbVar4 != null) {
                ljbVar4.q.c(false);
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
                ljb ljbVar = (ljb) arrayList.get(i);
                if (ljbVar.i) {
                    ljbVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(qhe qheVar) {
        this.s = qheVar;
    }

    public void setSenders(ArrayList<ijb> arrayList) {
        ArrayList arrayList2;
        hr2[] hr2VarArr;
        ?? r7;
        ?? r8;
        ljb ljbVar;
        ?? r2;
        String s;
        ArrayList<ijb> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            hr2VarArr = null;
            ijb ijbVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            ljb ljbVar2 = (ljb) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ijb ijbVar2 = arrayList3.get(i2);
                boolean z = ijbVar2.b;
                if ((z && ljbVar2.i) || (!ljbVar2.i && !z && ijbVar2.c == ljbVar2.j)) {
                    ijbVar = arrayList3.get(i2);
                    break;
                }
            }
            if (ijbVar == null) {
                ljbVar2.k.J();
                arrayList2.remove(i);
                i--;
                ljbVar2.a = -1;
                r7.add(ljbVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            ijb ijbVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ljb ljbVar3 = (ljb) arrayList2.get(i4);
                if (ljbVar3.i) {
                    if (ijbVar3.b) {
                        ljbVar = (ljb) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!ijbVar3.b && ljbVar3.j == ijbVar3.c) {
                        ljbVar = (ljb) arrayList2.get(i4);
                        break;
                    }
                }
            }
            ljbVar = hr2VarArr;
            if (ljbVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    ljb ljbVar4 = (ljb) r7.get(i5);
                    if (ljbVar4.i) {
                        if (ijbVar3.b) {
                            ljbVar = (ljb) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!ijbVar3.b && ljbVar4.j == ijbVar3.c) {
                            ljbVar = (ljb) r7.get(i5);
                            break;
                        }
                    }
                }
                if (ljbVar != null) {
                    r7.remove(ljbVar);
                    ljbVar.k.H();
                    arrayList2.add(ljbVar);
                }
            }
            if (ljbVar == null) {
                ljbVar = new ljb(this, ijbVar3.b, ijbVar3.c);
                ljbVar.d.f(r8, 0.0f);
                arrayList2.add(ljbVar);
                ljbVar.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            mjb mjbVar = ljbVar.w;
            njb njbVar = mjbVar.w;
            ljbVar.a = (arrayList3.size() - r8) - i3;
            long j = ijbVar3.d;
            Paint paint = ljbVar.h;
            ljbVar.o = new eod(wib.c1("⭐️".concat(qo6.E(j, ',')), 0.85f, hr2VarArr), 12.0f, an.r1("fonts/num.otf"));
            boolean z2 = mjbVar.c;
            int i6 = njbVar.l1;
            if (z2) {
                int i7 = (int) j;
                ljbVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(16.0f), new int[]{gs5.b(i6, i7, 4), gs5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                ljbVar.r = gr2.f(0.5f, gs5.b(i6, i7, 4), gs5.b(i6, i7, 3));
                paint.setShader(ljbVar.f);
            } else {
                paint.setShader(null);
                ljbVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = ljbVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(ljbVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                ljbVar.v = i8;
                ljbVar.u = new eod(String.valueOf(i8), 10.0f, an.r1("fonts/num.otf"));
                if (i8 > 0 && ljbVar.s == null) {
                    Drawable mutate = mjbVar.getContext().getResources().getDrawable(2131231180).mutate();
                    ljbVar.s = mutate;
                    int i9 = ljbVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = mjbVar.getContext().getResources().getDrawable(2131231181).mutate();
                    ljbVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.b5, njbVar.k1), mode));
                }
            }
            if (ijbVar3.b) {
                ljbVar.b(this.w.x1);
            } else {
                boolean z3 = ijbVar3.a;
                if (!ljbVar.i && ljbVar.p != z3) {
                    ljbVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = qo6.M0(2131744501, null);
                    } else {
                        r2 = null;
                        s = dm3.s(ljbVar.j);
                    }
                    ljbVar.n = new eod(s, 12.0f, r2);
                    mjbVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    hr2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            hr2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = ord.u0(ord.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                ljb ljbVar = (ljb) arrayList.get(i);
                if (ljbVar != null && (drawable = ljbVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        ljbVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
