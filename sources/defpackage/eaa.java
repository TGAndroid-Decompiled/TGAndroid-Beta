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
public abstract class eaa extends ScrollView implements kvb {
    public final zm E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final nvb a;
    public final n7 b;
    public final int c;
    public final daa d;
    public final ArrayList e;
    public ih5 f;
    public boolean h;
    public mkc n;
    public int r;
    public final zm s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public eaa(Context context, nvb nvbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        n63 n63Var = n63.h;
        this.s = new zm(this, 0L, 300L, n63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new zm(this, 0L, 300L, n63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = nvbVar;
        setVerticalScrollBarEnabled(false);
        int x0 = svb.x0(null, svb.d6, false);
        this.r = x0;
        ul.w3(this, x0);
        daa daaVar = new daa(this, context);
        this.d = daaVar;
        addView(daaVar, n0f.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        qwb.l(n7Var, 34, svb.Mi, nvbVar);
        qwb.X(n7Var, svb.G6, nvbVar);
        int i2 = svb.Ni;
        qwb.l(n7Var, 30, i2, nvbVar);
        qwb.l(n7Var, 36, i2, nvbVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        daaVar.addView(n7Var);
        n7Var.setHintText(fg6.M0(2131745509, null));
        this.c = (int) n7Var.getPaint().measureText(fg6.M0(2131745509, null));
        n7Var.addTextChangedListener(new fm6(this, (byte) 12));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (!this.e.contains(view)) {
            return;
        }
        ih5 ih5Var = (ih5) view;
        if (ih5Var.E) {
            this.f = null;
            daa daaVar = this.d;
            eaa eaaVar = (eaa) daaVar.n;
            eaaVar.I = true;
            eaaVar.e.remove(ih5Var);
            ih5Var.setOnClickListener(null);
            daaVar.c();
            daaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            daaVar.b = animatorSet;
            animatorSet.addListener(new li8((Object) daaVar, (Object) ih5Var, (byte) 16));
            ArrayList arrayList = daaVar.h;
            arrayList.clear();
            arrayList.add(ih5Var);
            ArrayList arrayList2 = daaVar.d;
            arrayList2.clear();
            daaVar.e.clear();
            arrayList2.add(ih5Var);
            ArrayList arrayList3 = daaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 1.0f, 0.0f));
            daaVar.requestLayout();
            hashSet.remove(Long.valueOf(ih5Var.getUid()));
            runnable.run();
            return;
        }
        ih5 ih5Var2 = this.f;
        if (ih5Var2 != null) {
            ih5Var2.a();
            this.f = null;
        }
        this.f = ih5Var;
        ih5Var.b();
    }

    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        qh7 qh7Var;
        TLRPC.TL_help_country tL_help_country;
        ArrayList arrayList3 = arrayList;
        qh7 s1 = qh7.s1(uic.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ih5 ih5Var = (ih5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(ih5Var.getUid()))) {
                arrayList4.add(ih5Var);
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
                    if (((ih5) arrayList2.get(i3)).getUid() == longValue) {
                        qh7Var = s1;
                        break;
                    }
                    i3++;
                } else {
                    if (longValue >= 0) {
                        M0 = s1.X1(l);
                    } else {
                        M0 = s1.M0(Long.valueOf(-longValue));
                    }
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country2 = (TLRPC.TL_help_country) obj;
                            qh7Var = s1;
                            if (tL_help_country2.default_name.hashCode() == longValue) {
                                tL_help_country = tL_help_country2;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = qh7Var;
                            }
                        }
                    }
                    qh7Var = s1;
                    tL_help_country = M0;
                    if (tL_help_country != null) {
                        ih5 ih5Var2 = new ih5(getContext(), tL_help_country, null, true, this.a);
                        ih5Var2.setOnClickListener(new j05(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(ih5Var2);
                    }
                }
            }
            arrayList3 = arrayList;
            s1 = qh7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            daa daaVar = this.d;
            ArrayList arrayList6 = daaVar.e;
            ArrayList arrayList7 = daaVar.d;
            ArrayList arrayList8 = daaVar.f;
            eaa eaaVar = (eaa) daaVar.n;
            eaaVar.I = true;
            ArrayList arrayList9 = eaaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = daaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((ih5) arrayList4.get(i5)).setOnClickListener(null);
            }
            daaVar.c();
            if (z) {
                daaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                daaVar.b = animatorSet;
                animatorSet.addListener(new caa(daaVar, arrayList4, (byte) 0));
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
                    ih5 ih5Var3 = (ih5) arrayList4.get(i6);
                    arrayList6.add(ih5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(ih5Var3, property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ih5Var3, property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ih5Var3, property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    ih5 ih5Var4 = (ih5) arrayList5.get(i7);
                    arrayList7.add(ih5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(ih5Var4, property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ih5Var4, property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ih5Var4, property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    daaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                daaVar.b = null;
                i = 0;
                daaVar.c = false;
                eaaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                daaVar.addView((View) arrayList5.get(i9));
            }
            daaVar.requestLayout();
        }
        this.b.setOnKeyListener(new baa(this, hashSet, runnable));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), ul.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - ul.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - ul.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = to9.w(20.0f, this.J, rect.top);
        rect.bottom = to9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        daa daaVar = this.d;
        if (daaVar != null) {
            daaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(mkc mkcVar) {
        this.n = mkcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = svb.x0(null, svb.d6, false);
            int i = this.r;
            if (i != 0 && x0 != i) {
                this.r = x0;
                ul.w3(this, x0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
