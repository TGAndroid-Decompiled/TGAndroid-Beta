package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public class t78 extends FrameLayout implements nv7 {
    public static final int[] j0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final h55 I;
    public final tm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final gb9 N;
    public final Rect O;
    public r78 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public mza U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final gd7 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public d46 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final q78 n;
    public final EditTextBoldCursor r;
    public final o78 s;
    public final m7a w;
    public final TextView x;
    public final TextView y;

    public t78(Context context) {
        super(context);
        int i;
        String M0 = hi6.M0(2131743408, null);
        int i2 = 0;
        this.H = 0;
        h55 h55Var = new h55();
        this.I = h55Var;
        tm0 tm0Var = new tm0(h55Var, h55Var, h55Var);
        this.J = tm0Var;
        qh9 qh9Var = new qh9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new gd7(this, (byte) 6);
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        m7a m7aVar = new m7a(this, context);
        this.w = m7aVar;
        m7aVar.setWillNotDraw(false);
        addView(m7aVar, h3f.c(-1.0f, -1));
        tm0Var.h = new gtc(m7aVar);
        tm0Var.i = m7aVar;
        tm0Var.g = qh9Var;
        ?? imageView = new ImageView(context);
        this.N = imageView;
        imageView.f(2131624115, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, h3f.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        m7aVar.addView(frameLayout, h3f.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(bm.o());
        textView.setAlpha(0.0f);
        TextView l = ct8.l(frameLayout, textView, h3f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        m7aVar.addView(l, h3f.e(-2, -2, 17));
        o78 o78Var = new o78(this, context);
        this.s = o78Var;
        frameLayout.addView(o78Var, h3f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 36.0f);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setGravity(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setCursorColor(-1);
        editTextBoldCursor.setCursorSize(bm.M(32.0f));
        frameLayout.addView(editTextBoldCursor, h3f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 18));
        editTextBoldCursor.addTextChangedListener(new pm6(this, (byte) 7));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new f78((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setImageResource(2131232538);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230884);
        frameLayout.addView(imageView2, h3f.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(hi6.M0(2131751313, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final t78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                t78 t78Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                t78 t78Var2 = this.b;
                switch (b) {
                    case 0:
                        t78Var2.n(false);
                        return;
                    case 1:
                        t78Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = t78Var2.W;
                        LinkedList linkedList5 = t78Var2.V;
                        o78 o78Var2 = t78Var2.s;
                        if (t78Var2.g0 && !t78Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    t78Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) o78Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) o78Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) o78Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            o78Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            bg4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            t78 t78Var3 = t78Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = o78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = o78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            t78Var2 = t78Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, o78Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, o78Var2.c(i8)));
                                        }
                                        pg0 pg0Var = (pg0) o78Var2.f;
                                        if (pg0Var != null) {
                                            bm.r(pg0Var);
                                            o78Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) o78Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        o78Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) o78Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) o78Var2.e).addListener(new n78(o78Var2, (byte) 1));
                                        ((AnimatorSet) o78Var2.e).start();
                                        ((t78) o78Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            t78 t78Var4 = t78Var;
                            if (intValue != 11) {
                                Drawable drawable = t78Var4.a;
                                if (drawable instanceof xn7) {
                                    xn7 xn7Var = (xn7) drawable;
                                    xn7Var.A = null;
                                    xn7Var.A();
                                    float f = xn7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            xn7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        xn7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            t78Var4.a(xn7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new hy6(t78Var4, z3, xn7Var, (byte) 6));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i9);
                                                Boolean bool = (Boolean) linkedList7.get(i9);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i9));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i10 = z; i10 < size; i10++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i10));
                                            }
                                            Collections.sort(arrayList5, new ns7((byte) 4));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) o78Var2.d).length() == 4) {
                                t78Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(context);
        this.F = imageView3;
        imageView3.setImageResource(2131231195);
        imageView3.setScaleType(scaleType);
        imageView3.setBackgroundResource(2131230884);
        frameLayout.addView(imageView3, h3f.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(hi6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final t78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                t78 t78Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                t78 t78Var2 = this.b;
                switch (b) {
                    case 0:
                        t78Var2.n(false);
                        return;
                    case 1:
                        t78Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = t78Var2.W;
                        LinkedList linkedList5 = t78Var2.V;
                        o78 o78Var2 = t78Var2.s;
                        if (t78Var2.g0 && !t78Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o78Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    t78Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) o78Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) o78Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) o78Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            o78Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            bg4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            t78 t78Var3 = t78Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = o78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = o78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            t78Var2 = t78Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, o78Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, o78Var2.c(i8)));
                                        }
                                        pg0 pg0Var = (pg0) o78Var2.f;
                                        if (pg0Var != null) {
                                            bm.r(pg0Var);
                                            o78Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) o78Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        o78Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) o78Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) o78Var2.e).addListener(new n78(o78Var2, (byte) 1));
                                        ((AnimatorSet) o78Var2.e).start();
                                        ((t78) o78Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    t78Var = t78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            t78 t78Var4 = t78Var;
                            if (intValue != 11) {
                                Drawable drawable = t78Var4.a;
                                if (drawable instanceof xn7) {
                                    xn7 xn7Var = (xn7) drawable;
                                    xn7Var.A = null;
                                    xn7Var.A();
                                    float f = xn7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            xn7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        xn7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            t78Var4.a(xn7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new hy6(t78Var4, z3, xn7Var, (byte) 6));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i9);
                                                Boolean bool = (Boolean) linkedList7.get(i9);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i9));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i10 = z; i10 < size; i10++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i10));
                                            }
                                            Collections.sort(arrayList5, new ns7((byte) 4));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) o78Var2.d).length() == 4) {
                                t78Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        View view = new View(context);
        this.G = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, h3f.a(-1.0f, 1.0f / bm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        m7aVar.addView(frameLayout2, h3f.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, h3f.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, h3f.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = ct8.l(frameLayout3, textView2, h3f.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, h3f.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            q78 q78Var = new q78(context);
            r9f.b(q78Var, 0.15f, 1.5f);
            q78Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                q78Var.setBackground(f(q78Var));
                int M = bm.M(30.0f);
                q78Var.setForeground(cyb.g0(M, M, M, M, 0, 654311423, 654311423));
                q78Var.setImage(2131231106);
                q78Var.setOnLongClickListener(new yt(this, (byte) 7));
                q78Var.setContentDescription(hi6.M0(2131754916, null));
                q78Var.setNextFocusForwardId(2131296594);
                q78Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = q78Var;
                q78Var.setBackground(f(q78Var));
                int M2 = bm.M(30.0f);
                q78Var.setForeground(cyb.g0(M2, M2, M2, M2, 0, 654311423, 654311423));
                q78Var.setContentDescription(hi6.M0(2131754877, null));
                q78Var.setImage(2131231195);
                q78Var.setNextFocusForwardId(2131296595);
                q78Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                q78Var.setBackground(f(q78Var));
                int M3 = bm.M(30.0f);
                q78Var.setForeground(cyb.g0(M3, M3, M3, M3, 0, 654311423, 654311423));
                q78Var.setContentDescription(i2 + "");
                q78Var.setNum(i2);
                if (i2 == 0) {
                    q78Var.setNextFocusForwardId(2131296604);
                    q78Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        q78Var.setNextFocusForwardId(2131296606);
                        q78Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        q78Var.setNextFocusForwardId(2131296594);
                        q78Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    q78Var.setNextFocusForwardId(i3);
                    q78Var.setAccessibilityTraversalBefore(i3);
                }
            }
            q78Var.setId(iArr[i2]);
            q78Var.setOnClickListener(new View.OnClickListener(this) {
                public final t78 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    t78 t78Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    t78 t78Var2 = this.b;
                    switch (b) {
                        case 0:
                            t78Var2.n(false);
                            return;
                        case 1:
                            t78Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = t78Var2.W;
                            LinkedList linkedList5 = t78Var2.V;
                            o78 o78Var2 = t78Var2.s;
                            if (t78Var2.g0 && !t78Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o78Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        t78Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) o78Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) o78Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) o78Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            t78Var = t78Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                o78Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                bg4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int i6 = 1;
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i7 = length;
                                            while (i7 < i5) {
                                                TextView textView22 = (TextView) arrayList2.get(i7);
                                                t78 t78Var3 = t78Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = o78Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property5, fArr5));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i7);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr6 = new float[i32];
                                                    fArr6[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                    float[] fArr7 = new float[i32];
                                                    fArr7[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                    float[] fArr8 = new float[i32];
                                                    fArr8[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                    float[] fArr9 = new float[i32];
                                                    fArr9[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                    i4 = i7;
                                                    float[] fArr10 = new float[i32];
                                                    fArr10[0] = o78Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                t78Var2 = t78Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            t78Var = t78Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, o78Var2.c(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, o78Var2.c(i8)));
                                            }
                                            pg0 pg0Var = (pg0) o78Var2.f;
                                            if (pg0Var != null) {
                                                bm.r(pg0Var);
                                                o78Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) o78Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            o78Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) o78Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) o78Var2.e).addListener(new n78(o78Var2, (byte) 1));
                                            ((AnimatorSet) o78Var2.e).start();
                                            ((t78) o78Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        t78Var = t78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                t78 t78Var4 = t78Var;
                                if (intValue != 11) {
                                    Drawable drawable = t78Var4.a;
                                    if (drawable instanceof xn7) {
                                        xn7 xn7Var = (xn7) drawable;
                                        xn7Var.A = null;
                                        xn7Var.A();
                                        float f = xn7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                xn7Var.z();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            xn7Var.y(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                t78Var4.a(xn7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new hy6(t78Var4, z3, xn7Var, (byte) 6));
                                                LinkedList linkedList7 = linkedList;
                                                linkedList7.offer(Boolean.valueOf(z3));
                                                ?? arrayList4 = new ArrayList();
                                                ?? arrayList5 = new ArrayList();
                                                for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                    Runnable runnable = (Runnable) linkedList6.get(i9);
                                                    Boolean bool = (Boolean) linkedList7.get(i9);
                                                    if (bool != null && bool.booleanValue() != z3) {
                                                        arrayList4.add(runnable);
                                                        arrayList5.add(Integer.valueOf((int) i9));
                                                    }
                                                }
                                                int size = arrayList4.size();
                                                for (int i10 = z; i10 < size; i10++) {
                                                    linkedList6.remove((Runnable) arrayList4.get(i10));
                                                }
                                                Collections.sort(arrayList5, new ns7((byte) 4));
                                                int size2 = arrayList5.size();
                                                for (int i11 = z; i11 < size2; i11++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) o78Var2.d).length() == 4) {
                                    t78Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(q78Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), h3f.e(60, 60, 51));
        }
        c();
    }

    public final void a(xn7 xn7Var) {
        mza mzaVar = this.U;
        if (mzaVar != null && mzaVar.f) {
            mzaVar.d();
        }
        uo4 uo4Var = new uo4(0.0f);
        xn7Var.A = new ts6(uo4Var, (byte) 29);
        xn7Var.A();
        mza mzaVar2 = new mza(uo4Var);
        mzaVar2.m = ds1.n(100.0f, 300.0f, 1.0f);
        this.U = mzaVar2;
        mzaVar2.a(new g31(this, xn7Var, (byte) 4));
        this.U.b(new p20(xn7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        v78 v78Var;
        if (!this.Q && (X = bm.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.A0;
                if (arrayList.isEmpty() && (v78Var = launchActivity.z0) != null) {
                    if (this != v78Var.b) {
                        return;
                    }
                } else if (o40.h(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new pk0(new ok0(getContext(), (byte) 0)).a(15) == 0 && swe.d() && !swe.a()) {
                    yv9 yv9Var = new yv9(LaunchActivity.I1, td.g(getContext()), new bq0(this, (byte) 1));
                    sk0 sk0Var = new sk0();
                    sk0Var.a = hi6.M0(2131743408, null);
                    sk0Var.c = hi6.M0(2131743350, null);
                    sk0Var.d = (byte) 15;
                    yv9Var.x(sk0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    public final void c() {
        int i;
        int i2;
        boolean g = g();
        if (g) {
            i = 0;
        } else {
            i = 8;
        }
        q78 q78Var = this.n;
        q78Var.setVisibility(i);
        if (goa.q == 1) {
            this.F.setVisibility(q78Var.getVisibility());
        }
        if (goa.q == 1) {
            i2 = 2131751075;
        } else if (g) {
            i2 = 2131751076;
        } else {
            i2 = 2131751077;
        }
        this.c.setText(hi6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > goa.t) {
            long j = goa.s - (elapsedRealtime - goa.t);
            goa.s = j;
            if (j < 0) {
                goa.s = 0L;
            }
        }
        goa.t = elapsedRealtime;
        goa.x();
        long j2 = goa.s;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        gd7 gd7Var = this.d0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.e0) {
                textView.setText(hi6.a0(null, null, 2131743593, hi6.G(max, "Seconds", new Object[0])));
                this.e0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                bm.w1(editTextBoldCursor);
            }
            bm.r(gd7Var);
            bm.g3(gd7Var, 100L);
            return;
        }
        bm.r(gd7Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (goa.q == 1) {
                bm.H3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && goa.w) {
                b();
            }
        } else if (i == rv7.q0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        o78 o78Var = this.s;
        if (o78Var != null && ((StringBuilder) o78Var.d).length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            ViewPropertyAnimator animate = frameLayout.animate();
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f3 = 0.8f;
            }
            ct8.u(scaleX.scaleY(f3), f73.h, 320L);
        }
    }

    public final s78 f(q78 q78Var) {
        xm0 xm0Var = new xm0(null);
        xm0Var.e = new ps7((byte) 25);
        if (Build.VERSION.SDK_INT < 29) {
            xm0Var.d(1308622847, 1308622847);
            xm0Var.c(452984831, 452984831);
            float O = bm.O(1.0f);
            float O2 = bm.O(0.6666667f);
            xm0Var.f = O;
            xm0Var.h = O2;
        }
        rm0 c = this.J.c(q78Var, xm0Var, true);
        c.s(bm.M(30.0f));
        return new s78(c);
    }

    public final boolean g() {
        if (bm.X(getContext()) != null && goa.C) {
            try {
                Context context = a.b;
                if (dm4.b(context) && dm4.a(context) && swe.d()) {
                    if (!swe.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                bg4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        d46 d46Var = this.f0;
        if (d46Var != null && d46Var.c()) {
            bm.w1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        bm.r(this.d0);
    }

    public final void l() {
        if (!this.Q) {
            d();
            if (this.y.getVisibility() != 0) {
                if (goa.q == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                    }
                    bm.g3(new h78(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, rj5 rj5Var) {
        View currentFocus;
        boolean z2;
        hf0 hf0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = bm.X(getContext());
        int i5 = goa.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            bm.w1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = cyb.p0() instanceof xn7;
        m7a m7aVar = this.w;
        if (z3) {
            z2 = !cyb.I.o();
            this.a = cyb.p0();
            m7aVar.setBackgroundColor(-1090519040);
        } else {
            if (cyb.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(cyb.H0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(cyb.H0())) {
                xxb xxbVar = cyb.I.j0;
                if (xxbVar != null && (i3 = xxbVar.d) != 0 && (i4 = xxbVar.e) != 0) {
                    hf0Var = new hf0(hf0.c(xxbVar.h), new int[]{i3, i4});
                } else {
                    hf0Var = null;
                }
                this.a = hf0Var;
                if (hf0Var == null) {
                    this.a = cyb.p0();
                }
                if (this.a instanceof hf0) {
                    m7aVar.setBackgroundColor(570425344);
                } else {
                    m7aVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(cyb.H0())) {
                    String H0 = cyb.H0();
                    if (!cyb.g0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(H0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(H0)) {
                        Drawable p0 = cyb.p0();
                        this.a = p0;
                        if (p0 instanceof hf0) {
                            m7aVar.setBackgroundColor(570425344);
                        } else if (p0 != null) {
                            m7aVar.setBackgroundColor(-1090519040);
                        } else {
                            m7aVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                m7aVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof xn7) {
            xn7 xn7Var = (xn7) drawable;
            int[] iArr = xn7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = cyb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new xn7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (xn7Var.t != null && xn7Var.s < 0) {
                m7aVar.setBackgroundColor(2130706432);
            } else {
                m7aVar.setBackgroundColor(570425344);
            }
            ((xn7) this.a).t(m7aVar);
        }
        this.x.setText(hi6.M0(2131754217, null));
        int i7 = goa.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        o78 o78Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            o78Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            o78Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        o78Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new m78(this, i, i2, rj5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            gb9 gb9Var = this.N;
            gb9Var.setScaleX(1.0f);
            gb9Var.setScaleY(1.0f);
            gb9Var.i();
            gb9Var.getAnimatedDrawable().J(38, false, false);
            if (rj5Var != null) {
                rj5Var.run();
            }
        }
        setOnTouchListener(new y52((byte) 11));
    }

    public final void n(boolean z) {
        String str;
        if (!this.Q && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (goa.s <= 0) {
                    int i = goa.q;
                    o78 o78Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) o78Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    gy0 gy0Var = gy0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        gy0Var.a();
                        int i2 = -this.c0;
                        this.c0 = i2;
                        bm.D3(i2, frameLayout, null);
                        return;
                    } else if (!goa.g(str)) {
                        goa.r();
                        if (goa.s > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        o78Var.b(true);
                        gy0Var.a();
                        int i3 = -this.c0;
                        this.c0 = i3;
                        bm.D3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof xn7) {
                            xn7 xn7Var = (xn7) drawable;
                            LinkedList linkedList = this.V;
                            linkedList.clear();
                            LinkedList linkedList2 = this.W;
                            linkedList2.clear();
                            mza mzaVar = this.U;
                            if (mzaVar != null && mzaVar.f) {
                                linkedList.offer(new vn7(xn7Var, (byte) 2));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            xn7Var.p(true);
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            }
            this.Q = true;
            k();
            goa.u = 0;
            editTextBoldCursor.clearFocus();
            bm.w1(editTextBoldCursor);
            if (swe.d() && swe.a()) {
                try {
                    swe.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    bg4.g(e, true);
                }
                swe.c = null;
                swe.b(false);
            }
            goa.w = false;
            goa.x();
            rv7.e().k(rv7.p0, new Object[0]);
            setOnTouchListener(null);
            r78 r78Var = this.P;
            if (r78Var != null) {
                r78Var.b(this);
            }
            AnimatorSet animatorSet = this.R;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.R = null;
            }
            AnimatorSet animatorSet2 = this.S;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
                this.S = null;
            }
            gb9 gb9Var = this.N;
            gb9Var.getAnimatedDrawable().L(71);
            gb9Var.getAnimatedDrawable().J(37, false, false);
            gb9Var.d();
            bm.f3(new h78(this, (byte) 1));
        }
    }

    public final void o(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        float alpha = this.e.getAlpha();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new i78(this, (byte) 1));
        this.h0.addListener(new fj4((byte) 19, this, z));
        this.h0.setInterpolator(f73.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.S1);
        rv7.e().b(this, rv7.q0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new d46((View) getParent(), false, new lb7(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.Q = true;
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.T.cancel();
            this.T = null;
        }
        rv7.e().n(this, rv7.S1);
        rv7.e().n(this, rv7.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - bm.m) - bm.r1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (goa.q == 1 && (bm.R1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.H / 2)) - bm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean R1 = bm.R1();
        gb9 gb9Var = this.N;
        if (!R1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - bm.M(100.0f);
            this.M = M;
            gb9Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - bm.M(100.0f);
        this.M = M2;
        gb9Var.setTranslationY(M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        int i8 = bm.q.y;
        int M = bm.M(28.0f);
        int M2 = bm.M(16.0f);
        int M3 = bm.M(60.0f);
        if (!bm.R1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.G;
        if (view != null) {
            if (goa.q == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        gb9 gb9Var = this.N;
        if (z) {
            if (goa.q == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            gb9Var.setTranslationX((f4 / 2.0f) - bm.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (goa.q == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = bm.M(180.0f);
            int E = ct8.E(140.0f, i8, 2);
            if (goa.q == 0) {
                i6 = bm.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = E + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = bm.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + bm.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            gb9Var.setTranslationX((size / 2.0f) - bm.M(29.0f));
            int i10 = bm.m;
            if (bm.R1()) {
                if (size > bm.M(498.0f)) {
                    i3 = ct8.E(498.0f, size, 2);
                    size = bm.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > bm.M(528.0f)) {
                    i10 = ct8.E(528.0f, i8, 2);
                    i8 = bm.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (goa.q == 0) {
                i4 = bm.M(40.0f);
            } else {
                i4 = 0;
            }
            layoutParams4.height = i11 + i4;
            layoutParams4.width = size;
            layoutParams4.topMargin = i10;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i10));
            frameLayout2.setLayoutParams(layoutParams4);
            int i12 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + bm.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (bm.R1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (bm.R1()) {
                layoutParams6.topMargin = (i8 - i13) / 2;
            } else {
                layoutParams6.topMargin = i12;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        if (z) {
            f2 = 52.0f;
        } else {
            f2 = f;
        }
        int M4 = bm.M(f2);
        for (int i14 = 0; i14 < 12; i14++) {
            int i15 = 10;
            if (i14 != 0) {
                if (i14 == 10) {
                    i15 = 11;
                } else if (i14 == 11) {
                    i15 = 9;
                } else {
                    i15 = i14 - 1;
                }
            }
            FrameLayout frameLayout3 = (FrameLayout) this.f.get(i14);
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) frameLayout3.getLayoutParams();
            layoutParams7.topMargin = ((M3 + M2) * (i15 / 3)) + M4;
            layoutParams7.leftMargin = (M3 + M) * (i15 % 3);
            frameLayout3.setLayoutParams(layoutParams7);
        }
        super.onMeasure(i, i2);
    }

    public void setDelegate(r78 r78Var) {
        this.P = r78Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
