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
public class d48 extends FrameLayout implements zr7 {
    public static final int[] j0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final w25 I;
    public final im0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final n79 N;
    public final Rect O;
    public b48 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public mva U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final y87 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public m16 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final a48 n;
    public final EditTextBoldCursor r;
    public final y38 s;
    public final eu w;
    public final TextView x;
    public final TextView y;

    public d48(Context context) {
        super(context);
        int i;
        String M0 = of6.M0(2131743491, null);
        int i2 = 0;
        this.H = 0;
        w25 w25Var = new w25();
        this.I = w25Var;
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.J = im0Var;
        ae9 ae9Var = new ae9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new y87(this, (byte) 7);
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        eu euVar = new eu(this, context);
        this.w = euVar;
        euVar.setWillNotDraw(false);
        addView(euVar, sye.c(-1.0f, -1));
        im0Var.h = new yoc(euVar);
        im0Var.i = euVar;
        im0Var.g = ae9Var;
        ?? imageView = new ImageView(context);
        this.N = imageView;
        imageView.f(2131624114, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, sye.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        euVar.addView(frameLayout, sye.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(ol.o());
        textView.setAlpha(0.0f);
        TextView l = np8.l(frameLayout, textView, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        euVar.addView(l, sye.e(-2, -2, 17));
        y38 y38Var = new y38(this, context);
        this.s = y38Var;
        frameLayout.addView(y38Var, sye.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(ol.M(32.0f));
        frameLayout.addView(editTextBoldCursor, sye.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 17));
        editTextBoldCursor.addTextChangedListener(new ol6(this, (byte) 5));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new p38((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setImageResource(2131232532);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230884);
        frameLayout.addView(imageView2, sye.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(of6.M0(2131751311, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final d48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                d48 d48Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                d48 d48Var2 = this.b;
                switch (b) {
                    case 0:
                        d48Var2.n(false);
                        return;
                    case 1:
                        d48Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = d48Var2.W;
                        LinkedList linkedList5 = d48Var2.V;
                        y38 y38Var2 = d48Var2.s;
                        if (d48Var2.g0 && !d48Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    d48Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) y38Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) y38Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) y38Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            y38Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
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
                                            d48 d48Var3 = d48Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, y38Var2.c(i4)));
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
                                                fArr5[0] = y38Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            d48Var2 = d48Var3;
                                        }
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, y38Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, y38Var2.c(i5)));
                                        }
                                        dg0 dg0Var = (dg0) y38Var2.f;
                                        if (dg0Var != null) {
                                            ol.r(dg0Var);
                                            y38Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) y38Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        y38Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) y38Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) y38Var2.e).addListener(new x38(y38Var2, (byte) 1));
                                        ((AnimatorSet) y38Var2.e).start();
                                        ((d48) y38Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            d48 d48Var4 = d48Var;
                            if (intValue != 11) {
                                Drawable drawable = d48Var4.a;
                                if (drawable instanceof ml7) {
                                    ml7 ml7Var = (ml7) drawable;
                                    ml7Var.w = null;
                                    ml7Var.z();
                                    float f = ml7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            ml7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        ml7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            d48Var4.a(ml7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new rv6(d48Var4, z3, ml7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new oq7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) y38Var2.d).length() == 4) {
                                d48Var4.n(z);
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
        frameLayout.addView(imageView3, sye.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(of6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final d48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                d48 d48Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                d48 d48Var2 = this.b;
                switch (b) {
                    case 0:
                        d48Var2.n(false);
                        return;
                    case 1:
                        d48Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = d48Var2.W;
                        LinkedList linkedList5 = d48Var2.V;
                        y38 y38Var2 = d48Var2.s;
                        if (d48Var2.g0 && !d48Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    d48Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) y38Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) y38Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) y38Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            y38Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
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
                                            d48 d48Var3 = d48Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, y38Var2.c(i4)));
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
                                                fArr5[0] = y38Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            d48Var2 = d48Var3;
                                        }
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, y38Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, y38Var2.c(i5)));
                                        }
                                        dg0 dg0Var = (dg0) y38Var2.f;
                                        if (dg0Var != null) {
                                            ol.r(dg0Var);
                                            y38Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) y38Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        y38Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) y38Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) y38Var2.e).addListener(new x38(y38Var2, (byte) 1));
                                        ((AnimatorSet) y38Var2.e).start();
                                        ((d48) y38Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            d48 d48Var4 = d48Var;
                            if (intValue != 11) {
                                Drawable drawable = d48Var4.a;
                                if (drawable instanceof ml7) {
                                    ml7 ml7Var = (ml7) drawable;
                                    ml7Var.w = null;
                                    ml7Var.z();
                                    float f = ml7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            ml7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        ml7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            d48Var4.a(ml7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new rv6(d48Var4, z3, ml7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new oq7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) y38Var2.d).length() == 4) {
                                d48Var4.n(z);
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
        frameLayout.addView(view, sye.a(-1.0f, 1.0f / ol.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        euVar.addView(frameLayout2, sye.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, sye.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, sye.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = np8.l(frameLayout3, textView2, sye.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, sye.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            a48 a48Var = new a48(context);
            d5f.b(a48Var, 0.15f, 1.5f);
            a48Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                a48Var.setBackground(f(a48Var));
                int M = ol.M(30.0f);
                a48Var.setForeground(wtb.i0(M, M, M, M, 0, 654311423, 654311423));
                a48Var.setImage(2131231106);
                a48Var.setOnLongClickListener(new lt(this, (byte) 7));
                a48Var.setContentDescription(of6.M0(2131754916, null));
                a48Var.setNextFocusForwardId(2131296594);
                a48Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = a48Var;
                a48Var.setBackground(f(a48Var));
                int M2 = ol.M(30.0f);
                a48Var.setForeground(wtb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                a48Var.setContentDescription(of6.M0(2131754877, null));
                a48Var.setImage(2131231195);
                a48Var.setNextFocusForwardId(2131296595);
                a48Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                a48Var.setBackground(f(a48Var));
                int M3 = ol.M(30.0f);
                a48Var.setForeground(wtb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                a48Var.setContentDescription(i2 + "");
                a48Var.setNum(i2);
                if (i2 == 0) {
                    a48Var.setNextFocusForwardId(2131296604);
                    a48Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        a48Var.setNextFocusForwardId(2131296606);
                        a48Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        a48Var.setNextFocusForwardId(2131296594);
                        a48Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    a48Var.setNextFocusForwardId(i3);
                    a48Var.setAccessibilityTraversalBefore(i3);
                }
            }
            a48Var.setId(iArr[i2]);
            a48Var.setOnClickListener(new View.OnClickListener(this) {
                public final d48 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    d48 d48Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    d48 d48Var2 = this.b;
                    switch (b) {
                        case 0:
                            d48Var2.n(false);
                            return;
                        case 1:
                            d48Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = d48Var2.W;
                            LinkedList linkedList5 = d48Var2.V;
                            y38 y38Var2 = d48Var2.s;
                            if (d48Var2.g0 && !d48Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        d48Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) y38Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) y38Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) y38Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            d48Var = d48Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                y38Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                ue4.g(e, true);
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
                                                d48 d48Var3 = d48Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property5, y38Var2.c(i4)));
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
                                                    fArr5[0] = y38Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                d48Var2 = d48Var3;
                                            }
                                            d48Var = d48Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, y38Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, y38Var2.c(i5)));
                                            }
                                            dg0 dg0Var = (dg0) y38Var2.f;
                                            if (dg0Var != null) {
                                                ol.r(dg0Var);
                                                y38Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) y38Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            y38Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) y38Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) y38Var2.e).addListener(new x38(y38Var2, (byte) 1));
                                            ((AnimatorSet) y38Var2.e).start();
                                            ((d48) y38Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                d48 d48Var4 = d48Var;
                                if (intValue != 11) {
                                    Drawable drawable = d48Var4.a;
                                    if (drawable instanceof ml7) {
                                        ml7 ml7Var = (ml7) drawable;
                                        ml7Var.w = null;
                                        ml7Var.z();
                                        float f = ml7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                ml7Var.y();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            ml7Var.x(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                d48Var4.a(ml7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new rv6(d48Var4, z3, ml7Var, (byte) 6));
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
                                                Collections.sort(arrayList5, new oq7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (int i8 = z; i8 < size2; i8++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) y38Var2.d).length() == 4) {
                                    d48Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(a48Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), sye.e(60, 60, 51));
        }
        c();
    }

    public final void a(ml7 ml7Var) {
        mva mvaVar = this.U;
        if (mvaVar != null && mvaVar.f) {
            mvaVar.d();
        }
        on4 on4Var = new on4(0.0f);
        ml7Var.w = new zp6(on4Var, (byte) 29);
        ml7Var.z();
        mva mvaVar2 = new mva(on4Var);
        mvaVar2.m = cq1.j(100.0f, 300.0f, 1.0f);
        this.U = mvaVar2;
        mvaVar2.a(new v21(this, ml7Var, (byte) 4));
        this.U.b(new f20(ml7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        f48 f48Var;
        if (!this.Q && (X = ol.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.A0;
                if (arrayList.isEmpty() && (f48Var = launchActivity.z0) != null) {
                    if (this != f48Var.b) {
                        return;
                    }
                } else if (z00.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new dk0(new ck0(getContext(), (byte) 0)).a(15) == 0 && dse.d() && !dse.a()) {
                    rfd rfdVar = new rfd(LaunchActivity.H1, ds.g(getContext()), new pp0(this, (byte) 1));
                    gk0 gk0Var = new gk0();
                    gk0Var.a = of6.M0(2131743491, null);
                    gk0Var.c = of6.M0(2131743433, null);
                    gk0Var.d = (byte) 15;
                    rfdVar.F0(gk0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                ue4.g(e, true);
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
        a48 a48Var = this.n;
        a48Var.setVisibility(i);
        if (lka.p == 1) {
            this.F.setVisibility(a48Var.getVisibility());
        }
        if (lka.p == 1) {
            i2 = 2131751073;
        } else if (g) {
            i2 = 2131751074;
        } else {
            i2 = 2131751075;
        }
        this.c.setText(of6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > lka.s) {
            long j = lka.r - (elapsedRealtime - lka.s);
            lka.r = j;
            if (j < 0) {
                lka.r = 0L;
            }
        }
        lka.s = elapsedRealtime;
        lka.x();
        long j2 = lka.r;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        y87 y87Var = this.d0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.e0) {
                textView.setText(of6.a0(null, null, 2131743676, of6.G(max, "Seconds", new Object[0])));
                this.e0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                ol.u1(editTextBoldCursor);
            }
            ol.r(y87Var);
            ol.e3(y87Var, 100L);
            return;
        }
        ol.r(y87Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (lka.p == 1) {
                ol.F3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.Q1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && lka.v) {
                b();
            }
        } else if (i == ds7.o0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        y38 y38Var = this.s;
        if (y38Var != null && ((StringBuilder) y38Var.d).length() <= 0) {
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
            np8.t(scaleX.scaleY(f3), j63.h, 320L);
        }
    }

    public final c48 f(a48 a48Var) {
        lm0 lm0Var = new lm0(null);
        lm0Var.e = new qt7((byte) 19);
        if (Build.VERSION.SDK_INT < 29) {
            lm0Var.f(1308622847, 1308622847);
            lm0Var.e(452984831, 452984831);
            float O = ol.O(1.0f);
            float O2 = ol.O(0.6666667f);
            lm0Var.f = O;
            lm0Var.h = O2;
        }
        gm0 c = this.J.c(a48Var, lm0Var, true);
        c.s(ol.M(30.0f));
        return new c48(c);
    }

    public final boolean g() {
        if (ol.X(getContext()) != null && lka.B) {
            try {
                Context context = a.b;
                if (wk4.b(context) && wk4.a(context) && dse.d()) {
                    if (!dse.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                ue4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        m16 m16Var = this.f0;
        if (m16Var != null && m16Var.c()) {
            ol.u1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        ol.r(this.d0);
    }

    public final void l() {
        if (!this.Q) {
            d();
            if (this.y.getVisibility() != 0) {
                if (lka.p == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(editTextBoldCursor);
                    }
                    ol.e3(new r38(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, nk5 nk5Var) {
        View currentFocus;
        boolean z2;
        ve0 ve0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = ol.X(getContext());
        int i5 = lka.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            ol.u1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = wtb.r0() instanceof ml7;
        eu euVar = this.w;
        if (z3) {
            z2 = !wtb.I.o();
            this.a = wtb.r0();
            euVar.setBackgroundColor(-1090519040);
        } else {
            if (wtb.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(wtb.I0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(wtb.I0())) {
                qtb qtbVar = wtb.I.j0;
                if (qtbVar != null && (i3 = qtbVar.d) != 0 && (i4 = qtbVar.e) != 0) {
                    ve0Var = new ve0(ve0.c(qtbVar.h), new int[]{i3, i4});
                } else {
                    ve0Var = null;
                }
                this.a = ve0Var;
                if (ve0Var == null) {
                    this.a = wtb.r0();
                }
                if (this.a instanceof ve0) {
                    euVar.setBackgroundColor(570425344);
                } else {
                    euVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(wtb.I0())) {
                    String I0 = wtb.I0();
                    if (!wtb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = wtb.r0();
                        this.a = r0;
                        if (r0 instanceof ve0) {
                            euVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            euVar.setBackgroundColor(-1090519040);
                        } else {
                            euVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                euVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof ml7) {
            ml7 ml7Var = (ml7) drawable;
            int[] iArr = ml7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = wtb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new ml7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (ml7Var.p != null && ml7Var.o < 0) {
                euVar.setBackgroundColor(2130706432);
            } else {
                euVar.setBackgroundColor(570425344);
            }
            ((ml7) this.a).s(euVar);
        }
        this.x.setText(of6.M0(2131754217, null));
        int i7 = lka.p;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        y38 y38Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            y38Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            y38Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        y38Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new w38(this, i, i2, nk5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            n79 n79Var = this.N;
            n79Var.setScaleX(1.0f);
            n79Var.setScaleY(1.0f);
            n79Var.i();
            n79Var.getAnimatedDrawable().J(38, false, false);
            if (nk5Var != null) {
                nk5Var.run();
            }
        }
        setOnTouchListener(new d12((byte) 15));
    }

    public final void n(boolean z) {
        String str;
        if (!this.Q && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (lka.r <= 0) {
                    int i = lka.p;
                    y38 y38Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) y38Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    vx0 vx0Var = vx0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        vx0Var.a();
                        int i2 = -this.c0;
                        this.c0 = i2;
                        ol.B3(i2, frameLayout, null);
                        return;
                    } else if (!lka.g(str)) {
                        lka.r();
                        if (lka.r > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        y38Var.b(true);
                        vx0Var.a();
                        int i3 = -this.c0;
                        this.c0 = i3;
                        ol.B3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof ml7) {
                            ml7 ml7Var = (ml7) drawable;
                            LinkedList linkedList = this.V;
                            linkedList.clear();
                            LinkedList linkedList2 = this.W;
                            linkedList2.clear();
                            mva mvaVar = this.U;
                            if (mvaVar != null && mvaVar.f) {
                                linkedList.offer(new kl7(ml7Var, (byte) 2));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            ml7Var.o(true);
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
            lka.t = 0;
            editTextBoldCursor.clearFocus();
            ol.u1(editTextBoldCursor);
            if (dse.d() && dse.a()) {
                try {
                    dse.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    ue4.g(e, true);
                }
                dse.c = null;
                dse.b(false);
            }
            lka.v = false;
            lka.x();
            ds7.e().k(ds7.n0, new Object[0]);
            setOnTouchListener(null);
            b48 b48Var = this.P;
            if (b48Var != null) {
                b48Var.a(this);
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
            n79 n79Var = this.N;
            n79Var.getAnimatedDrawable().L(71);
            n79Var.getAnimatedDrawable().J(37, false, false);
            n79Var.d();
            ol.d3(new r38(this, (byte) 1));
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
        ofFloat.addUpdateListener(new s38(this, (byte) 1));
        this.h0.addListener(new zh4((byte) 19, this, z));
        this.h0.setInterpolator(j63.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.Q1);
        ds7.e().b(this, ds7.o0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new m16((View) getParent(), false, new km7(this, (byte) 9));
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
        ds7.e().n(this, ds7.Q1);
        ds7.e().n(this, ds7.o0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - ol.m) - ol.p1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (lka.p == 1 && (ol.P1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.H / 2)) - ol.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean P1 = ol.P1();
        n79 n79Var = this.N;
        if (!P1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - ol.M(100.0f);
            this.M = M;
            n79Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - ol.M(100.0f);
        this.M = M2;
        n79Var.setTranslationY(M2);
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
        int i8 = ol.q.y;
        int M = ol.M(28.0f);
        int M2 = ol.M(16.0f);
        int M3 = ol.M(60.0f);
        if (!ol.P1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.G;
        if (view != null) {
            if (lka.p == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        n79 n79Var = this.N;
        if (z) {
            if (lka.p == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            n79Var.setTranslationX((f4 / 2.0f) - ol.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (lka.p == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = ol.M(180.0f);
            int D = np8.D(140.0f, i8, 2);
            if (lka.p == 0) {
                i6 = ol.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = D + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = ol.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + ol.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            n79Var.setTranslationX((size / 2.0f) - ol.M(29.0f));
            int i10 = ol.m;
            if (ol.P1()) {
                if (size > ol.M(498.0f)) {
                    i3 = np8.D(498.0f, size, 2);
                    size = ol.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > ol.M(528.0f)) {
                    i10 = np8.D(528.0f, i8, 2);
                    i8 = ol.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (lka.p == 0) {
                i4 = ol.M(40.0f);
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
            layoutParams5.height = (M2 * 3) + ol.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (ol.P1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (ol.P1()) {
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
        int M4 = ol.M(f2);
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

    public void setDelegate(b48 b48Var) {
        this.P = b48Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
