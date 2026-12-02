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
public abstract class m8a extends ScrollView implements ptb {
    public final tm E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final stb a;
    public final l7 b;
    public final int c;
    public final l8a d;
    public final ArrayList e;
    public ug5 f;
    public boolean h;
    public qic n;
    public int r;
    public final tm s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public m8a(Context context, stb stbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        j63 j63Var = j63.h;
        this.s = new tm(this, 0L, 300L, j63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new tm(this, 0L, 300L, j63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = stbVar;
        setVerticalScrollBarEnabled(false);
        int w0 = xtb.w0(null, xtb.d6, false);
        this.r = w0;
        ol.v3(this, w0);
        l8a l8aVar = new l8a(this, context);
        this.d = l8aVar;
        addView(l8aVar, tye.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 6, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        vub.l(l7Var, 34, xtb.Oi, stbVar);
        vub.X(l7Var, xtb.G6, stbVar);
        int i2 = xtb.Pi;
        vub.l(l7Var, 30, i2, stbVar);
        vub.l(l7Var, 36, i2, stbVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        l8aVar.addView(l7Var);
        l7Var.setHintText(pf6.M0(2131745551, null));
        this.c = (int) l7Var.getPaint().measureText(pf6.M0(2131745551, null));
        l7Var.addTextChangedListener(new pl6(this, (byte) 12));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (!this.e.contains(view)) {
            return;
        }
        ug5 ug5Var = (ug5) view;
        if (ug5Var.E) {
            this.f = null;
            l8a l8aVar = this.d;
            m8a m8aVar = (m8a) l8aVar.n;
            m8aVar.I = true;
            m8aVar.e.remove(ug5Var);
            ug5Var.setOnClickListener(null);
            l8aVar.c();
            l8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l8aVar.b = animatorSet;
            animatorSet.addListener(new aj8((Object) l8aVar, (Object) ug5Var, (byte) 15));
            ArrayList arrayList = l8aVar.h;
            arrayList.clear();
            arrayList.add(ug5Var);
            ArrayList arrayList2 = l8aVar.d;
            arrayList2.clear();
            l8aVar.e.clear();
            arrayList2.add(ug5Var);
            ArrayList arrayList3 = l8aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ug5Var, View.ALPHA, 1.0f, 0.0f));
            l8aVar.requestLayout();
            hashSet.remove(Long.valueOf(ug5Var.getUid()));
            runnable.run();
            return;
        }
        ug5 ug5Var2 = this.f;
        if (ug5Var2 != null) {
            ug5Var2.a();
            this.f = null;
        }
        this.f = ug5Var;
        ug5Var.b();
    }

    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        zg7 zg7Var;
        TLRPC.TL_help_country tL_help_country;
        ArrayList arrayList3 = arrayList;
        zg7 s1 = zg7.s1(ygc.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ug5 ug5Var = (ug5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(ug5Var.getUid()))) {
                arrayList4.add(ug5Var);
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
                    if (((ug5) arrayList2.get(i3)).getUid() == longValue) {
                        zg7Var = s1;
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
                            zg7Var = s1;
                            if (tL_help_country2.default_name.hashCode() == longValue) {
                                tL_help_country = tL_help_country2;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = zg7Var;
                            }
                        }
                    }
                    zg7Var = s1;
                    tL_help_country = M0;
                    if (tL_help_country != null) {
                        ug5 ug5Var2 = new ug5(getContext(), tL_help_country, null, true, this.a);
                        ug5Var2.setOnClickListener(new uz4(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(ug5Var2);
                    }
                }
            }
            arrayList3 = arrayList;
            s1 = zg7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            l8a l8aVar = this.d;
            ArrayList arrayList6 = l8aVar.e;
            ArrayList arrayList7 = l8aVar.d;
            ArrayList arrayList8 = l8aVar.f;
            m8a m8aVar = (m8a) l8aVar.n;
            m8aVar.I = true;
            ArrayList arrayList9 = m8aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = l8aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((ug5) arrayList4.get(i5)).setOnClickListener(null);
            }
            l8aVar.c();
            if (z) {
                l8aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                l8aVar.b = animatorSet;
                animatorSet.addListener(new k8a(l8aVar, arrayList4, (byte) 0));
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
                    ug5 ug5Var3 = (ug5) arrayList4.get(i6);
                    arrayList6.add(ug5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(ug5Var3, property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ug5Var3, property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ug5Var3, property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    ug5 ug5Var4 = (ug5) arrayList5.get(i7);
                    arrayList7.add(ug5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(ug5Var4, property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ug5Var4, property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ug5Var4, property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    l8aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                l8aVar.b = null;
                i = 0;
                l8aVar.c = false;
                m8aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                l8aVar.addView((View) arrayList5.get(i9));
            }
            l8aVar.requestLayout();
        }
        this.b.setOnKeyListener(new j8a(this, hashSet, runnable));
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
        canvas.drawRect(0.0f, scrollY2, getWidth(), ol.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - ol.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - ol.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = dn9.w(20.0f, this.J, rect.top);
        rect.bottom = dn9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        l8a l8aVar = this.d;
        if (l8aVar != null) {
            l8aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(qic qicVar) {
        this.n = qicVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = xtb.w0(null, xtb.d6, false);
            int i = this.r;
            if (i != 0 && w0 != i) {
                this.r = w0;
                ol.v3(this, w0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
