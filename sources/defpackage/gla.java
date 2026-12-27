package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class gla extends ScrollView implements hrd {
    public final go H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public final krd a;
    public final n7 b;
    public final int c;
    public final fla d;
    public final ArrayList e;
    public cp5 f;
    public boolean h;
    public qhe n;
    public int r;
    public final go s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public gla(Context context, krd krdVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        d93 d93Var = d93.h;
        this.s = new go(this, 0L, 300L, d93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new go(this, 0L, 300L, d93Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = krdVar;
        setVerticalScrollBarEnabled(false);
        int v0 = ord.v0(null, ord.X5, false);
        this.r = v0;
        an.z3(this, v0);
        fla flaVar = new fla(this, context);
        this.d = flaVar;
        addView(flaVar, tzg.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        qsd.l(n7Var, 34, ord.Gi, krdVar);
        qsd.X(n7Var, ord.A6, krdVar);
        int i2 = ord.Hi;
        qsd.l(n7Var, 30, i2, krdVar);
        qsd.l(n7Var, 36, i2, krdVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        flaVar.addView(n7Var);
        n7Var.setHintText(qo6.M0(2131745398, null));
        this.c = (int) n7Var.getPaint().measureText(qo6.M0(2131745398, null));
        n7Var.addTextChangedListener(new is6(this, (byte) 16));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (!this.e.contains(view)) {
            return;
        }
        cp5 cp5Var = (cp5) view;
        if (cp5Var.H) {
            this.f = null;
            fla flaVar = this.d;
            gla glaVar = (gla) flaVar.n;
            glaVar.L = true;
            glaVar.e.remove(cp5Var);
            cp5Var.setOnClickListener(null);
            flaVar.c();
            flaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            flaVar.b = animatorSet;
            animatorSet.addListener(new ah8((Object) flaVar, (Object) cp5Var, (byte) 17));
            ArrayList arrayList = flaVar.h;
            arrayList.clear();
            arrayList.add(cp5Var);
            ArrayList arrayList2 = flaVar.d;
            arrayList2.clear();
            flaVar.e.clear();
            arrayList2.add(cp5Var);
            ArrayList arrayList3 = flaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(cp5Var, View.ALPHA, 1.0f, 0.0f));
            flaVar.requestLayout();
            hashSet.remove(Long.valueOf(cp5Var.getUid()));
            runnable.run();
            return;
        }
        cp5 cp5Var2 = this.f;
        if (cp5Var2 != null) {
            cp5Var2.a();
            this.f = null;
        }
        this.f = cp5Var;
        cp5Var.b();
    }

    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        Object O0;
        kq7 kq7Var;
        TLRPC.TL_help_country tL_help_country;
        ArrayList arrayList3 = arrayList;
        kq7 w1 = kq7.w1(mfe.w0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            cp5 cp5Var = (cp5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(cp5Var.getUid()))) {
                arrayList4.add(cp5Var);
            }
            i2++;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    if (((cp5) arrayList2.get(i3)).getUid() == longValue) {
                        kq7Var = w1;
                        break;
                    }
                    i3++;
                } else {
                    if (longValue >= 0) {
                        O0 = w1.b2(l);
                    } else {
                        O0 = w1.O0(Long.valueOf(-longValue));
                    }
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country2 = (TLRPC.TL_help_country) obj;
                            kq7Var = w1;
                            if (tL_help_country2.default_name.hashCode() == longValue) {
                                tL_help_country = tL_help_country2;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                w1 = kq7Var;
                            }
                        }
                    }
                    kq7Var = w1;
                    tL_help_country = O0;
                    if (tL_help_country != null) {
                        cp5 cp5Var2 = new cp5(getContext(), tL_help_country, null, true, this.a);
                        cp5Var2.setOnClickListener(new l75(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(cp5Var2);
                    }
                }
            }
            arrayList3 = arrayList;
            w1 = kq7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            fla flaVar = this.d;
            ArrayList arrayList6 = flaVar.e;
            ArrayList arrayList7 = flaVar.d;
            ArrayList arrayList8 = flaVar.f;
            gla glaVar = (gla) flaVar.n;
            glaVar.L = true;
            ArrayList arrayList9 = glaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = flaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((cp5) arrayList4.get(i5)).setOnClickListener(null);
            }
            flaVar.c();
            if (z) {
                flaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                flaVar.b = animatorSet;
                animatorSet.addListener(new ela(flaVar, arrayList4, (byte) 0));
                arrayList8.clear();
                arrayList7.clear();
                arrayList6.clear();
                int i6 = 0;
                while (true) {
                    int size2 = arrayList4.size();
                    property = View.ALPHA;
                    property2 = View.SCALE_Y;
                    property3 = View.SCALE_X;
                    if (i6 >= size2) {
                        break;
                    }
                    cp5 cp5Var3 = (cp5) arrayList4.get(i6);
                    arrayList6.add(cp5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(cp5Var3, property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(cp5Var3, property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(cp5Var3, property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    cp5 cp5Var4 = (cp5) arrayList5.get(i7);
                    arrayList7.add(cp5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(cp5Var4, property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(cp5Var4, property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(cp5Var4, property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    flaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                flaVar.b = null;
                i = 0;
                flaVar.c = false;
                glaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                flaVar.addView((View) arrayList5.get(i9));
            }
            flaVar.requestLayout();
        }
        this.b.setOnKeyListener(new dla(this, hashSet, runnable));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), an.M(8.0f) + scrollY, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - an.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - an.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = de9.v(20.0f, this.M, rect.top);
        rect.bottom = de9.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        fla flaVar = this.d;
        if (flaVar != null) {
            flaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(qhe qheVar) {
        this.n = qheVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ord.v0(null, ord.X5, false);
            int i = this.r;
            if (i != 0 && v0 != i) {
                this.r = v0;
                an.z3(this, v0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
