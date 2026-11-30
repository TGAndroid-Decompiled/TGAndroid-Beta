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
public class k28 extends FrameLayout implements hq7 {
    public static final int[] j0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final f15 I;
    public final ll0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final s59 N;
    public final Rect O;
    public i28 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public pta U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final wk7 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public vz5 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final h28 n;
    public final EditTextBoldCursor r;
    public final f28 s;
    public final st w;
    public final TextView x;
    public final TextView y;

    public k28(Context context) {
        super(context);
        int i;
        String M0 = xd6.M0(2131743497, null);
        int i2 = 0;
        this.H = 0;
        f15 f15Var = new f15();
        this.I = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.J = ll0Var;
        gc9 gc9Var = new gc9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new wk7(this, (byte) 5);
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        st stVar = new st(this, context);
        this.w = stVar;
        stVar.setWillNotDraw(false);
        addView(stVar, rwe.c(-1.0f, -1));
        ll0Var.h = new xmc(stVar);
        ll0Var.i = stVar;
        ll0Var.g = gc9Var;
        ?? imageView = new ImageView(context);
        this.N = imageView;
        imageView.f(2131624114, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, rwe.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        stVar.addView(frameLayout, rwe.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(hl.o());
        textView.setAlpha(0.0f);
        TextView l = tn8.l(frameLayout, textView, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        stVar.addView(l, rwe.e(-2, -2, 17));
        f28 f28Var = new f28(this, context);
        this.s = f28Var;
        frameLayout.addView(f28Var, rwe.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(hl.M(32.0f));
        frameLayout.addView(editTextBoldCursor, rwe.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 17));
        editTextBoldCursor.addTextChangedListener(new xj6(this, (byte) 5));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new w18((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setImageResource(2131232531);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230884);
        frameLayout.addView(imageView2, rwe.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(xd6.M0(2131751311, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final k28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                k28 k28Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                k28 k28Var2 = this.b;
                switch (b) {
                    case 0:
                        k28Var2.n(false);
                        return;
                    case 1:
                        k28Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = k28Var2.W;
                        LinkedList linkedList5 = k28Var2.V;
                        f28 f28Var2 = k28Var2.s;
                        if (k28Var2.g0 && !k28Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    k28Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) f28Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) f28Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) f28Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            f28Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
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
                                            k28 k28Var3 = k28Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, f28Var2.c(i4)));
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
                                                fArr5[0] = f28Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            k28Var2 = k28Var3;
                                        }
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, f28Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, f28Var2.c(i5)));
                                        }
                                        gf0 gf0Var = (gf0) f28Var2.f;
                                        if (gf0Var != null) {
                                            hl.r(gf0Var);
                                            f28Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) f28Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        f28Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) f28Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) f28Var2.e).addListener(new e28(f28Var2, (byte) 1));
                                        ((AnimatorSet) f28Var2.e).start();
                                        ((k28) f28Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            k28 k28Var4 = k28Var;
                            if (intValue != 11) {
                                Drawable drawable = k28Var4.a;
                                if (drawable instanceof sj7) {
                                    sj7 sj7Var = (sj7) drawable;
                                    sj7Var.C = null;
                                    sj7Var.x();
                                    float f = sj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            sj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        sj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            k28Var4.a(sj7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new bu6(k28Var4, z3, sj7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new xo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) f28Var2.d).length() == 4) {
                                k28Var4.n(z);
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
        frameLayout.addView(imageView3, rwe.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(xd6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final k28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                k28 k28Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                k28 k28Var2 = this.b;
                switch (b) {
                    case 0:
                        k28Var2.n(false);
                        return;
                    case 1:
                        k28Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = k28Var2.W;
                        LinkedList linkedList5 = k28Var2.V;
                        f28 f28Var2 = k28Var2.s;
                        if (k28Var2.g0 && !k28Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    k28Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) f28Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) f28Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) f28Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            f28Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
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
                                            k28 k28Var3 = k28Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, f28Var2.c(i4)));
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
                                                fArr5[0] = f28Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            k28Var2 = k28Var3;
                                        }
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, f28Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, f28Var2.c(i5)));
                                        }
                                        gf0 gf0Var = (gf0) f28Var2.f;
                                        if (gf0Var != null) {
                                            hl.r(gf0Var);
                                            f28Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) f28Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        f28Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) f28Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) f28Var2.e).addListener(new e28(f28Var2, (byte) 1));
                                        ((AnimatorSet) f28Var2.e).start();
                                        ((k28) f28Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            k28 k28Var4 = k28Var;
                            if (intValue != 11) {
                                Drawable drawable = k28Var4.a;
                                if (drawable instanceof sj7) {
                                    sj7 sj7Var = (sj7) drawable;
                                    sj7Var.C = null;
                                    sj7Var.x();
                                    float f = sj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            sj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        sj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            k28Var4.a(sj7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new bu6(k28Var4, z3, sj7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new xo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) f28Var2.d).length() == 4) {
                                k28Var4.n(z);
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
        frameLayout.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        stVar.addView(frameLayout2, rwe.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, rwe.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, rwe.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hl.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = tn8.l(frameLayout3, textView2, rwe.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, rwe.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            h28 h28Var = new h28(context);
            c3f.b(h28Var, 0.15f, 1.5f);
            h28Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                h28Var.setBackground(f(h28Var));
                int M = hl.M(30.0f);
                h28Var.setForeground(xrb.i0(M, M, M, M, 0, 654311423, 654311423));
                h28Var.setImage(2131231106);
                h28Var.setOnLongClickListener(new ys(this, (byte) 7));
                h28Var.setContentDescription(xd6.M0(2131754916, null));
                h28Var.setNextFocusForwardId(2131296594);
                h28Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = h28Var;
                h28Var.setBackground(f(h28Var));
                int M2 = hl.M(30.0f);
                h28Var.setForeground(xrb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                h28Var.setContentDescription(xd6.M0(2131754877, null));
                h28Var.setImage(2131231195);
                h28Var.setNextFocusForwardId(2131296595);
                h28Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                h28Var.setBackground(f(h28Var));
                int M3 = hl.M(30.0f);
                h28Var.setForeground(xrb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                h28Var.setContentDescription(i2 + "");
                h28Var.setNum(i2);
                if (i2 == 0) {
                    h28Var.setNextFocusForwardId(2131296604);
                    h28Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        h28Var.setNextFocusForwardId(2131296606);
                        h28Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        h28Var.setNextFocusForwardId(2131296594);
                        h28Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    h28Var.setNextFocusForwardId(i3);
                    h28Var.setAccessibilityTraversalBefore(i3);
                }
            }
            h28Var.setId(iArr[i2]);
            h28Var.setOnClickListener(new View.OnClickListener(this) {
                public final k28 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    k28 k28Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    k28 k28Var2 = this.b;
                    switch (b) {
                        case 0:
                            k28Var2.n(false);
                            return;
                        case 1:
                            k28Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = k28Var2.W;
                            LinkedList linkedList5 = k28Var2.V;
                            f28 f28Var2 = k28Var2.s;
                            if (k28Var2.g0 && !k28Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        k28Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) f28Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) f28Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) f28Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            k28Var = k28Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                f28Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                ed4.g(e, true);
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
                                                k28 k28Var3 = k28Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property5, f28Var2.c(i4)));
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
                                                    fArr5[0] = f28Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                k28Var2 = k28Var3;
                                            }
                                            k28Var = k28Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, f28Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, f28Var2.c(i5)));
                                            }
                                            gf0 gf0Var = (gf0) f28Var2.f;
                                            if (gf0Var != null) {
                                                hl.r(gf0Var);
                                                f28Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) f28Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            f28Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) f28Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) f28Var2.e).addListener(new e28(f28Var2, (byte) 1));
                                            ((AnimatorSet) f28Var2.e).start();
                                            ((k28) f28Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                k28 k28Var4 = k28Var;
                                if (intValue != 11) {
                                    Drawable drawable = k28Var4.a;
                                    if (drawable instanceof sj7) {
                                        sj7 sj7Var = (sj7) drawable;
                                        sj7Var.C = null;
                                        sj7Var.x();
                                        float f = sj7Var.h;
                                        if (intValue == 10) {
                                            if (z2) {
                                                sj7Var.w();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            sj7Var.v(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                k28Var4.a(sj7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new bu6(k28Var4, z3, sj7Var, (byte) 6));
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
                                                Collections.sort(arrayList5, new xo7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (int i8 = z; i8 < size2; i8++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) f28Var2.d).length() == 4) {
                                    k28Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(h28Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), rwe.e(60, 60, 51));
        }
        c();
    }

    public final void a(sj7 sj7Var) {
        pta ptaVar = this.U;
        if (ptaVar != null && ptaVar.f) {
            ptaVar.d();
        }
        yl4 yl4Var = new yl4(0.0f);
        sj7Var.C = new fp6(yl4Var, (byte) 29);
        sj7Var.x();
        pta ptaVar2 = new pta(yl4Var);
        ptaVar2.m = dp1.j(100.0f, 300.0f, 1.0f);
        this.U = ptaVar2;
        ptaVar2.a(new y11(this, sj7Var, (byte) 5));
        this.U.b(new h10(sj7Var, (byte) 10));
        this.U.h();
    }

    public final void b() {
        Activity X;
        m28 m28Var;
        if (!this.Q && (X = hl.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.A0;
                if (arrayList.isEmpty() && (m28Var = launchActivity.z0) != null) {
                    if (this != m28Var.b) {
                        return;
                    }
                } else if (b00.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new fj0(new ej0(getContext(), (byte) 0)).a(15) == 0 && aqe.d() && !aqe.a()) {
                    pdd pddVar = new pdd(LaunchActivity.H1, rr.g(getContext()), new so0(this, (byte) 1));
                    ij0 ij0Var = new ij0();
                    ij0Var.a = xd6.M0(2131743497, null);
                    ij0Var.c = xd6.M0(2131743439, null);
                    ij0Var.d = (byte) 15;
                    pddVar.o(ij0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
        h28 h28Var = this.n;
        h28Var.setVisibility(i);
        if (qia.q == 1) {
            this.F.setVisibility(h28Var.getVisibility());
        }
        if (qia.q == 1) {
            i2 = 2131751073;
        } else if (g) {
            i2 = 2131751074;
        } else {
            i2 = 2131751075;
        }
        this.c.setText(xd6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > qia.t) {
            long j = qia.s - (elapsedRealtime - qia.t);
            qia.s = j;
            if (j < 0) {
                qia.s = 0L;
            }
        }
        qia.t = elapsedRealtime;
        qia.x();
        long j2 = qia.s;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        wk7 wk7Var = this.d0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.e0) {
                textView.setText(xd6.a0(null, null, 2131743682, xd6.G(max, "Seconds", new Object[0])));
                this.e0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                hl.u1(editTextBoldCursor);
            }
            hl.r(wk7Var);
            hl.e3(wk7Var, 100L);
            return;
        }
        hl.r(wk7Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (qia.q == 1) {
                hl.F3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.Q1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && qia.w) {
                b();
            }
        } else if (i == lq7.o0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        f28 f28Var = this.s;
        if (f28Var != null && ((StringBuilder) f28Var.d).length() <= 0) {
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
            tn8.t(scaleX.scaleY(f3), v43.h, 320L);
        }
    }

    public final j28 f(h28 h28Var) {
        ol0 ol0Var = new ol0(null);
        ol0Var.e = new xr7((byte) 20);
        if (Build.VERSION.SDK_INT < 29) {
            ol0Var.f(1308622847, 1308622847);
            ol0Var.e(452984831, 452984831);
            float O = hl.O(1.0f);
            float O2 = hl.O(0.6666667f);
            ol0Var.f = O;
            ol0Var.h = O2;
        }
        jl0 c = this.J.c(h28Var, ol0Var, true);
        c.s(hl.M(30.0f));
        return new j28(c);
    }

    public final boolean g() {
        if (hl.X(getContext()) != null && qia.C) {
            try {
                Context context = a.b;
                if (hj4.b(context) && hj4.a(context) && aqe.d()) {
                    if (!aqe.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                ed4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        vz5 vz5Var = this.f0;
        if (vz5Var != null && vz5Var.c()) {
            hl.u1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        hl.r(this.d0);
    }

    public final void l() {
        if (!this.Q) {
            d();
            if (this.y.getVisibility() != 0) {
                if (qia.q == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        hl.F3(editTextBoldCursor);
                    }
                    hl.e3(new y18(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, qi5 qi5Var) {
        View currentFocus;
        boolean z2;
        yd0 yd0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = hl.X(getContext());
        int i5 = qia.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            hl.u1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = xrb.r0() instanceof sj7;
        st stVar = this.w;
        if (z3) {
            z2 = !xrb.I.o();
            this.a = xrb.r0();
            stVar.setBackgroundColor(-1090519040);
        } else {
            if (xrb.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(xrb.I0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(xrb.I0())) {
                srb srbVar = xrb.I.j0;
                if (srbVar != null && (i3 = srbVar.d) != 0 && (i4 = srbVar.e) != 0) {
                    yd0Var = new yd0(yd0.c(srbVar.h), new int[]{i3, i4});
                } else {
                    yd0Var = null;
                }
                this.a = yd0Var;
                if (yd0Var == null) {
                    this.a = xrb.r0();
                }
                if (this.a instanceof yd0) {
                    stVar.setBackgroundColor(570425344);
                } else {
                    stVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(xrb.I0())) {
                    String I0 = xrb.I0();
                    if (!xrb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = xrb.r0();
                        this.a = r0;
                        if (r0 instanceof yd0) {
                            stVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            stVar.setBackgroundColor(-1090519040);
                        } else {
                            stVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                stVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof sj7) {
            sj7 sj7Var = (sj7) drawable;
            int[] iArr = sj7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = xrb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new sj7(iArr[0], iArr[1], iArr[2], iArr[3], false, false);
            if (sj7Var.u != null && sj7Var.q < 0) {
                stVar.setBackgroundColor(2130706432);
            } else {
                stVar.setBackgroundColor(570425344);
            }
            ((sj7) this.a).p(stVar);
        }
        this.x.setText(xd6.M0(2131754217, null));
        int i7 = qia.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        f28 f28Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            f28Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            f28Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        f28Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new d28(this, i, i2, qi5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            s59 s59Var = this.N;
            s59Var.setScaleX(1.0f);
            s59Var.setScaleY(1.0f);
            s59Var.i();
            s59Var.getAnimatedDrawable().I(38, false, false);
            if (qi5Var != null) {
                qi5Var.run();
            }
        }
        setOnTouchListener(new e02((byte) 15));
    }

    public final void n(boolean z) {
        String str;
        if (!this.Q && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (qia.s <= 0) {
                    int i = qia.q;
                    f28 f28Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) f28Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    yw0 yw0Var = yw0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        yw0Var.a();
                        int i2 = -this.c0;
                        this.c0 = i2;
                        hl.B3(i2, frameLayout, null);
                        return;
                    } else if (!qia.g(str)) {
                        qia.r();
                        if (qia.s > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        f28Var.b(true);
                        yw0Var.a();
                        int i3 = -this.c0;
                        this.c0 = i3;
                        hl.B3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof sj7) {
                            sj7 sj7Var = (sj7) drawable;
                            LinkedList linkedList = this.V;
                            linkedList.clear();
                            LinkedList linkedList2 = this.W;
                            linkedList2.clear();
                            pta ptaVar = this.U;
                            if (ptaVar != null && ptaVar.f) {
                                linkedList.offer(new rj7(sj7Var, (byte) 1));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            sj7Var.m(true);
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
            qia.u = 0;
            editTextBoldCursor.clearFocus();
            hl.u1(editTextBoldCursor);
            if (aqe.d() && aqe.a()) {
                try {
                    aqe.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    ed4.g(e, true);
                }
                aqe.c = null;
                aqe.b(false);
            }
            qia.w = false;
            qia.x();
            lq7.e().k(lq7.n0, new Object[0]);
            setOnTouchListener(null);
            i28 i28Var = this.P;
            if (i28Var != null) {
                i28Var.j(this);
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
            s59 s59Var = this.N;
            s59Var.getAnimatedDrawable().K(71);
            s59Var.getAnimatedDrawable().I(37, false, false);
            s59Var.d();
            hl.d3(new y18(this, (byte) 1));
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
        ofFloat.addUpdateListener(new z18(this, (byte) 1));
        this.h0.addListener(new jg4((byte) 19, this, z));
        this.h0.setInterpolator(v43.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.Q1);
        lq7.e().b(this, lq7.o0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new vz5((View) getParent(), false, new uk7(this, (byte) 9));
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
        lq7.e().n(this, lq7.Q1);
        lq7.e().n(this, lq7.o0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - hl.m) - hl.p1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (qia.q == 1 && (hl.P1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.H / 2)) - hl.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean P1 = hl.P1();
        s59 s59Var = this.N;
        if (!P1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - hl.M(100.0f);
            this.M = M;
            s59Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - hl.M(100.0f);
        this.M = M2;
        s59Var.setTranslationY(M2);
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
        int i8 = hl.q.y;
        int M = hl.M(28.0f);
        int M2 = hl.M(16.0f);
        int M3 = hl.M(60.0f);
        if (!hl.P1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.G;
        if (view != null) {
            if (qia.q == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        s59 s59Var = this.N;
        if (z) {
            if (qia.q == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            s59Var.setTranslationX((f4 / 2.0f) - hl.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (qia.q == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = hl.M(180.0f);
            int D = tn8.D(140.0f, i8, 2);
            if (qia.q == 0) {
                i6 = hl.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = D + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = hl.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + hl.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            s59Var.setTranslationX((size / 2.0f) - hl.M(29.0f));
            int i10 = hl.m;
            if (hl.P1()) {
                if (size > hl.M(498.0f)) {
                    i3 = tn8.D(498.0f, size, 2);
                    size = hl.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > hl.M(528.0f)) {
                    i10 = tn8.D(528.0f, i8, 2);
                    i8 = hl.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (qia.q == 0) {
                i4 = hl.M(40.0f);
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
            layoutParams5.height = (M2 * 3) + hl.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (hl.P1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (hl.P1()) {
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
        int M4 = hl.M(f2);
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

    public void setDelegate(i28 i28Var) {
        this.P = i28Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
