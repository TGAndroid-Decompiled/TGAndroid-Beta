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
public final class i8b extends View implements tie {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final sn h;
    public float n;
    public h8b r;
    public d8f s;
    public final j8b w;

    public i8b(j8b j8bVar, Context context, boolean z) {
        super(context);
        this.w = j8bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new sn(this, 0L, 320L, h63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(nm.M(3.0f));
        paint.setColor(aje.u0(aje.b5, j8bVar.k1));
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
            ((h8b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((h8b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((h8b) arrayList.get(i)).k.H();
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
                ((h8b) arrayList.get(i)).k.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h8b h8bVar;
        d8f d8fVar;
        if (motionEvent.getAction() == 0) {
            h8b h8bVar2 = this.r;
            if (h8bVar2 != null) {
                h8bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((h8b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (h8b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            h8b h8bVar3 = this.r;
            if (h8bVar3 != null) {
                h8bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (h8bVar = this.r) != null && !h8bVar.p && h8bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (d8fVar = this.s) != null) {
                d8fVar.a(Long.valueOf(this.r.j));
            }
            h8b h8bVar4 = this.r;
            if (h8bVar4 != null) {
                h8bVar4.q.c(false);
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
                h8b h8bVar = (h8b) arrayList.get(i);
                if (h8bVar.i) {
                    h8bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(d8f d8fVar) {
        this.s = d8fVar;
    }

    public void setSenders(ArrayList<e8b> arrayList) {
        ArrayList arrayList2;
        so2[] so2VarArr;
        ?? r7;
        ?? r8;
        h8b h8bVar;
        ?? r2;
        String s;
        ArrayList<e8b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            so2VarArr = null;
            e8b e8bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            h8b h8bVar2 = (h8b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                e8b e8bVar2 = arrayList3.get(i2);
                boolean z = e8bVar2.b;
                if ((z && h8bVar2.i) || (!h8bVar2.i && !z && e8bVar2.c == h8bVar2.j)) {
                    e8bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (e8bVar == null) {
                h8bVar2.k.J();
                arrayList2.remove(i);
                i--;
                h8bVar2.a = -1;
                r7.add(h8bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            e8b e8bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                h8b h8bVar3 = (h8b) arrayList2.get(i4);
                if (h8bVar3.i) {
                    if (e8bVar3.b) {
                        h8bVar = (h8b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!e8bVar3.b && h8bVar3.j == e8bVar3.c) {
                        h8bVar = (h8b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            h8bVar = so2VarArr;
            if (h8bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    h8b h8bVar4 = (h8b) r7.get(i5);
                    if (h8bVar4.i) {
                        if (e8bVar3.b) {
                            h8bVar = (h8b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!e8bVar3.b && h8bVar4.j == e8bVar3.c) {
                            h8bVar = (h8b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (h8bVar != null) {
                    r7.remove(h8bVar);
                    h8bVar.k.H();
                    arrayList2.add(h8bVar);
                }
            }
            if (h8bVar == null) {
                h8bVar = new h8b(this, e8bVar3.b, e8bVar3.c);
                h8bVar.d.f(r8, 0.0f);
                arrayList2.add(h8bVar);
                h8bVar.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            i8b i8bVar = h8bVar.w;
            j8b j8bVar = i8bVar.w;
            h8bVar.a = (arrayList3.size() - r8) - i3;
            long j = e8bVar3.d;
            Paint paint = h8bVar.h;
            h8bVar.o = new qfe(s7b.c1("⭐️".concat(ki6.E(j, ',')), 0.85f, so2VarArr), 12.0f, nm.r1("fonts/num.otf"));
            boolean z2 = i8bVar.c;
            int i6 = j8bVar.l1;
            if (z2) {
                int i7 = (int) j;
                h8bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(16.0f), new int[]{rm5.b(i6, i7, 4), rm5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                h8bVar.r = ro2.f(0.5f, rm5.b(i6, i7, 4), rm5.b(i6, i7, 3));
                paint.setShader(h8bVar.f);
            } else {
                paint.setShader(null);
                h8bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = h8bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(h8bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                h8bVar.v = i8;
                h8bVar.u = new qfe(String.valueOf(i8), 10.0f, nm.r1("fonts/num.otf"));
                if (i8 > 0 && h8bVar.s == null) {
                    Drawable mutate = i8bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    h8bVar.s = mutate;
                    int i9 = h8bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = i8bVar.getContext().getResources().getDrawable(2131231181).mutate();
                    h8bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.b5, j8bVar.k1), mode));
                }
            }
            if (e8bVar3.b) {
                h8bVar.b(this.w.x1);
            } else {
                boolean z3 = e8bVar3.a;
                if (!h8bVar.i && h8bVar.p != z3) {
                    h8bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ki6.M0(2131744501, null);
                    } else {
                        r2 = null;
                        s = fj3.s(h8bVar.j);
                    }
                    h8bVar.n = new qfe(s, 12.0f, r2);
                    i8bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    so2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            so2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = aje.u0(aje.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                h8b h8bVar = (h8b) arrayList.get(i);
                if (h8bVar != null && (drawable = h8bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        h8bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
