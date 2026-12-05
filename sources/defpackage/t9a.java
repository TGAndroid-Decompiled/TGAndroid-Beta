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
public abstract class t9a extends ScrollView implements evb {
    public final um E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final hvb a;
    public final m7 b;
    public final int c;
    public final s9a d;
    public final ArrayList e;
    public ch5 f;
    public boolean h;
    public fkc n;
    public int r;
    public final um s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public t9a(Context context, hvb hvbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        j63 j63Var = j63.h;
        this.s = new um(this, 0L, 300L, j63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new um(this, 0L, 300L, j63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = hvbVar;
        setVerticalScrollBarEnabled(false);
        int w0 = lvb.w0(null, lvb.d6, false);
        this.r = w0;
        pl.w3(this, w0);
        s9a s9aVar = new s9a(this, context);
        this.d = s9aVar;
        addView(s9aVar, j0f.c(-2.0f, -1));
        m7 m7Var = new m7((byte) 6, context, this);
        this.b = m7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            m7Var.setRevealOnFocusHint(false);
        }
        m7Var.setTextSize(1, 16.0f);
        jwb.l(m7Var, 34, lvb.Oi, hvbVar);
        jwb.X(m7Var, lvb.G6, hvbVar);
        int i2 = lvb.Pi;
        jwb.l(m7Var, 30, i2, hvbVar);
        jwb.l(m7Var, 36, i2, hvbVar);
        m7Var.setCursorWidth(1.5f);
        m7Var.setInputType(m7Var.getInputType() | 176);
        m7Var.setSingleLine(true);
        m7Var.setBackgroundDrawable(null);
        m7Var.setVerticalScrollBarEnabled(false);
        m7Var.setHorizontalScrollBarEnabled(false);
        m7Var.setTextIsSelectable(false);
        m7Var.setPadding(0, 0, 0, 0);
        m7Var.setImeOptions(268435462);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        m7Var.setGravity(i | 16);
        s9aVar.addView(m7Var);
        m7Var.setHintText(ag6.M0(2131745508, null));
        this.c = (int) m7Var.getPaint().measureText(ag6.M0(2131745508, null));
        m7Var.addTextChangedListener(new am6(this, (byte) 12));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (!this.e.contains(view)) {
            return;
        }
        ch5 ch5Var = (ch5) view;
        if (ch5Var.E) {
            this.f = null;
            s9a s9aVar = this.d;
            t9a t9aVar = (t9a) s9aVar.n;
            t9aVar.I = true;
            t9aVar.e.remove(ch5Var);
            ch5Var.setOnClickListener(null);
            s9aVar.c();
            s9aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s9aVar.b = animatorSet;
            animatorSet.addListener(new ik8((Object) s9aVar, (Object) ch5Var, (byte) 15));
            ArrayList arrayList = s9aVar.h;
            arrayList.clear();
            arrayList.add(ch5Var);
            ArrayList arrayList2 = s9aVar.d;
            arrayList2.clear();
            s9aVar.e.clear();
            arrayList2.add(ch5Var);
            ArrayList arrayList3 = s9aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, View.ALPHA, 1.0f, 0.0f));
            s9aVar.requestLayout();
            hashSet.remove(Long.valueOf(ch5Var.getUid()));
            runnable.run();
            return;
        }
        ch5 ch5Var2 = this.f;
        if (ch5Var2 != null) {
            ch5Var2.a();
            this.f = null;
        }
        this.f = ch5Var;
        ch5Var.b();
    }

    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        kh7 kh7Var;
        TLRPC.TL_help_country tL_help_country;
        ArrayList arrayList3 = arrayList;
        kh7 s1 = kh7.s1(nic.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ch5 ch5Var = (ch5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(ch5Var.getUid()))) {
                arrayList4.add(ch5Var);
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
                    if (((ch5) arrayList2.get(i3)).getUid() == longValue) {
                        kh7Var = s1;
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
                            kh7Var = s1;
                            if (tL_help_country2.default_name.hashCode() == longValue) {
                                tL_help_country = tL_help_country2;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = kh7Var;
                            }
                        }
                    }
                    kh7Var = s1;
                    tL_help_country = M0;
                    if (tL_help_country != null) {
                        ch5 ch5Var2 = new ch5(getContext(), tL_help_country, null, true, this.a);
                        ch5Var2.setOnClickListener(new d05(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(ch5Var2);
                    }
                }
            }
            arrayList3 = arrayList;
            s1 = kh7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            s9a s9aVar = this.d;
            ArrayList arrayList6 = s9aVar.e;
            ArrayList arrayList7 = s9aVar.d;
            ArrayList arrayList8 = s9aVar.f;
            t9a t9aVar = (t9a) s9aVar.n;
            t9aVar.I = true;
            ArrayList arrayList9 = t9aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = s9aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((ch5) arrayList4.get(i5)).setOnClickListener(null);
            }
            s9aVar.c();
            if (z) {
                s9aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                s9aVar.b = animatorSet;
                animatorSet.addListener(new r9a(s9aVar, arrayList4, (byte) 0));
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
                    ch5 ch5Var3 = (ch5) arrayList4.get(i6);
                    arrayList6.add(ch5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var3, property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var3, property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var3, property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    ch5 ch5Var4 = (ch5) arrayList5.get(i7);
                    arrayList7.add(ch5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var4, property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var4, property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var4, property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    s9aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                s9aVar.b = null;
                i = 0;
                s9aVar.c = false;
                t9aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                s9aVar.addView((View) arrayList5.get(i9));
            }
            s9aVar.requestLayout();
        }
        this.b.setOnKeyListener(new q9a(this, hashSet, runnable));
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
        canvas.drawRect(0.0f, scrollY2, getWidth(), pl.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - pl.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - pl.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = io9.v(20.0f, this.J, rect.top);
        rect.bottom = io9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        s9a s9aVar = this.d;
        if (s9aVar != null) {
            s9aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(fkc fkcVar) {
        this.n = fkcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = lvb.w0(null, lvb.d6, false);
            int i = this.r;
            if (i != 0 && w0 != i) {
                this.r = w0;
                pl.w3(this, w0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
