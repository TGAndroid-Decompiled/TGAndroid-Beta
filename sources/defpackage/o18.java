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
public class o18 extends FrameLayout implements kp7 {
    public static final int[] j0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final g15 I;
    public final lm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final t49 N;
    public final Rect O;
    public m18 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public qsa U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final pk7 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public nz5 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final l18 n;
    public final EditTextBoldCursor r;
    public final j18 s;
    public final su w;
    public final TextView x;
    public final TextView y;

    public o18(Context context) {
        super(context);
        int i;
        String M0 = nd6.M0(2131743473, null);
        int i2 = 0;
        this.H = 0;
        g15 g15Var = new g15();
        this.I = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.J = lm0Var;
        jb9 jb9Var = new jb9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new pk7(this, (byte) 5);
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        su suVar = new su(this, context);
        this.w = suVar;
        suVar.setWillNotDraw(false);
        addView(suVar, dve.c(-1.0f, -1));
        lm0Var.h = new amc(suVar);
        lm0Var.i = suVar;
        lm0Var.g = jb9Var;
        ?? imageView = new ImageView(context);
        this.N = imageView;
        imageView.f(2131624112, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, dve.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        suVar.addView(frameLayout, dve.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(hm.o());
        textView.setAlpha(0.0f);
        TextView l = um8.l(frameLayout, textView, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        suVar.addView(l, dve.e(-2, -2, 17));
        j18 j18Var = new j18(this, context);
        this.s = j18Var;
        frameLayout.addView(j18Var, dve.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(hm.L(32.0f));
        frameLayout.addView(editTextBoldCursor, dve.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 18));
        editTextBoldCursor.addTextChangedListener(new ti6(this, (byte) 6));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new a18((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setImageResource(2131232529);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230882);
        frameLayout.addView(imageView2, dve.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(nd6.M0(2131751287, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                o18 o18Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                o18 o18Var2 = this.b;
                switch (b) {
                    case 0:
                        o18Var2.n(false);
                        return;
                    case 1:
                        o18Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = o18Var2.W;
                        LinkedList linkedList5 = o18Var2.V;
                        j18 j18Var2 = o18Var2.s;
                        if (o18Var2.g0 && !o18Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o18Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) j18Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) j18Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) j18Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            j18Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            o18 o18Var3 = o18Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, j18Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = j18Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            o18Var2 = o18Var3;
                                        }
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, j18Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, j18Var2.c(i5)));
                                        }
                                        gg0 gg0Var = (gg0) j18Var2.f;
                                        if (gg0Var != null) {
                                            hm.r(gg0Var);
                                            j18Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) j18Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        j18Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) j18Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) j18Var2.e).addListener(new i18(j18Var2, (byte) 1));
                                        ((AnimatorSet) j18Var2.e).start();
                                        ((o18) j18Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            o18 o18Var4 = o18Var;
                            if (intValue != 11) {
                                Drawable drawable = o18Var4.a;
                                if (drawable instanceof lj7) {
                                    lj7 lj7Var = (lj7) drawable;
                                    lj7Var.C = null;
                                    lj7Var.x();
                                    float f = lj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            lj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        lj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            o18Var4.a(lj7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new tt6(o18Var4, z3, lj7Var, (byte) 6));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i6 = z; i6 < linkedList6.size(); i6++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i6);
                                                Boolean bool = (Boolean) linkedList7.get(i6);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i6));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i7 = z; i7 < size; i7++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i7));
                                            }
                                            Collections.sort(arrayList5, new jo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) j18Var2.d).length() == 4) {
                                o18Var4.n(z);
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
        imageView3.setImageResource(2131231193);
        imageView3.setScaleType(scaleType);
        imageView3.setBackgroundResource(2131230882);
        frameLayout.addView(imageView3, dve.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(nd6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final o18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                o18 o18Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                o18 o18Var2 = this.b;
                switch (b) {
                    case 0:
                        o18Var2.n(false);
                        return;
                    case 1:
                        o18Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = o18Var2.W;
                        LinkedList linkedList5 = o18Var2.V;
                        j18 j18Var2 = o18Var2.s;
                        if (o18Var2.g0 && !o18Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o18Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) j18Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) j18Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) j18Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            j18Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            o18 o18Var3 = o18Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, j18Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = j18Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            o18Var2 = o18Var3;
                                        }
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, j18Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, j18Var2.c(i5)));
                                        }
                                        gg0 gg0Var = (gg0) j18Var2.f;
                                        if (gg0Var != null) {
                                            hm.r(gg0Var);
                                            j18Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) j18Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        j18Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) j18Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) j18Var2.e).addListener(new i18(j18Var2, (byte) 1));
                                        ((AnimatorSet) j18Var2.e).start();
                                        ((o18) j18Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            o18 o18Var4 = o18Var;
                            if (intValue != 11) {
                                Drawable drawable = o18Var4.a;
                                if (drawable instanceof lj7) {
                                    lj7 lj7Var = (lj7) drawable;
                                    lj7Var.C = null;
                                    lj7Var.x();
                                    float f = lj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            lj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        lj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            o18Var4.a(lj7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new tt6(o18Var4, z3, lj7Var, (byte) 6));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i6 = z; i6 < linkedList6.size(); i6++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i6);
                                                Boolean bool = (Boolean) linkedList7.get(i6);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i6));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i7 = z; i7 < size; i7++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i7));
                                            }
                                            Collections.sort(arrayList5, new jo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) j18Var2.d).length() == 4) {
                                o18Var4.n(z);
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
        frameLayout.addView(view, dve.a(-1.0f, 1.0f / hm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        suVar.addView(frameLayout2, dve.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, dve.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, dve.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hm.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = um8.l(frameLayout3, textView2, dve.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, dve.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            l18 l18Var = new l18(context);
            s1f.b(l18Var, 0.15f, 1.5f);
            l18Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                l18Var.setBackground(f(l18Var));
                int L = hm.L(30.0f);
                l18Var.setForeground(brb.i0(L, L, L, L, 0, 654311423, 654311423));
                l18Var.setImage(2131231104);
                l18Var.setOnLongClickListener(new zt(this, (byte) 7));
                l18Var.setContentDescription(nd6.M0(2131754916, null));
                l18Var.setNextFocusForwardId(2131296594);
                l18Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = l18Var;
                l18Var.setBackground(f(l18Var));
                int L2 = hm.L(30.0f);
                l18Var.setForeground(brb.i0(L2, L2, L2, L2, 0, 654311423, 654311423));
                l18Var.setContentDescription(nd6.M0(2131754877, null));
                l18Var.setImage(2131231193);
                l18Var.setNextFocusForwardId(2131296595);
                l18Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                l18Var.setBackground(f(l18Var));
                int L3 = hm.L(30.0f);
                l18Var.setForeground(brb.i0(L3, L3, L3, L3, 0, 654311423, 654311423));
                l18Var.setContentDescription(i2 + "");
                l18Var.setNum(i2);
                if (i2 == 0) {
                    l18Var.setNextFocusForwardId(2131296604);
                    l18Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        l18Var.setNextFocusForwardId(2131296606);
                        l18Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        l18Var.setNextFocusForwardId(2131296594);
                        l18Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    l18Var.setNextFocusForwardId(i3);
                    l18Var.setAccessibilityTraversalBefore(i3);
                }
            }
            l18Var.setId(iArr[i2]);
            l18Var.setOnClickListener(new View.OnClickListener(this) {
                public final o18 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    o18 o18Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    o18 o18Var2 = this.b;
                    switch (b) {
                        case 0:
                            o18Var2.n(false);
                            return;
                        case 1:
                            o18Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = o18Var2.W;
                            LinkedList linkedList5 = o18Var2.V;
                            j18 j18Var2 = o18Var2.s;
                            if (o18Var2.g0 && !o18Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o18Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) j18Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) j18Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) j18Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            o18Var = o18Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                j18Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i4 = length;
                                            while (i4 < 4) {
                                                TextView textView22 = (TextView) arrayList2.get(i4);
                                                o18 o18Var3 = o18Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property5, j18Var2.c(i4)));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i4);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = j18Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                o18Var2 = o18Var3;
                                            }
                                            o18Var = o18Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, j18Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, j18Var2.c(i5)));
                                            }
                                            gg0 gg0Var = (gg0) j18Var2.f;
                                            if (gg0Var != null) {
                                                hm.r(gg0Var);
                                                j18Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) j18Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            j18Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) j18Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) j18Var2.e).addListener(new i18(j18Var2, (byte) 1));
                                            ((AnimatorSet) j18Var2.e).start();
                                            ((o18) j18Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                o18 o18Var4 = o18Var;
                                if (intValue != 11) {
                                    Drawable drawable = o18Var4.a;
                                    if (drawable instanceof lj7) {
                                        lj7 lj7Var = (lj7) drawable;
                                        lj7Var.C = null;
                                        lj7Var.x();
                                        float f = lj7Var.h;
                                        if (intValue == 10) {
                                            if (z2) {
                                                lj7Var.w();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            lj7Var.v(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                o18Var4.a(lj7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new tt6(o18Var4, z3, lj7Var, (byte) 6));
                                                LinkedList linkedList7 = linkedList;
                                                linkedList7.offer(Boolean.valueOf(z3));
                                                ?? arrayList4 = new ArrayList();
                                                ?? arrayList5 = new ArrayList();
                                                for (int i6 = z; i6 < linkedList6.size(); i6++) {
                                                    Runnable runnable = (Runnable) linkedList6.get(i6);
                                                    Boolean bool = (Boolean) linkedList7.get(i6);
                                                    if (bool != null && bool.booleanValue() != z3) {
                                                        arrayList4.add(runnable);
                                                        arrayList5.add(Integer.valueOf((int) i6));
                                                    }
                                                }
                                                int size = arrayList4.size();
                                                for (int i7 = z; i7 < size; i7++) {
                                                    linkedList6.remove((Runnable) arrayList4.get(i7));
                                                }
                                                Collections.sort(arrayList5, new jo7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (int i8 = z; i8 < size2; i8++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) j18Var2.d).length() == 4) {
                                    o18Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(l18Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), dve.e(60, 60, 51));
        }
        c();
    }

    public final void a(lj7 lj7Var) {
        qsa qsaVar = this.U;
        if (qsaVar != null && qsaVar.f) {
            qsaVar.d();
        }
        bm4 bm4Var = new bm4(0.0f);
        lj7Var.C = new ez7(bm4Var, (byte) 2);
        lj7Var.x();
        qsa qsaVar2 = new qsa(bm4Var);
        qsaVar2.m = bq1.j(100.0f, 300.0f, 1.0f);
        this.U = qsaVar2;
        qsaVar2.a(new x21(this, lj7Var, (byte) 5));
        this.U.b(new h20(lj7Var, (byte) 10));
        this.U.h();
    }

    public final void b() {
        Activity W;
        q18 q18Var;
        if (!this.Q && (W = hm.W(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (W instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) W;
                ArrayList arrayList = launchActivity.A0;
                if (arrayList.isEmpty() && (q18Var = launchActivity.z0) != null) {
                    if (this != q18Var.b) {
                        return;
                    }
                } else if (b10.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new fk0(new ek0(getContext(), (byte) 0)).a(15) == 0 && qoe.d() && !qoe.a()) {
                    jcd jcdVar = new jcd(LaunchActivity.H1, rs.g(getContext()), new sp0(this, (byte) 1));
                    ik0 ik0Var = new ik0();
                    ik0Var.a = nd6.M0(2131743473, null);
                    ik0Var.c = nd6.M0(2131743415, null);
                    ik0Var.d = (byte) 15;
                    jcdVar.o(ik0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                fd4.g(e, true);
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
        l18 l18Var = this.n;
        l18Var.setVisibility(i);
        if (rha.q == 1) {
            this.F.setVisibility(l18Var.getVisibility());
        }
        if (rha.q == 1) {
            i2 = 2131751049;
        } else if (g) {
            i2 = 2131751050;
        } else {
            i2 = 2131751051;
        }
        this.c.setText(nd6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > rha.t) {
            long j = rha.s - (elapsedRealtime - rha.t);
            rha.s = j;
            if (j < 0) {
                rha.s = 0L;
            }
        }
        rha.t = elapsedRealtime;
        rha.x();
        long j2 = rha.s;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        pk7 pk7Var = this.d0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.e0) {
                textView.setText(nd6.a0(null, null, 2131743658, nd6.G(max, "Seconds", new Object[0])));
                this.e0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                hm.t1(editTextBoldCursor);
            }
            hm.r(pk7Var);
            hm.d3(pk7Var, 100L);
            return;
        }
        hm.r(pk7Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (rha.q == 1) {
                hm.E3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.Q1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && rha.w) {
                b();
            }
        } else if (i == op7.o0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        j18 j18Var = this.s;
        if (j18Var != null && ((StringBuilder) j18Var.d).length() <= 0) {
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
            um8.t(scaleX.scaleY(f3), r53.h, 320L);
        }
    }

    public final n18 f(l18 l18Var) {
        om0 om0Var = new om0(null);
        om0Var.e = new pw7((byte) 15);
        if (Build.VERSION.SDK_INT < 29) {
            om0Var.f(1308622847, 1308622847);
            om0Var.e(452984831, 452984831);
            float N = hm.N(1.0f);
            float N2 = hm.N(0.6666667f);
            om0Var.f = N;
            om0Var.h = N2;
        }
        jm0 c = this.J.c(l18Var, om0Var, true);
        c.s(hm.L(30.0f));
        return new n18(c);
    }

    public final boolean g() {
        if (hm.W(getContext()) != null && rha.C) {
            try {
                Context context = a.b;
                if (jj4.b(context) && jj4.a(context) && qoe.d()) {
                    if (!qoe.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        nz5 nz5Var = this.f0;
        if (nz5Var != null && nz5Var.c()) {
            hm.t1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        hm.r(this.d0);
    }

    public final void l() {
        if (!this.Q) {
            d();
            if (this.y.getVisibility() != 0) {
                if (rha.q == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        hm.E3(editTextBoldCursor);
                    }
                    hm.d3(new c18(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, hi5 hi5Var) {
        View currentFocus;
        boolean z2;
        ye0 ye0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity W = hm.W(getContext());
        int i5 = rha.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
            }
        } else if (W != null && (currentFocus = W.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            hm.t1(W.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = brb.r0() instanceof lj7;
        su suVar = this.w;
        if (z3) {
            z2 = !brb.I.o();
            this.a = brb.r0();
            suVar.setBackgroundColor(-1090519040);
        } else {
            if (brb.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(brb.I0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(brb.I0())) {
                vqb vqbVar = brb.I.j0;
                if (vqbVar != null && (i3 = vqbVar.d) != 0 && (i4 = vqbVar.e) != 0) {
                    ye0Var = new ye0(ye0.c(vqbVar.h), new int[]{i3, i4});
                } else {
                    ye0Var = null;
                }
                this.a = ye0Var;
                if (ye0Var == null) {
                    this.a = brb.r0();
                }
                if (this.a instanceof ye0) {
                    suVar.setBackgroundColor(570425344);
                } else {
                    suVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(brb.I0())) {
                    String I0 = brb.I0();
                    if (!brb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = brb.r0();
                        this.a = r0;
                        if (r0 instanceof ye0) {
                            suVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            suVar.setBackgroundColor(-1090519040);
                        } else {
                            suVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                suVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof lj7) {
            lj7 lj7Var = (lj7) drawable;
            int[] iArr = lj7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = brb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new lj7(iArr[0], iArr[1], iArr[2], iArr[3], false, false);
            if (lj7Var.u != null && lj7Var.q < 0) {
                suVar.setBackgroundColor(2130706432);
            } else {
                suVar.setBackgroundColor(570425344);
            }
            ((lj7) this.a).p(suVar);
        }
        this.x.setText(nd6.M0(2131754193, null));
        int i7 = rha.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        j18 j18Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            j18Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            j18Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        j18Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new h18(this, i, i2, hi5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            t49 t49Var = this.N;
            t49Var.setScaleX(1.0f);
            t49Var.setScaleY(1.0f);
            t49Var.i();
            t49Var.getAnimatedDrawable().I(38, false, false);
            if (hi5Var != null) {
                hi5Var.run();
            }
        }
        setOnTouchListener(new a12((byte) 15));
    }

    public final void n(boolean z) {
        String str;
        if (!this.Q && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (rha.s <= 0) {
                    int i = rha.q;
                    j18 j18Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) j18Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    xx0 xx0Var = xx0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        xx0Var.a();
                        int i2 = -this.c0;
                        this.c0 = i2;
                        hm.A3(i2, frameLayout, null);
                        return;
                    } else if (!rha.g(str)) {
                        rha.r();
                        if (rha.s > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        j18Var.b(true);
                        xx0Var.a();
                        int i3 = -this.c0;
                        this.c0 = i3;
                        hm.A3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof lj7) {
                            lj7 lj7Var = (lj7) drawable;
                            LinkedList linkedList = this.V;
                            linkedList.clear();
                            LinkedList linkedList2 = this.W;
                            linkedList2.clear();
                            qsa qsaVar = this.U;
                            if (qsaVar != null && qsaVar.f) {
                                linkedList.offer(new kj7(lj7Var, (byte) 1));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            lj7Var.m(true);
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
            rha.u = 0;
            editTextBoldCursor.clearFocus();
            hm.t1(editTextBoldCursor);
            if (qoe.d() && qoe.a()) {
                try {
                    qoe.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    fd4.g(e, true);
                }
                qoe.c = null;
                qoe.b(false);
            }
            rha.w = false;
            rha.x();
            op7.e().k(op7.n0, new Object[0]);
            setOnTouchListener(null);
            m18 m18Var = this.P;
            if (m18Var != null) {
                m18Var.b(this);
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
            t49 t49Var = this.N;
            t49Var.getAnimatedDrawable().K(71);
            t49Var.getAnimatedDrawable().I(37, false, false);
            t49Var.d();
            hm.c3(new c18(this, (byte) 1));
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
        ofFloat.addUpdateListener(new d18(this, (byte) 1));
        this.h0.addListener(new kg4((byte) 19, this, z));
        this.h0.setInterpolator(r53.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.Q1);
        op7.e().b(this, op7.o0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new nz5((View) getParent(), false, new nk7(this, (byte) 9));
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
        op7.e().n(this, op7.Q1);
        op7.e().n(this, op7.o0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - hm.m) - hm.o1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (rha.q == 1 && (hm.O1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.H / 2)) - hm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean O1 = hm.O1();
        t49 t49Var = this.N;
        if (!O1 && getContext().getResources().getConfiguration().orientation == 2) {
            int L = iArr[1] - hm.L(100.0f);
            this.M = L;
            t49Var.setTranslationY(L);
            return;
        }
        int L2 = iArr[1] - hm.L(100.0f);
        this.M = L2;
        t49Var.setTranslationY(L2);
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
        int i8 = hm.q.y;
        int L = hm.L(28.0f);
        int L2 = hm.L(16.0f);
        int L3 = hm.L(60.0f);
        if (!hm.O1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.G;
        if (view != null) {
            if (rha.q == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        t49 t49Var = this.N;
        if (z) {
            if (rha.q == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            t49Var.setTranslationX((f4 / 2.0f) - hm.L(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (rha.q == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = hm.L(180.0f);
            int D = um8.D(140.0f, i8, 2);
            if (rha.q == 0) {
                i6 = hm.L(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = D + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = hm.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (L2 * 3) + hm.L(82.0f) + (L3 << 2);
            layoutParams3.width = (L3 * 3) + (L << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            t49Var.setTranslationX((size / 2.0f) - hm.L(29.0f));
            int i10 = hm.m;
            if (hm.O1()) {
                if (size > hm.L(498.0f)) {
                    i3 = um8.D(498.0f, size, 2);
                    size = hm.L(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > hm.L(528.0f)) {
                    i10 = um8.D(528.0f, i8, 2);
                    i8 = hm.L(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (rha.q == 0) {
                i4 = hm.L(40.0f);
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
            layoutParams5.height = (L2 * 3) + hm.L(f) + (L3 << 2);
            layoutParams5.width = (L3 * 3) + (L << 1);
            if (hm.O1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (hm.O1()) {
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
        int L4 = hm.L(f2);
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
            layoutParams7.topMargin = ((L3 + L2) * (i15 / 3)) + L4;
            layoutParams7.leftMargin = (L3 + L) * (i15 % 3);
            frameLayout3.setLayoutParams(layoutParams7);
        }
        super.onMeasure(i, i2);
    }

    public void setDelegate(m18 m18Var) {
        this.P = m18Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
